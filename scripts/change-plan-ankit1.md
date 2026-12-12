# Ankit 1 par karne wale changes — exact ADD / REMOVE list (approval ke liye)

Base: **ankit 1** (`/tmp/ankitxt/TeleDrive`, 1.9.0/15)
Reference (jo "naya" hai): **dev** = `/home/user/TeleDrive` (developer ka current source)
Aapke 3 jawab ke hisaab se final scope. **Abhi koi code change nahi — sirf list.**

---

## PART A — REMOVE: 4 collection cards

Aapne kaha: *"APKs, Photos, Videos aur Documents — 4 hatane hain, kyunki developer ne upar wale ko
clickable bana diya to inka kaam nahi."*

Ye **`Collections` list** hai (screenshot 1), storage donut nahi.

| # | File | Kya hoga |
|---|---|---|
| A1 | `ui/…/presentation/collection/CollectionType.kt` | enum se `DOCUMENTS`, `APKS`, `PHOTOS`, `VIDEOS` delete → sirf `FAVORITES, AVAILABLE_OFFLINE, ARCHIVED, HIDDEN` bachenge |
| A2 | `ui/…/presentation/home/HomeScreen.kt` | `val sections = listOf(DOCUMENTS, APKS, PHOTOS, VIDEOS)` **aur** `sections.forEach { … }` block delete; `classic` list ki jagah `CollectionType.entries.forEach { }` (dev jaisa) |
| A3 | `ui/…/presentation/collection/CollectionViewModel.kt` | `when (type)` branches se DOCUMENTS/PHOTOS/VIDEOS (category list) aur `extension = "apk"` hatao — warna `when` exhaustive nahi rahega → **compile error** |
| A4 | `ui/…/presentation/collection/CollectionScreen.kt` | `canRemoveFrom` / type-specific branches check karke adjust |
| A5 | `ui/src/commonMain/composeResources/values/strings.xml` | `collection_documents_*`, `collection_apks_*`, `collection_photos_*`, `collection_videos_*` (agar sirf wahi use karte hain) — 7 language files |

**Blast radius verified:** ankit 1 mein in 4 types ke **12 references** hain, dev mein **0** — matlab dev
already isi shape par hai, copy karne layak.

---

## PART B — ADD: clickable storage card + category → Search tab

Aapne kaha: *"jo clickable wala aur search jo naya add kiya hai developer ne, usko add karna hai."*

| # | File | Change | Source (dev) |
|---|---|---|---|
| B1 | `home/HomeScreen.kt` | `StorageCard(slices, **onOpenAllFiles**, onOpenCategory)` — top block (`994.9 MB / 690 files`) clickable | dev: `.clickable(role = Role.Button, onClick = onOpenAllFiles)` |
| B2 | `home/HomeScreen.kt` | `StorageLegend` rows clickable → `onOpenCategory(slice.category)` | **ankit1 mein pehle se hai** ✅ |
| B3 | `home/HomeScreen.kt` | `HomeScreen(…, onOpenAllFiles, onOpenCategory)` params + call site | dev line 463-464 |
| B4 | `navigation/AppNavHost.kt` | `onOpenCategory = { navController.navigateOnce(Route.Search(it.name)) }` | **ankit1 mein pehle se hai** ✅ (line 105) |
| B5 | `navigation/AppNavHost.kt` | `onOpenAllFiles = { navController.navigateOnce(Route.Files(…)) }` **naya** | dev line 112 ke aas-paas |
| B6 | `navigation/Route.kt` | `Route.Search(val category: String? = null)` | **ankit1 mein pehle se hai** ✅ |

Yaani **kaam sirf 2 cheez ka**: `onOpenAllFiles` wala clickable top block (B1/B3/B5) + legend ka
`onOpenCategory` already hai. **Naya Search tab banane ki zaroorat nahi** — wo pehle se maujood hai.

---

## PART C — REMOVE: `apk/` + `personal-signing/`

| # | Path | Note |
|---|---|---|
| C1 | `apk/TeleDrive-1.9.0-universal.apk` (46 MB) | built APK, source repo mein nahi hona chahiye |
| C2 | `android/personal-signing/teledrive-personal.p12` (2 598 B) | **signing key** |
| C3 | `android/personal-signing/signing.properties` (208 B) | **plaintext password** |
| C4 | `android/personal-signing/README.md` (548 B) | optional |
| C5 | `android/build.gradle.kts` lines ~53-70 | `personalSigning` block **conditional hai** (`takeIf { it.isFile }`) → folder hatane par build nahi tootega, env-vars se sign hoga |

⚠️ Key **leak** ho chuki hai (zip mein password ke saath thi) — naya keystore banana padega build ke waqt.

---

## PART D — ForegroundReconnector / MergedFolders / AudioArtwork / ThumbnailSupport — **PEHLE SE HAIN**

Aapke sawaal ka seedha jawab — main check kiya, ankit 1 mein **already present aur wired** hain:

| Item | ankit1 file | Wired at | dev version same? |
|---|---|---|---|
| **ForegroundReconnector** | `core/telegram/ForegroundReconnector.kt` (47 lines) | `TeleDriveApplication.kt:75` | ✅ same |
| **MergedFolders** | `core/files/MergedFolders.kt` | `FilesViewModel.kt:284 mergedFolders::survivorOf` | ✅ same |
| **AudioArtwork** | `core/media/AudioArtwork.kt` (172 lines) | `AndroidThumbnailStore.kt:299` | ✅ **byte-identical** |
| **ThumbnailSupport** | `core/media/ThumbnailSupport.kt` (24 lines) | `AndroidThumbnailStore.kt:300` | ✅ **byte-identical** |
| **EmbeddedPreview** | `core/media/EmbeddedPreview.kt` (111 lines) | `AndroidThumbnailStore.kt:301` | ✅ **byte-identical** |

### Aapka "different ThumbnailSupport" wala point — yahan confusion hai

**`ThumbnailSupport.kt` naam se file KHUD sirf 2 source mein hai:**
* **ankit 1** — 24 lines, `supports()` + `hasEmbeddedPreview()`
* **dev** — 24 lines, **byte-identical**
* ~~zip (`new source code`)~~ — **file hi nahi hai** (`find` = 0 results)

**Teeno ki `ThumbnailSupport` bilkul same hai jahan hai.** Jo "different" hai wo **consumer** hai:

| File | ankit1 | dev | zip |
|---|---|---|---|
| `AndroidThumbnailStore.kt` | **453** lines | **364** lines | **434** lines |
| audio branch | `AudioArtwork.extract()` (line 299) | `decodeAudioArtwork()` helper (line 216) | ❌ nahi |
| embedded-preview branch | `EmbeddedPreview.extract()` (301) | same (217) | ❌ nahi |
| `telegramThumbnailFile` (320 px inline) | ❌ **nahi** | ✅ **hai** | ❌ nahi |
| dev vs ankit1 changed lines | — | **239 lines ka farq** | — |

**Matlab:** "purana ThumbnailSupport" **zip mein hi hai** (naam ki file nahi, uski jagah koi branch nahi —
zip ne embedded-preview/audio-cover support **hata diya**). Ankit 1 aur dev dono naye/complete hain,
aur apas mein same.

Agar aap **dev wala `AndroidThumbnailStore`** (364 lines, helper-based, `telegramThumbnailFile` ke saath)
chahte hain to wo **replace** hoga, **add** nahi — bataiye to Part D-2 ke roop mein likh lunga.

---

## PART E — ADD: PDF password support (aapne "poora port" chuna)

| # | File | Kya |
|---|---|---|
| E1 | `android/…/preview/PdfDocumentLoader.kt` | **naya, 83 lines** — `PdfDocumentHandle` (`Platform`=PdfRenderer / `Protected`=PDFium), `PdfOpenResult`, `openPdfDocument(path, password)`, `PdfPasswordException` catch |
| E2 | `android/…/preview/PdfPreview.kt` | **replace 299 → 450 lines** — password dialog (show/hide toggle, IME action, wrong-password retry), `openPdfDocument()` calls |
| E3 | `ui/src/commonMain/composeResources/values/strings.xml` | 4 strings: `preview_pdf_password_title/message/label/wrong` |
| E4 | 7 language files (`values-es/id/it/pt-rBR/ru/zh-rCN`) | same 4 strings translate ke saath |
| E5 | `libs.versions.toml` | `pdfium 2.0.3` — **already dependency hai** ✅ (check kiya) |

**Risk**: E2 ek **rewrite** hai — ankit1 ka PdfPreview 299 lines (PdfRenderer direct, 7 references) vs
zip 450 lines (`openPdfDocument`/`PdfOpenResult`, 8 references). Structurally compatible hain, par
sabhi call sites (zoom, page swipe) dobara test karne padenge.

---

## Summary table

| Part | Type | Files | Risk | Aapka confirmation |
|---|---|---|---|---|
| A — 4 collection cards hatana | REMOVE | 5 (+7 strings) | 🟡 compile-error risk agar `when` exhaustiveness miss ho | ✅ kaha |
| B — clickable + Search | ADD (chhota) | 3 | 🟢 `onOpenCategory` already hai | ✅ kaha |
| C — apk/ + personal-signing/ | REMOVE | 5 | 🟢 build conditional hai | ✅ kaha |
| D — Foreground/Merged/Audio/Thumbnail | **already present** | 0 (ya 1 agar dev-store chahiye) | 🟢 | ⏳ **aapka jawab chahiye** |
| E — PDF password | ADD | 2 + 8 strings | 🟠 PDF preview rewrite | ✅ "poora port" |

**Total agar D skip**: 10 code files + 8 string files. **D ke saath**: +1 file.

Bataiye — D mein kya karna hai (chhod dena / dev ka `AndroidThumbnailStore` replace karna), phir main
shuru karunga. APK nahi banaunga, jab tak aap na kahein.
