# Ankit 1 — implementation notes (fixes + ported features)

Branch: `arena/2d19788b-teledrive`. Working tree: `ankit1/` (1,074 → 1,077 files).
**APK not built** — as instructed, implementation only.

Everything below is already edited in `ankit1/`. This file records *what* changed, *why*, and
what could still go wrong, because the sandbox has no Android SDK and no Maven access, so a
full `./gradlew assembleDebug` was never possible.

---

## 1. What was verified, and how

`/tmp/kotlinc` (kotlinc 2.5.0 + JDK 25 via `jdk4py`) was used to **actually compile** the
dependency-free pieces instead of eyeballing them:

| File | Result |
|---|---|
| `FileNameUtils.kt` (new `fitBytes`) | 0 errors |
| `RemoteFileIdFormat.kt` (new) | 0 errors |
| `FolderStateMerge.kt` + stubs | 0 errors |
| `fitBytes` behaviour, run under JVM | CJK → **253 B**, emoji (surrogate pairs) → **255 B**, short name untouched, no-extension → 255 B |

All touched Kotlin files: braces balanced. All 7 `strings.xml` files: parsed by
`xml.dom.minidom`, well-formed.

Not verifiable here: anything touching Compose, Android framework classes, Room, TDLib.

---

## 2. Part A — four collection cards removed

`CollectionType` went from **8 → 4** entries (`FAVORITES`, `AVAILABLE_OFFLINE`, `ARCHIVED`,
`HIDDEN`). The four "browse by type" rows are gone because the storage card above them now
opens the same list, just clickable.

Downstream fallout that had to be fixed in the same change:

| File | Change |
|---|---|
| `CollectionType.kt` | 4 entries deleted, `plainTitle`/`plainSubtitle`/`plainEmptyMessage` params deleted, 4 icon imports dropped, `titleRes`/`subtitleRes`/`emptyMessageRes` made **non-null** |
| `HomeScreen.kt` | `classic` list + `sections` list replaced by `CollectionType.entries.forEach`; `plain*` fallbacks replaced by plain `stringResource(...)` |
| `CollectionViewModel.kt` | `folders` `when` lost its `else -> flowOf(emptyList())` (now exhaustive), `spec.categories`/`extension` and `previewSequence` reduced to `emptyList()`/`null`, unused `FileCategory` import removed |
| `CollectionScreen.kt` | 4 `plainTitle`/`plainEmptyMessage` lookups replaced by `stringResource(type.titleRes)` etc. |

`canRemoveFrom` left alone — it only compares the four survivors.

## 3. Part B — storage card is clickable

Dev's behaviour, not a new screen: tapping the total switches to the **Files** tab.

* `HomeScreen.kt` — new `onOpenAllFiles: () -> Unit` parameter, threaded into `StorageCard`,
  and the top block wrapped in `.clickable(role = Role.Button, onClick = onOpenAllFiles)`.
* `AppNavHost.kt` — new `onOpenAllFiles` argument calling `navigateTopLevel(... HOME.ordinal,
  TopLevelDestination.FILES)`.
* `TeleDriveApp.kt` — `private fun navigateTopLevel` → `internal`, so `AppNavHost` can call it;
  import added.

`navigateTopLevel` already existed in ankit 1 (used by the bottom bar) — only its visibility
changed.

## 4. Part C — `apk/` and `android/personal-signing/`

Nothing to delete in the repo: `git ls-files apk android/personal-signing` returns **0**, and
`android/build.gradle.kts` has no reference to either. The excluded copy inside `ankit1/` is
simply absent. No gradle edit needed.

## 5. Part D — thumbnail path (the thing that was disliked)

Findings first, because the original question was "kaunsa source".

* `ThumbnailSupport.kt` — only in ankit 1 **and** dev, **byte-identical** (24 lines). The zip
  has no such file.
* The file that actually differs is `AndroidThumbnailStore.kt`: ankit 1 **453** lines, dev
  **364**, zip **434**.

So "replace ThumbnailSupport" had no target. What was ported instead is the real behavioural
gap — the **inline Telegram thumbnail**:

| File | Change |
|---|---|
| `ThumbnailStore.kt` | new `suspend fun telegramThumbnailFile(fileId: String): File?` |
| `AndroidThumbnailStore.kt` | implementation: decode → `scaledToFit(…, 320)` → JPEG → reject if > 200 KB |
| `DesktopThumbnailStore.kt` | same, `BufferedImage` flavour |
| `TransferExecutor.kt` | `if (encrypt) null else uploadThumbnailFile(...)` → always `telegramThumbnailFile(...)` |
| `PartUploader.kt` | `if (index == 0 && !encrypt)` → `if (index == 0)` |
| both `desktopTest` fake stores | new method stubbed to `null` (required: adding an abstract member breaks implementors) |

`TELEGRAM_EDGE = 320` is not a guess — `TdLibTelegramClient` already declares
`THUMBNAIL_EDGE = 320` and passes it to `TdApi.InputThumbnail`, so the file and the metadata
now agree.

Two latent bugs found while porting, fixed rather than copied:

1. **`inSampleSize` ignored below 512 px.** `BitmapFactory` only honours powers of two, and the
   old code computed `longest / maxEdge` — with `maxEdge = 320` a 512 px source produced
   `sample = 1`, i.e. no downscale intent at all. Now rounded down to a power of two, and
   `scaledToFit` does the exact resize afterwards.
2. **`decodeBytesThumbnail` gained a `maxEdge` parameter**, so the 512 px call sites pass
   `MAX_DIMENSION` explicitly. Recycle chain re-traced: `scaledToFit` recycles its input only
   when it actually scaled, `toJpeg` recycles its input — no bitmap is recycled twice.

## 6. Part E — password-protected PDFs (full port)

| Item | State |
|---|---|
| `PdfDocumentLoader.kt` (83 lines) | copied from the zip |
| `PdfPreview.kt` | replaced: 299 → **450** lines, `PdfPasswordDialog`, `PdfDocumentHandle.Protected` |
| `android/build.gradle.kts` | **`io.legere:pdfiumandroid:2.0.3` was missing** — added |
| `values/strings.xml` + 6 locales | 7 strings added each: `preview_pdf_password_title`, `_message`, `_label`, `_wrong`, `preview_pdf_unlock`, `preview_pdf_show_password`, `preview_pdf_hide_password` |

The dependency was the trap: pdfium is a dependency of the **zip**, not of ankit 1, so copying
the two Kotlin files alone would have failed to resolve `PdfiumCore`/`PdfPasswordException`.

`PreviewScreen` calls `PdfPreview(path = content.path)` — `isActivePage` defaults to `true`, so
that call site needs no change.

## 7. Part F — the PDF auto-open bug (original complaint)

`PreviewContentResolver.kt` gated cloud previews on
`isImage || isText || DocumentFormat != null || isApk` — **no PDF**. A cloud PDF therefore
always fell through to `PreviewContent.RequiresDownload`, which is the "Download" prompt.

```kotlin
val limit = if (MimeTypes.isPdf(file.mimeType)) PDF_AUTO_OPEN_LIMIT else AUTO_PREVIEW_LIMIT
val autoFetchable = file.sizeBytes <= limit && (… || MimeTypes.isPdf(file.mimeType) || …)
```

`PDF_AUTO_OPEN_LIMIT = 100 MB` is new and local to this class; the generic
`AUTO_PREVIEW_LIMIT` stays at 10 MB so images and text are unaffected. Local files never
consulted this check (they go through `fromLocal`), so PDFs that were already on disk kept
working — which is why the bug looked intermittent.

## 8. Extra fixes — dev's A-list, ported where they were real

| # | Was | Now |
|---|---|---|
| A-1 | `AndroidLocalDataWiper` deleted `drive-photos` from **filesDir** (it lives in cacheDir) and never touched `cache/previews` | new `CACHE_ENTRIES = [drive-photos, teledrive-log.txt]`, `APP_DIRECTORIES = [imports, notes, logs]`, `CACHE_DIRECTORIES` keeps `previews` |
| A-2 | preview cache name used `.take(255)` **characters** → `ENAMETOOLONG` for CJK/emoji | `FileNameUtils.fitBytes(...)` — byte budget, extension preserved, surrogate pairs never split; `MAX_FILE_NAME_BYTES = 255` accounts for the prefix and `.cache` suffix |
| A-3 | a stored `remoteFileId` survived an update even when TDLib's blob format changed → "file not found" | new `RemoteFileIdFormat`; `keepingRemoteIdOf` also requires `sameFormat(...)` |
| A-4 | a deleted folder could reappear at root | `FolderStateMerge` from dev: `wins()` tie-break + `hasNewerDescendant()` guard |
| A-7 | no pure-black option | `PureBlack.kt`, `Theme.kt` takes `pureBlack`, new preference key/field/repo mapping/`AppUiState`/`AppViewModel`/`TeleDriveApp`, settings toggle + 2 strings × 7 locales |
| A-5 | — | **already wired** (`TeleDriveApplication:75`); the comparison table was wrong |
| A-6 | — | **already present** (`repairTrashTree` in `TrashRepositoryImpl`) |
| A-9 | — | log-only, skipped |

`MergedFolders`, `AudioArtwork`, `EmbeddedPreview` were already wired at their call sites.

## 9. Residual risk (honest list)

1. **No full compile.** Compose/Android/Room/TDLib sources were never type-checked. Most likely
   failure modes: a missed `stringResource` nullability, a `when` that lost exhaustiveness
   somewhere I did not open, or a Compose resource import that the Gradle plugin generates.
2. **PureBlack needs no migration** — it rides on the existing DataStore (`PreferenceKeys`), so
   no Room version bump was required. Confirmed against dev, which does the same.
3. **Encrypted thumbnails.** `thumbnailBytes()` returns *plain* bytes (it decrypts on read), and
   dev's `telegramThumbnailFile` uses the same function. So an inline preview is sent even when
   thumbnails are encrypted — this matches dev's behaviour exactly, but it does mean the 320 px
   JPEG leaves the device unencrypted. Flag this if that trade-off is not wanted.
4. **`PDF_AUTO_OPEN_LIMIT` = 100 MB.** Chosen, not inherited: dev has no separate PDF limit.
   Lower it if auto-downloading 100 MB on a metered link is unacceptable.

## 10. Next step

Nothing until you say otherwise. When you want the APK, the repo needs an environment with the
Android SDK and reachable Maven hosts — neither exists in this sandbox.
