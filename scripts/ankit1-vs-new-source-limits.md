# Ankit 1 (1.9.0) vs `new source code.zip` (1.9.2/18) — limits & mechanics

Aapka diya link (`new-source-code.zip`, rev `016626a5…`, 3 093 289 B, hash `1efd57b1…`) **wahi file**
hai jo pehle `new source code.zip` tha — `/tmp/newsrc` mein pehle se extracted. Dono:

* **Ankit 1**: 1 074 files, 861 `.kt`, version **1.9.0 / 15**, DB **v21**
* **new source code**: 1 043 files, version **1.9.2 / 18**, DB v21

File-level diff: **57 entries** — ankit-only 16, zip-only 5, **differ 36**.

---

## 1. Thumbnail — limits (dono mein bilkul same)

| Cheez | Value | Kahan |
|---|---|---|
| Max dimension | **512 px** (longest edge) | `AndroidThumbnailStore.MAX_DIMENSION`, `DesktopThumbnailStore` |
| JPEG quality | **82** | `JPEG_QUALITY` |
| `inSampleSize` decimation | `max(1, longest/512)` | image/video decode |
| Telegram inline thumb (edge) | **320 px** | `TELEGRAM_EDGE` |
| Telegram inline thumb (size) | **200 KB** (`200*1024`) | `TELEGRAM_MAX_BYTES` |
| Generated thumb cache | `cache/thumbnails/<fileId>.thumb` | dono |
| Link-note thumbnail source | **≤ 8 KB** file | `LINK_NOTE_LIMIT = 8*1024` |
| **Download-limit (thumb ke liye remote se file)** | **25 MB** unmetered / **10 MB** metered | `DOWNLOAD_LIMIT_UNMETERED/METERED` |
| Generation concurrency | **3** | `Semaphore(3)` |
| Download concurrency | **2** | `Semaphore(2)` |
| Thumb cache eviction | total cache limit tak; victims = LRU 64 rows | `CacheRepositoryImpl.enforceLimit` |
| **Default total cache cap** | **1024 MB (1 GB)** — setting `maxCacheSizeMb` | `UserPreferences:17` |

**Ekmatra thumbnail difference (ability, limit nahi):**

| | Ankit 1 | new source code |
|---|---|---|
| Image / video / APK / link-note thumb | ✅ | ✅ |
| **Audio cover art** (`AudioArtwork`) | ✅ | ❌ |
| **Embedded preview** (DOCX/EPUB/PPTX ke andar ki image — `EmbeddedPreview` + `ThumbnailSupport`) | ✅ | ❌ |

Baaki (512/82/320/200KB/8KB/25MB/10MB/3/2) **identical** — ek bhi number nahi badla.

---

## 2. "Sidha open" (bina download) — yahan asli difference hai

`PreviewContentResolver` ka rule: **`file.sizeBytes <= 10 MB`** *aur* type allowed → seedha fetch + render.
Warna `RequiresDownload` (user ko "Download" dabana padta hai).

| Type | Ankit 1 | new source code |
|---|---|---|
| Image | ✅ ≤10 MB | ✅ ≤10 MB |
| Text | ✅ ≤10 MB | ✅ ≤10 MB |
| APK | ✅ ≤10 MB | ✅ ≤10 MB |
| **Documents (DOCX, ODT, PPTX, ODP, EPUB, RTF, XLSX, ODS, CSV, TSV)** | **✅ ≤10 MB** | ❌ **nahi** — download karke kholna padta hai |

Yaani: **10 MB tak ke Word/Excel/PPT/EPUB ankit 1 mein tap karte hi khul jate hain; zip mein 1 KB ka
docx bhi pehle download maangta hai.** Ye limit `AUTO_PREVIEW_LIMIT = 10L * 1024 * 1024` hai — dono mein
same, bas ankit 1 mein list mein `DocumentFormat.of(file.name) != null` add hai.

### Video / audio — "stream before download"
| Cheez | Value | Dono |
|---|---|---|
| `streamBeforeDownload` default | **true** | ✅ same |
| Media parts known → LocalStreamServer (HTTP Range) se stream | ✅ | ✅ |
| MAX_STREAMS | **3** | same |
| Encrypted video ka frame grab | ✅ (AUDIO/VIDEO) | same |

Yani **video/audio par koi size limit nahi** — 4 GB ka video bhi stream hota hai (Range). Sirf
thumbnail banane ke liye remote file download par 25/10 MB cap lagta hai.

### PDF
Dono mein PDF yahan `autoFetchable` list mein **nahi** hai → 10 MB se chhoti PDF bhi "download" maangti hai.
Farq: **zip mein password-protected PDF** khul jati hai (`PdfDocumentLoader` + `PdfPasswordException` +
password dialog), **ankit 1 mein password PDF support hi nahi**.

---

## 3. Download / upload ke baaki limits (same)

| Cheez | Value |
|---|---|
| Part split threshold | **512 MB** (`FileParts.PART_SIZE = 512*1024*1024`) → usse bada file `name.001`, `.002` |
| Single document upload max (Telegram) | 2 000 MB (TDLib) |
| Backup skip size (setting) | Off(0) / 100 / 500 / 1000 / 2000 / 4000 MB — **default 0 = koi limit nahi** |
| Desktop download temp | `.part` token + finalize verify |

Dono trees mein `FileParts`, `TelegramLimits`, `sizeLimitOptions` **byte-identical**.

---

## 4. Baaki 36 differing files — kya-kya hai

**Sirf Ankit 1 mein (16 files)**
`ForegroundReconnector` (+test), `MergedFolders`, `ThumbnailSupport`, `AudioArtwork`, `EmbeddedPreview`
(+2 tests), `DocumentPreview`, `SpreadsheetPreview`, `KeepHorizontalScroll`, `document/` (Docx/Epub/Odt/
Odp/Pptx/Rtf/Xlsx/Ods/Csv readers), `apk/`, `personal-signing/`, `BUILD.md`, `build.yml`, `release.yml`

**Sirf new source code mein (5 files)**
`arm64-check.yml`, `PdfDocumentLoader.kt` (password PDF), `IgnoreUpgradeMigrationTest.kt`, 2 androidTest asset dirs

**Differ (36)** — mukhya:
| File | Farq |
|---|---|
| `AndroidThumbnailStore.kt` | ankit1: audio-cover + embedded-preview branches (+`decodeBytesThumbnail`) |
| `DesktopThumbnailStore.kt` | same + `fitWithin()` refactor |
| `PreviewContentResolver.kt` | ankit1: documents auto-open + `readDocument()` (10 formats) |
| `PdfPreview.kt` | zip: poora password dialog; ankit1: none |
| `FilesViewModel/Screen` | ankit1: `MergedFolders` (deleted/merged folder notice) |
| `PreviewScreen.kt`, `AppNavHost`, `Route`, `HomeScreen`, `Search*` | ankit1: document route + viewer; zip: PDF password route |
| `RepositoryModule.kt` | ankit1: ignore + duplicates DI |
| `ApkIconUploader.kt`, `FolderMerger.kt` | chhote fixes |
| 7 × `strings.xml` (es/id/it/pt/ru/zh) | ankit1: document+duplicate strings; zip: PDF-password strings |
| `libs.versions.toml`, `gradle.properties`, `AndroidManifest` | version 1.9.0/15 vs 1.9.2/18, build flags |
| `IgnoreUpgradeMigrationTest`, `LegacyDatabase`, `SyncHarness` | zip: migration test; ankit1: alag harness |

---

## 5. Ek line ka jawab

> **Thumbnail limits: bilkul same** — 512 px, q82, 320 px inline, ≤200 KB, link 8 KB, remote-download gate 25/10 MB, cache 1 GB default.
> **Sidha open: 10 MB tak** dono mein — par **ankit 1 mein DOCX/XLSX/PPTX/EPUB/CSV bhi** 10 MB tak seedha khulte hain, zip mein nahi. **PDF** dono mein sirf download ke baad (zip mein password support extra). **Video/audio unlimited stream** (Range), 512 MB se bada file parts mein upload hota hai.
