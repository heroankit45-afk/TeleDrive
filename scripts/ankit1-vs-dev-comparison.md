# Ankit 1 (1.9.0 snapshot) vs Developer ka current source — features, mechanics, fixes

Basis: `/tmp/ankitxt/TeleDrive` (Dropbox `ankit 1.zip`, 1 074 files, 861 `.kt`) vs
`/home/user/TeleDrive` (= developer ka live source, 1 083 files, 868 `.kt`, version 1.7.1/13,
DB v19). Sab kuch file-read + per-commit line-matching se nikala hai.

---

## 0. Do source ka shape

| | **Ankit 1** | **Developer current** |
|---|---|---|
| App version (toml) | 1.9.0 / 15 | 1.7.1 / 13 |
| DB schema | **21** (`MIGRATION_19_20`, `MIGRATION_20_21`) | **19** |
| `.kt` / total files | 861 / 1 074 | 868 / 1 083 |
| README translations | 6 root mein | `docs/` mein (root se hata diye) |
| Apk (`apk/`), `personal-signing/`, `BUILD.md` | haan | nahi |
| `vlcj` dependency | declared, **VlcFrameGrabber nahi** | declared + `VlcFrameGrabber`, `BoundedTelegramByteSource` |
| file-level diff | 171 entries: **24 ankit-only**, **16 dev-only**, **131 differ** |

---

## 1. Feature matrix (verified by file presence + call sites)

| Feature | Ankit 1 | Dev current |
|---|---|---|
| **Ignore list** (Room `ignored_files`, sealed sync in folder doc) | ✅ | ❌ |
| **Duplicates screen** (`DuplicateViewModel`/`DuplicatesScreen`, `DuplicateGroup`, `IgnoreDao`) | ✅ | ❌ |
| `ApkIconUploader` (dead code, zip mein bhi tha) | ✅ | ❌ |
| `IgnoredVisibility` (gallery/files se ignored file chhupana) | ✅ | ❌ |
| **Document viewer**: `DocumentPreview`, `DocxReader`, `XlsxReader`, `OdtText`, `RtfReader`, `HtmlBlocks`, `Epub…` | ✅ | ✅ |
| `SpreadsheetPreview` + wide-table horizontal scroll | ✅ | ✅ |
| **`AudioArtwork` / `EmbeddedPreview` / `ThumbnailSupport`** (audio cover + DOCX/EPUB/PDF ke andar ki image) | ✅ | ✅ |
| `telegramThumbnailFile` — 320 px inline Telegram thumb | ✅ | ✅ (fork mein `TELEGRAM_EDGE=320`, `MAX=200 KB`) |
| `MergedFolders` (merge/left-deleted folder handling) | ✅ | ✅ |
| `ForegroundReconnector` | ✅ | ✅ |
| `PureBlack` theme option | ❌ | ✅ |
| `PreviewUploader` + `PendingPreview` (video/PDF ka first frame Telegram preview ke roop mein) | ❌ | ✅ |
| `FileCopyFinder` (download ke waqt identical copy reuse) | ❌ | ✅ |
| `VlcFrameGrabber` (desktop video thumb) | ❌ | ✅ |
| `DesktopPdfPreview` / `DesktopPdfDocument` | ✅ | ✅ |
| **`PdfDocumentLoader` + `PdfPasswordException`** (password-protected PDF) | ❌ | ❌ |
| **`RemoteFileIdFormat`** (file-id-format migration) | ❌ | ❌ |
| `arm64-check.yml` | ❌ | ❌ |
| `personal-signing/` keystore **+ plaintext password** | ⚠️ haan | ❌ (safe) |
| Database migration `19→20→21` (ignore tables) | ✅ | ❌ (v19) |

---

## 2. Mechanics — kahan-kahan alag hai

### 2.1 Ignore list ka pura mechanism (develop source mein hai hi nahi)

Ankit 1 ka flow:
1. **Add**: `IgnoreRepositoryImpl.insert()` → `IgnoredFileEntity(id = randomUUID, …)` →
   `pendingPublish = true`.
2. **Scanme skip**: `BackupRepositoryImpl` scan ke shuru mein `refreshFromCloud()` (15 min
   throttle) + `snapshot()`, phir har candidate `IgnoredFile.matches(absolutePath, name, size)`.
3. **Duplicate cleanup**: copies ko `addPathOnly(path, …)` (`sizeBytes = –1` sentinel) se mark karta
   hai **pehle**, phir trash — warna next scan wapas upload kar deta.
4. **Publish**: `PublishOutboxDrainer` → `FolderStateSynchronizer.push()`; list folder-state doc ke
   `extra` mein 3 tarah se jaati hai — `ig` (legacy triplets), `ig2` (full + tombstones), `igs`
   (sealed, jab `keyBackupCreated`).
5. **Merge**: `mergeIgnored()` per-id, `updatedAt` bada wala jeetta hai; tombstones 180 din
   (`DELETION_RETENTION_MS`) rakhe jaate hain, `pruneRemoved` sirf `pendingPublish = 0` par delete
   karta hai.
6. **Un-ignore**: `removeMatching(path OR (name+size))`.
7. **Reinstall/restore**: `restoreIgnoredRows()` ignored files ko dobara folder rows mein daal deta hai.

Dev source mein ye pura subsystem **absent** hai — na table, na DAO, na repository, na screen.

### 2.2 Encryption (dono ka same gating, bas ankit1 ke paas ignore-list ka extra layer)

| Cheez | Ankit 1 | Dev current |
|---|---|---|
| Upload plain/encrypted | `encrypt = prefs.encryptFiles && prefs.keyBackupCreated` (dono same) | same |
| Folder-state doc | ✅ seal jab encryption on | same |
| **Ignore list** | `igs` jab `keyBackupCreated` (encryptFiles se **independent**) | n/a |
| Thumbnail | force-on jab encryption on (encryption gate) | same |
| Room DB | plain (no SQLCipher) dono | same |

### 2.3 FileProvider / link / wipe

| Mechanic | Ankit 1 | Dev current |
|---|---|---|
| `file_paths.xml` | 5 `files-path` entries (`imports, notes, previews, drive-photos`) | 3 (`imports, notes`; `cache .` bhi) |
| Link scheme filter (`OpenLink`) | ✅ http/https | ✅ http/https |
| Logout wipe | `app: imports,previews,notes,logs,drive-photos` — **`logs` filesDir mein hai (sahi), `drive-photos` cacheDir mein hai (miss!)**; `cache/previews` bhi nahi | `app: imports,previews,notes` + `cache: drive-photos, teledrive-log.txt` — **`cache/previews` + `cache/thumbnails` dono miss** |
| Preview cache | `cache/previews/<id>-<ver>-<name>` **255 char cap** (byte nahi) → CJK naam fail | `FileNameUtils.fitBytes(...,255)` → **byte-accurate** |

### 2.4 Downloads / uploads

| Cheez | Ankit 1 | Dev current |
|---|---|---|
| Single-file download verify | ✅ byte count + SHA-256 | ✅ (flush-time digest, partial cleanup) |
| Download folder reuse | ❌ (no `FileCopyFinder`) | ✅ hash-checked copy reuse |
| Video/PDF first-frame preview upload | ❌ | ✅ `PreviewUploader` |
| Desktop video thumb | ❌ | ✅ `VlcFrameGrabber` |
| Row `padding`/UI extras | — | pure black, `UserNotices`, `DownloadDestinationTest` |

### 2.5 Thumbnails

| | Ankit 1 | Dev |
|---|---|---|
| Max dimension / quality | 512 px / q82 (dono) | same |
| Telegram inline thumb | 320 edge, ≤200 KB (dono) | same |
| Encrypted uploads ka inline thumb | `previewFile = if (encrypt) null` (dono) | same |
| Audio cover / embedded preview | ✅ (ankit1 mein pehle se) | ✅ (dev mein baad mein aaya) |

---

## 3. Developer ke fixes — jo ankit 1 mein **nahi** hain (adopt karna hoga)

Per-commit line-matching se, sirf wahi jo ankit 1 source mein missing hain:

| # | Fix | Kya theek karta hai | Ankit 1 mein kyun chahiye |
|---|---|---|---|
| A-1 | `ea4f2166c` — wipe **right dirs** | `logs` filesDir, `drive-photos` cacheDir | Ankit1 ka wiper `drive-photos` cacheDir mein dhoondta hai par `cacheDir/drive-photos` delete nahi karta; `cache/previews` bhi chhoot raha |
| A-2 | `dbdf56515e` — **byte-accurate** preview name cap | CJK/emoji naam se `ENAMETOOLONG` | Ankit1 ka `.take(255)` = chars, preview hamesha fail |
| A-3 | `ce2692ed` + `28b36258` — file-id format migration | doosre TDLib version ke baad "file not found" | dono source mein missing |
| A-4 | `41637ab7e` + `b1f3f5d22` — merged/left-deleted folders | deleted folder wapas root par aa jata hai | ankit1 mein `MergedFolders` hai par `FolderStateMerge` ka **16-line hissa missing** |
| A-5 | `4ddb0d864` — foreground reconnect | Doze ke baad first tap fail | ankit1 mein `ForegroundReconnector` hai, **wiring missing** |
| A-6 | `115c1548c` — `singleTop` (share reuse) | naya task ban jata hai | ankit1 `singleTop` **already** |
| A-7 | `a13b33675` — pure black | — | ankit1 mein poora option nahi |
| A-8 | `38720c8df` — parallel + single-ABI build | build time | partial |
| A-9 | `a10c76336` — playback/stream log | silent failure | ankit1 mein missing |

Aur ulta: ankit 1 mein jo **dev se aage** hai:
`4129dbab` (FileProvider scoping), `d515c104e` (encrypted previews + PDF thumbs),
`34c7e7d9` (download verify), `4d1912093` (wipe v1), `ebc288a8a` (key-backup ordering),
`3e08f1a36` ke kuch glass parts.

---

## 4. Repack ka sach (bina guess)

Ankit 1 se APK banane ke liye chahiye: **JDK 21 + Android SDK 36ish + Gradle 9.7.0** (wrapper
internet se download karta hai) aur saare Maven artifacts.

Is sandbox mein:
* `repo1.maven.org`, `dl.google.com`, `services.gradle.org` — **TCP khulta hai par HTTP 000**
  (blocked). Matlab Gradle dependency resolve **nahi** hoga.
* `ANDROID_HOME` unset, `sdkmanager`/`gradle`/`adb` nahi.
* `gradle-9.7.0-bin.zip` download nahi hoga.

**Isliye yahan APK build possible nahi.**

Do raste:
1. **GitHub Actions** — ankit 1 ko repo mein daal ke `release.yml` (jo `secrets.KEYSTORE*` use karta
   hai) chala dein → signed APK. Sabse saaf.
2. **Local machine** — JDK 21 + Android Studio SDK; `./gradlew :android:assembleUniversalRelease`.
   **Keystore rotate karna zaroori** (wo zip mein plaintext password ke saath leak hai).

---

## 5. Sabse pehle jo karna chahiye (mera order)

1. **Ankit 1 ko base banao** (kyunki usme ignore-list + duplicates + doc viewer sab hai, DB v21).
2. Usme **A-1, A-2, A-3** cherry-pick karo — teeno chhote (6 + 20 + ~20 lines) aur real bugs hain.
3. Phir A-4/A-5 wiring, phir A-7 (pure black).
4. `PreviewUploader`/`FileCopyFinder`/`VlcFrameGrabber` — optional, tab jab aap bologe.
5. Ignore-list ke apne bugs (P-1, P-3, F-7, F-9) — alag se, jab aap kahen.

Bataiye kahan se shuru karna hai — main code likhna shuru karunga.
