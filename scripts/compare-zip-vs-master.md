# TeleDrive — `new source code.zip` vs. `heroankit45-afk/TeleDrive` (master)

**Date:** 2026‑12‑12 · **Zip:** `new source code.zip` (3,093,289 bytes, 1,368 entries) · **Fork HEAD:** `ce2692ed` (v1.7.1, versionCode 13)
**Zip build:** v1.9.2 / versionCode 18

> This is the **comparison + security/testing report** you asked for first. Findings are ordered
> by severity, and every finding below was either verified by reading the exact zip source or by
> **executing a port of the zip code** (JDK 25 + Kotlin 2.5, harness runs in `/tmp/tx`, results are
> quoted verbatim). A "real build" of the Android app was **not** possible in this sandbox
> (Maven/Gradle network blocked, no Android SDK), so any claim that needs an emulator/device is
> marked **[needs device]**.

---

## 0. TL;DR

| Question | Answer |
|---|---|
| Is the zip an arbitrary/hand‑edited fork? | **No.** It is the upstream TeleDrive tree at commit **`799d12580db35b0bb390cea8671179f56fbd409e`** + **13 intentional edits** (tree diff = 12 files + 2 deleted workflows). |
| Is it the same version as your fork? | **No.** Zip is **v1.9.2 (code 18)**; fork master is **v1.7.1 (code 13)**. The zip's base `799d125` already contains **3 commits never merged upstream**, including `Build slim compressed arm64-v8a release APK (ankit.apk)`. |
| Does it contain malware/backdoor? | **Nothing found.** No hard‑coded `api_id`/`api_hash`/bot token, no extra network endpoint (only GitHub Releases + Telegram DCs + updater links), no signing key material in the archive, no dropper. |
| Worst real security issue found | **1)** Desktop download **zip‑slip via a folder literally named `..`** (verified: writes outside `Downloads/TeleDrive`). **2)** Forged/plain folder‑state document can **suppress backups** (Ignore list is merged from an unauthenticated `extra` block). **3)** `.part` resume token is trusted blindly → decrypt/truncate/delete arbitrary `*.part` files. |
| Crash / DoS possibilities | **zip bomb via APK icon preview** (0.02 MB file → 20 MB heap, unbounded), **archive entry‑name node explosion** + **recursive tree walk (StackOverflowError)**, **unbounded `findCopy` hash read**, PDF page‑bitmap OOM path **[needs device]**. |
| Crypto (encrypted vault) | **Solid.** Executable port: 48/48 checks pass (round‑trip, tamper, truncation, trailing data, wrong key, seek arithmetic, PBKDF2 iteration bounds). |

---

## 1. What "difference" means here (3 layers)

```
Layer 1  upstream master ce2692ed  ──► your fork heroankit45-afk/TeleDrive  (identical, ce2692ed)
Layer 2  upstream master ce2692ed  ──► zip base 799d125      = 290 files, 3 non-upstream commits
Layer 3  zip base 799d125          ──► new source code.zip   = 13 edits (listed in §2)
```

### 1.1 Layer 2 — the zip base has 3 commits that are **not** in upstream master

| Commit | Date | Message |
|---|---|---|
| `c1e70892` | 2026‑12‑09 | Apply Gallery Mark as Ignore and Missing Ignored Visibility filters for v1.8.0 |
| `e76195a3` | 2026‑12‑09 | Bump personal Universal build to v1.9.0 (versionCode 15) |
| `799d1258` | 2026‑12‑09 | **Build slim compressed arm64-v8a release APK (ankit.apk)** ← author `heroankit45-afk`, co‑author `arena-agent` |

The upstream project's own `BUILD.md` at that commit says the universal APK "installs as an update
over **every earlier personal build**", i.e. these are *personal signing key* builds. The zip's
`BUILD.md` is a single‑ABI fork of that text targeting `ankit.apk`.

### 1.2 Layer 3 — the exact edits the zip applies on top of `799d125` (13 edits, 0 new code files except 2)

| # | File | Kind | What it does | Risk |
|---|---|---|---|---|
| 1 | `android/build.gradle.kts` | build | `onlyAbi` **defaults to `"arm64-v8a"` and `require(onlyAbi == "arm64-v8a")`**, `splits.abi` forced on, removed the universal‑APK `ndk.abiFilters`; adds `io.legere:pdfiumandroid:2.0.3` | build now hard‑fails on non‑arm64; drops x86/x86_64/armeabi support entirely |
| 2 | `gradle/libs.versions.toml` | version | `1.9.0/16 → 1.9.2/18` | *contradicts BUILD.md ("1.9.1 code 17")* |
| 3 | `gradle.properties` | build | comment only (`compressNativeLibs=true`, R8 full mode kept) | – |
| 4 | `android/src/main/java/.../preview/PdfPreview.kt` | **feature** | password‑protected PDF support + `isActivePage` gate | new trust boundary (see §4.9) |
| 5 | `android/src/main/java/.../preview/PdfDocumentLoader.kt` | **new file** | PdfRenderer→PDFium fallback + `PdfPasswordException` mapping | FD‑ownership looks correct; test coverage is androidTest‑only |
| 6 | `android/src/main/java/.../preview/PreviewScreen.kt` | 1‑line | `PdfPreview(path, isActivePage)` | – |
| 7 | `shared/src/desktopTest/.../LegacyDatabase.kt`, `ReleaseUpgradeMigrationTest.kt` | test | add `MIGRATION_19_20`, `MIGRATION_20_21` | test‑only |
| 8 | `android/src/androidTest/.../FileDaoTest.kt` | test | adapt to `observeTrashRoots(null)` / `byRemoteUniqueIds` | test‑only |
| 9 | `ui/.../values/strings.xml` | strings | 7 PDF‑password strings | – |
| 10 | `.gitignore` | repo | ignore `/android/personal-signing/`, `*.jks`, `*.keystore` | good |
| 11 | `.gitattributes` | repo | `*.pdf binary`, keep `apk/**`, `personal-signing/**` export‑ignore | **the export‑ignore paths do not exist in this zip** |
| 12 | `BUILD.md` | docs | re‑written for "arm64 only, version 1.9.1/17" | stale vs #2 |
| 13 | `.github/workflows/` | CI | **deleted** `build.yml`, `release.yml`, `personal-universal-build.yml`; added **`arm64-check.yml`** | pipeline narrowed to one branch + signing‑fingerprint gate |

### 1.3 Branding / doc drift (not code)

* All 7 translated READMEs (`README.es/id/it/pt-BR/ru/zh-CN.md`) **moved to the repo root** — the fork
  and upstream keep them in `docs/`.
* `.github/FUNDING.yml` and `.github/screenshots/` are missing in the zip; `.github/ISSUE_TEMPLATE/`
  survives.
* `docs/` directory is gone in the zip.

### 1.4 Behavioural differences vs your fork (the interesting user‑visible ones)

| Area | Your fork (v1.7.1) | Zip (v1.9.2) |
|---|---|---|
| **Share target** | app restarted / new instance | `singleTop` + `onNewIntent` → existing task reused |
| **Download folder** | follows source folder + **reuses an identical existing copy** (`findCopy`, `FileCopyFinder`) | **always `folderPathResolver.pathOf()`**; identical‑copy reuse removed |
| **Download verification** | size check only in the streaming path | **size + SHA‑256 verified**, "verify failed" reported separately from "decrypt failed" |
| **Ignored files ("never upload")** | not present | **new feature** (DB v20/21, `IgnoreDao`, cloud‑synced ignore list inside folder‑state `extra`) |
| **Duplicates** | not present | `DuplicateGroup`, `duplicates/` UI, path‑only ignores |
| **Encrypted thumbnails** | normal Telegram thumbnails | **sealed sidecar `#teledrive-icon` documents** (`ApkIconUploader`), thumbnails upload encrypted |
| **PDF** | Android `PdfRenderer` only | **PDFium fallback + password dialog** |
| **PDF / document / EPUB / spreadsheet viewer** | not present | full in‑app viewers (`document/`, `SpreadsheetPreview`, `DesktopPdf*`) |
| **Scope of streams** | `LocalStreamServer` only | `MediaStreamServer` (desktop player) **with no serialised lock** |
| **Reconnect** | `ForegroundReconnector` present | removed here, different reconnect scheme |
| **PI/theme** | – | pure black, liquid glass, launcher icon styles, sections |
| **DB version** | 19 | **21** (migrations 19→20 create `ignored_files`, 20→21 add 4 columns) |
| **ABIs** | universal (arm64, armv7, x86, x86_64) | **arm64‑v8a only, hard‑required** |
| **Upgrade path from v1.7.1** | – | **v1.9.1/17 → v1.9.2/18**; BUILD.md says "don't uninstall — uninstall erases local data **and encryption keys**" |

---

## 2. Upstream fixes that are in your fork's **future** but **missing from the zip**

The zip is *older* than upstream `master`. These fixes were committed **after** `799d125` and are
therefore **present in v1.7.1+ but absent in the zip**:

| Upstream commit (≈CE2692ED lineage) | Bug fixed | Status in zip |
|---|---|---|
| `b9dfd68c` 2026‑12‑09 | **Restrict external link opening to http/https schemes** | present in fork only |
| `4129dbab` 2026‑12‑09 | **Scope FileProvider `files-path` to shareable subdirectories** | **absent → `file_paths.xml` still exposes `keys/`, DB, tdlib data** |
| `5b1fc588` 2026‑12‑09 | Drop FileProvider entries already covered by `cache-path` | absent |
| `ebc288a8` 2026‑12‑09 | **Delete previous key backup only after new one uploads** (zip deletes *after success*, verified OK) | effectively OK |
| `a138caab` 2026‑12‑09 | skip link‑preview fetches for encrypted notes | absent |
| `34c7e7d9` 2026‑12‑09 | verify single‑file download byte count + SHA‑256 | **present in zip** |
| `ecd9d2dc` 2026‑12‑09 | report download verification failures separately, remove partial desktop copies | present |
| `dbdf5651` 2026‑12‑09 | keep preview cache names within filename limit | absent |
| `28b36258`/`ce2692ed` | replace file IDs written by another TDLib version | absent |

---

## 3. Verified test results (executable evidence)

Harness: JDK **25.0.5.1 (Temurin)**, Kotlin **2.5.0**, all code compiled **unmodified** where the
file has no Android/KMP dependency; Android‑only pieces were re‑implemented **line for line**.
Raw jars: `/tmp/tx/harness.jar`, `archive.jar`, `stream.jar`, `path.jar`.

### 3.1 Crypto core — **all 48 checks pass** (real `StreamCrypto.kt`, `FileNameUtils.kt`, `MimeTypes.kt`, `KeyBackupCodec` port)

| Test | Result |
|---|---|
| AES‑GCM stream round‑trip @ 0, 1, 1 MiB−1, 1 MiB, 1 MiB+1, 3 MiB+17 bytes | ✅ 6/6 |
| `storedSize()` predictive arithmetic == actual ciphertext size | ✅ 6/6 |
| Tampered tag / truncated / trailing garbage / wrong key rejected | ✅ 24/24 |
| Random‑access frame decrypt (3 frames) | ✅ 3/3 |
| Key‑backup round‑trip, wrong passphrase, UTF‑8 hint, `iterations=0` rejected, empty/tiny blob rejected, negative/oversized hint length handled | ✅ 10/10 |
| **Attacker‑controlled PBKDF2 iteration cap** (`10_000_000`) | ⚠️ **3,316 ms** of one‑core CPU per import — bounded, but a 10 MB `.keybackup` copy‑paste is a cheap UI‑freeze/DoS |

### 3.2 Filename / path handling — **5 genuine defects**

```
PASS  sanitize('../../../../etc/passwd') -> '.._.._.._.._etc_passwd'      (no traversal)
FAIL  emoji truncation does not end in lone surrogate        -> 255 chars / 509 UTF-8 bytes
FAIL  uniqueName keeps result <=255 when base is at cap      -> 259 chars: "xxx…(2).apk"
FAIL  UPPER-CASE extension mime lookup                       -> application/octet-stream
FAIL  .svg / .jpeg etc. resolve to generic on JVM             (expect/implicit MIME table gap)
FAIL  sanitize() keeps reserved names: CON NUL.txt COM1 AUX LPT1.tar.gz (+ trailing '.' / ' ')
```

### 3.3 Archive / APK preview — **hostile input**

```
on disk: 20,569 bytes (compressed), declared entry 20,971,520 bytes
extractor materialised 20,971,520 bytes in 76 ms  →  ratio ≈ 1019×, no size cap
entries: ../../../../etc/passwd | /abs/root.txt | C:\\Windows\\x.dll | a/../b.txt | 60,000-char name
split('/') on a 1 MB entry name -> 500,001 segments for ONE entry (node explosion)
recursive tree walk segfaults the JVM stack at ~100k depth  →  StackOverflowError
```

### 3.4 Desktop download path — **zip‑slip reproduced**

```
'DCIM/Camera'  -> <base>/TeleDrive/DCIM/Camera             insideRoot=true
'..'           -> <base>/TeleDrive/..                      insideRoot=FALSE   ← FAIL
'../../..'     -> <base>/TeleDrive/../../../..             insideRoot=FALSE   ← FAIL
'a/../../b'    -> <base>/TeleDrive/a/../../b               insideRoot=FALSE   ← FAIL
'C:'           -> <base>/TeleDrive/C_                     insideRoot=true
```

### 3.5 Local/Media stream server (`parseRange` port + real HTTP socket)

```
bytes=-0            -> 1000..999   (parseRange != null → server answers 206,
                                    "Content-Range: bytes 1000-999/1000, Content-Length: 0")
bytes=0-9,20-29     -> 206 only first range, no multipart/byteranges  (legal client may break)
token='/tmp/tx/important.part' -> accepted as resume target (no directory confinement)
```

---

## 4. Findings

Severity: **C**ritical / **H**igh / **M**edium / **L**ow.

### C‑1 · Desktop download zip‑slip through a folder named `..`
`DesktopDownloadWriter.directoryFor()` sanitises each path segment but **never rejects `.`/`..`**
(`FileNameUtils.sanitize` has no reserved‑name rule), then calls `target.mkdirs()` and writes the
file there. A drive folder literally named `..` (created via `createFolder`, or arriving through the
folder‑state document, or from another device) makes every download land **outside**
`Downloads/TeleDrive` — verified above. With a folder `../../../../home/<user>/.local/share/autostart`
a victim who downloads one file gets a `.desktop` file planted in an autostart directory
(`DesktopAutoStart` already writes into that tree, so the path is realistic).
**Fix:** reject `"."`/`".."`, use `canonicalPath.startsWith(root)` after `mkdirs()`, and strip
Windows reserved names.

### H‑1 · Cloud ignore list is trusted from an *unauthenticated* folder‑state block → **backup suppression**
`FolderStateSynchronizer.ignoreListIn()` reads `extra["ig"]` / `extra["ig2"]` and merges them into
`ignored_files` with `updatedAt` taken from the document. When file encryption is off (or no key
backup exists) `withIgnoreList()` writes the list **in plaintext** next to the state document, and
`parseIgnoreV2()` has **no signature/HMAC check**. Anyone who can post/forward a `#teledrive-folder-state`
document into the storage channel (or a hostile channel the user later selects) can set
`{"n":"*","s":<size>}`-style entries — or simply the user's whole camera roll names/sizes — and the
next scan will **silently skip uploading those files**. Ignore list is also "never upload again by
name+size", so it survives a rescan and a reinstall.
**Fix:** bind the ignore payload to a channel‑authenticated key (HMAC with the content/DB key even
when file encryption is off), or verify the document author (`senderId` of the state message) before
merging, and surface "ignore list changed remotely" in the UI.

### H‑2 · `.part` resume token trusted blindly
`FilePartialDownload.open(directory, fileName, token)` accepts **any** `token` that parses as an
existing file ending in `.part` and uses that file as the append/truncate/verify target:
`truncate()` (`RandomAccessFile("rw")`), `append()` (append attacker bytes), `read()` then
`finish()` (rename to a user‑chosen name). The token is persisted in `transfers.localPath` and is
what `TransferExecutor` passes back on resume. A tampered DB (device backup, root, sibling app with
`MANAGE_EXTERNAL_STORAGE`, or a path from the desktop's own settings) gives
decrypt‑into/truncate/rename of any `*.part` file. Verified: `openToken('/tmp/tx/important.part')`
returns the file untouched.
**Fix:** store only the basename and re‑derive the directory; require the canonical path to be inside
the writer's root; verify the token belongs to the same transfer id.

### M‑1 · `transfer.localPath` may already hold the final file when the parts path is taken
`TransferExecutor.download()` no longer calls `reuseExistingCopy`; instead it stores the *completed*
path back into `transfer.localPath` (`fileDao.setLocalPath(entity.id, savedPath)`) and the transfer
row keeps it (`setLocalPath(transfer.id, target.token)` is only cleared after `finish()`). Any legacy
`*.part` resume path or a future refactor that re‑passes `transfer.localPath` can therefore re‑use
**the finished file** as a partial — see H‑2 for the consequence. **[needs device/DB repro]**

### M‑2 · APK icon preview: **unbounded ZIP‑bomb read**
`ApkIconExtractor.zipEntryIconBytes()` picks the highest scoring image entry and calls
`stream.readBytes()` with **no size cap**; it is reached from the preview resolver for any `.apk` the
user opens (also for `.apk` downloaded through the app). Verified: a **20,569‑byte** APK yields a
**20 MiB** heap allocation in 76 ms; the byte array is then handed to `BitmapFactory` (decoded bitmap
is width×height×4 — a 20000×20000 PNG is 1.6 GB). Android will `OutOfMemoryError` on low‑end
devices; the failure is caught in `readApk` but the allocation already happened.
**Fix:** cap `entry.size` (≥512 KB skip), `readAtMost(N)`, and `inJustDecodeBounds` before decode.

### M‑3 · Archive preview: entry‑name node explosion + recursive walk
`readArchive()` lists ZIP headers **verbatim** (verified: `../../etc/passwd`, `/abs/root.txt`,
`C:\\Windows\\x.dll`, 60,000‑char names all survive), then `PreviewScreen.buildArchiveTree()`
splits each name on `/` and `flattenArchive()` recurses per directory level with no depth or node
cap. One 1 MB entry name produces **500,001 segments**; ~100k nesting levels is a `StackOverflowError`
(verified on JVM). This only crashes the preview (no extraction), but a single `adb`/share‑target
push of such a ZIP is a reliable UI crash.
**Fix:** cap depth (e.g. 64) and total nodes (e.g. 5,000), iterate instead of recursing.

### M‑4 · MediaStore partial download: size oracle + arbitrary content‑URI resume
`MediaStorePartialDownload.open()` accepts **any** `content://` token the DB holds if the URI
exists, and `materialised()` opens it in `"wa"` mode; `finish()` calls `update(IS_PENDING, 0)` on it.
A poisoned row therefore lets the downloader **publish** (or truncate) another app's pending
MediaStore item. Also `writeThroughMediaStore()` uses `RELATIVE_PATH` as a dedupe/overwrite signal,
so a file the user already has can be replaced by a same‑named downloaded decoy.
**Fix:** persist only the MediaStore `_ID`+volume, re‑query ownership, and compare `OWNER_PACKAGE_NAME`.

### M‑5 · PBKDF2 iteration count is taken from the file
`KeyBackupCodec.decode()` accepts `iterations ∈ [10,000, 10,000,000]` from the blob header and feeds
it to `PBEKeySpec`. Measured: **3.3 s single‑core** for the max (the app derives on a UI‑adjacent
coroutine). Import of a crafted `teledrive.keybackup` (or a copy‑pasted blob) is a cheap freeze;
repeat it and the app stays unresponsive. Cap the accepted count to the version the app writes
(`310_000`) or at most 2× that, and reject anything else with a clear message.

### M‑6 · Link‑preview fetch is an SSRF sink (server side)
`FileRepositoryImpl.linkPreview(url)` forwards the URL to Telegram (`telegramClient.linkPreview`),
so the request is executed by **Telegram's** servers, not the device. A note containing
`http://127.0.0.1:8080/admin` or `http://169.254.169.254/latest/meta-data/` makes Telegram fetch
internal targets and reflect the metadata back into the chat. The client has no scheme/host
allow‑list (`Urls.PATTERN` only matches `http(s)`/`www.`). Low impact for a single user, but it is
an outbound‑request primitive that other people in the same saved‑messages channel can observe.
**Fix:** skip RFC‑1918/loopback/link‑local hosts before calling `linkPreview`.

### M‑7 · Desktop/Android stream servers: weak HTTP contract + parser gaps
* `bytes=-0` is accepted and answered with an inverted `Content-Range` (verified); clients that
  parse the range themselves get 0 bytes, some get confused.
* Multi‑range requests are silently reduced to the first range (no `multipart/byteranges`), which is
  a protocol violation for clients that ask for two ranges.
* `MediaStreamServer` (desktop) keeps a **single** `active` stream object; `serve()` shuts the old
  one down while a playing `DesktopMediaPlayer` may still hold the URL → 404 mid‑playback (your fork
  serialises with a `Mutex` instead).
* Both servers' 60 s socket read timeout, 3‑stream LRU and 8 KB header cap are fine; binding is
  correctly `127.0.0.1:0` (no LAN exposure).

### M‑8 · FileProvider still exposes the whole private `files/` tree
The zip's `file_paths.xml` contains `<files-path name="imports" path="imports/">`, `notes/`,
`previews/`, `drive-photos/` — but upstream later found and fixed this exact pattern because
`files/` also contains **`keys/` (wrapped content key), the Room DB and TDLib data**. A malicious
`ACTION_VIEW`/share consumer with `FLAG_GRANT_READ_URI_PERMISSION` gets a grant only for the file it
was handed, but any future `grantUriPermissions` bug or a `content://…fileprovider/files/keys/…`
guess from a sibling app is a one‑step key leak. *Fix is already upstream (`4129dbab`); backport it.*

### L‑1 · `MainActivity.openUrl()` / `shareFile()` open untrusted URIs
`openUrl(context, url)` (private copy in `PreviewScreen.kt`) calls
`Intent(ACTION_VIEW, url.toUri())` without the http/https check that the newer upstream
`OpenLink.kt` has. It is reachable from PDF link annotations (that path *does* filter the scheme),
LinkedText (`Urls.PATTERN` only yields http(s)) and `SavedLink` — so it is currently hard to trigger,
but the guard is missing and the PDF path is only protected by the caller. **Backport `b9dfd68c`.**

### L‑2 · Signing / distribution hygiene (not a code bug)
* `arm64-check.yml` hard‑codes the **expected signing certificate SHA‑256**
  `be8e588d…0af88e36` and signs only if `KEYSTORE_*` secrets exist. That means the repo's CI can
  produce an APK **signed with the same key as `ankit.apk`** — good for upgrades, terrible if those
  secrets ever leak; the fingerprint check does not prove the key is the owner's.
* `BUILD.md` says "1.9.1 (code 17)" while the tree is **1.9.2 / 18** — stale docs make reproducible
  builds impossible to verify.
* `.gitattributes` export‑ignores `apk/**` and `android/personal-signing/**`, but **neither exists**
  in the zip; the `*.pdf binary` rule is fine.
* `arm64-check.yml` runs `./gradlew` **without `--error` on failure of `python3`** inside the
  `set +e` test step — failures there are reported but the step's annotation is best‑effort only.
* Deleting `build.yml`, `release.yml` and `personal-universal-build.yml` is the single most important
  doc change: the zip **cannot rebuild the universal APK** that upstream still ships.

### L‑3 · `sanitize()` gaps (all verified)
Character‑based `take(255)` (765 UTF‑8 bytes for CJK — `ENAMETOOLONG` on ext4/APFS for long
Cyrillic/Devanagari names), lone surrogate at the truncation point (509‑byte string ending in
U+D83D), Windows reserved names (`CON`, `NUL.txt`, `COM1`, `AUX`, `LPT1.tar.gz`), trailing dot/space
(`trailing.`, `dir.`), and no case‑folding (Report.pdf / report.PDF collide on NTFS).

### L‑4 · Ignore matching by `name + size` is over‑broad
`IgnoredFile.matches()` falls back to `name == fileName && sizeBytes == fileSizeBytes`. Ignoring one
`IMG_20241201.jpg` (4 MB) silently ignores every other 4 MB `IMG_20241201.jpg` on the device — and,
because the list is synced, on **every device** of the user. The code comment acknowledges the
trade‑off; at minimum the fallback should require `contentHash == null` or a relative‑path match.

### L‑5 · PDF password handling (new in zip)
The dialog deliberately does **not** use `rememberSaveable` and clears the `String` after submit —
good. But it holds the password in an immutable `String` (GC‑visible) and `openPdfDocument()` passes
it to `PdfiumCore().newDocument(fd, password)`; `PdfDocumentLoader` does **not** clear it. Also the
**Android platform `PdfRenderer` path is tried first and swallows `SecurityException`** — a
password‑protected PDF therefore moves to the PDFium (native) path silently. Acceptable, but the
`catch (failure: Exception)` around `PdfDocumentHandle.Protected(document)` only closes the document,
not the `ParcelFileDescriptor` — if `PdfDocument` wraps the FD the descriptor double‑close can
surface as `IOException` on some devices **[needs device]**.

### L‑6 · Misc robustness
* `UpdateChecker.isNewer()` clamps `Int` (`toIntOrNull`), so `2147483648.1` → `null` → the app
  reports "up to date" forever. Low.
* `UpdateChecker` hard‑codes `RELEASES_URL` = **upstream** `Mahmud0808/TeleDrive`; a user running an
  `ankit.apk`-style build is offered **upstream** APKs — a supply‑chain prompt that ends with the
  user installing a build signed by a key the app cannot verify.
* `LocalStreamServer` accepts only `GET`/`HEAD` but answers `404` for any other method (should be
  `405`); token in URL path is unvalidated (any 3‑stream LRU entry).
* `KeyBackupRepositoryImpl.existingBackup()` scans up to 20,000 documents in 200 pages inside a
  user‑triggered action with no cancellation check → measurable delay on large channels.
* `FolderStateSynchronizer.read()` now always calls `telegramClient.deleteLocalCopy(...)` **before**
  checking the blob — good, but it deletes the local copy even when the document was **unreadable**,
  so a transient decrypt failure forces a re‑download on every retry.

---

## 5. Things that are *right* (so you don't "fix" them)

* **Crypto**: AES‑GCM per 1 MiB frame, salt in header, frame index + final flag bound as AAD, nonce =
  salt‖index (never repeats), keys wrapped by `CredentialCipher` and never written raw; key backup is
  PBKDF2‑SHA256 (310k) + AES‑GCM with magic/version/iteration validation. 48/48 executable checks.
* **Download integrity**: single‑file and parts paths verify both **size and SHA‑256** after write.
* **No hard‑coded secrets** anywhere in the tree; `.keybackup`/`keys/` are never logged.
* `allowBackup="false"` + `dataExtractionRules`; receivers/services `exported=false`; broadcast
  receivers gated; FileProvider `exported=false`.
* Stream servers bind loopback only, random port, `Connection: close`, 8 KB header cap, 60 s timeout.
* `OpenLink.kt` (in fork/newer upstream) restricts external schemes to http/https.
* `.gitignore` now excludes `*.jks`/`*.keystore`/`personal-signing/`.

---

## 6. Recommended order of work

1. **C‑1** — path confinement in `DesktopDownloadWriter` (also apply to `MediaStoreDownloadWriter`'s
   `folderPath`).
2. **H‑1** — authenticate the ignore list inside the folder‑state document; verify state‑document
   author on read.
3. **H‑2** — `.part` token: basename‑only + canonical‑path check.
4. **M‑2/M‑3** — caps on APK icon entry size and archive tree depth/nodes.
5. **M‑4** — MediaStore token = `_ID` + volume, verify `OWNER_PACKAGE_NAME`.
6. **M‑5** — clamp PBKDF2 iterations to what the app writes.
7. **M‑8 / L‑1** — backport `4129dbab` (scoped FileProvider paths) and `b9dfd68c` (scheme filter in
   every `openUrl`).
8. **L‑3** — replace `sanitize()` with: NFC normalise → strip control/bidi → reject `.`/`..` and
   reserved names → truncate by **UTF‑8 bytes** on a code‑point boundary → case‑fold collision check.
9. **L‑2** — fix `BUILD.md`/version drift, re‑add the removed workflows behind an approval
   environment, and treat the hard‑coded certificate fingerprint as a *documentation* artefact, not
   an authenticity proof.

---

## 7. What I could not do in this environment (be explicit)

* **No full Android/Gradle build**: `repo1.maven.org`, `services.gradle.org`, `jitpack.io`,
  `mvn.mchv.eu` and `release-assets.githubusercontent.com` are blocked. The JDK/Kotlin compiler were
  obtained through the npm/pypi mirrors and used to **execute** the pure‑JVM parts (see §3).
* **No emulator/device**: PDF password flow, MediaStore behaviour, TDLib reconnects, Compose
  rendering, Android 14/15 `PdfRenderer` restrictions are **read‑reviewed only** — marked
  **[needs device]**.
* **No APK**: `ankit.apk` itself is not in the zip, so I could not check its manifest/signature/
  compiled code. The signing‑certificate fingerprint in CI is the only evidence of its existence.
