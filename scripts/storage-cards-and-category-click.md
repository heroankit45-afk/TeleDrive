# Screenshots ke cards (APKs / Photos / Videos) + category-click → Search tab

Teen trees check kiye:
* **dev** = `/home/user/TeleDrive` (developer ka current source)
* **ankit1** = `/tmp/ankitxt/TeleDrive` (1.9.0/15)
* **zip** = `/tmp/newsrc` (`new source code`, 1.9.2/18)

---

## 1. Screenshot ke cards exactly kahan se aa rahe hain

Screenshot 1 ke teen cards (`APKs — All installed and saved APK files`, `Photos — All indexed photos`,
`Videos — All indexed videos`) **storage breakdown nahi**, ye **Collections list** hai:

**File**: `ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionType.kt`

Ankit 1 / zip mein enum ke **8 types** hain:
`FAVORITES, AVAILABLE_OFFLINE, ARCHIVED, HIDDEN, DOCUMENTS, APKS, PHOTOS, VIDEOS`

Aur HomeScreen inhe do groups mein render karta hai:

```kotlin
// ankit1 / zip HomeScreen.kt ~505
val classic = listOf(FAVORITES, AVAILABLE_OFFLINE, ARCHIVED, HIDDEN)
val sections = listOf(DOCUMENTS, APKS, PHOTOS, VIDEOS)   // <-- screenshot ke teen cards
```

Har card `onOpenCollection(collection)` par jaata hai → `CollectionViewModel` category filter lagata hai:

```kotlin
CollectionType.DOCUMENTS -> listOf(FileCategory.DOCUMENT)
CollectionType.PHOTOS    -> listOf(FileCategory.IMAGE)
CollectionType.VIDEOS    -> listOf(FileCategory.VIDEO)
extension = if (type == CollectionType.APKS) "apk" else null
```

### ✅ Developer ke source mein ye teen (aur DOCUMENTS bhi) **already hata diye gaye hain**

| Tree | `CollectionType` enum | HomeScreen rendering |
|---|---|---|
| **dev** | **4** — `FAVORITES, AVAILABLE_OFFLINE, ARCHIVED, HIDDEN` | `CollectionType.entries.forEach { … }` (koi `sections` list nahi) |
| ankit1 | 8 (+DOCUMENTS/APKS/PHOTOS/VIDEOS) | `classic` + `sections` |
| zip | 8 | same |

Yaani **dev source par ye kaam pehle se ho chuka hai**. Bacche hue 4 collections ke saath
Transfer History aur Trash rows aa jate hain.

---

## 2. "Category click → Search tab khulta hai"

Ye **Storage card ke legend** ki baat hai (screenshot 2). Legend row ka click `onOpenCategory`
call karta hai, jo `AppNavHost` mein yahan jaata hai:

| Tree | `AppNavHost` wiring | Legend clickable? |
|---|---|---|
| **dev** | `onOpenCategory = { navController.navigateOnce(Route.Search(it.name)) }` | ✅ haan |
| **ankit1** | same: `Route.Search(it.name)` | ✅ haan |
| **zip** | **koi `onOpenCategory` nahi** | ❌ **bilkul nahi** |

`Route.Search(val category: String? = null)` dono (dev + ankit1) mein hai; zip mein bhi hai but
nav wiring nahi.

Aur dev mein ek extra hai jo ankit1/zip dono mein nahi:

```kotlin
// dev HomeScreen.kt — poora top block clickable
.clickable(role = Role.Button, onClick = onOpenAllFiles)
```

Yaani dev mein **"994.9 MB / 690 files" wale hisse par tap → saari files**, aur **kisi bhi legend row
par tap → Search tab us category ke filter ke saath**.

Zip mein: storage card ka koi bhi hissa clickable **nahi** — sirf dikhta hai.

---

## 3. Bottom line

| Cheez | dev | ankit1 | zip |
|---|---|---|---|
| APKs / Photos / Videos / Documents collection cards | **hata diye** ✅ | hain ❌ | hain ❌ |
| Storage legend click → Search(category) | ✅ | ✅ | ❌ |
| Storage total block click → All files | ✅ | ❌ | ❌ |
| `Route.Search(category)` | ✅ | ✅ | ✅ (unused) |

---

## 4. Agar zip/ankit1 par ye karna ho (exact edits)

1. **Cards hatana** — `CollectionType.kt` se `DOCUMENTS, APKS, PHOTOS, VIDEOS` enum entries delete karo;
   `HomeScreen.kt` se `val sections = listOf(...)` aur uska `sections.forEach { … }` block hatao;
   `CollectionViewModel.kt` ke `when(type)` branches se DOCUMENTS/PHOTOS/VIDEOS/APKS hatao
   (warna `when` exhaustive nahi rahega — compile error).
2. **Category click → Search** — `StorageCard(..., onOpenCategory)` add karo,
   `StorageLegend(slices, totalBytes, onOpenCategory)` mein `Modifier.clickable { onOpenCategory(slice.category) }`,
   aur `AppNavHost` mein `onOpenCategory = { navController.navigateOnce(Route.Search(it.name)) }`.
   Dev ka `HomeScreen.kt` (lines ~904–1012) seedha reference hai.
3. **Total block click** — dev jaisa `Column(...).clickable(onClick = onOpenAllFiles)`.

**Sabse aasan**: dev ka `CollectionType.kt` (4-entry version), `HomeScreen.kt` ka storage-card +
collections section, aur `CollectionViewModel.kt` seedha ankit1/zip par copy karo — kyunki dev
already final shape hai.
