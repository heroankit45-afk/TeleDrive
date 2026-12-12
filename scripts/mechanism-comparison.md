# Mechanism comparison — `new source code.zip` (v1.9.2) vs **upstream latest developer** (Mahmud0808/TeleDrive `master`, v1.7.1 + 6 commits)

**Date:** 2026‑12‑12 · zip code = `799d125` + 13 edits · upstream = `ce2692ed` + `c4b6ba4`, `16647f0`, `f48f54d`, `1a6d6fd`, `f3f6fdf`
*(the last 6 are already in your fork's history — they are the "latest developer update")*

> This document answers only the questions asked: **how backups are made, what is encrypted, how
> secure each side is, what was removed/fixed, where thumbnails are generated & stored, at what
> size, and where dead code sits.** No file-by-file listing here — that is `zip-diff-complete.md`.

---

## 0. One-paragraph answer

Both apps use **the same storage idea**: a private Telegram channel where each file is a message,
whose **caption** carries the JSON "manifest" and whose **file name / mime / thumbnail** are normal
Telegram document metadata. **Encryption is optional and OFF by default** in both. In both, files
are sealed with **AES‑GCM per 1 MiB frame** and the content key is wrapped by the **Android
Keystore**, with an optional passphrase backup (`PBKDF2‑SHA256 310 000 → AES‑GCM`). **But a lot of
data still goes to Telegram in the clear even when encryption is ON**: the **file name, the mime
type, the size, a JPEG thumbnail (320 px), the exact upload time, the file count, the folder
structure (unless sealed) and — in the zip only — the entire ignore list including local absolute
paths.** Your fork and the zip therefore have *the same encryption design but different leak
surfaces*, and the zip adds **new unauthenticated cloud state** (ignore list, duplicates) that your
v1.7.1 does not have. Thumbnails are generated **only from a local file you have on the device**
(aside from a last‑resort full download), capped at **512 px / JPEG q82** in both; the zip **no
longer attaches a 320 px Telegram thumbnail to encrypted uploads** (your fork does), and instead
seals a small sidecar icon. Dead code: the zip's ~15 orphans are leftovers of its own removals
(`storeFromDecrypted(File)`, desktop `storeFromStream`), while your fork carries **older dead code**
(`findCopy`/`FileCopyFinder` present but unused, `telegramThumbnailFile` used only by
`PreviewUploader`).

---

## 1. How a backup is actually made (identical pipeline, different details)

```
1  scheduler (WorkManager / MediaStore trigger / instant-share)
2  BackupRepositoryImpl.runBackup()
     • folders = selected backup folders
     • exclusions = hidden / extension / size / path rules
     • ignoreRepository.snapshot()                     ← ZIP ONLY (new)
     • walkTopDown() over each folder  → candidates
     • for each: DecideBackupActionUseCase
          excluded? → SKIP_EXCLUDED
          size > backupMaxFileSizeMb? → SKIP_TOO_LARGE
          same size+mtime → SKIP_UNCHANGED
          same size + hash match → SKIP_UNCHANGED
          else → BACKUP
     • adoptLinkedUpload / reviveTrashedUpload / adoptUploadedCopy  (don't re-upload)
     • register in DB → TransferRepository.enqueueBackupBatch()
3  TransferExecutor.upload()
     • encrypt = prefs.encryptFiles && prefs.keyBackupCreated     ← BOTH
     • contentHash (SHA‑256), size
     • caption = ManifestCodec.encode(manifest, encrypt)
4  size > 512 MB ?  → PartUploader (512 MiB parts, resume by file_part table)
                   → single document otherwise
5  telegramClient.uploadDocument(chatId, localPath, fileName, mime, caption, thumbnail)
     • TDLib InputMessageDocument + InputThumbnail(320×320) + caption
6  verify (sealed only) → DB state BACKED_UP → optional deleteAfterUpload
```

### What lands in the Telegram channel

| Piece | Plain mode | Encrypted mode (both apps) |
|---|---|---|
| File **bytes** | plaintext | **AES‑GCM** framed stream (`TDE1` magic, salt, 1 MiB frames, AAD = index+final) |
| **File name** on the document | **original name** (`IMG_2024.jpg`) | zip: `first‑8‑chars‑of‑UUID.tde` · fork: same |
| **MIME** | original (`image/jpeg`) | `application/octet-stream` |
| **Caption** | `td1:{json}` — *readable JSON* | `tde1:base64(AES‑GCM(json))` |
| **Thumbnail** | **JPEG 320×320 sent as Telegram thumbnail** | **none attached** (zip) / **encrypted sidecar doc** (fork) |
| Parts > 512 MB | `name.001`, `name.002`… | `<fileId>.001`… |
| Folder state doc | `teledrive.folders.json` (+`#teledrive-folders`), plain `TDFS` or sealed | sealed only if `encryptFiles && keyBackupCreated` |
| Index snapshot | gzip JSON, sealed only if encryption active | same |
| Key backup | `teledrive.keybackup`, PBKDF2+AES‑GCM | same |
| APK/encrypted-media icon | `#teledrive-icon` doc, JPEG or `.tde` | same |
| **Ignore list (zip only)** | **`ig`/`ig2` plaintext JSON inside folder doc** | `ig2e` sealed **only if `keyBackupCreated`** |

### Caption JSON (the "index") — same field names in both
`v,id,n,p,fid,m,s,h,hd,ar,fv,tr,e,ct,mt,w,ht,d,pc,pi,po,ps,icon`
→ `n` = **file name**, `p` = **folder path**, `m` = **mime**, `s` = **size**, `h` = SHA‑256,
`ct/mt` = created/modified epoch ms, `w/ht/d` = media dimensions/duration, `e` = encrypted flag.

So in **plain mode the caption alone leaks the filename, folder path, mime, size and hash** — and in
zip's plain mode the *ignore list* adds **absolute local paths** (see §4).

---

## 2. Encryption: exactly what is and isn't encrypted (both apps, verified in code)

```
Android Keystore  (AES-256-GCM, alias "teledrive_master_key", IV||ct)
        └── wraps keys/content.bin, keys/thumbnail.bin, keys/cache.bin, keys/tdlib_db.bin
                    └── StreamCrypto (AES/GCM/NoPadding, 1 MiB frames, AAD = version|index|final)
```

| Data | Encrypted? | Where |
|---|---|---|
| Uploaded file bytes | ✅ when `encryptFiles && keyBackupCreated` | Telegram |
| Caption/manifest | ✅ same condition (`tde1:`) | Telegram |
| Thumbnail image sent to Telegram | ❌ **never** (only 320 px JPEG in plain mode; none in encrypted mode) | Telegram |
| Thumbnail in app cache | ✅ if `encryptThumbnails` (forced ON when enabling encryption) | `cache/thumbnails` |
| Folder-state doc | ✅ when encryption active | Telegram |
| Index snapshot | ✅ when encryption active | Telegram |
| **Ignore list (zip only)** | ⚠️ **only when `keyBackupCreated`** — not tied to `encryptFiles` | Telegram |
| **Local Room database** | ❌ **never** — no SQLCipher, plain `teledrive.db` (contains names, paths, hashes, chat ids) | device |
| Downloaded/decrypted files | ❌ plaintext by design | device Downloads |
| Notes/link-preview cache | ❌ plaintext text files | `files/notes` |

**Important behavioural trap present in BOTH:** `encrypt = encryptFiles && keyBackupCreated`. Turn
"encrypt" on without creating a passphrase backup and every upload goes **out in plaintext** while
the UI toggle says encryption is on. The zip mitigates this with a red `KeyBackupWarning` banner
("Encryption stays off until a passphrase is set") — your fork has the same condition
(`TransferExecutor.kt`) but check whether your build shows that banner.

---

## 3. Security: your v1.7.1 vs zip v1.9.2 (point by point)

| Area | ✅ / ❌ | **Your v1.7.1 (ce2692ed)** | **Zip v1.9.2** |
|---|---|---|---|
| Crypto primitives | ✅ | identical `StreamCrypto`/`KeystoreManager`/`PassphraseKdf` | identical (48/48 executable checks passed on zip) |
| Download integrity | ✅ | size + SHA‑256 (fork later added this too) | size + SHA‑256, separate "verify failed" message |
| **FileProvider scope** | ✅ both scoped (corrected) | `cache .`, `imports/`, `notes/` — **no `files/` root** | same three + `previews/`, `drive-photos/` — **no `files/` root** |
| **Wipe vs. real dirs** | ❌ zip buggy | wipes `filesDir/imports,previews,notes` — all three are real (`previews` also duplicated under `cacheDir`) | wipes `filesDir/imports,previews,notes,logs,drive-photos`; `logs` **is** real (in `filesDir`) but `drive-photos` is in **`cacheDir`** → miss; also never clears `cacheDir/previews` or `cache/upload-thumbs` (fixed upstream in `ea4f2166c`) |
| External link scheme filter | ✅ both | `OpenLink.kt` restricts to http/https | same `OpenLink.kt` (identical body) **plus** `PdfPreview` link guard (`b9dfd68c`); `PreviewScreen.openUrl()` still unguarded in both |
| **Ignore list trust** | ✅ n/a fork | does not exist → no cloud-controlled skip list | **forged plaintext `ig`/`ig2` in folder doc can suppress uploads** (no HMAC, no author check) |
| **Ignore list privacy** | ✅ n/a fork | – | plaintext absolute paths on Telegram unless a key backup exists |
| Backup integrity check | ✅ | `backup_sessions` (same) | same + `restoreIgnoredRows` |
| Duplicate feature | – | absent | present; `PATH_ONLY_SIZE=-1` sentinel, name+size fallback over-matches |
| **Desktop download path** | ⚠️ fork has `keepFolderStructure` + `findCopy` (hash-checked reuse) | **no canonical-path check either** | **`directoryFor()` allows `..` segments → zip-slip** (verified: writes outside `Downloads/TeleDrive`) |
| `.part` resume token | ⚠️ both | token = DB path, trusted | same (verified: any `*.part` accepted) |
| APK icon preview | ⚠️ both | `EmbeddedPreview` (bounded by reader) | **`readBytes()` on the chosen zip entry, no size cap** (verified 20 KiB → 20 MiB) |
| Archive preview | ⚠️ zip only | no zip listing UI | entry names trusted, recursive tree → StackOverflow at ~100k depth |
| PBKDF2 DoS | ⚠️ both | iterations from header (10k–10M) | same (3.3 s at max) |
| App lock / screenshots | ✅ both | biometric + `FLAG_SECURE` | same |
| `allowBackup` | ✅ both | `false` + dataExtractionRules | same |
| Plaintext DB | ❌ both | no SQLCipher | no SQLCipher |
| Secrets in repo | ✅ both | none | none |
| **CI / signing** | ⚠️ | upstream `release.yml` builds universal signed APK | 3 workflows **deleted**, 1 `arm64-check.yml` that **hard-codes the ankit.apk signing fingerprint** and signs only if `KEYSTORE_*` secrets exist |

### Net verdict
* **Cryptography**: equal, and good.
* **Metadata privacy**: zip is **worse** — the ignore list hands Telegram (and anyone in the channel)
  the names **and absolute paths** of files the user is *trying to keep off Telegram*, unless a
  passphrase backup was created.
* **Trust model**: zip is **worse** — cloud state that changes *what gets backed up* is accepted
  without any cryptographic authentication; your v1.7.1 has no such surface.
* **Mobile hardening**: zip is **cleaner** (key-backup warning banner, verify-failure separation).
* **Desktop**: both weak; zip dropped the hash-verified copy reuse and kept the `..` path hole.

---

## 4. What the zip's author **removed** or **fixed**

### Removed (present in your fork, gone in zip)
| Removed | Effect |
|---|---|
| `PreviewUploader` + `PendingPreview` (140 + 14 lines) | replaced by `ApkIconUploader`; **simpler but drops the "replaced icon is deleted only if unreferenced" safety logic** from `PreviewUploader.release()` |
| `telegramThumbnailFile()` in `ThumbnailStore` | **no more 320 px Telegram thumbnail for encrypted uploads** (a real loss: other devices must download the whole file) |
| `EmbeddedPreview` + `AudioArtwork` + `ThumbnailSupport` | **no embedded cover art / DOCX-EPUB thumbnails on Android & desktop**; only images/video/PDF/APK/link-notes still get thumbnails |
| `FileCopyFinder` + `findCopy()` + `keepFolderStructure=false` path | **cannot reuse an identical existing download** — re-downloads duplicates |
| `ForegroundReconnector` (47 lines) | reconnect path replaced (TDLib watcher) |
| full document/EPUB/spreadsheet **viewer** (27 files, ~3,400 lines) | zip has no in-app DOCX/XLSX/PPTX/ODT/EPUB viewer (only PDF/images/text/zip/APK) |
| `DesktopPdfPreview`, `VlcFrameGrabber`, `BoundedTelegramByteSource` | desktop has **no PDF viewer and no VLC video frames** |
| 3 CI workflows, `FUNDING.yml`, 4 screenshots | repackaged as a single-arm64 personal build branch |

### Fixed / improved (in zip, not in your v1.7.1)
| Improvement | Detail |
|---|---|
| **PDF password support** | `PdfRenderer` first, **PDFium fallback** (`pdfiumandroid 2.0.3`), password dialog that never persists the password, `PdfPasswordException` mapping — *your fork cannot open encrypted PDFs at all* |
| **Key-backup guard** | red banner + `enableEncryption()` only callable after a key backup exists |
| **Ignore / duplicates feature** | ignore lists + duplicate cleanup (with the caveats in §3) |
| **Encrypted sidecar thumbnail** | sealed `.tde` icon document so re-installed devices can show a thumbnail without downloading the file |
| **arm64 slim packaging** | `compressNativeLibs=true`, R8 full mode, `splits.abi` forced (smaller APK) |
| **Verify-failure messaging** | "verify failed" vs "decrypt failed" separated (`messages.verifyFailed`) |
| **`deleteAfterUpload` guard** | only deletes if size and hash still match (`releaseLocalCopy`) — fork has this too |
| **`singleTop` launch mode** | share-target reuses the running app instead of a new instance |
| **Preview cache name cap** | keeps thumbnail/icon filenames short (`dbdf5651`-class fix) |

---

## 5. Thumbnails — where they are made, where they live, how big

### Generation (both apps)
```
ThumbnailFetcher (Coil)  →  ThumbnailStore.thumbnailBytes(fileId)
     ├─ 1. ThumbnailDao cache hit → File(cache/thumbnails/<fileId>.thumb)
     │        (AES-GCM sealed with keys/thumbnail.bin when encryptThumbnails)
     ├─ 2. generationSemaphore(3) → generate(fileId)
     │        needs entity.localPath to exist on disk:
     │          image  → BitmapFactory (inSampleSize) → JPEG
     │          video  → ThumbnailUtils / MediaMetadataRetriever (frame 0)
     │          pdf    → PdfRenderer page 0 → bitmap
     │          apk    → ApkIconExtractor (zip entry / platform icon)
     │          text   → link preview (only if linkPreviews && !encrypted)
     │          audio  → fork: AudioArtwork (embedded cover) · zip: nothing
     │          docx/epub/odt/… → fork: EmbeddedPreview · zip: nothing
     └─ 3. downloadSemaphore(2) → generateFromDownload(fileId)   [both]
              full file downloaded only if size ≤ 25 MB (Wi-Fi/unmetered)
              or ≤ 10 MB (metered)  — then thumbnailed and the download deleted
```

### Storage locations

| What | Your v1.7.1 | Zip v1.9.2 |
|---|---|---|
| App cache thumbnail | `cache/thumbnails/<fileId>.thumb` | same |
| Thumbnail sent to Telegram | `cache/upload-thumbs/<fileId>.tg.jpg` (**max 200 KB**, 320 px) | **no longer produced** |
| Thumbnail for sidecar icon | `cache/upload-thumbs/<fileId>.jpg` | `cache/upload-thumbs/<fileId>.jpg` (same) |
| Thumbnail source scratch | `cache/thumbnail-sources/<id>.<ext>` | same |
| Memory cache | Coil memory cache | Coil memory cache |
| On Telegram (unencrypted) | **Telegram thumbnail (320×320, JPEG)** attached to the document | **same** |
| On Telegram (encrypted) | **sidecar `#teledrive-icon` document** (fork: JPEG or sealed `.tde`) | sidecar `#teledrive-icon` (sealed `.tde` only for image/video/pdf/apk) |
| Desktop | `cache/thumbnails`, `cache/upload-thumbs` | same |

### Sizes (both unless noted)

| Constant | Value | Meaning |
|---|---|---|
| `MAX_DIMENSION` | **512 px** | every cached thumbnail is scaled to a 512‑px longest edge |
| `JPEG_QUALITY` | **82** | JPEG quality for cached thumbnails (≈ 20–60 KB typical) |
| `TELEGRAM_EDGE` | **320 px** | the thumbnail Telegram stores (fork only now) |
| `TELEGRAM_MAX_BYTES` | **200 KB** | fork rejects a Telegram thumbnail above 200 KB |
| `THUMBNAIL_EDGE` (TDLib) | **320** | `InputThumbnail` width/height hint sent to TDLib |
| `LINK_NOTE_LIMIT` | **8 KB** | a note must be smaller than this to get a link-preview thumbnail |
| `DOWNLOAD_LIMIT_UNMETERED` | **25 MB** | max file size for the "download to make a thumbnail" fallback |
| `DOWNLOAD_LIMIT_METERED` | **10 MB** | same, on mobile data |
| `generationSemaphore` / `downloadSemaphore` | **3 / 2** | concurrency caps |

**Dead metadata:** `ThumbnailEntity.width/height` are always written as `512 × 512` (not the real
aspect‑ratio size) — both apps. Cosmetic, but any UI that trusts those fields is wrong.

**Privacy note on thumbnails:** `encryptThumbnails` defaults to `false`, and it only flips to `true`
when the user creates/restores a key backup (`SettingsViewModel` sets both flags together). A user
who had thumbnails cached while it was off keeps those files **readable** in `cache/thumbnails`
afterwards, because nothing re-seals them. In the zip, `AndroidLocalDataWiper` and
`CacheRepositoryImpl` purge `upload-thumbs` and `thumbnail-sources`, but **not** `thumbnails` — that
cache is only shrunk by LRU eviction.

---

## 6. Dead code — where it is

### In the zip (15 orphans, all from its own removals)
| Symbol | Where | Why dead |
|---|---|---|
| `ThumbnailStore.storeFromDecrypted(fileId, plain: File)` | interface + Android + Desktop | **no caller anywhere** (only `storeFromDecryptedBytes` is called) |
| `DesktopThumbnailStore.storeFromStream(...)` | desktop | `= Unit` stub, called only by `PreviewContentResolver` for Android paths |
| `AndroidThumbnailStore.storeFromDecrypted` | android | same as above |
| `ThumbnailEntity.width/height` | both | always 512 |
| `ApkIconUploader.ICON_CAPTION` | shared | duplicated constant, never referenced |
| `KeyBackupCodec.readInfo` hint path | shared | only used by settings hint dialog (alive) |
| `LocalStreamServer.isBusy` / `lastActivityAt` | desktop/shared | written, no consumer |
| `ExtraFields.toText/fromText` | shared | replaced by inline JSON in state codec paths (still used by `FolderStateCodec` — alive) |

### In your fork (older orphans)
| Symbol | Status |
|---|---|
| `DownloadWriter.findCopy()` + `FileCopyFinder` + `MediaStoreDownloadWriter.findCopy()` | **live in fork** (used by `TransferExecutor.reuseExistingCopy`) — *dead in zip because the zip deleted both sides* |
| `ThumbnailStore.telegramThumbnailFile()` | **live in fork** via `PreviewUploader.telegramThumbnail()` |
| `MergedFolders` | live (Koin singleton + `FolderMerger`/`FilesViewModel`) — **removed in zip** |
| `UserNotices` | live in `TeleDriveApp.kt` — **removed in zip** |
| `ThumbnailSupport.hasEmbeddedPreview` | live (fork only) |
| `FileCopyFinderTest`, `EmbeddedPreviewTest`, `AudioArtworkTest` | tests for fork-only code |

**Net:** the zip is *not* carrying much stale dead code, but it **left two interface methods with no
callers** (`storeFromDecrypted(File)`) after removing `PreviewUploader` — that is the clearest
orphan. Your fork's dead code is the opposite kind: **features that exist but the zip removed**
(`findCopy`, embedded previews, `MergedFolders`, `UserNotices`) — not bugs, just unused *in the zip*.

---

## 7. Practical recommendations (mechanism‑level)

1. **Never enable `encryptFiles` before creating the passphrase backup** — otherwise uploads are
   plaintext while the toggle reads ON. (Both apps.)
2. In the zip, treat the **ignore list as public** unless a key backup exists.
3. If you need encrypted-PDF support, the zip is the only one that has it. **Correction:** the
   FileProvider scoping (`4129dbab`) is **already in the zip** (zip has no `files/` root entry; it
   only adds `previews/` + `drive-photos/`), and the link scheme filter (`b9dfd68c`) is in the zip
   too. Nothing to backport there; the remaining zip-side gap is the *wipe-list* bug (`ea4f2166c`).
4. For thumbnails: if `encryptThumbnails` is ever turned off, **clear `cache/thumbnails` manually**
   (neither app does it on toggle).
5. For desktop downloads: pin the download root (canonical-path check) before using zip's
   download code — the `..` folder hole is reachable from a synced folder name.
6. Keep **`deleteAfterUpload` off** until you have verified a restore — it deletes the original
   after upload when size+hash match.

---

## 8. Evidence

* Executed harness (JDK 25 + Kotlin 2.5, zip source files compiled unmodified):
  `scripts/zip-audit/` — 48/48 crypto checks, 5 naming defects, zip-bomb 20 KiB→20 MiB,
  `bytes=-0` inverted `Content-Range`, `..` download escape.
* Full file diff: `scripts/zip-diff-complete.md` (231 entries) + `scripts/zip-diff-files.tsv`.
* Upstream fixes **present in the zip** (verified by matching added lines against zip sources):
  `4129dbab` (FileProvider scoping), `b9dfd68c` (link schemes), `4d1912093` (wipe list v1),
  `34c7e7d9` (download hash verify), `ebc288a8a` (key-backup ordering), `d515c104e` (PDF thumbnails).
* Upstream fixes **missing from the zip**: `ea4f2166c` (wipe-list correction), `dbdf5651` (preview
  name byte cap), `28b36258` + `ce2692ed` (file-id format migration), `41637ab7e`/`b1f3f5d22`
  (merged/left-deleted folders), plus all UI work (`a13b33675` pure black, `5c06d5b0e`, …).
  Full per-commit table: `scripts/upstream-improvements-and-ignore-hardening.md` §2.
