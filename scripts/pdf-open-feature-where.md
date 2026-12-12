# PDF / bade file "seedha khulna" — feature kis source mein hai

Aapka sawaal: *chhota PDF local storage mein hai phir bhi "Download" maang raha hai — teeno source mein
kaun se mein ye feature (bade file bhi seedha khule) pehle se hai?*

## TL;DR

| | ankit 1 (aap use kar rahe hain) | **dev (developer ka current)** | zip (`new source code`) |
|---|---|---|---|
| **PDF auto-open (cloud se seedha)** | ❌ **NAHI** | ✅ **HAAN** | ❌ NAHI |
| PDF auto-open limit | — | **≤ 10 MB** | — |
| Local PDF (disk par hai) | ✅ khultа hai | ✅ khulta hai | ✅ khulta hai |
| **Text file bina MIME ke** (`.log`, `.md` etc.) | ❌ | ✅ (`isTextFile`) | ❌ |
| Documents auto-open (DOCX/XLSX/PPTX/EPUB…) | ✅ ≤10 MB | ✅ ≤10 MB | ❌ |

**Feature ka naam:** `93f544b04 — "Add built-in viewer for documents, spreadsheets, EPUB and desktop
PDF"`. Usi commit ne `isPdf` aur `isTextFile` **autoFetchable list** mein daala.

---

## 1. Root cause — code

**File:** `ui/src/jvmCommonMain/…/presentation/preview/PreviewContentResolver.kt`

```kotlin
// ANKIT 1 — line 136
val autoFetchable = file.sizeBytes <= AUTO_PREVIEW_LIMIT &&      // 10 MB
        (MimeTypes.isImage(file.mimeType) ||
                MimeTypes.isText(file.mimeType) ||
                DocumentFormat.of(file.name) != null ||
                MimeTypes.isApk(file.mimeType, file.name))       // ← PDF GAYAB

// DEV — line 136
val autoFetchable = file.sizeBytes <= AUTO_PREVIEW_LIMIT &&
        (MimeTypes.isImage(file.mimeType) ||
                isTextFile(file) ||
                MimeTypes.isPdf(file.mimeType) ||                // ← PDF HAI
                DocumentFormat.of(file.name) != null ||
                MimeTypes.isApk(file.mimeType, file.name))

// ZIP — line 122
val autoFetchable = file.sizeBytes <= AUTO_PREVIEW_LIMIT &&
        (MimeTypes.isImage(file.mimeType) ||
                MimeTypes.isText(file.mimeType) ||
                MimeTypes.isApk(file.mimeType, file.name))       // ← PDF GAYAB
```

`autoFetchable == false` → `emit(PreviewContent.RequiresDownload(sizeBytes))` → UI par
**"Download to view"** + Download button (`PreviewScreen.kt:820`).

Matlab: **ankit 1 mein har cloud PDF (1 KB bhi) pehle "Download" maangta hai.** Dev mein 10 MB tak
seedha khul jaata hai.

---

## 2. Lekin aapne kaha "local storage mein hai" — phir bhi download?

`resolve()` ka pehla step:

```kotlin
val localPath = file.localPath?.takeIf { File(it).exists() }
if (localPath != null) {
    emit(fromLocal(file, localPath))
    return@flow        // ← cloud check tak pahunchta hi nahi
}
```

Agar file **sach mein local hai** (`localPath` set + file exist), to `autoFetchable` check **hoti hi
nahi** — PDF seedha `PreviewContent.Pdf(path)` se khulta hai. **Teeno source mein same.**

Iska matlab aapke case mein in 4 mein se koi ek ho raha hai:

| # | Situation | Kaise pakka karein |
|---|---|---|
| **L1** | File ka row `localPath` **set hi nahi** (app ne khud upload kiya, ya MediaStore se index hua, par local copy track nahi) | `hasLocalCopy` false hoga → preview "Download" dikhayega |
| **L2** | File **delete/move** ho gayi par DB row purani hai → `File(it).exists()` false | file manager mein wahi path check karein |
| **L3** | File **DOOSRE category** mein hai (e.g. text/`DocumentFormat`), PDF nahi — par aap PDF samajh rahe hain | file ka extension/MIME dekhein |
| **L4** | App **cloud copy** khol raha hai (local copy kabhi download nahi hui thi), aur `isPdf` list mein nahi hone se "Download" maang raha hai | **yahi sabse likely** — ankit 1 mein PDF kabhi auto-open nahi hota |

**L4 hi aapki shikayat ka seedha kaaran hai:** pehle jo build aap use kar rahe the usme `isPdf` tha
(ya aapne khud `93f544b04` apply kiya tha — aapne kaha *"maine ek baar implement kiya tha"*),
ab ankit 1 par wo line nahi hai → sab PDF "Download" maangte hain.

---

## 3. Teen source ka scorecard (jo aapne poocha)

| Feature | ankit 1 | dev | zip |
|---|---|---|---|
| PDF cloud se auto-open | ❌ | ✅ **10 MB** | ❌ |
| PDF password (encrypted PDF) | ❌ | ❌ | ✅ (zip-only) |
| Documents auto-open | ✅ 10 MB | ✅ 10 MB | ❌ |
| Text (MIME-based) | ✅ | ✅ | ✅ |
| Text (name-based, `.log/.md`) | ❌ | ✅ | ❌ |
| Video/audio streaming | ✅ (unlimited, Range) | ✅ | ✅ |
| `AUTO_PREVIEW_LIMIT` | 10 MB | 10 MB | 10 MB |

**Jawab: feature sirf `dev` (developer ke current source) mein hai.** `ankit 1` aur `zip` dono mein nahi.

---

## 4. Fix (2 lines + 1 helper)

`PreviewContentResolver.kt` mein dev jaisa:

```kotlin
// 1) helper add karo
private fun isTextFile(file: DriveFile): Boolean =
    MimeTypes.isText(file.mimeType) || MimeTypes.isTextName(file.name)

// 2) autoFetchable list update
val autoFetchable = file.sizeBytes <= AUTO_PREVIEW_LIMIT &&
        (MimeTypes.isImage(file.mimeType) ||
                isTextFile(file) ||                    // optional (name-based text)
                MimeTypes.isPdf(file.mimeType) ||      // ← asli fix
                DocumentFormat.of(file.name) != null ||
                MimeTypes.isApk(file.mimeType, file.name))
```

`MimeTypes.isTextName()` ankit 1 mein hai ya nahi — check karna hoga; nahi hai to sirf `isPdf` line
add karein (1 line ka fix).

### Agar aap "bade PDF bhi khulein" chahte hain (10 MB se zyada)
`AUTO_PREVIEW_LIMIT` ko badha dein — par dhyan: ye **sabhi** auto-open types par lagega
(image/text/doc/apk). Better: PDF ke liye alag limit:

```kotlin
private const val AUTO_PREVIEW_LIMIT = 10L * 1024 * 1024
private const val PDF_AUTO_OPEN_LIMIT = 100L * 1024 * 1024   // PDF ke liye alag
// condition: MimeTypes.isPdf(...) && file.sizeBytes <= PDF_AUTO_OPEN_LIMIT
```

**Koi bhi limit "unlimited" nahi hai** — cloud se poora file download karke render hota hai, isliye
limit zaroori hai. Local file par limit **lagti hi nahi** (wo pehle hi disk par hai).

---

## 5. Verify karne ka tarika (bina APK)

1. App mein PDF par tap karein → "Download to view" dikhe = L4 confirm.
2. Download dabayein → file local cache mein aayegi → dobara tap → **seedha khulega** (kyunki ab
   `localPath` set hai). Agar dobara bhi Download maange = **L1/L2** bug hai, alag issue.
3. `Settings → Storage` mein file ka size dekhein — 10 MB se bada hai to dev mein bhi auto-open nahi hoga.
