# Complete file-level diff — fork `master` (ce2692ed, **v1.7.1**) → `new source code.zip` (**v1.9.2**)

Legend: **A** = only in zip (new) · **D** = only in fork (removed in zip) · **M** = in both, content differs.
Binary assets (.png/.pdf) are listed, not inlined. My own audit files (`scripts/`) are excluded.

## 0. Summary

| | count | added lines | removed lines |
|---|---|---|---|
| **A** new files | 36 | +3710 | 0 |
| **D** deleted files | 59 | 0 | -53049 |
| **M** modified files | 136 | +2772 | -1722 |
| **total** | **231** | **+6482** | **-54771** |


---

# 1. Root / build / repo config


## Root / build / repo config — only in ZIP (8)

- `A` **.gitattributes** (+7 lines)
- `A` **BUILD.md** (+14 lines)
- `A` **README.es.md** (+329 lines)
- `A` **README.id.md** (+328 lines)
- `A` **README.it.md** (+332 lines)
- `A` **README.pt-BR.md** (+327 lines)
- `A` **README.ru.md** (+328 lines)
- `A` **README.zh-CN.md** (+236 lines)

## Root / build / repo config — modified (4)

- `M` **.gitignore** (+7 / -2)
- `M` **README.md** (+1 / -1)
- `M` **gradle.properties** (+5 / -0)
- `M` **gradle/libs.versions.toml** (+2 / -4)

<details><summary><code>.gitignore</code> diff</summary>

```diff
--- fork/.gitignore
+++ zip/.gitignore
@@ -10,5 +10,10 @@
 local.properties
 .kotlin
 
-# Downloaded audit input (Dropbox share link)
-dropbox/
+# Local build deliverables
+TeleDrive-*.zip
+
+# Never commit local signing keys or signing properties.
+/android/personal-signing/
+*.jks
+*.keystore
```

</details>

<details><summary><code>README.md</code> diff</summary>

```diff
--- fork/README.md
+++ zip/README.md
@@ -1,4 +1,4 @@
-<p align="right">English · <a href="docs/README.id.md">Bahasa Indonesia</a> · <a href="docs/README.es.md">Español</a> · <a href="docs/README.it.md">Italiano</a> · <a href="docs/README.pt-BR.md">Português (Brasil)</a> · <a href="docs/README.ru.md">Русский</a> · <a href="docs/README.zh-CN.md">简体中文</a></p>
+<p align="right">English · <a href="README.id.md">Bahasa Indonesia</a> · <a href="README.es.md">Español</a> · <a href="README.it.md">Italiano</a> · <a href="README.pt-BR.md">Português (Brasil)</a> · <a href="README.ru.md">Русский</a> · <a href="README.zh-CN.md">简体中文</a></p>
 
 <div align="center">
 
```

</details>

<details><summary><code>gradle.properties</code> diff</summary>

```diff
--- fork/gradle.properties
+++ zip/gradle.properties
@@ -23,3 +23,8 @@
 kotlin.code.style=official
 
 kotlin.mpp.applyDefaultHierarchyTemplate=false
+
+# Compressed native libraries keep the arm64-v8a APK smaller to download.
+compressNativeLibs=true
+
+android.enableR8.fullMode=true
```

</details>

<details><summary><code>gradle/libs.versions.toml</code> diff</summary>

```diff
--- fork/gradle/libs.versions.toml
+++ zip/gradle/libs.versions.toml
@@ -1,8 +1,8 @@
 [versions]
 #noinspection UnusedVersionCatalogEntry
-appVersion = "1.7.1"
+appVersion = "1.9.2"
 #noinspection UnusedVersionCatalogEntry
-appVersionCode = "13"
+appVersionCode = "18"
 agp = "9.4.1"
 kotlin = "2.4.20"
 ksp = "2.3.11"
@@ -48,7 +48,6 @@
 jna = "5.19.1"
 vlcj = "4.12.1"
 metadataExtractor = "2.19.0"
-pdfbox = "3.0.5"
 turbine = "1.2.1"
 coroutinesTest = "1.11.0"
 
@@ -137,7 +136,6 @@
 jna-platform = { group = "net.java.dev.jna", name = "jna-platform", version.ref = "jna" }
 vlcj = { group = "uk.co.caprica", name = "vlcj", version.ref = "vlcj" }
 metadata-extractor = { group = "com.drewnoakes", name = "metadata-extractor", version.ref = "metadataExtractor" }
-pdfbox = { group = "org.apache.pdfbox", name = "pdfbox", version.ref = "pdfbox" }
 
 junit = { group = "junit", name = "junit", version.ref = "junit" }
 androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
```

</details>

---

# 2. GitHub (CI, funding, screenshots)


## GitHub (CI, funding, screenshots) — only in ZIP (1)

- `A` **.github/workflows/arm64-check.yml** (+131 lines)

## GitHub (CI, funding, screenshots) — only in FORK (7)

- `D` **.github/FUNDING.yml** (-2 lines)
- `D` **.github/screenshots/1.png** (-7054 lines)
- `D` **.github/screenshots/2.png** (-14509 lines)
- `D` **.github/screenshots/3.png** (-18583 lines)
- `D` **.github/screenshots/4.png** (-5749 lines)
- `D` **.github/workflows/build.yml** (-196 lines)
- `D` **.github/workflows/release.yml** (-242 lines)

<details><summary>deleted file content: <code>.github/FUNDING.yml</code></summary>

```kotlin
buy_me_a_coffee: drdisagree

```

</details>

---

# 3. Docs / README translations


## Docs / README translations — only in FORK (6)

- `D` **docs/README.es.md** (-329 lines)
- `D` **docs/README.id.md** (-328 lines)
- `D` **docs/README.it.md** (-332 lines)
- `D` **docs/README.pt-BR.md** (-327 lines)
- `D` **docs/README.ru.md** (-328 lines)
- `D` **docs/README.zh-CN.md** (-236 lines)

---

# 4. Android app


## Android app — only in ZIP (11)

- `A` **android/src/androidTest/assets/pdf/corrupt.pdf** (+1 lines)
- `A` **android/src/androidTest/assets/pdf/password-aes.pdf** (+72 lines)
- `A` **android/src/androidTest/assets/pdf/password-rc4.pdf** (+60 lines)
- `A` **android/src/androidTest/assets/pdf/plain.pdf** (+46 lines)
- `A` **android/src/androidTest/java/com/drdisagree/teledrive/presentation/preview/PdfDocumentLoaderTest.kt** (+75 lines)
- `A` **android/src/main/java/com/drdisagree/teledrive/presentation/preview/PdfDocumentLoader.kt** (+84 lines)
- `A` **android/src/main/res/anim/td_activity_close_enter.xml** (+7 lines)
- `A` **android/src/main/res/anim/td_activity_close_exit.xml** (+18 lines)
- `A` **android/src/main/res/anim/td_activity_open_enter.xml** (+18 lines)
- `A` **android/src/main/res/anim/td_activity_open_exit.xml** (+7 lines)
- `A` **android/src/main/res/values/animations.xml** (+12 lines)

## Android app — only in FORK (2)

- `D` **android/src/main/java/com/drdisagree/teledrive/core/telegram/ForegroundReconnector.kt** (-47 lines)
- `D` **android/src/test/java/com/drdisagree/teledrive/core/telegram/ForegroundReconnectorTest.kt** (-65 lines)

## Android app — modified (24)

- `M` **android/build.gradle.kts** (+54 / -24)
- `M` **android/proguard-rules.pro** (+4 / -0)
- `M` **android/src/androidTest/java/com/drdisagree/teledrive/data/local/FileDaoTest.kt** (+5 / -4)
- `M` **android/src/main/AndroidManifest.xml** (+1 / -1)
- `M` **android/src/main/java/com/drdisagree/teledrive/TeleDriveApplication.kt** (+1 / -10)
- `M` **android/src/main/java/com/drdisagree/teledrive/core/files/MediaStoreDownloadWriter.kt** (+9 / -59)
- `M` **android/src/main/java/com/drdisagree/teledrive/core/media/AndroidThumbnailStore.kt** (+154 / -84)
- `M` **android/src/main/java/com/drdisagree/teledrive/core/telegram/TdLibTelegramClient.kt** (+3 / -7)
- `M` **android/src/main/java/com/drdisagree/teledrive/core/update/UpdateCheckWorker.kt** (+3 / -1)
- `M` **android/src/main/java/com/drdisagree/teledrive/data/local/database/DatabaseModule.kt** (+3 / -1)
- `M` **android/src/main/java/com/drdisagree/teledrive/data/repository/AndroidLocalDataWiper.kt** (+3 / -3)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/MainActivity.kt** (+111 / -9)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/PresentationModule.kt** (+0 / -1)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/applock/BiometricGate.kt** (+3 / -3)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/platform/AndroidPlatformProviders.kt** (+1 / -6)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/preview/MediaPlayer.kt** (+0 / -3)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/preview/PdfPreview.kt** (+201 / -63)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/preview/PreviewScreen.kt** (+2 / -18)
- `M` **android/src/main/java/com/drdisagree/teledrive/presentation/preview/ZoomableImage.kt** (+1 / -6)
- `M` **android/src/main/res/values-night-v31/themes.xml** (+1 / -0)
- `M` **android/src/main/res/values-night/themes.xml** (+1 / -0)
- `M` **android/src/main/res/values-v31/themes.xml** (+1 / -0)
- `M` **android/src/main/res/values/themes.xml** (+1 / -0)
- `M` **android/src/main/res/xml/file_paths.xml** (+2 / -0)

<details><summary><code>android/build.gradle.kts</code> diff</summary>

```diff
--- fork/android/build.gradle.kts
+++ zip/android/build.gradle.kts
@@ -1,4 +1,5 @@
 import com.android.build.api.variant.FilterConfiguration
+import java.util.Properties
 
 plugins {
     alias(libs.plugins.android.application)
@@ -11,6 +12,11 @@
     compileSdk {
         version = release(37)
     }
+
+    // This project targets the same lightweight architecture as ankit.apk.
+    val onlyAbi = providers.gradleProperty("onlyAbi").orNull?.takeIf { it.isNotBlank() }
+        ?: "arm64-v8a"
+    require(onlyAbi == "arm64-v8a") { "Only arm64-v8a builds are supported" }
 
     defaultConfig {
         applicationId = "com.drdisagree.teledrive"
@@ -22,39 +28,46 @@
         testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
     }
 
-    val splitAbis = providers.gradleProperty("splitAbis").orNull?.toBoolean() ?: true
-    val targetAbi = (providers.gradleProperty("abi").orNull
-        ?: providers.gradleProperty("android.injected.build.abi").orNull)
-        ?.substringBefore(',')
-        ?.takeIf { it.isNotBlank() }
-
+    // Package only arm64-v8a, matching the supplied APK.
     splits {
         abi {
-            isEnable = splitAbis || targetAbi != null
+            isEnable = true
             reset()
-            if (targetAbi != null) {
-                include(targetAbi)
-            } else {
-                include("arm64-v8a", "armeabi-v7a", "x86", "x86_64")
-            }
-            isUniversalApk = splitAbis && targetAbi == null
-        }
-    }
-
-    val ciKeystore = System.getenv("KEYSTORE_FILE")?.takeIf { it.isNotBlank() }
+            include(onlyAbi)
+            isUniversalApk = false
+        }
+    }
+
+    // Keep only the languages the app itself is translated into. Libraries ship strings for
+    // dozens more locales that the app could never show anyway.
+    androidResources {
+        localeFilters += listOf("en", "es", "in", "id", "it", "pt-rBR", "ru", "zh-rCN")
+    }
+
+    // A compatible update requires the original signing key. An unsigned build is not an update.
+    // KEYSTORE_* environment variables take precedence over local personal-signing properties.
+    val envKeystore = System.getenv("KEYSTORE_FILE")?.takeIf { it.isNotBlank() }
+    val personalSigning = file("personal-signing/signing.properties").takeIf { it.isFile }
+        ?.let { props -> Properties().apply { props.inputStream().use { load(it) } } }
+    val releaseKey = envKeystore != null || personalSigning != null
     signingConfigs {
         create("release") {
-            if (ciKeystore != null) {
-                storeFile = file(ciKeystore)
+            if (envKeystore != null) {
+                storeFile = file(envKeystore)
                 storePassword = System.getenv("KEYSTORE_PASSWORD")
                 keyAlias = System.getenv("KEY_ALIAS")
                 keyPassword = System.getenv("KEY_PASSWORD")
+            } else if (personalSigning != null) {
+                storeFile = file("personal-signing/" + personalSigning.getProperty("storeFile"))
+                storePassword = personalSigning.getProperty("storePassword")
+                keyAlias = personalSigning.getProperty("keyAlias")
+                keyPassword = personalSigning.getProperty("keyPassword")
             }
         }
     }
     buildTypes {
         debug {
-            if (ciKeystore != null) {
+            if (envKeystore != null) {
                 signingConfig = signingConfigs.getByName("release")
             }
         }
@@ -65,14 +78,9 @@
                 getDefaultProguardFile("proguard-android-optimize.txt"),
                 "proguard-rules.pro"
             )
-            if (ciKeystore != null) {
+            if (releaseKey) {
                 signingConfig = signingConfigs.getByName("release")
             }
-        }
-        create("review") {
-            initWith(getByName("release"))
-            signingConfig = signingConfigs.getByName("debug")
-            matchingFallbacks += listOf("release")
         }
     }
     compileOptions {
@@ -83,9 +91,29 @@
         compose = true
         buildConfig = true
     }
+    dependenciesInfo {
+        includeInApk = false
+        includeInBundle = false
+    }
+    // -PcompressNativeLibs stores the native libraries (mostly TDLib) compressed inside the APK.
+    // That roughly halves the download for a sideloaded APK; the system extracts them once on
+    // install. Store and CI builds keep the default page-aligned, uncompressed layout.
+    val compressNativeLibs = providers.gradleProperty("compressNativeLibs").isPresent
     packaging {
         jniLibs {
-            useLegacyPackaging = false
+            useLegacyPackaging = compressNativeLibs
+        }
+        resources {
+            excludes += listOf(
+                "META-INF/*.version",
+                "META-INF/androidx/**",
+                "META-INF/*.kotlin_module",
+                "META-INF/LICENSE*",
+                "META-INF/NOTICE*",
+                "META-INF/DEPENDENCIES",
+                "DebugProbesKt.bin",
+                "kotlin-tooling-metadata.json"
+            )
         }
     }
 }
@@ -162,6 +190,8 @@
     implementation(libs.androidx.documentfile)
     implementation(libs.androidx.exifinterface)
     implementation(libs.zip4j)
+    // PDFium opens password-protected documents in memory without writing decrypted PDFs.
+    implementation("io.legere:pdfiumandroid:2.0.3")
     implementation(libs.zxing.core)
     implementation(libs.tdlib)
 
```

</details>

<details><summary><code>android/proguard-rules.pro</code> diff</summary>

```diff
--- fork/android/proguard-rules.pro
+++ zip/android/proguard-rules.pro
@@ -23,3 +23,7 @@
 -keepclasseswithmembers class com.drdisagree.teledrive.data.remote.telegram.** {
     kotlinx.serialization.KSerializer serializer(...);
 }
+
+# Serializers used by navigation routes and the persisted file index.
+-keep class com.drdisagree.teledrive.presentation.navigation.Route** { *; }
+-keep class com.drdisagree.teledrive.data.repository.FileBase** { *; }
```

</details>

<details><summary><code>android/src/androidTest/java/com/drdisagree/teledrive/data/local/FileDaoTest.kt</code> diff</summary>

```diff
--- fork/android/src/androidTest/java/com/drdisagree/teledrive/data/local/FileDaoTest.kt
+++ zip/android/src/androidTest/java/com/drdisagree/teledrive/data/local/FileDaoTest.kt
@@ -62,6 +62,7 @@
     private fun folder(id: String, parentId: String? = null) = FolderEntity(
         id = id,
         parentId = parentId,
+        chatId = null,
         name = id,
         createdAt = 1,
         modifiedAt = 1
@@ -91,7 +92,7 @@
         val trashed = database.fileDao().byId("a")
         assertNull(trashed?.folderId)
         assertEquals("dir", trashed?.preTrashFolderId)
-        assertEquals(1, database.fileDao().observeTrashRoots().first().size)
+        assertEquals(1, database.fileDao().observeTrashRoots(null).first().size)
 
         database.fileDao().restoreFromTrash(listOf("a"))
         val restored = database.fileDao().byId("a")
@@ -111,10 +112,10 @@
         database.folderDao().moveToTrash("nested", 10)
         database.folderDao().moveToTrash("dir", 10)
 
-        val fileRoots = database.fileDao().observeTrashRoots().first()
+        val fileRoots = database.fileDao().observeTrashRoots(null).first()
         assertEquals(listOf("loose"), fileRoots.map { it.id })
 
-        val folderRoots = database.folderDao().observeTrashRoots().first()
+        val folderRoots = database.folderDao().observeTrashRoots(null).first()
         assertEquals(listOf("dir"), folderRoots.map { it.id })
 
         val nestedIds = database.folderDao().trashedChildrenOf(listOf("dir"), null).map { it.id }
@@ -155,7 +156,7 @@
         assertEquals(42L, updated?.chatId)
         assertEquals(true, updated?.isEncrypted)
         assertEquals(BackupState.BACKED_UP, updated?.backupState)
-        assertEquals("a", database.fileDao().byRemoteUniqueId("unique")?.id)
+        assertEquals("a", database.fileDao().byRemoteUniqueIds(listOf("unique")).singleOrNull()?.id)
     }
 
     @Test
```

</details>

<details><summary><code>android/src/main/AndroidManifest.xml</code> diff</summary>

```diff
--- fork/android/src/main/AndroidManifest.xml
+++ zip/android/src/main/AndroidManifest.xml
@@ -56,7 +56,7 @@
             android:name=".presentation.MainActivity"
             android:configChanges="orientation|screenSize|screenLayout|keyboardHidden|smallestScreenSize"
             android:exported="true"
-            android:launchMode="singleTask"
+            android:launchMode="singleTop"
             android:supportsPictureInPicture="true"
             android:theme="@style/Theme.TeleDrive"
             android:windowSoftInputMode="adjustResize">
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/TeleDriveApplication.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/TeleDriveApplication.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/TeleDriveApplication.kt
@@ -8,8 +8,6 @@
 import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.core.logging.DebugLogController
 import com.drdisagree.teledrive.core.proxy.ProxyFailover
-import com.drdisagree.teledrive.core.telegram.ForegroundReconnector
-import com.drdisagree.teledrive.core.telegram.TelegramClient
 import com.drdisagree.teledrive.core.publish.PublishScheduler
 import com.drdisagree.teledrive.core.transfer.MaintenanceScheduler
 import com.drdisagree.teledrive.core.transfer.MediaStoreWatcher
@@ -55,8 +53,6 @@
 
     private val debugLogController: DebugLogController by inject()
 
-    private val telegramClient: TelegramClient by inject()
-
     private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
 
     override fun newImageLoader(context: PlatformContext): ImageLoader = imageLoader
@@ -72,11 +68,6 @@
         appNotifications.createChannels()
         mediaStoreWatcher.start()
         proxyFailover.start(applicationScope)
-        ForegroundReconnector(
-            scope = applicationScope,
-            connectionState = { telegramClient.connectionState.value },
-            reconnect = telegramClient::reconnect
-        ).register(this)
         debugLogController.start(applicationScope, alwaysVerbose = BuildConfig.DEBUG)
         applicationScope.launch {
             transferRepository.recoverOrphanedTransfers()
@@ -92,7 +83,7 @@
                 wifiOnly = prefs.backupWifiOnly,
                 chargingOnly = prefs.backupChargingOnly,
                 instantBackup = prefs.instantBackupEnabled,
-                updateChecks = prefs.updateCheckEnabled
+                updateChecks = prefs.inAppUpdatesEnabled && prefs.updateCheckEnabled
             )
         }
     }
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/core/files/MediaStoreDownloadWriter.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/core/files/MediaStoreDownloadWriter.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/core/files/MediaStoreDownloadWriter.kt
@@ -1,6 +1,5 @@
 package com.drdisagree.teledrive.core.files
 
-import android.content.ContentUris
 import android.content.ContentValues
 import android.content.Context
 import android.os.Build
@@ -29,12 +28,14 @@
         mimeType: String,
         folderPath: String?,
         body: (OutputStream) -> Unit
-    ): String? =
-        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
-            writeThroughMediaStore(fileName, mimeType, folderPath, body)
+    ): String? {
+        val safeName = FileNameUtils.sanitize(fileName)
+        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
+            writeThroughMediaStore(safeName, mimeType, folderPath, body)
         } else {
-            writeDirectly(fileName, folderPath, body)
+            writeDirectly(safeName, folderPath, body)
         }
+    }
 
     override fun openPartial(
         fileName: String,
@@ -42,74 +43,23 @@
         folderPath: String?,
         token: String?
     ): PartialDownload? = runCatching {
+        val safeName = FileNameUtils.sanitize(fileName)
         if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
             MediaStorePartialDownload.open(
                 context.contentResolver,
-                fileName,
+                safeName,
                 mimeType,
                 relativePath(folderPath),
                 token
             )
         } else {
-            FilePartialDownload.open(directoryFor(folderPath), fileName, token)
+            FilePartialDownload.open(directoryFor(folderPath), safeName, token)
         }
     }.onFailure { SafeLog.w(TAG, "Could not open a partial download", it) }.getOrNull()
 
     override fun freeBytes(folderPath: String?): Long? = runCatching {
         StatFs(Environment.getExternalStorageDirectory().path).availableBytes
     }.getOrNull()
-
-    override fun findCopy(
-        fileName: String,
-        folderPath: String?,
-        sizeBytes: Long,
-        contentHash: String
-    ): String? = runCatching {
-        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
-            findThroughMediaStore(fileName, folderPath, sizeBytes, contentHash)
-        } else {
-            FileCopyFinder.find(directoryFor(folderPath), fileName, sizeBytes, contentHash)
-        }
-    }.onFailure { SafeLog.w(TAG, "Could not look for an existing copy", it) }.getOrNull()
-
-    @RequiresApi(Build.VERSION_CODES.Q)
-    private fun findThroughMediaStore(
-        fileName: String,
-        folderPath: String?,
-        sizeBytes: Long,
-        contentHash: String
-    ): String? {
-        val collection = MediaStore.Downloads.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
-        val path = relativePath(folderPath)
-        val names = setOf(fileName, FileNameUtils.sanitize(fileName))
-        val resolver = context.contentResolver
-        val candidates = resolver.query(
-            collection,
-            arrayOf(
-                MediaStore.MediaColumns._ID,
-                MediaStore.MediaColumns.DISPLAY_NAME,
-                MediaStore.MediaColumns.DATA
-            ),
-            "${MediaStore.MediaColumns.RELATIVE_PATH} IN (?, ?) AND ${MediaStore.MediaColumns.SIZE} = ?",
-            arrayOf(path, "$path/", sizeBytes.toString()),
-            null
-        )?.use { cursor ->
-            buildList {
-                while (cursor.moveToNext()) {
-                    val name = cursor.getString(1) ?: continue
-                    if (names.none { FileNameUtils.isCopyOf(name, it) }) continue
-                    val uri = ContentUris.withAppendedId(collection, cursor.getLong(0))
-                    add(Triple(name, uri, cursor.getString(2) ?: uri.toString()))
-                }
-            }
-        }.orEmpty()
-        return candidates
-            .sortedBy { it.first.length }
-            .firstOrNull { (_, uri, _) ->
-                resolver.openInputStream(uri)?.let(Hashing::sha256) == contentHash
-            }
-            ?.third
-    }
 
     @RequiresApi(Build.VERSION_CODES.Q)
     private fun writeThroughMediaStore(
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/core/media/AndroidThumbnailStore.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/core/media/AndroidThumbnailStore.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/core/media/AndroidThumbnailStore.kt
@@ -16,8 +16,11 @@
 import com.drdisagree.teledrive.core.crypto.CryptoKeys
 import com.drdisagree.teledrive.core.crypto.StreamCrypto
 import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
+import com.drdisagree.teledrive.core.files.FileNameUtils
 import com.drdisagree.teledrive.core.files.MimeTypes
 import com.drdisagree.teledrive.core.files.Urls
+import com.drdisagree.teledrive.core.network.NetworkMonitor
+import com.drdisagree.teledrive.core.network.NetworkStatus
 import com.drdisagree.teledrive.core.telegram.TelegramClient
 import com.drdisagree.teledrive.core.telegram.TelegramDownloadEvent
 import com.drdisagree.teledrive.data.local.dao.FileDao
@@ -42,30 +45,103 @@
     private val telegramClient: TelegramClient,
     private val streamCrypto: StreamCrypto,
     private val wrappedKeyRepository: WrappedKeyRepository,
-    private val settingsRepository: SettingsRepository
+    private val settingsRepository: SettingsRepository,
+    private val networkMonitor: NetworkMonitor
 ) : ThumbnailStore {
 
     private val generationSemaphore = Semaphore(3)
+
+    /**
+     * Fetching a whole file just to draw its thumbnail is the slow path, so only a couple run at
+     * once and they never hold up the quick local or Telegram-provided thumbnails.
+     */
+    private val downloadSemaphore = Semaphore(2)
 
     override suspend fun thumbnailBytes(fileId: String): ByteArray? {
         if (!settingsRepository.preferences.first().linkPreviews && isNote(fileId)) {
             thumbnailDao.delete(fileId)
             return null
         }
-        thumbnailDao.byFileId(fileId)?.let { cached ->
-            val file = File(cached.path)
-            if (file.exists()) {
-                thumbnailDao.touch(fileId, System.currentTimeMillis())
-                val raw = file.readBytes()
-                return if (cached.encrypted) {
-                    runCatching {
-                        streamCrypto.decryptBytes(thumbnailKey(), raw)
-                    }.getOrNull()
-                } else raw
-            }
+        readCached(fileId)?.let { return it }
+        return generationSemaphore.withPermit { generate(fileId) }
+            ?: downloadSemaphore.withPermit {
+                // Another request may have produced it while this one waited.
+                readCached(fileId) ?: generateFromDownload(fileId)
+            }
+    }
+
+    private suspend fun readCached(fileId: String): ByteArray? {
+        val cached = thumbnailDao.byFileId(fileId) ?: return null
+        val file = File(cached.path)
+        if (!file.exists()) {
             thumbnailDao.delete(fileId)
-        }
-        return generationSemaphore.withPermit { generate(fileId) }
+            return null
+        }
+        thumbnailDao.touch(fileId, System.currentTimeMillis())
+        val raw = runCatching { file.readBytes() }.getOrNull() ?: return null
+        return if (cached.encrypted) {
+            runCatching { streamCrypto.decryptBytes(thumbnailKey(), raw) }.getOrNull()
+        } else raw
+    }
+
+    /**
+     * Last resort for a cloud-only photo, video or PDF that has no usable thumbnail in Telegram,
+     * which is always the case for encrypted uploads made before thumbnails were sealed and sent
+     * alongside them. A small file is fetched in the background, decrypted into a scratch file,
+     * turned into a thumbnail and deleted again, so the thumbnail shows without opening the file.
+     * The size cap is lower on mobile data.
+     */
+    private suspend fun generateFromDownload(fileId: String): ByteArray? {
+        val entity = fileDao.byId(fileId) ?: return null
+        if (entity.trashedAt != null) return null
+        val supported = MimeTypes.isImage(entity.mimeType) ||
+                MimeTypes.isVideo(entity.mimeType) ||
+                MimeTypes.isPdf(entity.mimeType)
+        if (!supported) return null
+        val remoteFileId = entity.remoteFileId ?: return null
+        if (entity.messageId == null) return null
+        if (entity.localPath?.let { File(it).exists() } == true) return null
+        val limit = when (networkMonitor.currentStatus()) {
+            NetworkStatus.UNMETERED -> DOWNLOAD_LIMIT_UNMETERED
+            NetworkStatus.METERED -> DOWNLOAD_LIMIT_METERED
+            NetworkStatus.UNAVAILABLE -> return null
+        }
+        if (entity.sizeBytes <= 0 || entity.sizeBytes > limit) return null
+        val key = if (entity.isEncrypted) {
+            wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return null
+        } else null
+
+        var downloadedPath: String? = null
+        runCatching {
+            telegramClient.downloadDocument(remoteFileId).collect { event ->
+                if (event is TelegramDownloadEvent.Completed) downloadedPath = event.localPath
+            }
+        }
+        val downloaded = downloadedPath?.let(::File)?.takeIf { it.exists() } ?: return null
+
+        val scratchDir = File(context.cacheDir, "thumbnail-sources").apply { mkdirs() }
+        val extension = FileNameUtils.sanitize(entity.name.substringAfterLast('.', "bin"))
+        val scratch = File(scratchDir, "${entity.id}.$extension")
+        return try {
+            val source = if (key != null) {
+                downloaded.inputStream().buffered().use { input ->
+                    scratch.outputStream().buffered().use { output ->
+                        streamCrypto.decryptStream(key, input, output)
+                    }
+                }
+                scratch
+            } else {
+                downloaded
+            }
+            val bitmap = decodeThumbnail(source, entity.mimeType) ?: return null
+            save(fileId, toJpeg(bitmap))
+        } catch (failure: Exception) {
+            if (failure is kotlinx.coroutines.CancellationException) throw failure
+            null
+        } finally {
+            scratch.delete()
+            runCatching { telegramClient.deleteLocalCopy(remoteFileId) }
+        }
     }
 
     override suspend fun uploadThumbnailFile(fileId: String): File? {
@@ -80,15 +156,6 @@
         }.getOrNull()
     }
 
-    override suspend fun telegramThumbnailFile(fileId: String): File? {
-        val bytes = thumbnailBytes(fileId) ?: return null
-        val jpeg = decodeBytesThumbnail(bytes, TELEGRAM_EDGE)?.let(::toJpeg)
-            ?.takeIf { it.size <= TELEGRAM_MAX_BYTES }
-            ?: return null
-        val dir = File(context.cacheDir, "upload-thumbs").apply { mkdirs() }
-        return runCatching { File(dir, "$fileId.tg.jpg").apply { writeBytes(jpeg) } }.getOrNull()
-    }
-
     private suspend fun isNote(fileId: String): Boolean =
         fileDao.byId(fileId)?.let { MimeTypes.isText(it.mimeType) } == true
 
@@ -98,8 +165,8 @@
             val file = File(path)
             when {
                 !file.exists() -> null
-                MimeTypes.isText(entity.mimeType) -> if (entity.isEncrypted) null else linkThumbnail(file)
-                else -> decodeThumbnail(file, entity.mimeType, entity.name)
+                MimeTypes.isText(entity.mimeType) -> linkThumbnail(file)
+                else -> decodeThumbnail(file, entity.mimeType)
             }
         }
 
@@ -120,8 +187,22 @@
         if (hasThumbnail(fileId)) return
         val entity = fileDao.byId(fileId) ?: return
         generationSemaphore.withPermit {
-            val bitmap = decodeThumbnail(plain, entity.mimeType, entity.name) ?: return@withPermit
+            val bitmap = decodeThumbnail(plain, entity.mimeType) ?: return@withPermit
             save(fileId, toJpeg(bitmap))
+        }
+    }
+
+    override suspend fun storeFromDecryptedBytes(fileId: String, bytes: ByteArray) {
+        if (hasThumbnail(fileId)) return
+        val entity = fileDao.byId(fileId) ?: return
+        if (!MimeTypes.isImage(entity.mimeType)) return
+        generationSemaphore.withPermit {
+            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
+            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
+            val sample = maxOf(1, maxOf(bounds.outWidth, bounds.outHeight) / MAX_DIMENSION)
+            val options = BitmapFactory.Options().apply { inSampleSize = sample }
+            val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options) ?: return@withPermit
+            save(fileId, toJpeg(scaledToFit(bitmap)))
         }
     }
 
@@ -149,10 +230,10 @@
         }
     }
 
-    private fun scaledToFit(frame: Bitmap, maxEdge: Int = MAX_DIMENSION): Bitmap {
+    private fun scaledToFit(frame: Bitmap): Bitmap {
         val longest = maxOf(frame.width, frame.height)
-        if (longest <= maxEdge) return frame
-        val scale = maxEdge.toFloat() / longest
+        if (longest <= MAX_DIMENSION) return frame
+        val scale = MAX_DIMENSION.toFloat() / longest
         val scaled = Bitmap.createScaledBitmap(
             frame,
             (frame.width * scale).toInt().coerceAtLeast(1),
@@ -197,65 +278,51 @@
 
     private suspend fun linkThumbnail(file: File): Bitmap? {
         if (file.length() > LINK_NOTE_LIMIT) return null
-        if (!settingsRepository.preferences.first().linkPreviews) return null
+        val prefs = settingsRepository.preferences.first()
+        if (!prefs.linkPreviews || (prefs.encryptFiles && prefs.keyBackupCreated)) return null
         val url = Urls.sole(file.readText()) ?: return null
-        val imagePath = telegramClient
-            .linkPreview(Urls.normalize(url), withImage = true)
-            ?.imagePath
-            ?: return null
+        val normalized = Urls.normalize(url)
+        val meta = telegramClient.linkPreview(normalized, withImage = true) ?: return null
+        val imagePath = meta.imagePath ?: return null
         return File(imagePath).takeIf { it.exists() }?.let(::decodeImageThumbnail)
     }
 
-    private fun decodeThumbnail(file: File, mimeType: String, fileName: String): Bitmap? =
-        runCatching {
-            when {
-                MimeTypes.isImage(mimeType) -> decodeImageThumbnail(file)
-                MimeTypes.isVideo(mimeType) -> decodeVideoThumbnail(file)
-                MimeTypes.isApk(mimeType, fileName) -> decodeApkIcon(file)
-                MimeTypes.isPdf(mimeType) -> decodePdfThumbnail(file)
-                MimeTypes.isAudio(mimeType) -> decodeAudioArtwork(file)
-                ThumbnailSupport.hasEmbeddedPreview(fileName) ->
-                    EmbeddedPreview.extract(file, fileName)?.let(::decodeBytesThumbnail)
-                else -> null
-            }
-        }.getOrNull()
-
-    private fun decodePdfThumbnail(file: File): Bitmap? =
-        ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { descriptor ->
-            PdfRenderer(descriptor).use { renderer ->
+    private fun decodeThumbnail(file: File, mimeType: String): Bitmap? = runCatching {
+        when {
+            MimeTypes.isImage(mimeType) -> decodeImageThumbnail(file)
+            MimeTypes.isVideo(mimeType) -> decodeVideoThumbnail(file)
+            MimeTypes.isApk(mimeType, file.name) -> decodeApkIcon(file)
+            MimeTypes.isPdf(mimeType) -> decodePdfThumbnail(file)
+            else -> null
+        }
+    }.getOrNull()
+
+    /** Renders the first page on white, scaled to the thumbnail size. */
+    private fun decodePdfThumbnail(file: File): Bitmap? {
+        val descriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
+        try {
+            val renderer = PdfRenderer(descriptor)
+            try {
                 if (renderer.pageCount <= 0) return null
-                renderer.openPage(0).use { page ->
-                    val scale = MAX_DIMENSION.toFloat() / maxOf(page.width, page.height, 1)
-                    Bitmap.createBitmap(
-                        (page.width * scale).toInt().coerceAtLeast(1),
-                        (page.height * scale).toInt().coerceAtLeast(1),
-                        Bitmap.Config.ARGB_8888
-                    ).apply {
-                        eraseColor(Color.WHITE)
-                        page.render(this, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
-                    }
+                val page = renderer.openPage(0)
+                try {
+                    val longest = maxOf(page.width, page.height).coerceAtLeast(1)
+                    val scale = MAX_DIMENSION.toFloat() / longest
+                    val width = (page.width * scale).toInt().coerceAtLeast(1)
+                    val height = (page.height * scale).toInt().coerceAtLeast(1)
+                    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
+                    bitmap.eraseColor(Color.WHITE)
+                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
+                    return bitmap
+                } finally {
+                    page.close()
                 }
-            }
-        }
-
-    private fun decodeAudioArtwork(file: File): Bitmap? {
-        val retriever = MediaMetadataRetriever()
-        val picture = try {
-            retriever.setDataSource(file.absolutePath)
-            retriever.embeddedPicture
+            } finally {
+                renderer.close()
+            }
         } finally {
-            retriever.release()
-        }
-        return picture?.let(::decodeBytesThumbnail)
-    }
-
-    private fun decodeBytesThumbnail(bytes: ByteArray, maxEdge: Int = MAX_DIMENSION): Bitmap? {
-        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
-        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
-        val sample = maxOf(1, maxOf(bounds.outWidth, bounds.outHeight) / maxEdge)
-        val options = BitmapFactory.Options().apply { inSampleSize = sample }
-        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
-            ?.let { scaledToFit(it, maxEdge) }
+            runCatching { descriptor.close() }
+        }
     }
 
     private fun decodeApkIcon(file: File): Bitmap? {
@@ -333,7 +400,9 @@
             }
         }
         val path = readyPath ?: return null
-        val rawBytes = runCatching { File(path).readBytes() }.getOrNull() ?: return null
+        val rawBytes = runCatching { File(path).readBytes() }.getOrNull()
+        runCatching { telegramClient.deleteLocalCopy(rawRemoteFileId) }
+        if (rawBytes == null) return null
         return if (entity.isEncrypted) {
             val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return null
             runCatching { streamCrypto.decryptBytes(key, rawBytes) }.getOrNull()
@@ -345,8 +414,9 @@
     private suspend fun fetchRemoteThumbnail(entity: FileEntity): ByteArray? {
         val chatId = entity.chatId ?: return null
         val messageId = entity.messageId ?: return null
+        val prefs = settingsRepository.preferences.first()
         if (MimeTypes.isText(entity.mimeType) &&
-            !settingsRepository.preferences.first().linkPreviews
+            (entity.isEncrypted || !prefs.linkPreviews || (prefs.encryptFiles && prefs.keyBackupCreated))
         ) return null
         return runCatching { telegramClient.fetchThumbnail(chatId, messageId) }.getOrNull()
     }
@@ -358,7 +428,7 @@
         private const val LINK_NOTE_LIMIT = 8L * 1024
         private const val MAX_DIMENSION = 512
         private const val JPEG_QUALITY = 82
-        private const val TELEGRAM_EDGE = 320
-        private const val TELEGRAM_MAX_BYTES = 200 * 1024
+        private const val DOWNLOAD_LIMIT_UNMETERED = 25L * 1024 * 1024
+        private const val DOWNLOAD_LIMIT_METERED = 10L * 1024 * 1024
     }
 }
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/core/telegram/TdLibTelegramClient.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/core/telegram/TdLibTelegramClient.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/core/telegram/TdLibTelegramClient.kt
@@ -1055,16 +1055,11 @@
                         ?: continue
                     if (current.local?.isDownloadingCompleted == true) break
                     if (current.local?.isDownloadingActive != true) {
-                        SafeLog.w(
-                            TAG,
-                            "Download of file $fileId stalled at " +
-                                    "${current.local?.downloadedSize ?: 0} of ${current.size}, restarting"
-                        )
                         runCatching {
                             send<TdApi.File>(
                                 TdApi.DownloadFile(fileId, DOWNLOAD_PRIORITY, 0, 0, false)
                             )
-                        }.onFailure { SafeLog.w(TAG, "Download restart of file $fileId failed", it) }
+                        }
                     }
                 }
             }
@@ -1407,7 +1402,8 @@
         private const val MAX_CHAT_LIST_PAGES = 50
         private val INTERNAL_DOCUMENT_NAMES = listOf(
             "teledrive.folders.json",
-            "teledrive.keybackup"
+            "teledrive.keybackup",
+            "teledrive.index.json.gz"
         )
         private const val HISTORY_RETRIES = 3
         private const val HISTORY_RETRY_MS = 400L
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/core/update/UpdateCheckWorker.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/core/update/UpdateCheckWorker.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/core/update/UpdateCheckWorker.kt
@@ -22,7 +22,9 @@
 
     override suspend fun doWork(): Result {
         val prefs = settingsRepository.preferences.first()
-        if (!prefs.onboardingComplete || !prefs.updateCheckEnabled) return Result.success()
+        if (!prefs.onboardingComplete || !prefs.inAppUpdatesEnabled || !prefs.updateCheckEnabled) {
+            return Result.success()
+        }
 
         val release = updateChecker.newerRelease()
         settingsRepository.update { it.copy(lastUpdateCheckAt = System.currentTimeMillis()) }
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/data/local/database/DatabaseModule.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/data/local/database/DatabaseModule.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/data/local/database/DatabaseModule.kt
@@ -25,7 +25,9 @@
                 MIGRATION_15_16,
                 MIGRATION_16_17,
                 MIGRATION_17_18,
-                MIGRATION_18_19
+                MIGRATION_18_19,
+                MIGRATION_19_20,
+                MIGRATION_20_21
             )
             .build()
     }
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/data/repository/AndroidLocalDataWiper.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/data/repository/AndroidLocalDataWiper.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/data/repository/AndroidLocalDataWiper.kt
@@ -26,7 +26,7 @@
         for (name in APP_DIRECTORIES) {
             runCatching { File(context.filesDir, name).deleteRecursively() }
         }
-        for (name in CACHE_ENTRIES) {
+        for (name in CACHE_DIRECTORIES) {
             runCatching { File(context.cacheDir, name).deleteRecursively() }
         }
         SafeLog.d(TAG, "Local drive data cleared")
@@ -36,7 +36,7 @@
         const val TAG = "LocalDataWiper"
 
         /** Import staging and generated previews; the key store is left alone. */
-        val APP_DIRECTORIES = listOf("imports", "previews", "notes")
-        val CACHE_ENTRIES = listOf("drive-photos", "teledrive-log.txt")
+        val APP_DIRECTORIES = listOf("imports", "previews", "notes", "logs", "drive-photos")
+        val CACHE_DIRECTORIES = listOf("upload-thumbs", "thumbnail-sources", "teledrive-log.txt")
     }
 }
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/MainActivity.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/MainActivity.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/MainActivity.kt
@@ -7,11 +7,25 @@
 import android.os.Build
 import android.os.Bundle
 import android.view.WindowManager
+import androidx.activity.BackEventCompat
+import androidx.activity.OnBackPressedCallback
 import androidx.activity.SystemBarStyle
 import androidx.activity.compose.setContent
 import androidx.activity.enableEdgeToEdge
+import androidx.compose.animation.core.CubicBezierEasing
+import androidx.compose.animation.core.animateFloatAsState
+import androidx.compose.animation.core.tween
+import androidx.compose.foundation.layout.Box
+import androidx.compose.foundation.layout.fillMaxSize
 import androidx.compose.material3.dynamicDarkColorScheme
 import androidx.compose.material3.dynamicLightColorScheme
+import androidx.compose.runtime.Composable
+import androidx.compose.runtime.LaunchedEffect
+import androidx.compose.runtime.getValue
+import androidx.compose.runtime.mutableFloatStateOf
+import androidx.compose.runtime.mutableStateOf
+import androidx.compose.ui.Modifier
+import androidx.compose.ui.graphics.graphicsLayer
 import androidx.compose.ui.graphics.toArgb
 import androidx.core.content.IntentCompat
 import androidx.core.graphics.drawable.toDrawable
@@ -28,6 +42,7 @@
 import com.drdisagree.teledrive.presentation.platform.ProvidePlatformActions
 import com.drdisagree.teledrive.presentation.platform.ProvideTvFocus
 import kotlinx.coroutines.Dispatchers
+import kotlinx.coroutines.delay
 import kotlinx.coroutines.flow.MutableStateFlow
 import kotlinx.coroutines.flow.distinctUntilChanged
 import kotlinx.coroutines.flow.map
@@ -40,6 +55,82 @@
 
     private val settingsRepository: SettingsRepository by inject()
     private val pipController: PipController by inject()
+
+    /** Drives the open/exit animation of the whole app surface. */
+    private val contentVisible = mutableStateOf(false)
+
+    /** Predictive back progress (0..1) while the user drags the back gesture at the root. */
+    private val backProgress = mutableFloatStateOf(0f)
+    private var exiting = false
+
+    /**
+     * Registered before any Compose or navigation handler, so it only runs when nothing inside
+     * the app wants the back press, which is exactly when the app would leave. It plays a short
+     * fade/scale out (following the predictive back gesture when there is one) and then hands
+     * the press to the system so the usual leave behaviour is unchanged.
+     */
+    private val exitAnimationCallback = object : OnBackPressedCallback(true) {
+        override fun handleOnBackProgressed(backEvent: BackEventCompat) {
+            if (!exiting) backProgress.floatValue = backEvent.progress
+        }
+
+        override fun handleOnBackCancelled() {
+            backProgress.floatValue = 0f
+        }
+
+        override fun handleOnBackPressed() {
+            playExitThenLeave()
+        }
+    }
+
+    private fun playExitThenLeave() {
+        if (exiting) return
+        exiting = true
+        contentVisible.value = false
+        lifecycleScope.launch {
+            delay(EXIT_ANIMATION_MS.toLong())
+            exitAnimationCallback.isEnabled = false
+            onBackPressedDispatcher.onBackPressed()
+            exitAnimationCallback.isEnabled = true
+            exiting = false
+            backProgress.floatValue = 0f
+        }
+    }
+
+    override fun onRestart() {
+        super.onRestart()
+        // Coming back after leaving with back: replay the opening animation.
+        if (!contentVisible.value) contentVisible.value = true
+        backProgress.floatValue = 0f
+    }
+
+    @Composable
+    private fun AnimatedAppSurface(content: @Composable () -> Unit) {
+        val visible by contentVisible
+        val progress by backProgress
+        val reveal by animateFloatAsState(
+            targetValue = if (visible) 1f else 0f,
+            animationSpec = if (visible) {
+                tween(OPEN_ANIMATION_MS, easing = EmphasizedDecelerate)
+            } else {
+                tween(EXIT_ANIMATION_MS, easing = EmphasizedAccelerate)
+            },
+            label = "appReveal"
+        )
+        LaunchedEffect(Unit) { contentVisible.value = true }
+        Box(
+            modifier = Modifier
+                .fillMaxSize()
+                .graphicsLayer {
+                    val scale = (0.94f + 0.06f * reveal) * (1f - 0.08f * progress)
+                    scaleX = scale
+                    scaleY = scale
+                    alpha = reveal
+                }
+        ) {
+            content()
+        }
+    }
 
 
     /**
@@ -124,7 +215,7 @@
         }
     }
 
-    private fun sharedUris(intent: Intent?): List<Uri> = when (intent?.action) {
+    private fun sharedUris(intent: Intent?): List<Uri> = (when (intent?.action) {
         Intent.ACTION_SEND ->
             listOfNotNull(
                 IntentCompat.getParcelableExtra(
@@ -142,7 +233,7 @@
             ).orEmpty()
 
         else -> emptyList()
-    }
+    }).filterNot { it.authority == "${packageName}.fileprovider" }
 
     private fun destinationOf(intent: Intent?): String? = intent
         ?.takeIf { it.action == AppNotifications.ACTION_OPEN_DESTINATION }
@@ -158,16 +249,27 @@
         observeScreenshotProtection()
         observeLauncherIcon()
         handleIntent(intent)
+        onBackPressedDispatcher.addCallback(this, exitAnimationCallback)
         setContent {
-            ProvideTvFocus {
-                ProvidePlatformActions {
-                    TeleDriveApp(
-                        pendingShare = pendingShare,
-                        notificationDestination = destination.collectAsStateWithLifecycle().value,
-                        onDestinationHandled = { destination.value = null }
-                    )
+            AnimatedAppSurface {
+                ProvideTvFocus {
+                    ProvidePlatformActions {
+                        TeleDriveApp(
+                            pendingShare = pendingShare,
+                            notificationDestination =
+                                destination.collectAsStateWithLifecycle().value,
+                            onDestinationHandled = { destination.value = null }
+                        )
+                    }
                 }
             }
         }
     }
+
+    private companion object {
+        const val OPEN_ANIMATION_MS = 420
+        const val EXIT_ANIMATION_MS = 200
+        val EmphasizedDecelerate = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
+        val EmphasizedAccelerate = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
+    }
 }
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/PresentationModule.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/PresentationModule.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/PresentationModule.kt
@@ -8,7 +8,6 @@
 import com.drdisagree.teledrive.presentation.platform.PowerSaveMonitor
 import com.drdisagree.teledrive.presentation.platform.StandardFolderPaths
 import org.koin.core.module.dsl.singleOf
-import org.koin.core.module.dsl.viewModelOf
 import org.koin.dsl.bind
 import org.koin.dsl.module
 
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/applock/BiometricGate.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/applock/BiometricGate.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/applock/BiometricGate.kt
@@ -5,7 +5,7 @@
 import androidx.core.content.ContextCompat
 import androidx.fragment.app.FragmentActivity
 
-/** Falls through without a secure lock, or there would be no way to recover. */
+/** Never approve a protected action when device authentication is unavailable. */
 fun requireDeviceOwner(
     activity: FragmentActivity?,
     title: String,
@@ -14,7 +14,7 @@
     onConfirmed: () -> Unit
 ) {
     val host = activity ?: run {
-        onConfirmed()
+        onDenied("Set up a device screen lock to continue.")
         return
     }
     val authenticators = BiometricManager.Authenticators.BIOMETRIC_STRONG or
@@ -22,7 +22,7 @@
     if (BiometricManager.from(host).canAuthenticate(authenticators) !=
         BiometricManager.BIOMETRIC_SUCCESS
     ) {
-        onConfirmed()
+        onDenied("Set up a device screen lock to continue.")
         return
     }
 
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/platform/AndroidPlatformProviders.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/platform/AndroidPlatformProviders.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/platform/AndroidPlatformProviders.kt
@@ -234,12 +234,7 @@
         content()
 
         activeFolderPickerCallback?.let { callback ->
-            TeleDriveTheme(
-                darkTheme = darkTheme,
-                themeColor = prefs.themeColor,
-                themeStyle = prefs.themeStyle,
-                pureBlack = prefs.pureBlack
-            ) {
+            TeleDriveTheme(darkTheme = darkTheme, themeColor = prefs.themeColor, themeStyle = prefs.themeStyle) {
                 FileSystemFolderPickerDialog(
                     rootPath = externalStorageRoot,
                     listSubfolders = { path ->
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/preview/MediaPlayer.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/preview/MediaPlayer.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/preview/MediaPlayer.kt
@@ -80,7 +80,6 @@
 import androidx.media3.ui.AspectRatioFrameLayout
 import androidx.media3.ui.PlayerView
 import coil3.compose.AsyncImage
-import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.core.media.PipController
 import com.drdisagree.teledrive.core.media.TelegramDataSourceFactory
 import com.drdisagree.teledrive.core.media.ThumbnailModel
@@ -243,7 +242,6 @@
             }
 
             override fun onPlayerError(error: PlaybackException) {
-                SafeLog.w(TAG, "Playback error ${error.errorCodeName}", error)
                 when (error.errorCode) {
                     PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED -> {
                         decoderFailed = true
@@ -614,7 +612,6 @@
 private fun VideoSize.toRational(): Rational? =
     if (width > 0 && height > 0) Rational(width, height) else null
 
-private const val TAG = "MediaPlayer"
 private const val CONTROLLER_TIMEOUT_MS = 3_000L
 private const val SEEK_STEP_MS = 10_000L
 private const val MAX_BUFFER_BYTES = 32 * 1024 * 1024
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/preview/PdfPreview.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/preview/PdfPreview.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/preview/PdfPreview.kt
@@ -4,17 +4,31 @@
 import android.graphics.RectF
 import android.graphics.pdf.PdfRenderer
 import android.os.Build
-import android.os.ParcelFileDescriptor
 import androidx.compose.animation.core.Animatable
 import androidx.compose.animation.core.VectorConverter
 import androidx.compose.animation.core.tween
 import androidx.compose.foundation.Image
+import androidx.compose.foundation.layout.Column
+import androidx.compose.foundation.layout.Spacer
+import androidx.compose.foundation.layout.height
+import androidx.compose.foundation.text.KeyboardActions
+import androidx.compose.foundation.text.KeyboardOptions
+import androidx.compose.material.icons.Icons
+import androidx.compose.material.icons.outlined.Visibility
+import androidx.compose.material.icons.outlined.VisibilityOff
+import androidx.compose.material3.AlertDialog
+import androidx.compose.material3.Button
+import androidx.compose.material3.ButtonDefaults
+import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
+import androidx.compose.material3.Icon
+import androidx.compose.material3.IconButton
+import androidx.compose.material3.MaterialTheme
+import androidx.compose.material3.OutlinedButton
+import androidx.compose.material3.OutlinedTextField
+import androidx.compose.material3.Text
 import androidx.compose.foundation.clickable
 import androidx.compose.foundation.gestures.detectTapGestures
-import androidx.compose.foundation.gestures.awaitEachGesture
-import androidx.compose.foundation.gestures.awaitFirstDown
-import androidx.compose.foundation.gestures.calculatePan
-import androidx.compose.foundation.gestures.calculateZoom
+import androidx.compose.foundation.gestures.detectTransformGestures
 import androidx.compose.foundation.layout.Arrangement
 import androidx.compose.foundation.layout.Box
 import androidx.compose.foundation.layout.BoxWithConstraints
@@ -41,7 +55,10 @@
 import androidx.compose.ui.graphics.asImageBitmap
 import androidx.compose.ui.graphics.graphicsLayer
 import androidx.compose.ui.input.pointer.pointerInput
-import androidx.compose.ui.input.pointer.positionChanged
+import androidx.compose.ui.text.input.ImeAction
+import androidx.compose.ui.text.input.KeyboardType
+import androidx.compose.ui.text.input.PasswordVisualTransformation
+import androidx.compose.ui.text.input.VisualTransformation
 import androidx.compose.ui.layout.onSizeChanged
 import androidx.compose.ui.platform.LocalUriHandler
 import androidx.compose.ui.semantics.Role
@@ -54,10 +71,20 @@
 import com.drdisagree.teledrive.presentation.components.ErrorState
 import com.drdisagree.teledrive.presentation.components.LoadingState
 import com.drdisagree.teledrive.resources.Res
+import com.drdisagree.teledrive.resources.common_cancel
+import com.drdisagree.teledrive.resources.preview_pdf_password_title
+import com.drdisagree.teledrive.resources.preview_pdf_password_message
+import com.drdisagree.teledrive.resources.preview_pdf_password_label
+import com.drdisagree.teledrive.resources.preview_pdf_password_wrong
+import com.drdisagree.teledrive.resources.preview_pdf_unlock
+import com.drdisagree.teledrive.resources.preview_pdf_show_password
+import com.drdisagree.teledrive.resources.preview_pdf_hide_password
 import com.drdisagree.teledrive.resources.preview_page_number
 import com.drdisagree.teledrive.resources.preview_pdf_open_failed
-import java.io.File
+import java.util.concurrent.atomic.AtomicBoolean
 import kotlinx.coroutines.Dispatchers
+import kotlinx.coroutines.NonCancellable
+import kotlinx.coroutines.isActive
 import kotlinx.coroutines.launch
 import kotlinx.coroutines.sync.Mutex
 import kotlinx.coroutines.sync.withLock
@@ -69,41 +96,73 @@
  * visible.
  */
 @Composable
-fun PdfPreview(path: String, modifier: Modifier = Modifier) {
+fun PdfPreview(path: String, isActivePage: Boolean = true, modifier: Modifier = Modifier) {
     val listState = rememberLazyListState()
     val scope = rememberCoroutineScope()
     val scale = remember(path) { Animatable(1f) }
     val offset = remember(path) { Animatable(Offset.Zero, Offset.VectorConverter) }
     var viewport by remember(path) { mutableStateOf(IntSize.Zero) }
-    val rendererState = remember(path) { mutableStateOf<PdfRenderer?>(null) }
+    var result by remember(path) { mutableStateOf<PdfOpenResult?>(null) }
+    var wrongPassword by remember(path) { mutableStateOf(false) }
+    var showDialog by remember(path) { mutableStateOf(true) }
+    val disposed = remember(path) { AtomicBoolean(false) }
+    val opening = remember(path) { AtomicBoolean(false) }
     val renderMutex = remember(path) { Mutex() }
-    val error = remember(path) { mutableStateOf<String?>(null) }
-
-    val openFailedMessage = stringResource(Res.string.preview_pdf_open_failed)
+
+    fun open(password: String?) {
+        if (!opening.compareAndSet(false, true)) return
+        result = null
+        scope.launch(Dispatchers.IO) {
+            val opened = openPdfDocument(path, password)
+            // A document opened after navigation must still be closed even if this job was cancelled.
+            withContext(NonCancellable + Dispatchers.Main.immediate) {
+                opening.set(false)
+                if (disposed.get() || !scope.isActive) {
+                    (opened as? PdfOpenResult.Open)?.handle?.close()
+                } else {
+                    wrongPassword = password != null && opened == PdfOpenResult.PasswordRequired
+                    result = opened
+                }
+            }
+        }
+    }
+
     DisposableEffect(path) {
-        try {
-            val descriptor = ParcelFileDescriptor.open(
-                File(path),
-                ParcelFileDescriptor.MODE_READ_ONLY
+        open(null)
+        onDispose {
+            disposed.set(true)
+            runCatching { (result as? PdfOpenResult.Open)?.handle?.close() }
+        }
+    }
+
+    val current = result
+    when (current) {
+        null -> {
+            LoadingState(modifier = modifier)
+            return
+        }
+        PdfOpenResult.Failed -> {
+            ErrorState(message = stringResource(Res.string.preview_pdf_open_failed), modifier = modifier)
+            return
+        }
+        PdfOpenResult.PasswordRequired -> {
+            ErrorState(
+                message = stringResource(Res.string.preview_pdf_password_title),
+                modifier = modifier,
+                onRetry = { showDialog = true }
             )
-            rendererState.value = PdfRenderer(descriptor)
-        } catch (_: Exception) {
-            error.value = openFailedMessage
-        }
-        onDispose {
-            runCatching { rendererState.value?.close() }
-            rendererState.value = null
-        }
-    }
-
-    error.value?.let {
-        ErrorState(message = it, modifier = modifier)
-        return
-    }
-    val renderer = rendererState.value ?: run {
-        LoadingState(modifier = modifier)
-        return
-    }
+            if (showDialog && isActivePage) {
+                PdfPasswordDialog(
+                    wrongPassword = wrongPassword,
+                    onDismiss = { showDialog = false },
+                    onUnlock = { password -> open(password) }
+                )
+            }
+            return
+        }
+        is PdfOpenResult.Open -> Unit
+    }
+    val document = current.handle
 
     Box(
         modifier = modifier
@@ -134,26 +193,17 @@
                 )
             }
             .pointerInput(path) {
-                awaitEachGesture {
-                    awaitFirstDown(requireUnconsumed = false)
-                    do {
-                        val event = awaitPointerEvent()
-                        if (event.changes.any { it.isConsumed }) break
-                        val pinching = event.changes.count { it.pressed } > 1
-                        if (pinching || scale.value > 1f) {
-                            val target = (scale.value * event.calculateZoom()).coerceIn(1f, MAX_SCALE)
-                            val moved = if (target > 1f) {
-                                clampPdfOffset(offset.value + event.calculatePan(), target, viewport)
-                            } else {
-                                Offset.Zero
-                            }
-                            scope.launch {
-                                launch { scale.snapTo(target) }
-                                launch { offset.snapTo(moved) }
-                            }
-                            event.changes.forEach { if (it.positionChanged()) it.consume() }
-                        }
-                    } while (event.changes.any { it.pressed })
+                detectTransformGestures(panZoomLock = true) { _, pan, zoom, _ ->
+                    val target = (scale.value * zoom).coerceIn(1f, MAX_SCALE)
+                    val moved = if (target > 1f) {
+                        clampPdfOffset(offset.value + pan, target, viewport)
+                    } else {
+                        Offset.Zero
+                    }
+                    scope.launch {
+                        launch { scale.snapTo(target) }
+                        launch { offset.snapTo(moved) }
+                    }
                 }
             }
     ) {
@@ -172,9 +222,9 @@
                 .add(top = PreviewTopBarHeight + 8.dp, bottom = 8.dp),
             verticalArrangement = Arrangement.spacedBy(8.dp)
         ) {
-            items(count = renderer.pageCount, key = { it }) { pageIndex ->
+            items(count = document.pageCount, key = { it }) { pageIndex ->
                 PdfPage(
-                    renderer = renderer,
+                    document = document,
                     renderMutex = renderMutex,
                     pageIndex = pageIndex,
                     onJumpToPage = { target ->
@@ -188,25 +238,46 @@
 
 @Composable
 private fun PdfPage(
-    renderer: PdfRenderer,
+    document: PdfDocumentHandle,
     renderMutex: Mutex,
     pageIndex: Int,
     onJumpToPage: (Int) -> Unit
 ) {
     val uriHandler = LocalUriHandler.current
-    val rendered by produceState<RenderedPage?>(initialValue = null, renderer, pageIndex) {
+    val rendered by produceState<RenderedPage?>(initialValue = null, document, pageIndex) {
         value = withContext(Dispatchers.IO) {
             renderMutex.withLock {
                 runCatching {
-                    renderer.openPage(pageIndex).use { page ->
-                        val scale = TARGET_WIDTH.toFloat() / page.width
-                        val bitmap = createBitmap(
-                            TARGET_WIDTH,
-                            (page.height * scale).toInt().coerceAtLeast(1)
-                        )
-                        bitmap.eraseColor(Color.WHITE)
-                        page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
-                        RenderedPage(bitmap, linksOf(page))
+                    document.access {
+                        when (document) {
+                            is PdfDocumentHandle.Platform -> document.renderer.openPage(pageIndex).use { page ->
+                                val scale = TARGET_WIDTH.toFloat() / page.width
+                                val bitmap = createBitmap(TARGET_WIDTH, (page.height * scale).toInt().coerceAtLeast(1))
+                                bitmap.eraseColor(Color.WHITE)
+                                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
+                                RenderedPage(bitmap, linksOf(page))
+                            }
+                            is PdfDocumentHandle.Protected -> document.document.openPage(pageIndex)?.use { page ->
+                                val width = page.getPageWidthPoint().coerceAtLeast(1)
+                                val height = page.getPageHeightPoint().coerceAtLeast(1)
+                                val targetHeight = (height.toFloat() * TARGET_WIDTH / width).toInt().coerceAtLeast(1)
+                                val bitmap = createBitmap(TARGET_WIDTH, targetHeight)
+                                bitmap.eraseColor(Color.WHITE)
+                                page.renderPageBitmap(bitmap, 0, 0, TARGET_WIDTH, targetHeight, renderAnnot = true)
+                                val links = runCatching {
+                                    page.getPageLinks().map { link ->
+                                        val a = page.mapPageCoordsToDevice(0, 0, TARGET_WIDTH, targetHeight, 0,
+                                            link.bounds.left.toDouble(), link.bounds.top.toDouble())
+                                        val b = page.mapPageCoordsToDevice(0, 0, TARGET_WIDTH, targetHeight, 0,
+                                            link.bounds.right.toDouble(), link.bounds.bottom.toDouble())
+                                        RectF(minOf(a.x, b.x).toFloat(), minOf(a.y, b.y).toFloat(),
+                                            maxOf(a.x, b.x).toFloat(), maxOf(a.y, b.y).toFloat())
+                                            .toLink(TARGET_WIDTH.toFloat(), targetHeight.toFloat(), link.uri, link.destPageIdx)
+                                    }
+                                }.getOrDefault(emptyList())
+                                RenderedPage(bitmap, links)
+                            }
+                        }
                     }
                 }.getOrNull()
             }
@@ -258,6 +329,73 @@
     }
 }
 
+@OptIn(ExperimentalMaterial3ExpressiveApi::class)
+@Composable
+private fun PdfPasswordDialog(
+    wrongPassword: Boolean,
+    onDismiss: () -> Unit,
+    onUnlock: (String) -> Unit
+) {
+    // Deliberately not rememberSaveable: never persist the password through saved state.
+    var password by remember { mutableStateOf("") }
+    var visible by remember { mutableStateOf(false) }
+    fun submit() {
+        if (password.isNotEmpty()) {
+            val entered = password
+            password = ""
+            onUnlock(entered)
+        }
+    }
+    AlertDialog(
+        onDismissRequest = { password = ""; onDismiss() },
+        title = { Text(stringResource(Res.string.preview_pdf_password_title)) },
+        text = {
+            Column {
+                Text(
+                    text = stringResource(Res.string.preview_pdf_password_message),
+                    style = MaterialTheme.typography.bodyMedium,
+                    color = MaterialTheme.colorScheme.onSurfaceVariant
+                )
+                Spacer(Modifier.height(16.dp))
+                OutlinedTextField(
+                    value = password,
+                    onValueChange = { password = it },
+                    label = { Text(stringResource(Res.string.preview_pdf_password_label)) },
+                    singleLine = true,
+                    isError = wrongPassword,
+                    supportingText = if (wrongPassword) {
+                        { Text(stringResource(Res.string.preview_pdf_password_wrong)) }
+                    } else null,
+                    visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
+                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
+                    keyboardActions = KeyboardActions(onDone = { submit() }),
+                    trailingIcon = {
+                        IconButton(onClick = { visible = !visible }) {
+                            Icon(
+                                imageVector = if (visible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
+                                contentDescription = stringResource(
+                                    if (visible) Res.string.preview_pdf_hide_password else Res.string.preview_pdf_show_password
+                                )
+                            )
+                        }
+                    },
+                    modifier = Modifier.fillMaxWidth()
+                )
+            }
+        },
+        confirmButton = {
+            Button(onClick = { submit() }, enabled = password.isNotEmpty(), shapes = ButtonDefaults.shapes()) {
+                Text(stringResource(Res.string.preview_pdf_unlock))
+            }
+        },
+        dismissButton = {
+            OutlinedButton(onClick = { password = ""; onDismiss() }, shapes = ButtonDefaults.shapes()) {
+                Text(stringResource(Res.string.common_cancel))
+            }
+        }
+    )
+}
+
 /**
  * The platform only exposes link rectangles from Android 15; older releases render without them
  * rather than ship a parser.
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/preview/PreviewScreen.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/preview/PreviewScreen.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/preview/PreviewScreen.kt
@@ -750,7 +750,7 @@
                 session = playerSession
             )
 
-        is PreviewContent.Pdf -> PdfPreview(path = content.path)
+        is PreviewContent.Pdf -> PdfPreview(path = content.path, isActivePage = isActivePage)
         is PreviewContent.PlainText -> if (soleUrlOf(content.text) != null) {
             val url = normalizeUrl(soleUrlOf(content.text).orEmpty())
             val linkContext = LocalContext.current
@@ -803,22 +803,6 @@
         }
 
         is PreviewContent.Archive -> ArchiveList(content)
-        is PreviewContent.Document -> {
-            val linkContext = LocalContext.current
-            DocumentPreview(
-                content = content.content,
-                contentPadding = previewContentPadding(),
-                onOpenUrl = { url -> openUrl(linkContext, url) },
-                textScale = textScale,
-                modifier = pinchToScale
-            )
-        }
-
-        is PreviewContent.Spreadsheet -> SpreadsheetPreview(
-            sheets = content.sheets,
-            contentPadding = previewContentPadding()
-        )
-
         is PreviewContent.RequiresDownload -> EmptyState(
             icon = Icons.Filled.Download,
             title = stringResource(Res.string.preview_download_view),
@@ -974,7 +958,7 @@
     val icon = if (node.isDirectory) {
         if (row.expanded) Icons.Outlined.FolderOpen else Icons.Outlined.Folder
     } else {
-        iconFor(node.name)
+        iconFor(FileCategory.fromMimeType(MimeTypes.fromFileName(node.name)))
     }
     val chevronRotation by animateFloatAsState(
         targetValue = if (row.expanded) 180f else 0f,
```

</details>

<details><summary><code>android/src/main/java/com/drdisagree/teledrive/presentation/preview/ZoomableImage.kt</code> diff</summary>

```diff
--- fork/android/src/main/java/com/drdisagree/teledrive/presentation/preview/ZoomableImage.kt
+++ zip/android/src/main/java/com/drdisagree/teledrive/presentation/preview/ZoomableImage.kt
@@ -11,7 +11,6 @@
 import androidx.compose.ui.Modifier
 import androidx.compose.ui.platform.LocalContext
 import coil3.request.ImageRequest
-import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.presentation.components.EmptyState
 import com.drdisagree.teledrive.resources.Res
 import com.drdisagree.teledrive.resources.preview_image_undecodable
@@ -46,10 +45,7 @@
     val request = remember(model) {
         ImageRequest.Builder(context)
             .data(model)
-            .listener(onError = { _, result ->
-                SafeLog.w(TAG, "Image decode failed", result.throwable)
-                undecodable = true
-            })
+            .listener(onError = { _, _ -> undecodable = true })
             .build()
     }
 
@@ -64,5 +60,4 @@
     )
 }
 
-private const val TAG = "ZoomableImage"
 private const val MAX_ZOOM = 6f
```

</details>

<details><summary><code>android/src/main/res/values-night-v31/themes.xml</code> diff</summary>

```diff
--- fork/android/src/main/res/values-night-v31/themes.xml
+++ zip/android/src/main/res/values-night-v31/themes.xml
@@ -5,5 +5,6 @@
         <item name="android:windowSplashScreenBackground">@color/window_background</item>
         <item name="android:statusBarColor">@android:color/transparent</item>
         <item name="android:navigationBarColor">@android:color/transparent</item>
+        <item name="android:windowAnimationStyle">@style/TeleDriveWindowAnimations</item>
     </style>
 </resources>
```

</details>

<details><summary><code>android/src/main/res/values-night/themes.xml</code> diff</summary>

```diff
--- fork/android/src/main/res/values-night/themes.xml
+++ zip/android/src/main/res/values-night/themes.xml
@@ -4,5 +4,6 @@
         <item name="android:windowBackground">@color/window_background</item>
         <item name="android:statusBarColor">@android:color/transparent</item>
         <item name="android:navigationBarColor">@android:color/transparent</item>
+        <item name="android:windowAnimationStyle">@style/TeleDriveWindowAnimations</item>
     </style>
 </resources>
```

</details>

<details><summary><code>android/src/main/res/values-v31/themes.xml</code> diff</summary>

```diff
--- fork/android/src/main/res/values-v31/themes.xml
+++ zip/android/src/main/res/values-v31/themes.xml
@@ -5,5 +5,6 @@
         <item name="android:windowSplashScreenBackground">@color/window_background</item>
         <item name="android:statusBarColor">@android:color/transparent</item>
         <item name="android:navigationBarColor">@android:color/transparent</item>
+        <item name="android:windowAnimationStyle">@style/TeleDriveWindowAnimations</item>
     </style>
 </resources>
```

</details>

<details><summary><code>android/src/main/res/values/themes.xml</code> diff</summary>

```diff
--- fork/android/src/main/res/values/themes.xml
+++ zip/android/src/main/res/values/themes.xml
@@ -4,5 +4,6 @@
         <item name="android:windowBackground">@color/window_background</item>
         <item name="android:statusBarColor">@android:color/transparent</item>
         <item name="android:navigationBarColor">@android:color/transparent</item>
+        <item name="android:windowAnimationStyle">@style/TeleDriveWindowAnimations</item>
     </style>
 </resources>
```

</details>

<details><summary><code>android/src/main/res/xml/file_paths.xml</code> diff</summary>

```diff
--- fork/android/src/main/res/xml/file_paths.xml
+++ zip/android/src/main/res/xml/file_paths.xml
@@ -3,6 +3,8 @@
     <cache-path name="cache" path="." />
     <files-path name="imports" path="imports/" />
     <files-path name="notes" path="notes/" />
+    <files-path name="previews" path="previews/" />
+    <files-path name="drive_photos" path="drive-photos/" />
     <external-files-path name="external_files" path="." />
     <external-path name="external" path="." />
 </paths>
```

</details>

<details><summary>deleted file content: <code>android/src/main/java/com/drdisagree/teledrive/core/telegram/ForegroundReconnector.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.telegram

import android.app.Activity
import android.app.Application
import android.os.Bundle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class ForegroundReconnector(
    private val scope: CoroutineScope,
    private val connectionState: () -> TelegramConnectionState,
    private val reconnect: suspend () -> Unit
) : Application.ActivityLifecycleCallbacks {

    private var startedActivities = 0

    fun register(application: Application) {
        application.registerActivityLifecycleCallbacks(this)
    }

    internal fun onStarted() {
        if (startedActivities++ > 0) return
        when (connectionState()) {
            TelegramConnectionState.READY, TelegramConnectionState.UPDATING -> Unit
            else -> scope.launch { reconnect() }
        }
    }

    internal fun onStopped() {
        startedActivities = (startedActivities - 1).coerceAtLeast(0)
    }

    override fun onActivityStarted(activity: Activity) = onStarted()

    override fun onActivityStopped(activity: Activity) = onStopped()

    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) = Unit

    override fun onActivityResumed(activity: Activity) = Unit

    override fun onActivityPaused(activity: Activity) = Unit

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit

    override fun onActivityDestroyed(activity: Activity) = Unit
}

```

</details>

<details><summary>deleted file content: <code>android/src/test/java/com/drdisagree/teledrive/core/telegram/ForegroundReconnectorTest.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.telegram

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runCurrent
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ForegroundReconnectorTest {

    private val scope = TestScope()
    private var state = TelegramConnectionState.CONNECTING
    private var reconnects = 0
    private val reconnector = ForegroundReconnector(scope, { state }) { reconnects++ }

    @Test
    fun `opening the app while still connecting nudges Telegram`() {
        reconnector.onStarted()
        scope.runCurrent()

        assertEquals(1, reconnects)
    }

    @Test
    fun `opening the app while waiting for network nudges Telegram`() {
        state = TelegramConnectionState.WAITING_FOR_NETWORK

        reconnector.onStarted()
        scope.runCurrent()

        assertEquals(1, reconnects)
    }

    @Test
    fun `a connected app is left alone`() {
        state = TelegramConnectionState.READY

        reconnector.onStarted()
        scope.runCurrent()

        assertEquals(0, reconnects)
    }

    @Test
    fun `moving between screens does not nudge again`() {
        reconnector.onStarted()
        reconnector.onStarted()
        reconnector.onStopped()
        scope.runCurrent()

        assertEquals(1, reconnects)
    }

    @Test
    fun `coming back after leaving nudges again`() {
        reconnector.onStarted()
        reconnector.onStopped()
        reconnector.onStarted()
        scope.runCurrent()

        assertEquals(2, reconnects)
    }
}

```

</details>

---

# 5. shared (KMP core)


## shared (KMP core) — only in ZIP (12)

- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/IgnoreDao.kt** (+74 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/entity/DuplicateGroupRow.kt** (+10 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/entity/FolderBackupCount.kt** (+12 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/entity/FolderPendingCount.kt** (+8 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/entity/IgnoredFileEntity.kt** (+36 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/mapper/IgnoreMapper.kt** (+16 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/DuplicateGroup.kt** (+16 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/IgnoredFile.kt** (+51 lines)
- `A` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/IgnoreRepository.kt** (+40 lines)
- `A` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/IgnoreUpgradeMigrationTest.kt** (+44 lines)
- `A` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/ApkIconUploader.kt** (+101 lines)
- `A` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/IgnoreRepositoryImpl.kt** (+159 lines)

## shared (KMP core) — only in FORK (13)

- `D` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/MergedFolders.kt** (-27 lines)
- `D` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/media/ThumbnailSupport.kt** (-25 lines)
- `D` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/AudioArtworkTest.kt** (-100 lines)
- `D` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/EmbeddedPreviewTest.kt** (-79 lines)
- `D` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/DownloadDestinationTest.kt** (-229 lines)
- `D` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/PreviewUploaderTest.kt** (-113 lines)
- `D` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/TestPreviewUploader.kt** (-41 lines)
- `D` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/files/FileCopyFinder.kt** (-14 lines)
- `D` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/AudioArtwork.kt** (-173 lines)
- `D` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/EmbeddedPreview.kt** (-112 lines)
- `D` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PendingPreview.kt** (-14 lines)
- `D` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PreviewUploader.kt** (-140 lines)
- `D` **shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/core/files/FileCopyFinderTest.kt** (-51 lines)

## shared (KMP core) — modified (49)

- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/FileNameUtils.kt** (+0 / -34)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/MimeTypes.kt** (+0 / -13)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/telegram/TelegramClient.kt** (+0 / -8)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FileDao.kt** (+110 / -11)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FolderDao.kt** (+3 / -0)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/DaosModule.kt** (+1 / -0)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/Migrations.kt** (+46 / -0)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/TeleDriveDatabase.kt** (+6 / -2)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/preferences/PreferenceKeys.kt** (+1 / -2)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/repository/SettingsRepositoryImpl.kt** (+3 / -5)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/BackupDecision.kt** (+2 / -1)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/DriveFolder.kt** (+5 / -1)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/UserPreferences.kt** (+2 / -3)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/BackupRepository.kt** (+6 / -0)
- `M` **shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/FileRepository.kt** (+9 / -0)
- `M` **shared/src/desktopMain/kotlin/com/drdisagree/teledrive/core/telegram/DesktopTelegramClient.kt** (+30 / -56)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/StaleLocalCopyTest.kt** (+0 / -4)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/BackupHoldDrainTest.kt** (+8 / -3)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/DownloadCacheCleanupTest.kt** (+8 / -3)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/EncryptedUploadRoundTripTest.kt** (+8 / -4)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/LargeDownloadTest.kt** (+8 / -3)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/SplitReuploadCancelTest.kt** (+8 / -4)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/LegacyDatabase.kt** (+5 / -1)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/ReleaseUpgradeMigrationTest.kt** (+4 / -1)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/BackupScanTest.kt** (+11 / -1)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/FolderMergeSyncTest.kt** (+5 / -3)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/LargeIdListTest.kt** (+1 / -0)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/RepeatSyncTest.kt** (+2 / -41)
- `M` **shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/SyncHarness.kt** (+3 / -4)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/files/DownloadWriter.kt** (+0 / -7)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/TelegramMediaByteSource.kt** (+5 / -29)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/ThumbnailStore.kt** (+2 / -2)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/publish/PublishOutboxDrainer.kt** (+5 / -2)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PartUploader.kt** (+10 / -3)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferEngineModule.kt** (+1 / -1)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferExecutor.kt** (+57 / -96)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/BackupRepositoryImpl.kt** (+93 / -0)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/CacheRepositoryImpl.kt** (+6 / -4)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FileRepositoryImpl.kt** (+134 / -22)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderMerger.kt** (+1 / -4)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMerge.kt** (+2 / -28)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateSynchronizer.kt** (+230 / -4)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/IndexSnapshot.kt** (+40 / -4)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/RepositoryModule.kt** (+2 / -2)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/SyncRepositoryImpl.kt** (+7 / -9)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TransferRepositoryImpl.kt** (+12 / -2)
- `M` **shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TrashRepositoryImpl.kt** (+4 / -16)
- `M` **shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/core/files/FileNameUtilsTest.kt** (+0 / -32)
- `M` **shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMergeTest.kt** (+1 / -48)

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/FileNameUtils.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/FileNameUtils.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/FileNameUtils.kt
@@ -6,26 +6,6 @@
 
     fun sanitize(name: String): String =
         invalidChars.replace(name.trim(), "_").take(255).ifEmpty { "unnamed" }
-
-    fun fitBytes(name: String, maxBytes: Int): String {
-        if (name.encodeToByteArray().size <= maxBytes) return name
-        val ext = extensionOf(name)
-        val suffix = if (ext.isNotEmpty() && ext.length <= MAX_KEPT_EXTENSION) ".$ext" else ""
-        val base = if (suffix.isEmpty()) name else baseNameOf(name)
-        val budget = maxBytes - suffix.encodeToByteArray().size
-        val kept = StringBuilder()
-        var used = 0
-        var index = 0
-        while (index < base.length) {
-            val end = if (base[index].isHighSurrogate() && index + 1 < base.length) index + 2 else index + 1
-            val bytes = base.substring(index, end).encodeToByteArray().size
-            if (used + bytes > budget) break
-            kept.append(base, index, end)
-            used += bytes
-            index = end
-        }
-        return kept.toString() + suffix
-    }
 
     fun extensionOf(name: String): String = name.substringAfterLast('.', "")
 
@@ -43,18 +23,4 @@
             index++
         }
     }
-
-    fun isCopyOf(name: String, desired: String): Boolean {
-        if (name == desired) return true
-        val base = baseNameOf(desired)
-        val ext = extensionOf(desired)
-        val suffix = if (ext.isEmpty()) ")" else ").$ext"
-        if (!name.startsWith("$base (") || !name.endsWith(suffix)) return false
-        val start = base.length + 2
-        val end = name.length - suffix.length
-        if (start >= end) return false
-        return name.substring(start, end).all { it.isDigit() }
-    }
-
-    private const val MAX_KEPT_EXTENSION = 16
 }
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/MimeTypes.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/MimeTypes.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/MimeTypes.kt
@@ -68,19 +68,6 @@
                 mimeType == "application/xml" ||
                 mimeType == "application/yaml"
 
-    private val textExtensions = setOf(
-        "txt", "text", "md", "markdown", "log", "ini", "conf", "cfg", "toml", "env", "properties",
-        "json", "jsonc", "xml", "yaml", "yml", "html", "htm", "css", "scss", "less", "js", "mjs",
-        "cjs", "jsx", "tsx", "dart", "py", "java", "kt", "kts", "swift", "c", "h", "cpp", "hpp",
-        "cc", "cs", "go", "rs", "rb", "php", "sh", "bash", "zsh", "fish", "bat", "cmd", "ps1",
-        "sql", "srt", "vtt", "ass", "gradle", "lua", "r", "tex", "pl", "scala", "groovy", "vue",
-        "svelte", "proto", "graphql", "gql", "dockerfile", "makefile", "cmake", "nfo", "diff", "patch"
-    )
-
-    fun isTextName(fileName: String): Boolean =
-        fileName.substringAfterLast('.', "").lowercase() in textExtensions ||
-                fileName.lowercase() in setOf("dockerfile", "makefile", "license", "readme")
-
     fun isArchive(mimeType: String): Boolean = mimeType in setOf(
         "application/zip",
         "application/x-7z-compressed",
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/telegram/TelegramClient.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/telegram/TelegramClient.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/telegram/TelegramClient.kt
@@ -122,14 +122,6 @@
 
     suspend fun cancelFileDownload(fileId: Int)
 
-    fun claimFile(fileId: Int) = Unit
-
-    fun releaseFile(fileId: Int) = Unit
-
-    fun isFileClaimed(fileId: Int): Boolean = false
-
-    fun fileClaimCount(fileId: Int): Long = 0
-
     suspend fun clearDownloadedFiles()
 
     suspend fun deleteLocalCopy(remoteFileId: String)
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FileDao.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FileDao.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FileDao.kt
@@ -9,8 +9,11 @@
 import androidx.room.RoomRawQuery
 import androidx.room.Update
 import com.drdisagree.teledrive.data.local.entity.AlbumSummary
+import com.drdisagree.teledrive.data.local.entity.DuplicateGroupRow
 import com.drdisagree.teledrive.data.local.entity.FileEntity
 import com.drdisagree.teledrive.data.local.entity.FolderEntity
+import com.drdisagree.teledrive.data.local.entity.FolderBackupCount
+import com.drdisagree.teledrive.data.local.entity.FolderPendingCount
 import com.drdisagree.teledrive.data.local.entity.GalleryDayRow
 import com.drdisagree.teledrive.data.local.entity.GalleryRowEntity
 import com.drdisagree.teledrive.data.local.entity.HomeAggregates
@@ -18,6 +21,26 @@
 import com.drdisagree.teledrive.domain.model.BackupState
 import kotlinx.coroutines.flow.Flow
 
+/**
+ * True for a local-only `files` row that is on the active ignore list. Mirrors
+ * [com.drdisagree.teledrive.domain.model.IgnoredFile.matches]: exact path, the same
+ * storage-relative location, or name and size (never for path-only entries). Such a file never
+ * uploads, so backup counts treat it as done.
+ */
+internal const val IGNORED_LOCAL_ONLY = """(files.localPath IS NOT NULL AND files.messageId IS NULL
+    AND EXISTS (
+        SELECT 1 FROM ignored_files ig
+         WHERE ig.removedAt IS NULL AND ig.chatId IS files.chatId
+           AND (
+               (ig.path IS NOT NULL AND ig.path = files.localPath)
+               OR (ig.relativePath LIKE '%/%'
+                   AND substr(files.localPath, -(length(ig.relativePath) + 1))
+                       = '/' || ig.relativePath)
+               OR (ig.sizeBytes >= 0 AND ig.name = files.name
+                   AND ig.sizeBytes = files.sizeBytes)
+           )
+    ))"""
+
 @Dao
 interface FileDao {
 
@@ -71,6 +94,71 @@
 
     @Query("SELECT * FROM files WHERE pendingPublish = 1 LIMIT :limit")
     suspend fun pendingPublish(limit: Int): List<FileEntity>
+
+    /** Groups of files sharing one content hash, newest wasted space first. */
+    @Query(
+        """SELECT contentHash AS groupKey, MAX(sizeBytes) AS sizeBytes,
+                  COUNT(*) AS count, SUM(sizeBytes) AS totalBytes
+             FROM files
+            WHERE chatId IS :chatId AND trashedAt IS NULL AND contentHash IS NOT NULL
+            GROUP BY contentHash HAVING COUNT(*) > 1
+            ORDER BY totalBytes DESC
+            LIMIT :limit"""
+    )
+    suspend fun duplicateHashGroups(chatId: Long?, limit: Int): List<DuplicateGroupRow>
+
+    /** Same name and size but no hash yet, e.g. freshly indexed copies. */
+    @Query(
+        """SELECT name AS groupKey, MAX(sizeBytes) AS sizeBytes,
+                  COUNT(*) AS count, SUM(sizeBytes) AS totalBytes
+             FROM files
+            WHERE chatId IS :chatId AND trashedAt IS NULL AND contentHash IS NULL
+            GROUP BY name, sizeBytes HAVING COUNT(*) > 1
+            ORDER BY totalBytes DESC
+            LIMIT :limit"""
+    )
+    suspend fun duplicateNameSizeGroups(chatId: Long?, limit: Int): List<DuplicateGroupRow>
+
+    @Query(
+        """SELECT * FROM files
+            WHERE chatId IS :chatId AND trashedAt IS NULL AND contentHash = :hash
+            ORDER BY addedAt ASC"""
+    )
+    suspend fun byContentHash(hash: String, chatId: Long?): List<FileEntity>
+
+    @Query(
+        """SELECT * FROM files
+            WHERE chatId IS :chatId AND trashedAt IS NULL AND contentHash IS NULL
+              AND name = :name AND sizeBytes = :sizeBytes
+            ORDER BY addedAt ASC"""
+    )
+    suspend fun byNameAndSize(name: String, sizeBytes: Long, chatId: Long?): List<FileEntity>
+
+    /** Direct (not subtree) count of files waiting for upload, per folder. */
+    @Query(
+        """SELECT folderId AS folderId, COUNT(*) AS count FROM files
+            WHERE chatId IS :chatId AND trashedAt IS NULL
+              AND backupState != 'BACKED_UP' AND folderId IS NOT NULL
+            GROUP BY folderId"""
+    )
+    fun observePendingByFolder(chatId: Long?): Flow<List<FolderPendingCount>>
+
+    /**
+     * Direct (not subtree) totals per folder. A file counts as uploaded when its state says so
+     * or when its message already exists in the channel, matching [setBackupStateIfLocalOnly]
+     * which never downgrades a row that has a channel copy.
+     */
+    @Query(
+        """SELECT folderId AS folderId,
+                  COUNT(*) AS total,
+                  COALESCE(SUM(CASE WHEN backupState != 'BACKED_UP' AND messageId IS NULL
+                                         AND NOT """ + IGNORED_LOCAL_ONLY + """
+                                    THEN 1 ELSE 0 END), 0) AS pending
+             FROM files
+            WHERE chatId IS :chatId AND trashedAt IS NULL AND folderId IS NOT NULL
+            GROUP BY folderId"""
+    )
+    fun observeBackupCountsByFolder(chatId: Long?): Flow<List<FolderBackupCount>>
 
     @Query("SELECT * FROM files WHERE id = :id")
     suspend fun byId(id: String): FileEntity?
@@ -183,7 +271,8 @@
                   COALESCE(SUM(CASE WHEN backupState = 'FAILED' THEN 1 END), 0) AS failed,
                   COALESCE(SUM(
                       CASE WHEN localPath IS NOT NULL AND messageId IS NULL
-                                AND backupState IN ('NONE', 'FAILED') THEN 1 END
+                                AND backupState IN ('NONE', 'FAILED')
+                                AND NOT """ + IGNORED_LOCAL_ONLY + """ THEN 1 END
                   ), 0) AS localOnly,
                   COALESCE(SUM(
                       CASE WHEN localPath IS NOT NULL
@@ -257,15 +346,6 @@
 
     @Query("UPDATE files SET contentHash = :contentHash WHERE id = :id")
     suspend fun setContentHash(id: String, contentHash: String)
-
-    @Query("UPDATE files SET iconFileId = :iconFileId WHERE id = :id")
-    suspend fun setIconFileId(id: String, iconFileId: String?)
-
-    @Query("UPDATE files SET remoteFileId = :remoteFileId WHERE id = :id")
-    suspend fun setRemoteFileId(id: String, remoteFileId: String)
-
-    @Query("SELECT iconFileId FROM files WHERE iconFileId IN (:iconFileIds)")
-    suspend fun iconReferences(iconFileIds: List<String>): List<String>
 
     @Query("UPDATE files SET isAvailableOffline = :available WHERE id IN (:ids)")
     suspend fun setAvailableOffline(ids: List<String>, available: Boolean)
@@ -329,8 +409,26 @@
              AND id NOT IN (
                  SELECT fileId FROM transfers
                   WHERE fileId IS NOT NULL AND state != 'CANCELLED'
+             )
+             AND NOT EXISTS (
+                 SELECT 1 FROM ignored_files ig
+                  WHERE ig.removedAt IS NULL
+                    AND (ig.chatId IS NULL OR ig.chatId = files.chatId)
+                    AND (
+                        (ig.path IS NOT NULL AND ig.path = files.localPath)
+                        OR (ig.relativePath LIKE '%/%' AND files.localPath IS NOT NULL
+                            AND substr(files.localPath, -(length(ig.relativePath) + 1))
+                                = '/' || ig.relativePath)
+                        OR (ig.sizeBytes >= 0 AND ig.name = files.name
+                            AND ig.sizeBytes = files.sizeBytes)
+                    )
              )"""
     )
+    /**
+     * Drops local-only rows whose backup upload was cancelled, so a cancelled scan leaves no
+     * clutter. Ignored files are kept: ignoring cancels their queued upload, and they must stay
+     * visible in their folder with the yellow "ignored" marker.
+     */
     suspend fun deleteCancelledBackupEntries(): Int
 
     @Query(
@@ -498,7 +596,8 @@
              AND localPath IS NOT NULL
              AND messageId IS NULL
              AND backupState IN ('NONE', 'FAILED')
-             AND chatId IS :chatId"""
+             AND chatId IS :chatId
+             AND NOT """ + IGNORED_LOCAL_ONLY
     )
     suspend fun localOnlyFileIds(chatId: Long?): List<String>
 
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FolderDao.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FolderDao.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/dao/FolderDao.kt
@@ -44,6 +44,9 @@
     @Query("SELECT * FROM folders WHERE id = :id")
     fun observeById(id: String): Flow<FolderEntity?>
 
+    @Query("SELECT * FROM folders WHERE chatId IS :chatId AND trashedAt IS NULL")
+    fun observeAllFolders(chatId: Long?): Flow<List<FolderEntity>>
+
     @Query(
         """SELECT folders.*,
                   (SELECT COUNT(*) FROM files
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/DaosModule.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/DaosModule.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/DaosModule.kt
@@ -15,4 +15,5 @@
     single { get<TeleDriveDatabase>().filePartDao() }
     single { get<TeleDriveDatabase>().proxyDao() }
     single { get<TeleDriveDatabase>().folderTombstoneDao() }
+    single { get<TeleDriveDatabase>().ignoreDao() }
 }
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/Migrations.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/Migrations.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/Migrations.kt
@@ -254,6 +254,52 @@
     }
 }
 
+/**
+ * The ignore list becomes a synced, mergeable index: each entry keeps its storage-relative path so
+ * another phone matches it, removals stay as tombstones so a stale copy elsewhere cannot bring them
+ * back, and a pending flag tells the publisher the cloud copy is behind. Existing entries are
+ * marked pending so the first launch after the update pushes them to Telegram.
+ */
+val MIGRATION_20_21 = object : Migration(20, 21) {
+    override fun migrate(connection: SQLiteConnection) {
+        connection.execSQL("ALTER TABLE `ignored_files` ADD COLUMN `relativePath` TEXT")
+        connection.execSQL(
+            "ALTER TABLE `ignored_files` ADD COLUMN `updatedAt` INTEGER NOT NULL DEFAULT 0"
+        )
+        connection.execSQL("ALTER TABLE `ignored_files` ADD COLUMN `removedAt` INTEGER")
+        connection.execSQL(
+            "ALTER TABLE `ignored_files` ADD COLUMN `pendingPublish` INTEGER NOT NULL DEFAULT 0"
+        )
+        connection.execSQL(
+            "UPDATE `ignored_files` SET `updatedAt` = `createdAt`, `pendingPublish` = 1"
+        )
+    }
+}
+
+val MIGRATION_19_20 = object : Migration(19, 20) {
+    override fun migrate(connection: SQLiteConnection) {
+        connection.execSQL(
+            """CREATE TABLE IF NOT EXISTS ignored_files (
+                   id TEXT NOT NULL PRIMARY KEY,
+                   chatId INTEGER,
+                   path TEXT,
+                   name TEXT NOT NULL,
+                   sizeBytes INTEGER NOT NULL,
+                   contentHash TEXT,
+                   createdAt INTEGER NOT NULL
+               )"""
+        )
+        connection.execSQL(
+            "CREATE INDEX IF NOT EXISTS index_ignored_files_chatId " +
+                    "ON ignored_files(chatId)"
+        )
+        connection.execSQL(
+            "CREATE INDEX IF NOT EXISTS index_ignored_files_name_sizeBytes " +
+                    "ON ignored_files(name, sizeBytes)"
+        )
+    }
+}
+
 /** Rows start clean: the captions and folder document already describe what is in Telegram. */
 val MIGRATION_4_5 = object : Migration(4, 5) {
     override fun migrate(connection: SQLiteConnection) {
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/TeleDriveDatabase.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/TeleDriveDatabase.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/database/TeleDriveDatabase.kt
@@ -11,6 +11,7 @@
 import com.drdisagree.teledrive.data.local.dao.ProxyDao
 import com.drdisagree.teledrive.data.local.dao.FolderDao
 import com.drdisagree.teledrive.data.local.dao.FolderTombstoneDao
+import com.drdisagree.teledrive.data.local.dao.IgnoreDao
 import com.drdisagree.teledrive.data.local.dao.PendingDeleteDao
 import com.drdisagree.teledrive.data.local.dao.StorageChannelDao
 import com.drdisagree.teledrive.data.local.dao.ThumbnailDao
@@ -24,6 +25,7 @@
 import com.drdisagree.teledrive.data.local.entity.ProxyEntity
 import com.drdisagree.teledrive.data.local.entity.FolderEntity
 import com.drdisagree.teledrive.data.local.entity.FolderTombstoneEntity
+import com.drdisagree.teledrive.data.local.entity.IgnoredFileEntity
 import com.drdisagree.teledrive.data.local.entity.PendingDeleteEntity
 import com.drdisagree.teledrive.data.local.entity.StorageChannelEntity
 import com.drdisagree.teledrive.data.local.entity.ThumbnailEntity
@@ -43,9 +45,10 @@
         PendingDeleteEntity::class,
         FilePartEntity::class,
         ProxyEntity::class,
-        FolderTombstoneEntity::class
+        FolderTombstoneEntity::class,
+        IgnoredFileEntity::class
     ],
-    version = 19,
+    version = 21,
     exportSchema = true
 )
 @ConstructedBy(TeleDriveDatabaseConstructor::class)
@@ -62,6 +65,7 @@
     abstract fun filePartDao(): FilePartDao
     abstract fun proxyDao(): ProxyDao
     abstract fun folderTombstoneDao(): FolderTombstoneDao
+    abstract fun ignoreDao(): IgnoreDao
 
     companion object {
         const val NAME = "teledrive.db"
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/preferences/PreferenceKeys.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/preferences/PreferenceKeys.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/local/preferences/PreferenceKeys.kt
@@ -19,7 +19,6 @@
     val BACKUP_FOLDERS = stringSetPreferencesKey("backup_folders")
     val BACKUP_WIFI_ONLY = booleanPreferencesKey("backup_wifi_only")
     val DOWNLOAD_DIRECTORY = stringPreferencesKey("download_directory")
-    val KEEP_FOLDER_STRUCTURE = booleanPreferencesKey("keep_folder_structure")
     val BACKUP_CHARGING_ONLY = booleanPreferencesKey("backup_charging_only")
     val BACKUP_INTERVAL_HOURS = intPreferencesKey("backup_interval_hours")
     val BACKUP_MAX_FILE_SIZE_MB = intPreferencesKey("backup_max_file_size_mb")
@@ -42,7 +41,6 @@
     val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
     val THEME_COLOR = stringPreferencesKey("theme_color")
     val THEME_STYLE = stringPreferencesKey("theme_style")
-    val PURE_BLACK = booleanPreferencesKey("pure_black")
     val LIQUID_GLASS = booleanPreferencesKey("liquid_glass")
     val LIQUID_GLASS_BATTERY_SAVER = booleanPreferencesKey("liquid_glass_battery_saver")
     val VIEW_MODE = stringPreferencesKey("view_mode")
@@ -55,6 +53,7 @@
     val SHOW_ARCHIVED_FILES = booleanPreferencesKey("show_archived_files")
     val SHOW_RECENT_FILES = booleanPreferencesKey("show_recent_files")
     val LINK_PREVIEWS = booleanPreferencesKey("link_previews")
+    val IN_APP_UPDATES_ENABLED = booleanPreferencesKey("in_app_updates_enabled")
     val UPDATE_CHECK_ENABLED = booleanPreferencesKey("update_check_enabled")
     val LAST_UPDATE_CHECK_AT = longPreferencesKey("last_update_check_at")
     val NOTIFIED_UPDATE_VERSION = stringPreferencesKey("notified_update_version")
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/repository/SettingsRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/repository/SettingsRepositoryImpl.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/data/repository/SettingsRepositoryImpl.kt
@@ -81,8 +81,6 @@
             backupFolders = this[PreferenceKeys.BACKUP_FOLDERS] ?: defaults.backupFolders,
             backupWifiOnly = this[PreferenceKeys.BACKUP_WIFI_ONLY] ?: defaults.backupWifiOnly,
             downloadDirectory = this[PreferenceKeys.DOWNLOAD_DIRECTORY],
-            keepFolderStructure = this[PreferenceKeys.KEEP_FOLDER_STRUCTURE]
-                ?: defaults.keepFolderStructure,
             backupChargingOnly = this[PreferenceKeys.BACKUP_CHARGING_ONLY]
                 ?: defaults.backupChargingOnly,
             backupIntervalHours = this[PreferenceKeys.BACKUP_INTERVAL_HOURS]
@@ -113,7 +111,6 @@
                 ?.let { runCatching { enumValueOf<ThemeColor>(it) }.getOrNull() }
                 ?: ThemeColor.BLUE.takeIf { this[PreferenceKeys.DYNAMIC_COLOR] == false },
             themeStyle = enumOrDefault(this[PreferenceKeys.THEME_STYLE], defaults.themeStyle),
-            pureBlack = this[PreferenceKeys.PURE_BLACK] ?: defaults.pureBlack,
             liquidGlass = this[PreferenceKeys.LIQUID_GLASS] ?: defaults.liquidGlass,
             liquidGlassBatterySaver = this[PreferenceKeys.LIQUID_GLASS_BATTERY_SAVER]
                 ?: defaults.liquidGlassBatterySaver,
@@ -136,6 +133,8 @@
                 ?: defaults.showArchivedFiles,
             showRecentFiles = this[PreferenceKeys.SHOW_RECENT_FILES] ?: defaults.showRecentFiles,
             linkPreviews = this[PreferenceKeys.LINK_PREVIEWS] ?: defaults.linkPreviews,
+            inAppUpdatesEnabled = this[PreferenceKeys.IN_APP_UPDATES_ENABLED]
+                ?: defaults.inAppUpdatesEnabled,
             updateCheckEnabled = this[PreferenceKeys.UPDATE_CHECK_ENABLED]
                 ?: defaults.updateCheckEnabled,
             lastUpdateCheckAt = this[PreferenceKeys.LAST_UPDATE_CHECK_AT]
@@ -194,7 +193,6 @@
         this[PreferenceKeys.BACKUP_WIFI_ONLY] = prefs.backupWifiOnly
         prefs.downloadDirectory?.let { this[PreferenceKeys.DOWNLOAD_DIRECTORY] = it }
             ?: remove(PreferenceKeys.DOWNLOAD_DIRECTORY)
-        this[PreferenceKeys.KEEP_FOLDER_STRUCTURE] = prefs.keepFolderStructure
         this[PreferenceKeys.BACKUP_CHARGING_ONLY] = prefs.backupChargingOnly
         this[PreferenceKeys.BACKUP_INTERVAL_HOURS] = prefs.backupIntervalHours
         this[PreferenceKeys.BACKUP_MAX_FILE_SIZE_MB] = prefs.backupMaxFileSizeMb
@@ -219,7 +217,6 @@
         }
         remove(PreferenceKeys.DYNAMIC_COLOR)
         this[PreferenceKeys.THEME_STYLE] = prefs.themeStyle.name
-        this[PreferenceKeys.PURE_BLACK] = prefs.pureBlack
         this[PreferenceKeys.LIQUID_GLASS] = prefs.liquidGlass
         this[PreferenceKeys.LIQUID_GLASS_BATTERY_SAVER] = prefs.liquidGlassBatterySaver
         this[PreferenceKeys.VIEW_MODE] = prefs.viewMode.name
@@ -232,6 +229,7 @@
         this[PreferenceKeys.SHOW_ARCHIVED_FILES] = prefs.showArchivedFiles
         this[PreferenceKeys.SHOW_RECENT_FILES] = prefs.showRecentFiles
         this[PreferenceKeys.LINK_PREVIEWS] = prefs.linkPreviews
+        this[PreferenceKeys.IN_APP_UPDATES_ENABLED] = prefs.inAppUpdatesEnabled
         this[PreferenceKeys.UPDATE_CHECK_ENABLED] = prefs.updateCheckEnabled
         this[PreferenceKeys.LAST_UPDATE_CHECK_AT] = prefs.lastUpdateCheckAt
         this[PreferenceKeys.NOTIFIED_UPDATE_VERSION] = prefs.notifiedUpdateVersion
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/BackupDecision.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/BackupDecision.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/BackupDecision.kt
@@ -5,5 +5,6 @@
     SKIP_UNCHANGED,
     SKIP_EXCLUDED,
     SKIP_TOO_LARGE,
-    SKIP_DUPLICATE
+    SKIP_DUPLICATE,
+    SKIP_IGNORED
 }
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/DriveFolder.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/DriveFolder.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/DriveFolder.kt
@@ -12,7 +12,11 @@
     val createdAt: Long,
     val modifiedAt: Long,
     val fileCount: Int = 0,
-    val folderCount: Int = 0
+    val folderCount: Int = 0,
+    /** Files anywhere under this folder (subfolders included) still missing from the channel. */
+    val notBackedUpCount: Int = 0,
+    /** Live files anywhere under this folder, subfolders included. */
+    val subtreeFileCount: Int = 0
 ) {
     val isTrashed: Boolean get() = trashedAt != null
 }
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/UserPreferences.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/UserPreferences.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/model/UserPreferences.kt
@@ -10,7 +10,6 @@
     val backupFolders: Set<String> = emptySet(),
     val backupWifiOnly: Boolean = false,
     val downloadDirectory: String? = null,
-    val keepFolderStructure: Boolean = true,
     val backupChargingOnly: Boolean = false,
     val backupIntervalHours: Int = 24,
     val backupMaxFileSizeMb: Int = 0,
@@ -32,7 +31,6 @@
     val launcherIcon: LauncherIcon = LauncherIcon.CLASSIC,
     val themeColor: ThemeColor? = null,
     val themeStyle: ThemeStyle = ThemeStyle.VIBRANT,
-    val pureBlack: Boolean = false,
     val liquidGlass: Boolean = false,
     val liquidGlassBatterySaver: Boolean = true,
     val viewMode: ViewMode = ViewMode.GRID,
@@ -65,7 +63,8 @@
     val allowMeteredTransfers: Boolean = true,
     val debugLogging: Boolean = false,
 
-    val updateCheckEnabled: Boolean = true,
+    val inAppUpdatesEnabled: Boolean = false,
+    val updateCheckEnabled: Boolean = false,
     val lastUpdateCheckAt: Long = 0L,
     val notifiedUpdateVersion: String = "",
     val skippedUpdateVersion: String = "",
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/BackupRepository.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/BackupRepository.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/BackupRepository.kt
@@ -14,6 +14,12 @@
     /** Returns the session id, or null when there is nothing to back up. */
     suspend fun startBackup(trigger: BackupTrigger): AppResult<String?>
 
+    /**
+     * Puts ignored files that are still on the device back into their folders (they stay ignored
+     * and never upload). Older builds dropped them from the index when they were ignored.
+     */
+    suspend fun restoreIgnoredFiles()
+
     suspend fun pauseBackup(sessionId: String)
 
     suspend fun resumeBackup(sessionId: String)
```

</details>

<details><summary><code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/FileRepository.kt</code> diff</summary>

```diff
--- fork/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/FileRepository.kt
+++ zip/shared/src/commonMain/kotlin/com/drdisagree/teledrive/domain/repository/FileRepository.kt
@@ -5,6 +5,7 @@
 import com.drdisagree.teledrive.core.files.LocalCleanup
 import com.drdisagree.teledrive.domain.model.DriveFile
 import com.drdisagree.teledrive.domain.model.DriveFolder
+import com.drdisagree.teledrive.domain.model.DuplicateGroup
 import com.drdisagree.teledrive.domain.model.FileQuerySpec
 import com.drdisagree.teledrive.domain.model.FileSortField
 import com.drdisagree.teledrive.domain.model.GalleryDay
@@ -117,6 +118,14 @@
 
     suspend fun filesByIds(ids: List<String>): List<DriveFile>
 
+    /** Copies of the same content, biggest wasted space first. */
+    suspend fun duplicateGroups(limit: Int = DUPLICATE_GROUP_LIMIT): List<DuplicateGroup>
+
+    companion object {
+        /** Duplicate groups are capped so one huge photo library cannot flood the screen. */
+        const val DUPLICATE_GROUP_LIMIT = 200
+    }
+
     /** So a copy deleted outside the app stops looking downloaded. */
     suspend fun reconcileLocalCopies(ids: List<String>)
 
```

</details>

<details><summary><code>shared/src/desktopMain/kotlin/com/drdisagree/teledrive/core/telegram/DesktopTelegramClient.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopMain/kotlin/com/drdisagree/teledrive/core/telegram/DesktopTelegramClient.kt
+++ zip/shared/src/desktopMain/kotlin/com/drdisagree/teledrive/core/telegram/DesktopTelegramClient.kt
@@ -13,7 +13,6 @@
 import it.tdlight.jni.TdApi
 import java.io.File
 import java.util.Locale
-import java.util.concurrent.ConcurrentHashMap
 import kotlin.coroutines.resume
 import kotlin.coroutines.resumeWithException
 import kotlin.io.encoding.Base64
@@ -95,8 +94,6 @@
         onBufferOverflow = BufferOverflow.DROP_OLDEST
     )
     private val ownWrites = OwnWrites()
-    private val activeClaims = ConcurrentHashMap<Int, Int>()
-    private val claimCounts = ConcurrentHashMap<Int, Long>()
 
     override suspend fun start(credentials: TelegramCredentials) {
         clientMutex.withLock {
@@ -1028,54 +1025,44 @@
             val file: TdApi.File = remoteFile(remoteFileId)
             val fileId = file.id
             downloadedFileId.complete(fileId)
-            claimFile(fileId)
-            try {
-                file.readyPath()?.let { path ->
-                    trySend(TelegramDownloadEvent.Completed(path, file.size))
+
+            file.readyPath()?.let { path ->
+                trySend(TelegramDownloadEvent.Completed(path, file.size))
+                close()
+            }
+
+            if (!isClosedForSend) {
+                if (file.local?.isDownloadingCompleted == true) {
+                    send<TdApi.Ok>(TdApi.DeleteFile(fileId))
+                }
+                val started: TdApi.File =
+                    send(TdApi.DownloadFile(fileId, DOWNLOAD_PRIORITY, 0, 0, false))
+                started.readyPath()?.let { path ->
+                    trySend(TelegramDownloadEvent.Completed(path, started.size))
                     close()
                 }
-
-                if (!isClosedForSend) {
-                    if (file.local?.isDownloadingCompleted == true) {
-                        send<TdApi.Ok>(TdApi.DeleteFile(fileId))
-                    }
-                    val started: TdApi.File =
-                        send(TdApi.DownloadFile(fileId, DOWNLOAD_PRIORITY, 0, 0, false))
-                    started.readyPath()?.let { path ->
-                        trySend(TelegramDownloadEvent.Completed(path, started.size))
-                        close()
-                    }
-                }
-
-                val resumer = launch {
-                    while (true) {
-                        delay(DOWNLOAD_RESUME_INTERVAL_MS)
-                        val current = runCatching {
-                            send<TdApi.File>(TdApi.GetFile(fileId))
-                        }.getOrNull() ?: continue
-                        if (current.local?.isDownloadingCompleted == true) break
-                        if (current.local?.isDownloadingActive != true) {
-                            SafeLog.w(
-                                TAG,
-                                "Download of file $fileId stalled at " +
-                                        "${current.local?.downloadedSize ?: 0} of ${current.size}, restarting"
+            }
+
+            val resumer = launch {
+                while (true) {
+                    delay(DOWNLOAD_RESUME_INTERVAL_MS)
+                    val current = runCatching { send<TdApi.File>(TdApi.GetFile(fileId)) }.getOrNull()
+                        ?: continue
+                    if (current.local?.isDownloadingCompleted == true) break
+                    if (current.local?.isDownloadingActive != true) {
+                        runCatching {
+                            send<TdApi.File>(
+                                TdApi.DownloadFile(fileId, DOWNLOAD_PRIORITY, 0, 0, false)
                             )
-                            runCatching {
-                                send<TdApi.File>(
-                                    TdApi.DownloadFile(fileId, DOWNLOAD_PRIORITY, 0, 0, false)
-                                )
-                            }.onFailure { SafeLog.w(TAG, "Download restart of file $fileId failed", it) }
                         }
                     }
                 }
-
-                awaitClose {
-                    resumer.cancel()
-                    job.cancel()
-                    client?.send(TdApi.CancelDownloadFile(fileId, true)) { }
-                }
-            } finally {
-                releaseFile(fileId)
+            }
+
+            awaitClose {
+                resumer.cancel()
+                job.cancel()
+                client?.send(TdApi.CancelDownloadFile(fileId, true)) { }
             }
         }.buffer(capacity = 64)
 
@@ -1122,19 +1109,6 @@
     override suspend fun cancelFileDownload(fileId: Int) {
         send(TdApi.CancelDownloadFile(fileId, false))
     }
-
-    override fun claimFile(fileId: Int) {
-        activeClaims.merge(fileId, 1, Int::plus)
-        claimCounts.merge(fileId, 1L, Long::plus)
-    }
-
-    override fun releaseFile(fileId: Int) {
-        activeClaims.computeIfPresent(fileId) { _, count -> (count - 1).takeIf { it > 0 } }
-    }
-
-    override fun isFileClaimed(fileId: Int): Boolean = activeClaims.containsKey(fileId)
-
-    override fun fileClaimCount(fileId: Int): Long = claimCounts[fileId] ?: 0
 
     override suspend fun clearDownloadedFiles() {
         if (client == null) {
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/StaleLocalCopyTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/StaleLocalCopyTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/StaleLocalCopyTest.kt
@@ -43,10 +43,6 @@
         override fun fileUpdates(fileId: Int): Flow<TelegramFileInfo> = emptyFlow()
 
         override suspend fun cancelFileDownload(fileId: Int) = Unit
-
-        override fun claimFile(fileId: Int) = Unit
-
-        override fun releaseFile(fileId: Int) = Unit
     }
 
     @Test
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/BackupHoldDrainTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/BackupHoldDrainTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/BackupHoldDrainTest.kt
@@ -25,6 +25,7 @@
 import org.junit.Assert.assertFalse
 import org.junit.Assert.assertTrue
 import org.junit.Test
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 
 class BackupHoldDrainTest {
 
@@ -153,14 +154,18 @@
             filePartDao = database.filePartDao(),
             partUploader = PartUploader(
                 unused(), unused(), database.filePartDao(), codec, StreamCrypto(), unused(),
-                unused(), unused<DispatcherProvider>()
+                unused(), unused<DispatcherProvider>(),
+                ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused())
             ),
             partDownloader = PartDownloader(
                 unused(), database.filePartDao(), StreamCrypto(), unused(), unused()
             ),
-            previewUploader = testPreviewUploader(database),
+            apkIconUploader = ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused()),
             localCopyDeleter = unused(),
-            uploadVerifier = UploadVerifier(unused(), StreamCrypto(), unused())
+            uploadVerifier = UploadVerifier(unused(), StreamCrypto(), unused()),
+            ignoreRepository = object : IgnoreRepository by unused() {
+                override suspend fun isIgnored(path: String?, name: String, sizeBytes: Long) = false
+            }
         )
         return TransferQueueDrainer(
             transferDao = transfers,
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/DownloadCacheCleanupTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/DownloadCacheCleanupTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/DownloadCacheCleanupTest.kt
@@ -31,6 +31,7 @@
 import org.junit.Assert.assertEquals
 import org.junit.Assert.assertTrue
 import org.junit.Test
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 
 class DownloadCacheCleanupTest {
 
@@ -169,14 +170,18 @@
             filePartDao = database.filePartDao(),
             partUploader = PartUploader(
                 unused(), unused(), database.filePartDao(), codec, StreamCrypto(), unused(),
-                unused(), unused<DispatcherProvider>()
+                unused(), unused<DispatcherProvider>(),
+                ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused())
             ),
             partDownloader = PartDownloader(
                 telegram, database.filePartDao(), StreamCrypto(), unused(), dispatchers
             ),
-            previewUploader = testPreviewUploader(database),
+            apkIconUploader = ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused()),
             localCopyDeleter = unused(),
-            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), unused())
+            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), unused()),
+            ignoreRepository = object : IgnoreRepository by unused() {
+                override suspend fun isIgnored(path: String?, name: String, sizeBytes: Long) = false
+            }
         )
     }
 }
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/EncryptedUploadRoundTripTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/EncryptedUploadRoundTripTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/EncryptedUploadRoundTripTest.kt
@@ -43,6 +43,7 @@
 import org.junit.Assert.assertNull
 import org.junit.Assert.assertTrue
 import org.junit.Test
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 
 class EncryptedUploadRoundTripTest {
 
@@ -235,7 +236,6 @@
         val thumbnails = object : ThumbnailStore {
             override suspend fun thumbnailBytes(fileId: String): ByteArray? = null
             override suspend fun uploadThumbnailFile(fileId: String): File? = null
-            override suspend fun telegramThumbnailFile(fileId: String): File? = null
             override suspend fun storeFromDecrypted(fileId: String, plain: File) = Unit
             override suspend fun storeFromStream(
                 fileId: String,
@@ -275,6 +275,7 @@
             override val io = Dispatchers.IO
             override val default = Dispatchers.Default
         }
+        val icons = ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused())
         return TransferExecutor(
             messages = namedErrorMessages(),
             storagePaths = paths,
@@ -297,14 +298,17 @@
             filePartDao = database.filePartDao(),
             partUploader = PartUploader(
                 paths, telegram, database.filePartDao(), codec, StreamCrypto(), keys,
-                thumbnails, dispatchers
+                thumbnails, dispatchers, icons
             ),
             partDownloader = PartDownloader(
                 telegram, database.filePartDao(), StreamCrypto(), keys, dispatchers
             ),
-            previewUploader = testPreviewUploader(database, telegram, thumbnails),
+            apkIconUploader = icons,
             localCopyDeleter = unused(),
-            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), keys)
+            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), keys),
+            ignoreRepository = object : IgnoreRepository by unused() {
+                override suspend fun isIgnored(path: String?, name: String, sizeBytes: Long) = false
+            }
         )
     }
 }
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/LargeDownloadTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/LargeDownloadTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/LargeDownloadTest.kt
@@ -36,6 +36,7 @@
 import org.junit.Assert.assertNull
 import org.junit.Assert.assertTrue
 import org.junit.Test
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 
 class LargeDownloadTest {
 
@@ -226,14 +227,18 @@
             filePartDao = database.filePartDao(),
             partUploader = PartUploader(
                 unused(), unused(), database.filePartDao(), codec, StreamCrypto(), unused(),
-                unused(), unused<DispatcherProvider>()
+                unused(), unused<DispatcherProvider>(),
+                ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused())
             ),
             partDownloader = PartDownloader(
                 telegram, database.filePartDao(), StreamCrypto(), unused(), dispatchers
             ),
-            previewUploader = testPreviewUploader(database),
+            apkIconUploader = ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused()),
             localCopyDeleter = unused(),
-            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), unused())
+            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), unused()),
+            ignoreRepository = object : IgnoreRepository by unused() {
+                override suspend fun isIgnored(path: String?, name: String, sizeBytes: Long) = false
+            }
         )
     }
 }
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/SplitReuploadCancelTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/SplitReuploadCancelTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/SplitReuploadCancelTest.kt
@@ -28,6 +28,7 @@
 import org.junit.Assert.assertEquals
 import org.junit.Assert.assertTrue
 import org.junit.Test
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 
 class SplitReuploadCancelTest {
 
@@ -135,7 +136,6 @@
         val thumbnails = object : ThumbnailStore {
             override suspend fun thumbnailBytes(fileId: String): ByteArray? = null
             override suspend fun uploadThumbnailFile(fileId: String): File? = null
-            override suspend fun telegramThumbnailFile(fileId: String): File? = null
             override suspend fun storeFromDecrypted(fileId: String, plain: File) = Unit
             override suspend fun storeFromStream(
                 fileId: String,
@@ -152,6 +152,7 @@
             override val io = Dispatchers.IO
             override val default = Dispatchers.Default
         }
+        val icons = ApkIconUploader(unused(), unused(), StreamCrypto(), unused(), unused())
         return TransferExecutor(
             messages = namedErrorMessages(),
             storagePaths = paths,
@@ -174,14 +175,17 @@
             filePartDao = database.filePartDao(),
             partUploader = PartUploader(
                 paths, telegram, database.filePartDao(), codec, StreamCrypto(), unused(),
-                thumbnails, dispatchers
+                thumbnails, dispatchers, icons
             ),
             partDownloader = PartDownloader(
                 telegram, database.filePartDao(), StreamCrypto(), unused(), dispatchers
             ),
-            previewUploader = testPreviewUploader(database, telegram, thumbnails),
+            apkIconUploader = icons,
             localCopyDeleter = unused(),
-            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), unused())
+            uploadVerifier = UploadVerifier(telegram, StreamCrypto(), unused()),
+            ignoreRepository = object : IgnoreRepository by unused() {
+                override suspend fun isIgnored(path: String?, name: String, sizeBytes: Long) = false
+            }
         )
     }
 }
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/LegacyDatabase.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/LegacyDatabase.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/LegacyDatabase.kt
@@ -11,6 +11,8 @@
 import com.drdisagree.teledrive.data.local.database.MIGRATION_16_17
 import com.drdisagree.teledrive.data.local.database.MIGRATION_17_18
 import com.drdisagree.teledrive.data.local.database.MIGRATION_18_19
+import com.drdisagree.teledrive.data.local.database.MIGRATION_19_20
+import com.drdisagree.teledrive.data.local.database.MIGRATION_20_21
 import com.drdisagree.teledrive.data.local.database.TeleDriveDatabase
 import java.io.File
 import kotlinx.coroutines.Dispatchers
@@ -55,7 +57,9 @@
             MIGRATION_15_16,
             MIGRATION_16_17,
             MIGRATION_17_18,
-            MIGRATION_18_19
+            MIGRATION_18_19,
+            MIGRATION_19_20,
+            MIGRATION_20_21
         )
         .setDriver(BundledSQLiteDriver())
         .setQueryCoroutineContext(Dispatchers.IO)
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/ReleaseUpgradeMigrationTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/ReleaseUpgradeMigrationTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/local/ReleaseUpgradeMigrationTest.kt
@@ -11,6 +11,8 @@
 import com.drdisagree.teledrive.data.local.database.MIGRATION_16_17
 import com.drdisagree.teledrive.data.local.database.MIGRATION_17_18
 import com.drdisagree.teledrive.data.local.database.MIGRATION_18_19
+import com.drdisagree.teledrive.data.local.database.MIGRATION_19_20
+import com.drdisagree.teledrive.data.local.database.MIGRATION_20_21
 import com.drdisagree.teledrive.data.local.database.TeleDriveDatabase
 import java.io.File
 import kotlinx.coroutines.Dispatchers
@@ -56,7 +58,8 @@
         val database = Room.databaseBuilder<TeleDriveDatabase>(name = file.absolutePath)
             .addMigrations(
                 MIGRATION_10_11, MIGRATION_11_12, MIGRATION_12_13, MIGRATION_13_14, MIGRATION_14_15,
-                MIGRATION_15_16, MIGRATION_16_17, MIGRATION_17_18, MIGRATION_18_19
+                MIGRATION_15_16, MIGRATION_16_17, MIGRATION_17_18, MIGRATION_18_19,
+                MIGRATION_19_20, MIGRATION_20_21
             )
             .setDriver(BundledSQLiteDriver())
             .setQueryCoroutineContext(Dispatchers.IO)
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/BackupScanTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/BackupScanTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/BackupScanTest.kt
@@ -19,7 +19,9 @@
 import com.drdisagree.teledrive.domain.model.ExclusionType
 import com.drdisagree.teledrive.domain.repository.ChannelRepository
 import com.drdisagree.teledrive.domain.repository.ExclusionRepository
+import com.drdisagree.teledrive.domain.model.IgnoredFile
 import com.drdisagree.teledrive.domain.repository.FileRepository
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.usecase.DecideBackupActionUseCase
 import com.drdisagree.teledrive.domain.usecase.EvaluateExclusionsUseCase
 import com.drdisagree.teledrive.domain.usecase.ValidateUploadUseCase
@@ -171,7 +173,11 @@
         backupSessionTracker = CountingBackupSessionTracker(
             database.transferDao(),
             database.backupDao()
-        )
+        ),
+        ignoreRepository = object : IgnoreRepository by unused() {
+            override suspend fun snapshot() = emptyList<IgnoredFile>()
+            override suspend fun isIgnored(path: String?, name: String, sizeBytes: Long) = false
+        }
     )
 
     private val paths = object : AppStoragePaths by unused() {
@@ -193,6 +199,10 @@
                 exclude?.let { Exclusion("x", ExclusionType.FOLDER_PATH, it, true, 1) }
             )
         },
+        ignoreRepository = object : IgnoreRepository by unused() {
+            override suspend fun snapshot() = emptyList<IgnoredFile>()
+            override suspend fun refreshFromCloud() = Unit
+        },
         settingsRepository = harness.settings,
         decideBackupAction = DecideBackupActionUseCase(EvaluateExclusionsUseCase()),
         mediaMetadataExtractor = object : MediaMetadataExtractor {
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/FolderMergeSyncTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/FolderMergeSyncTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/FolderMergeSyncTest.kt
@@ -80,15 +80,17 @@
     }
 
     @Test
-    fun `a newer subfolder keeps its deleted parent and stays inside it`() = runBlocking {
+    fun `a newer subfolder survives its parent's deletion at the root`() = runBlocking {
         folders.upsert(folder("p", "Parent", changedAt = recent + 1_000))
         folders.upsert(folder("c", "Child", parentId = "p", changedAt = recent + 3_000))
         telegram.publishFolderState(RemoteFolderState(deleted = listOf(RemoteFolderTombstone("p", recent + 2_000))))
 
         harness.folderState.pull()
 
-        assertNotNull(folders.byId("p"))
-        assertEquals("p", folders.byId("c")!!.parentId)
+        assertNull(folders.byId("p"))
+        val child = folders.byId("c")
+        assertNotNull(child)
+        assertNull(child!!.parentId)
     }
 
     @Test
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/LargeIdListTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/LargeIdListTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/LargeIdListTest.kt
@@ -71,6 +71,7 @@
 
     private fun repository() = FileRepositoryImpl(
         fileDao = database.fileDao(),
+        filePartDao = database.filePartDao(),
         folderDao = database.folderDao(),
         publishScheduler = harness.scheduler,
         localCopyDeleter = unused(),
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/RepeatSyncTest.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/RepeatSyncTest.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/RepeatSyncTest.kt
@@ -1,17 +1,14 @@
 package com.drdisagree.teledrive.data.repository
 
 import com.drdisagree.teledrive.core.common.AppResult
-import com.drdisagree.teledrive.core.telegram.RemoteDocument
 import com.drdisagree.teledrive.core.transfer.FileParts
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFileManifest
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFolderEntry
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFolderState
 import com.drdisagree.teledrive.domain.repository.SyncStats
-import java.util.Base64
 import kotlinx.coroutines.runBlocking
 import org.junit.After
 import org.junit.Assert.assertEquals
-import org.junit.Assert.assertNotNull
 import org.junit.Test
 
 class RepeatSyncTest {
@@ -45,54 +42,18 @@
                 )
             ),
             document(24, "")
-        ).withIdVersion(ANDROID_ID_VERSION)
+        )
 
         stats(harness.newSync().fullResync())
         telegram.documents = telegram.documents.map {
-            it.copy(remoteFileId = persistentId("${it.messageId}-next-session", ANDROID_ID_VERSION))
+            it.copy(remoteFileId = "${it.remoteFileId}-next-session")
         }
         val second = stats(harness.newSync().fullResync())
 
         assertEquals(0, second.inserted)
         assertEquals(0, second.updated)
-        harness.database.fileDao().byIds(listOf("f1", "f2")).forEach { entity ->
-            assertEquals(persistentId("${entity.messageId}-next-session", ANDROID_ID_VERSION), entity.remoteFileId)
-        }
     }
-
-    @Test
-    fun `ids another client wrote are replaced by this client's own`() = runBlocking {
-        telegram.documents = listOf(
-            document(30, harness.caption(manifest("g1", "a.mp4"))),
-            document(31, harness.caption(manifest("g2", "b.jpg")))
-        ).withIdVersion(DESKTOP_ID_VERSION)
-        stats(harness.newSync().fullResync())
-
-        telegram.documents = telegram.documents.withIdVersion(ANDROID_ID_VERSION)
-        val second = stats(harness.newSync().fullResync())
-
-        assertEquals(0, second.updated)
-        val stored = harness.database.fileDao().byIds(listOf("g1", "g2"))
-        assertEquals(2, stored.size)
-        stored.forEach { entity ->
-            val expected = telegram.documents.first { it.messageId == entity.messageId }.remoteFileId
-            assertNotNull(entity.remoteFileId)
-            assertEquals(expected, entity.remoteFileId)
-        }
-    }
-
-    private fun List<RemoteDocument>.withIdVersion(version: Int) = map {
-        it.copy(remoteFileId = persistentId("${it.messageId}", version))
-    }
-
-    private fun persistentId(seed: String, version: Int): String =
-        Base64.getUrlEncoder().withoutPadding().encodeToString(seed.encodeToByteArray() + version.toByte())
 
     private fun stats(result: AppResult<SyncStats>): SyncStats =
         (result as AppResult.Success).value
-
-    private companion object {
-        const val ANDROID_ID_VERSION = 4
-        const val DESKTOP_ID_VERSION = 5
-    }
 }
```

</details>

<details><summary><code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/SyncHarness.kt</code> diff</summary>

```diff
--- fork/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/SyncHarness.kt
+++ zip/shared/src/desktopTest/kotlin/com/drdisagree/teledrive/data/repository/SyncHarness.kt
@@ -1,6 +1,5 @@
 package com.drdisagree.teledrive.data.repository
 
-import com.drdisagree.teledrive.core.files.MergedFolders
 import androidx.room.Room
 import androidx.sqlite.driver.bundled.BundledSQLiteDriver
 import com.drdisagree.teledrive.core.crypto.StreamCrypto
@@ -41,20 +40,20 @@
         database.folderDao(),
         database.fileDao(),
         database.folderTombstoneDao(),
-        database,
-        MergedFolders()
+        database
     )
     val folderState = FolderStateSynchronizer(
         storagePaths,
         telegram,
         database.folderDao(),
         database.folderTombstoneDao(),
+        database.ignoreDao(),
         settings,
         StreamCrypto(),
         unused<WrappedKeyRepository>(),
         folderMerger
     )
-    val indexSnapshot = IndexSnapshot(storagePaths, telegram, folderState)
+    val indexSnapshot = IndexSnapshot(storagePaths, telegram, folderState, settings, StreamCrypto(), unused())
     val noteStore = NoteStore(storagePaths)
 
     fun newSync() = SyncRepositoryImpl(
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/files/DownloadWriter.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/files/DownloadWriter.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/files/DownloadWriter.kt
@@ -19,11 +19,4 @@
     ): PartialDownload?
 
     fun freeBytes(folderPath: String?): Long?
-
-    fun findCopy(
-        fileName: String,
-        folderPath: String?,
-        sizeBytes: Long,
-        contentHash: String
-    ): String? = null
 }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/TelegramMediaByteSource.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/TelegramMediaByteSource.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/TelegramMediaByteSource.kt
@@ -1,11 +1,8 @@
 package com.drdisagree.teledrive.core.media
 
-import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.core.telegram.TelegramClient
 import com.drdisagree.teledrive.core.telegram.TelegramFileInfo
-import kotlin.coroutines.cancellation.CancellationException
 import kotlin.time.Duration.Companion.milliseconds
-import kotlinx.coroutines.TimeoutCancellationException
 import kotlinx.coroutines.flow.first
 import kotlinx.coroutines.runBlocking
 import kotlinx.coroutines.withTimeout
@@ -43,17 +40,9 @@
 
     private suspend fun resolve() {
         if (totalSize >= 0) return
-        val info = try {
-            telegramClient.resolveFile(remoteFileId)
-        } catch (e: Exception) {
-            if (e !is CancellationException || e is TimeoutCancellationException) {
-                SafeLog.w(TAG, "Stream could not resolve its file", e)
-            }
-            throw e
-        }
+        val info = telegramClient.resolveFile(remoteFileId)
         fileId = info.fileId
         totalSize = info.sizeBytes
-        telegramClient.claimFile(fileId)
         if (!info.hasLocalCopy) {
             telegramClient.requestFileRange(fileId, 0, 0)
         }
@@ -70,23 +59,12 @@
         ) {
             telegramClient.requestFileRange(fileId, readPosition, 0)
         }
-        try {
-            withTimeout(BUFFER_TIMEOUT_MS.milliseconds) {
-                while (!covers(telegramClient.getFileInfo(fileId), readPosition, count)) {
-                    withTimeoutOrNull(RECHECK_INTERVAL_MS.milliseconds) {
-                        telegramClient.fileUpdates(fileId).first { covers(it, readPosition, count) }
-                    }
+        withTimeout(BUFFER_TIMEOUT_MS.milliseconds) {
+            while (!covers(telegramClient.getFileInfo(fileId), readPosition, count)) {
+                withTimeoutOrNull(RECHECK_INTERVAL_MS.milliseconds) {
+                    telegramClient.fileUpdates(fileId).first { covers(it, readPosition, count) }
                 }
             }
-        } catch (e: TimeoutCancellationException) {
-            val state = runCatching { telegramClient.getFileInfo(fileId) }.getOrNull()
-            SafeLog.w(
-                TAG,
-                "Stream stalled on file $fileId at $readPosition+$count of $totalSize, " +
-                        "offset=${state?.downloadOffset} prefix=${state?.downloadedPrefixSize} " +
-                        "active=${state?.isDownloadingActive} done=${state?.isDownloadingCompleted}"
-            )
-            throw e
         }
     }
 
@@ -99,13 +77,11 @@
 
     override fun close() {
         if (fileId != 0) {
-            telegramClient.releaseFile(fileId)
             runCatching { runBlocking { telegramClient.cancelFileDownload(fileId) } }
         }
     }
 
     private companion object {
-        const val TAG = "TelegramStream"
         const val BUFFER_TIMEOUT_MS = 30_000L
         const val RECHECK_INTERVAL_MS = 500L
     }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/ThumbnailStore.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/ThumbnailStore.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/ThumbnailStore.kt
@@ -8,9 +8,9 @@
 
     suspend fun uploadThumbnailFile(fileId: String): File?
 
-    suspend fun telegramThumbnailFile(fileId: String): File?
+    suspend fun storeFromDecrypted(fileId: String, plain: File)
 
-    suspend fun storeFromDecrypted(fileId: String, plain: File)
+    suspend fun storeFromDecryptedBytes(fileId: String, bytes: ByteArray) {}
 
     suspend fun storeFromStream(fileId: String, parts: List<MediaPart>, encrypted: Boolean)
 }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/publish/PublishOutboxDrainer.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/publish/PublishOutboxDrainer.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/publish/PublishOutboxDrainer.kt
@@ -76,7 +76,9 @@
         }
 
         repeat(MAX_FOLDER_PUSHES) {
-            if (folderDao.pendingPublishCount() == 0) return true
+            // Ignore-list changes travel in the same document as the folders.
+            val ignorePending = folderStateSynchronizer.hasPendingIgnoreChanges()
+            if (folderDao.pendingPublishCount() == 0 && !ignorePending) return true
             val before = folderSnapshot()
             val pushed = runCatching { folderStateSynchronizer.push() }
                 .onFailure { SafeLog.w(TAG, "Folder state push failed", it) }
@@ -86,7 +88,8 @@
                 if (folderSnapshot() == before) folderDao.clearPendingPublish()
             }
         }
-        return folderDao.pendingPublishCount() == 0
+        return folderDao.pendingPublishCount() == 0 &&
+                !folderStateSynchronizer.hasPendingIgnoreChanges()
     }
 
     private suspend fun waitOut(
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PartUploader.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PartUploader.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PartUploader.kt
@@ -34,7 +34,8 @@
     private val streamCrypto: StreamCrypto,
     private val wrappedKeyRepository: WrappedKeyRepository,
     private val thumbnailStore: ThumbnailStore,
-    private val dispatchers: DispatcherProvider
+    private val dispatchers: DispatcherProvider,
+    private val apkIconUploader: ApkIconUploader
 ) {
 
     fun upload(
@@ -71,12 +72,18 @@
                 }
                 if (encrypt) emit(PartUploadEvent.PartDone(index, partCount))
 
+                // The caller usually uploaded the icon already; only send one when it did not.
+                val iconFileId = if (index == 0 && manifest.iconFileId == null) {
+                    apkIconUploader.uploadIconIfApk(entity, chatId, encrypt)
+                } else null
+
                 val partManifest = manifest.copy(
                     version = RemoteFileManifest.PART_VERSION,
                     partCount = partCount,
                     partIndex = index,
                     partOffset = plainOffset,
-                    partSize = plainSize
+                    partSize = plainSize,
+                    iconFileId = if (index == 0) iconFileId ?: manifest.iconFileId else null
                 )
                 val partName = if (encrypt) {
                     FileParts.nameFor(entity.id, index)
@@ -92,7 +99,7 @@
                     fileName = partName,
                     mimeType = if (encrypt) OCTET_STREAM else entity.mimeType,
                     caption = manifestCodec.encode(partManifest, encrypt),
-                    thumbnailPath = if (index == 0) thumbnailPath else null
+                    thumbnailPath = if (index == 0 && !encrypt) thumbnailPath else null
                 ).collect { event ->
                     when (event) {
                         is TelegramUploadEvent.Started -> Unit
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferEngineModule.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferEngineModule.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferEngineModule.kt
@@ -6,7 +6,7 @@
 import org.koin.dsl.module
 
 val transferEngineModule = module {
-    singleOf(::PreviewUploader)
+    singleOf(::ApkIconUploader)
     singleOf(::PartUploader)
     singleOf(::PartDownloader)
     single { UploadVerifier(get(), get(), get()) }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferExecutor.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferExecutor.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/TransferExecutor.kt
@@ -34,10 +34,10 @@
 import com.drdisagree.teledrive.domain.model.TransferStage
 import com.drdisagree.teledrive.domain.model.TransferState
 import com.drdisagree.teledrive.domain.model.TransferType
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import kotlinx.coroutines.CancellationException
 import kotlinx.coroutines.Dispatchers
-import kotlinx.coroutines.NonCancellable
 import kotlinx.coroutines.channels.Channel
 import kotlinx.coroutines.currentCoroutineContext
 import kotlinx.coroutines.ensureActive
@@ -49,6 +49,7 @@
 import kotlinx.coroutines.withTimeoutOrNull
 import java.io.File
 import java.io.FilterOutputStream
+import java.io.OutputStream
 import java.security.MessageDigest
 import java.util.UUID
 import kotlin.time.Duration.Companion.milliseconds
@@ -75,9 +76,10 @@
     private val filePartDao: FilePartDao,
     private val partUploader: PartUploader,
     private val partDownloader: PartDownloader,
-    private val previewUploader: PreviewUploader,
+    private val apkIconUploader: ApkIconUploader,
     private val localCopyDeleter: LocalCopyDeleter,
-    private val uploadVerifier: UploadVerifier
+    private val uploadVerifier: UploadVerifier,
+    private val ignoreRepository: IgnoreRepository
 ) {
 
     /**
@@ -127,6 +129,13 @@
         val sourceFile = File(localPath)
         if (!sourceFile.exists()) return TransferOutcome.Failed(messages.localFileGone)
 
+        // Last line of defence: a file ignored after it was queued, or by another device whose
+        // list arrived meanwhile, is dropped here instead of uploading.
+        if (ignoreRepository.isIgnored(localPath, entity.name, entity.sizeBytes)) {
+            fileDao.setBackupStateIfLocalOnly(entity.id, BackupState.NONE)
+            return TransferOutcome.Canceled
+        }
+
         val prefs = settingsRepository.preferences.first()
         val chatId = transfer.chatId
             ?: entity.chatId
@@ -139,7 +148,6 @@
         val encrypt = prefs.encryptFiles && prefs.keyBackupCreated
         val uploadSize = sourceFile.length()
         val sizeChanged = entity.sizeBytes != uploadSize
-        val previousIcon = entity.iconFileId
         val hashUpFront = uploadSize <= EAGER_HASH_LIMIT ||
                 !splitsIntoParts(entity, sourceFile, encrypt)
         val contentHash = when {
@@ -150,23 +158,13 @@
         if (sizeChanged || (contentHash != null && contentHash != entity.contentHash)) {
             fileDao.upsert(entity.copy(sizeBytes = uploadSize, contentHash = contentHash))
         }
-        val contentChanged = entity.messageId != null && (sizeChanged ||
-                (contentHash != null && entity.contentHash != null && contentHash != entity.contentHash))
         val supersededMessageId = entity.messageId
             ?.takeIf { transfer.type != TransferType.BACKUP }
             ?.takeIf { entity.chatId == chatId && filePartDao.countOf(entity.id) == 0 }
 
-        val rawIconPath = previewUploader.prepare(entity, contentChanged)
-        val previewPath = if (encrypt) null else previewUploader.telegramThumbnail(entity.id)
-        val preview = PendingPreview(
-            entity = entity,
-            chatId = chatId,
-            encrypt = encrypt,
-            thumbnailPath = rawIconPath,
-            previousIcon = previousIcon,
-            contentChanged = contentChanged,
-            supersededMessageId = supersededMessageId
-        )
+        val previewFile = if (encrypt) null else thumbnailStore.uploadThumbnailFile(entity.id)
+        val previewPath = previewFile?.absolutePath
+        val iconFileId = apkIconUploader.uploadIconIfApk(entity, chatId, encrypt)
 
         val manifest = RemoteFileManifest(
             fileId = entity.id,
@@ -183,26 +181,30 @@
             modifiedAt = entity.modifiedAt,
             width = entity.width,
             height = entity.height,
-            durationMs = entity.durationMs
+            durationMs = entity.durationMs,
+            iconFileId = iconFileId
         )
         val caption = manifestCodec.encode(manifest, encrypt)
 
         fileDao.setBackupState(entity.id, BackupState.UPLOADING)
 
         if (splitsIntoParts(entity, sourceFile, encrypt)) {
-            return uploadInParts(
-                transfer = transfer,
-                entity = entity,
-                sourceFile = sourceFile,
-                localPath = localPath,
-                chatId = chatId,
-                manifest = manifest,
-                encrypt = encrypt,
-                contentHash = contentHash,
-                supersededMessageId = supersededMessageId,
-                previewPath = previewPath,
-                preview = preview
-            )
+            return try {
+                uploadInParts(
+                    transfer = transfer,
+                    entity = entity,
+                    sourceFile = sourceFile,
+                    localPath = localPath,
+                    chatId = chatId,
+                    manifest = manifest,
+                    encrypt = encrypt,
+                    contentHash = contentHash,
+                    supersededMessageId = supersededMessageId,
+                    previewPath = previewPath
+                )
+            } finally {
+                previewFile?.delete()
+            }
         }
 
         var stagingFile: File? = null
@@ -271,7 +273,8 @@
                             remoteFileId = document.remoteFileId,
                             remoteUniqueId = document.uniqueFileId,
                             state = BackupState.BACKED_UP,
-                            encrypted = encrypt
+                            encrypted = encrypt,
+                            iconFileId = iconFileId
                         )
                         fileDao.setRemoteBase(entity.id, FileBase.of(manifest).toText())
                         if (transfer.type == TransferType.BACKUP) {
@@ -295,7 +298,6 @@
                                     telegramClient.deleteMessages(chatId, listOf(stale))
                                 }
                             }
-                        finishPreview(preview, document.messageId)
                         if (check == UploadCheck.VERIFIED) {
                             releaseLocalCopy(transfer.type, entity, localPath, contentHash)
                         }
@@ -316,23 +318,7 @@
             TransferOutcome.Failed(e.message, e.retryAfterSeconds)
         } finally {
             stagingFile?.delete()
-        }
-    }
-
-    private suspend fun finishPreview(preview: PendingPreview, messageId: Long?) {
-        val oldMessageId = preview.entity.messageId
-        val sameMessage = oldMessageId != null && oldMessageId == messageId
-        if (sameMessage && !preview.contentChanged && preview.previousIcon != null) return
-        val oldMessageKept = oldMessageId != null && !sameMessage &&
-                preview.supersededMessageId == null
-        withContext(NonCancellable) {
-            previewUploader.attach(
-                fileId = preview.entity.id,
-                chatId = preview.chatId,
-                encrypt = preview.encrypt,
-                thumbnailPath = preview.thumbnailPath,
-                replacedIcon = preview.previousIcon.takeUnless { oldMessageKept }
-            )
+            previewFile?.delete()
         }
     }
 
@@ -364,8 +350,7 @@
         encrypt: Boolean,
         contentHash: String?,
         supersededMessageId: Long?,
-        previewPath: String?,
-        preview: PendingPreview
+        previewPath: String?
     ): TransferOutcome {
         val ticker = ProgressTicker().apply { start(0, System.currentTimeMillis()) }
         var outcome: TransferOutcome =
@@ -425,7 +410,8 @@
                                 remoteFileId = first.remoteFileId,
                                 remoteUniqueId = first.remoteUniqueId,
                                 state = BackupState.BACKED_UP,
-                                encrypted = encrypt
+                                encrypted = encrypt,
+                                iconFileId = manifest.iconFileId
                             )
                             fileDao.setRemoteBase(entity.id, FileBase.of(manifest).toText())
                             if (transfer.type == TransferType.BACKUP) {
@@ -447,7 +433,6 @@
                                     telegramClient.deleteMessages(chatId, listOf(stale))
                                 }
                             }
-                            finishPreview(preview, first.messageId)
                             if (check == UploadCheck.VERIFIED) {
                                 releaseLocalCopy(transfer.type, entity, localPath, contentHash)
                             }
@@ -477,10 +462,6 @@
             ?: return TransferOutcome.Failed(messages.noFileReference)
         val entity = fileDao.byId(fileId)
             ?: return TransferOutcome.Failed(messages.fileRecordMissing)
-
-        if (transfer.localPath == null) {
-            reuseExistingCopy(transfer, entity)?.let { return it }
-        }
 
         if (filePartDao.countOf(entity.id) > 1) return downloadInParts(transfer, entity)
 
@@ -528,7 +509,7 @@
         transfer: TransferEntity,
         entity: FileEntity
     ): TransferOutcome {
-        val folderPath = downloadFolderOf(entity)
+        val folderPath = folderPathResolver.pathOf(entity.folderId)
         val target = downloadWriter.openPartial(
             fileName = entity.name,
             mimeType = entity.mimeType,
@@ -594,27 +575,6 @@
         }
     }
 
-    private suspend fun downloadFolderOf(entity: FileEntity): String? =
-        if (settingsRepository.preferences.first().keepFolderStructure) {
-            folderPathResolver.pathOf(entity.folderId)
-        } else {
-            null
-        }
-
-    private suspend fun reuseExistingCopy(
-        transfer: TransferEntity,
-        entity: FileEntity
-    ): TransferOutcome? {
-        val contentHash = entity.contentHash ?: return null
-        val folderPath = downloadFolderOf(entity)
-        val existing = withContext(Dispatchers.IO) {
-            downloadWriter.findCopy(entity.name, folderPath, entity.sizeBytes, contentHash)
-        } ?: return null
-        fileDao.setLocalPath(entity.id, existing)
-        transferDao.setCompleted(transfer.id, System.currentTimeMillis())
-        return TransferOutcome.Completed
-    }
-
     private suspend fun finishParts(
         transfer: TransferEntity,
         entity: FileEntity,
@@ -643,15 +603,14 @@
     private suspend fun finalizeDownload(
         transfer: TransferEntity,
         fileId: String,
-        tdlibPath: String,
-        alreadyPlain: Boolean = false
+        tdlibPath: String
     ): TransferOutcome {
         val entity = fileDao.byId(fileId)
             ?: return TransferOutcome.Failed(messages.fileRecordMissing)
         val source = File(tdlibPath)
         if (!source.exists()) return TransferOutcome.Failed(messages.downloadedMissing)
 
-        val key = if (entity.isEncrypted && !alreadyPlain) {
+        val key = if (entity.isEncrypted) {
             wrappedKeyRepository.get(CryptoKeys.CONTENT)
                 ?: return TransferOutcome.Failed(messages.keyMissing)
         } else {
@@ -660,9 +619,8 @@
 
         val digest = entity.contentHash?.let { MessageDigest.getInstance("SHA-256") }
         var writtenBytes = 0L
-        var verificationFailed = false
-
-        val folderPath = downloadFolderOf(entity)
+
+        val folderPath = folderPathResolver.pathOf(entity.folderId)
         val savedPath = downloadWriter.write(
             fileName = entity.name,
             mimeType = entity.mimeType,
@@ -691,19 +649,22 @@
                 }
             }
             tracked.flush()
-            val sizeMismatch = entity.sizeBytes > 0 && writtenBytes != entity.sizeBytes
-            val hashMismatch = digest != null && !digest.digest()
-                .joinToString("") { "%02x".format(it) }
-                .equals(entity.contentHash, ignoreCase = true)
-            if (sizeMismatch || hashMismatch) {
-                verificationFailed = true
-                error("Downloaded content does not match")
+            if (entity.sizeBytes > 0 && writtenBytes != entity.sizeBytes) {
+                error("Downloaded size mismatch: expected ${entity.sizeBytes}, got $writtenBytes")
+            }
+            if (digest != null) {
+                val actualHash = digest.digest().joinToString("") { "%02x".format(it) }
+                if (!actualHash.equals(entity.contentHash, ignoreCase = true)) {
+                    error("Downloaded content hash mismatch")
+                }
             }
         } ?: return TransferOutcome.Failed(
-            when {
-                verificationFailed -> messages.verifyFailed
-                entity.isEncrypted -> messages.decryptionFailed
-                else -> messages.saveFailed
+            if (entity.isEncrypted) {
+                messages.decryptionFailed
+            } else if (entity.contentHash != null || entity.sizeBytes > 0) {
+                messages.verifyFailed
+            } else {
+                messages.saveFailed
             }
         )
 
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/BackupRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/BackupRepositoryImpl.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/BackupRepositoryImpl.kt
@@ -25,11 +25,13 @@
 import com.drdisagree.teledrive.domain.model.BackupTrigger
 import com.drdisagree.teledrive.domain.model.ExclusionType
 import com.drdisagree.teledrive.domain.model.FileCategory
+import com.drdisagree.teledrive.domain.model.IgnoredFile
 import com.drdisagree.teledrive.domain.model.TransferState
 import com.drdisagree.teledrive.domain.repository.BackupRepository
 import com.drdisagree.teledrive.domain.repository.ChannelRepository
 import com.drdisagree.teledrive.domain.repository.ExclusionRepository
 import com.drdisagree.teledrive.domain.repository.FileRepository
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.usecase.DecideBackupActionUseCase
 import com.drdisagree.teledrive.domain.usecase.ExclusionCandidate
@@ -50,6 +52,7 @@
     private val transferRepository: TransferRepositoryImpl,
     private val backupSessionTracker: BackupSessionTracker,
     private val exclusionRepository: ExclusionRepository,
+    private val ignoreRepository: IgnoreRepository,
     private val settingsRepository: SettingsRepository,
     private val decideBackupAction: DecideBackupActionUseCase,
     private val mediaMetadataExtractor: MediaMetadataExtractor,
@@ -70,6 +73,82 @@
     override suspend fun startBackup(trigger: BackupTrigger): AppResult<String?> =
         withContext(dispatchers.io) { scanLock.withLock { runBackup(trigger) } }
 
+    override suspend fun restoreIgnoredFiles() {
+        withContext(dispatchers.io) {
+            scanLock.withLock {
+                runCatching {
+                    val chatId = settingsRepository.preferences.first().storageChatId
+                    restoreIgnoredRows(ignoreRepository.snapshot(), emptyList(), chatId)
+                }.onFailure { SafeLog.w(TAG, "Could not restore ignored files: ${it.message}") }
+            }
+        }
+    }
+
+    /**
+     * Older builds deleted the local-only row of a file once it was ignored (its cancelled upload
+     * was cleaned up with it), so the file vanished from its folder. This puts those rows back,
+     * without queueing anything: the file shows in its folder with the "ignored" marker again.
+     *
+     * Sources are the exact paths stored in the ignore list plus any scanned file that matches an
+     * entry. Copies removed by the duplicate cleanup (path-only entries) stay gone, and nothing is
+     * added when the file already has a row or a cloud copy.
+     */
+    private suspend fun restoreIgnoredRows(
+        ignored: List<IgnoredFile>,
+        scannedMatches: List<File>,
+        chatId: Long?
+    ) {
+        val regular = ignored.filter { !it.isPathOnly }
+        if (regular.isEmpty()) return
+        val pathOnly = ignored.filter { it.isPathOnly }
+        val files = LinkedHashMap<String, File>()
+        regular.mapNotNull { it.path }.forEach { path ->
+            val file = File(path)
+            if (file.isFile && file.length() > 0) files[file.absolutePath] = file
+        }
+        scannedMatches.forEach { files[it.absolutePath] = it }
+        var restored = 0
+        for (file in files.values) {
+            val path = file.absolutePath
+            if (pathOnly.any { it.matches(path, file.name, file.length()) }) continue
+            if (regular.none { it.matches(path, file.name, file.length()) }) continue
+            if (fileDao.byLocalPath(path, chatId) != null) continue
+            if (fileDao.unlinkedRemoteMatches(file.name, file.length(), chatId).isNotEmpty()) continue
+            insertLocalOnlyRow(file, backupFolderIdFor(file, chatId), chatId)
+            restored++
+        }
+        if (restored > 0) SafeLog.d(TAG, "Restored $restored ignored file(s) to their folders")
+    }
+
+    private suspend fun insertLocalOnlyRow(source: File, folderId: String?, chatId: Long?) {
+        val mime = MimeTypes.fromFileName(source.name)
+        val media = mediaMetadataExtractor.extract(source, mime)
+        val now = System.currentTimeMillis()
+        fileDao.upsert(
+            FileEntity(
+                id = UUID.randomUUID().toString(),
+                chatId = chatId,
+                folderId = folderId,
+                name = fileDao.freeNameIn(folderId, source.name),
+                sizeBytes = source.length(),
+                mimeType = mime,
+                category = FileCategory.fromMimeType(mime),
+                localPath = source.absolutePath,
+                contentHash = null,
+                messageId = null,
+                remoteFileId = null,
+                remoteUniqueId = null,
+                backupState = BackupState.NONE,
+                width = media.width,
+                height = media.height,
+                durationMs = media.durationMs,
+                createdAt = media.capturedAt ?: source.lastModified().takeIf { it > 0 } ?: now,
+                modifiedAt = source.lastModified().takeIf { it > 0 } ?: now,
+                addedAt = now
+            )
+        )
+    }
+
     private suspend fun runBackup(trigger: BackupTrigger): AppResult<String?> {
         if (backupDao.activeSession() != null) {
             return AppResult.Failure(AppError.BackupAlreadyRunning)
@@ -93,6 +172,9 @@
 
         backupDao.deleteOrphanedRecords()
         val exclusions = exclusionRepository.getEnabled()
+        // A fresh login or another device may have ignored files since the last look.
+        ignoreRepository.refreshFromCloud()
+        val ignored = ignoreRepository.snapshot()
         val maxSizeBytes = prefs.backupMaxFileSizeMb.toLong() * 1024 * 1024
         val skipHidden = exclusions.any { it.type == ExclusionType.HIDDEN }
         val candidates = mutableListOf<File>()
@@ -119,7 +201,15 @@
         var skipped = 0
         val reasons = mutableMapOf<BackupDecision, Int>()
         val toBackup = mutableListOf<File>()
+        val ignoredCandidates = mutableListOf<File>()
         for (candidate in candidates) {
+            if (ignored.any { it.matches(candidate.absolutePath, candidate.name, candidate.length()) }) {
+                ignoredCandidates.add(candidate)
+                skipped++
+                reasons[BackupDecision.SKIP_IGNORED] =
+                    (reasons[BackupDecision.SKIP_IGNORED] ?: 0) + 1
+                continue
+            }
             if (backupDao.recordByPath(candidate.absolutePath, activeChatId) == null &&
                 (adoptLinkedUpload(candidate, activeChatId) ||
                         reviveTrashedUpload(candidate, activeChatId) ||
@@ -155,6 +245,9 @@
                 reasons[decision] = (reasons[decision] ?: 0) + 1
             }
         }
+
+        runCatching { restoreIgnoredRows(ignored, ignoredCandidates, activeChatId) }
+            .onFailure { SafeLog.w(TAG, "Could not restore ignored files: ${it.message}") }
 
         if (toBackup.isEmpty()) {
             SafeLog.d(
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/CacheRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/CacheRepositoryImpl.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/CacheRepositoryImpl.kt
@@ -32,8 +32,7 @@
             thumbnailBytes = thumbnailDao.totalSizeBytes(),
             previewBytes = cacheDao.sizeByType(CacheEntryType.PREVIEW),
             streamBytes = cacheDao.sizeByType(CacheEntryType.STREAM),
-            tempBytes = cacheDao.sizeByType(CacheEntryType.TEMP) + stagingSize() + partSize() +
-                    storageInspector.directorySize(uploadThumbsDir()),
+            tempBytes = cacheDao.sizeByType(CacheEntryType.TEMP) + stagingSize() + partSize() + scratchSize(),
             tdlibBytes = storageInspector.directorySize(tdlibFilesDir())
         )
     }
@@ -58,7 +57,7 @@
         clearType(CacheEntryType.TEMP)
         stagingDir().deleteRecursively()
         assemblyDir().deleteRecursively()
-        uploadThumbsDir().deleteRecursively()
+        scratchDirs().forEach { it.deleteRecursively() }
         refreshStats()
     }
 
@@ -122,7 +121,10 @@
         storageInspector.directorySize(partsDir()) +
                 storageInspector.directorySize(assemblyDir())
 
-    private fun uploadThumbsDir(): File = File(storagePaths.cacheDir, "upload-thumbs")
+    private fun scratchDirs(): List<File> = listOf("upload-thumbs", "thumbnail-sources")
+        .map { File(storagePaths.cacheDir, it) }
+
+    private fun scratchSize(): Long = scratchDirs().sumOf { storageInspector.directorySize(it) }
 
     private fun tdlibFilesDir(): File = File(File(storagePaths.filesDir, "tdlib"), "files")
 
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FileRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FileRepositoryImpl.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FileRepositoryImpl.kt
@@ -22,19 +22,22 @@
 import com.drdisagree.teledrive.core.telegram.TelegramClient
 import com.drdisagree.teledrive.core.telegram.TelegramDownloadEvent
 import com.drdisagree.teledrive.core.telegram.TelegramException
-import com.drdisagree.teledrive.core.transfer.PreviewUploader
 import com.drdisagree.teledrive.data.local.FileQueryBuilder
 import com.drdisagree.teledrive.data.local.OffsetRefreshPagingSource
 import com.drdisagree.teledrive.data.local.dao.FileDao
+import com.drdisagree.teledrive.data.local.dao.FilePartDao
 import com.drdisagree.teledrive.data.local.dao.FolderDao
+import com.drdisagree.teledrive.data.local.dao.FolderWithCount
 import com.drdisagree.teledrive.data.local.entity.FileEntity
 import com.drdisagree.teledrive.data.local.entity.FolderEntity
+import com.drdisagree.teledrive.data.local.entity.FolderBackupCount
 import com.drdisagree.teledrive.data.mapper.toDomain
 import com.drdisagree.teledrive.data.remote.telegram.ManifestCodec
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFileManifest
 import com.drdisagree.teledrive.domain.model.BackupState
 import com.drdisagree.teledrive.domain.model.DriveFile
 import com.drdisagree.teledrive.domain.model.DriveFolder
+import com.drdisagree.teledrive.domain.model.DuplicateGroup
 import com.drdisagree.teledrive.domain.model.FileCategory
 import com.drdisagree.teledrive.domain.model.FileQuerySpec
 import com.drdisagree.teledrive.domain.model.FileSortField
@@ -47,6 +50,7 @@
 import com.drdisagree.teledrive.domain.repository.FileRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.usecase.FolderCycleCheck
+import java.io.ByteArrayOutputStream
 import java.io.File
 import java.net.URI
 import java.time.LocalDate
@@ -55,6 +59,7 @@
 import kotlinx.coroutines.ExperimentalCoroutinesApi
 import kotlinx.coroutines.flow.Flow
 import kotlinx.coroutines.flow.combine
+import kotlinx.coroutines.flow.distinctUntilChanged
 import kotlinx.coroutines.flow.first
 import kotlinx.coroutines.flow.flatMapLatest
 import kotlinx.coroutines.flow.flowOf
@@ -63,6 +68,7 @@
 @OptIn(ExperimentalCoroutinesApi::class)
 class FileRepositoryImpl(
     private val fileDao: FileDao,
+    private val filePartDao: FilePartDao,
     private val folderDao: FolderDao,
     private val publishScheduler: PublishScheduler,
     private val localCopyDeleter: LocalCopyDeleter,
@@ -202,8 +208,69 @@
     ): Flow<List<DriveFolder>> =
         activeChannel.observe().flatMapLatest { chatId ->
             folderDao.observeChildrenWithCountsScoped(parentId, chatId, showHidden, showArchived)
-                .map { list -> list.map { it.toDomain() }.sortedBy(sortField, sortDirection) }
-        }
+                .withBackupCounts(chatId)
+                .map { it.sortedBy(sortField, sortDirection) }
+                .distinctUntilChanged()
+        }
+
+    /**
+     * Attaches subtree backup totals to every folder in the list, so the folder marker shows
+     * red with the number of files its "upload folder alone" tap would queue, or green once
+     * every file underneath (subfolders included) has a copy in the channel.
+     */
+    private fun Flow<List<FolderWithCount>>.withBackupCounts(
+        chatId: Long?
+    ): Flow<List<DriveFolder>> =
+        combine(
+            this,
+            fileDao.observeBackupCountsByFolder(chatId),
+            folderDao.observeAllFolders(chatId)
+        ) { folders, counts, all ->
+            val subtree = backupSubtreeCounts(folders.map { it.folder.id }, counts, all)
+            folders.map { row ->
+                val totals = subtree[row.folder.id]
+                row.toDomain().copy(
+                    notBackedUpCount = totals?.pending ?: 0,
+                    subtreeFileCount = totals?.total ?: row.fileCount
+                )
+            }
+        }
+
+    private data class SubtreeTotals(val total: Int, val pending: Int)
+
+    /**
+     * Sums direct totals over every descendant folder. Children are indexed once so the walk is
+     * linear in the number of folders instead of quadratic.
+     */
+    private fun backupSubtreeCounts(
+        visibleIds: List<String>,
+        counts: List<FolderBackupCount>,
+        all: List<FolderEntity>
+    ): Map<String, SubtreeTotals> {
+        val direct = counts.associateBy { it.folderId }
+        val childrenOf = HashMap<String, MutableList<String>>()
+        for (folder in all) {
+            val parent = folder.parentId ?: continue
+            childrenOf.getOrPut(parent) { mutableListOf() }.add(folder.id)
+        }
+        val memo = HashMap<String, SubtreeTotals>()
+        fun subtreeOf(folderId: String, depth: Int, visiting: MutableSet<String>): SubtreeTotals {
+            memo[folderId]?.let { return it }
+            if (depth > FOLDER_DEPTH_GUARD || !visiting.add(folderId)) return SubtreeTotals(0, 0)
+            val own = direct[folderId]
+            var total = own?.total ?: 0
+            var pending = own?.pending ?: 0
+            childrenOf[folderId]?.forEach { childId ->
+                val child = subtreeOf(childId, depth + 1, visiting)
+                total += child.total
+                pending += child.pending
+            }
+            visiting.remove(folderId)
+            return SubtreeTotals(total, pending).also { memo[folderId] = it }
+        }
+        return visibleIds.associateWith { subtreeOf(it, 0, HashSet()) }
+    }
+
 
     /**
      * Folders carry no size, type or backup state, so those fields fall back to
@@ -234,7 +301,7 @@
                 showHidden = showHidden,
                 showArchived = showArchived,
                 limit = FOLDER_SEARCH_LIMIT
-            ).map { list -> list.map { it.toDomain() } }
+            ).withBackupCounts(chatId).distinctUntilChanged()
         }
 
     override fun observeStorageByCategory(): Flow<List<StorageSlice>> =
@@ -251,12 +318,13 @@
 
     override fun observeFavoriteFolders(): Flow<List<DriveFolder>> =
         activeChannel.observe().flatMapLatest { chatId ->
-            folderDao.observeFavorites(chatId).map { list -> list.map { it.toDomain() } }
+            folderDao.observeFavorites(chatId).withBackupCounts(chatId).distinctUntilChanged()
         }
 
     override fun observeAvailableOfflineFolders(): Flow<List<DriveFolder>> =
         activeChannel.observe().flatMapLatest { chatId ->
-            folderDao.observeAvailableOffline(chatId).map { list -> list.map { it.toDomain() } }
+            folderDao.observeAvailableOffline(chatId).withBackupCounts(chatId)
+                .distinctUntilChanged()
         }
 
     override fun observeAvailableOfflineMissingIds(): Flow<List<String>> =
@@ -266,12 +334,12 @@
 
     override fun observeArchivedFolders(): Flow<List<DriveFolder>> =
         activeChannel.observe().flatMapLatest { chatId ->
-            folderDao.observeArchived(chatId).map { list -> list.map { it.toDomain() } }
+            folderDao.observeArchived(chatId).withBackupCounts(chatId).distinctUntilChanged()
         }
 
     override fun observeHiddenFolders(): Flow<List<DriveFolder>> =
         activeChannel.observe().flatMapLatest { chatId ->
-            folderDao.observeHidden(chatId).map { list -> list.map { it.toDomain() } }
+            folderDao.observeHidden(chatId).withBackupCounts(chatId).distinctUntilChanged()
         }
 
     override suspend fun folderNamesIn(parentId: String?): List<String> =
@@ -639,24 +707,34 @@
             }
         }
 
+        val partMessages = filePartDao.partsOf(existing.id)
+            .mapNotNull { part ->
+                val pChat = part.chatId
+                val pMsg = part.messageId
+                if (pChat != null && pMsg != null) pChat to pMsg else null
+            }
         val chatId = existing.chatId
         val messageId = existing.messageId
-        val icon = existing.iconFileId
-            ?.takeIf { fileDao.iconReferences(listOf(it)).size <= 1 }
-            ?.let(PreviewUploader::messageIdOf)
-        if (chatId != null && messageId != null) {
-            runCatching { telegramClient.deleteMessages(chatId, listOfNotNull(messageId, icon)) }
-        }
+        val remoteByChat = (
+            listOfNotNull(if (chatId != null && messageId != null) chatId to messageId else null) +
+                partMessages
+            )
+            .distinct()
+            .groupBy({ it.first }, { it.second })
+        for ((targetChatId, messageIds) in remoteByChat) {
+            runCatching { telegramClient.deleteMessages(targetChatId, messageIds) }
+        }
+        filePartDao.deleteFor(listOf(existing.id))
         fileDao.upsert(
             existing.copy(
                 name = name,
                 localPath = file.absolutePath,
                 sizeBytes = file.length(),
+                partCount = 1,
                 contentHash = null,
                 messageId = null,
                 remoteFileId = null,
                 remoteUniqueId = null,
-                iconFileId = null,
                 backupState = BackupState.NONE,
                 modifiedAt = now
             )
@@ -665,7 +743,8 @@
     }
 
     override suspend fun linkPreview(url: String): LinkMetadata? {
-        if (!settingsRepository.preferences.first().linkPreviews) return null
+        val prefs = settingsRepository.preferences.first()
+        if (!prefs.linkPreviews || (prefs.encryptFiles && prefs.keyBackupCreated)) return null
         return telegramClient.linkPreview(url, withImage = true)
     }
 
@@ -682,23 +761,25 @@
         telegramClient.downloadDocument(remoteFileId).collect { event ->
             if (event is TelegramDownloadEvent.Completed) downloaded = event.localPath
         }
-        val source = downloaded?.let(::File)?.takeIf { it.exists() } ?: return null
-
-        val target = File(source.parentFile, "note-${entity.id}.tmp")
+        val source = downloaded?.let(::File)?.takeIf { it.exists() }
+        if (source == null) {
+            runCatching { telegramClient.deleteLocalCopy(remoteFileId) }
+            return null
+        }
+
         val body = runCatching {
             if (entity.isEncrypted) {
-                val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return null
+                val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return@runCatching null
+                val buffer = ByteArrayOutputStream()
                 source.inputStream().buffered().use { input ->
-                    target.outputStream().buffered().use { output ->
-                        streamCrypto.decryptStream(key, input, output)
-                    }
+                    streamCrypto.decryptStream(key, input, buffer)
                 }
-                target.readText()
+                buffer.toByteArray().toString(Charsets.UTF_8)
             } else {
                 source.readText()
             }
         }.getOrNull()
-        target.delete()
+        runCatching { telegramClient.deleteLocalCopy(remoteFileId) }
         return body
     }
 
@@ -783,10 +864,41 @@
         return AppResult.Success(LocalCleanup(gone.size, keptOffline = kept.size))
     }
 
+    override suspend fun duplicateGroups(limit: Int): List<DuplicateGroup> {
+        val chatId = activeChannel.observe().first()
+        val hashGroups = fileDao.duplicateHashGroups(chatId, limit).mapNotNull { row ->
+            val files = fileDao.byContentHash(row.groupKey, chatId).map { it.toDomain() }
+            if (files.size < 2) return@mapNotNull null
+            DuplicateGroup(
+                key = "hash:${row.groupKey}",
+                name = files.first().name,
+                sizeBytes = row.sizeBytes,
+                files = files,
+                wastedBytes = row.totalBytes - row.sizeBytes
+            )
+        }
+        val nameSizeGroups = fileDao.duplicateNameSizeGroups(chatId, limit).mapNotNull { row ->
+            val files = fileDao.byNameAndSize(row.groupKey, row.sizeBytes, chatId).map { it.toDomain() }
+            if (files.size < 2) return@mapNotNull null
+            DuplicateGroup(
+                key = "name:${row.groupKey}:${row.sizeBytes}",
+                name = row.groupKey,
+                sizeBytes = row.sizeBytes,
+                files = files,
+                wastedBytes = row.totalBytes - row.sizeBytes
+            )
+        }
+        return (hashGroups + nameSizeGroups)
+            .sortedByDescending { it.wastedBytes }
+            .take(limit)
+    }
+
     companion object {
         private const val MAX_FOLDER_DEPTH = 64
         private const val SQL_BATCH = 500
         private const val FOLDER_SEARCH_LIMIT = 200
+
+        private const val FOLDER_DEPTH_GUARD = 32
         private const val NOTE_TITLE_LIMIT = 60
     }
 
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderMerger.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderMerger.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderMerger.kt
@@ -1,7 +1,6 @@
 package com.drdisagree.teledrive.data.repository
 
 import com.drdisagree.teledrive.core.common.SafeLog
-import com.drdisagree.teledrive.core.files.MergedFolders
 import com.drdisagree.teledrive.data.local.dao.FileDao
 import com.drdisagree.teledrive.data.local.dao.FolderDao
 import com.drdisagree.teledrive.data.local.dao.FolderTombstoneDao
@@ -14,8 +13,7 @@
     private val folderDao: FolderDao,
     private val fileDao: FileDao,
     private val tombstoneDao: FolderTombstoneDao,
-    private val database: TeleDriveDatabase,
-    private val mergedFolders: MergedFolders
+    private val database: TeleDriveDatabase
 ) {
 
     suspend fun mergeDuplicates(chatId: Long): Int {
@@ -44,7 +42,6 @@
                     folderDao.retargetTrashedChildren(loser.id, survivor.id, now)
                     tombstoneDao.upsert(listOf(FolderTombstoneEntity(loser.id, chatId, now)))
                     folderDao.delete(loser.id)
-                    mergedFolders.record(loser.id, survivor.id)
                     merged++
                 }
             }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMerge.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMerge.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMerge.kt
@@ -17,18 +17,14 @@
         remote?.folders.orEmpty().forEach { newest[it.id] = it }
         local.forEach { entry ->
             val other = newest[entry.id]
-            if (other == null || wins(entry, over = other)) newest[entry.id] = entry
+            if (other == null || entry.clock >= other.clock) newest[entry.id] = entry
         }
 
         val deletions = (localDeleted + remote?.deleted.orEmpty())
             .groupBy { it.id }
             .map { (_, copies) -> copies.maxBy { it.deletedAt } }
             .filter { it.deletedAt >= keepDeletionsSince }
-            .filter { deletion ->
-                val copy = newest[deletion.id] ?: return@filter true
-                copy.clock <= deletion.deletedAt &&
-                        !hasNewerDescendant(copy.id, deletion.deletedAt, newest.values)
-            }
+            .filter { deletion -> newest[deletion.id]?.let { it.clock <= deletion.deletedAt } ?: true }
         val deletedIds = deletions.map { it.id }.toSet()
 
         val alive = newest.values.filter { it.id !in deletedIds }
@@ -38,26 +34,4 @@
         }
         return RemoteFolderState(folders = folders, deleted = deletions)
     }
-
-    private fun wins(local: RemoteFolderEntry, over: RemoteFolderEntry): Boolean = when {
-        local.clock != over.clock -> local.clock > over.clock
-        else -> local.parentId != null || over.parentId == null
-    }
-
-    private fun hasNewerDescendant(
-        folderId: String,
-        deletedAt: Long,
-        all: Collection<RemoteFolderEntry>
-    ): Boolean {
-        var frontier = setOf(folderId)
-        var guard = 0
-        while (frontier.isNotEmpty() && guard++ < MAX_DEPTH) {
-            val children = all.filter { it.parentId in frontier || it.preTrashParentId in frontier }
-            if (children.any { it.clock > deletedAt }) return true
-            frontier = children.mapTo(mutableSetOf()) { it.id }
-        }
-        return false
-    }
-
-    private const val MAX_DEPTH = 64
 }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateSynchronizer.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateSynchronizer.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/FolderStateSynchronizer.kt
@@ -5,6 +5,7 @@
 import com.drdisagree.teledrive.core.crypto.StreamCrypto
 import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
 import com.drdisagree.teledrive.core.files.AppStoragePaths
+import com.drdisagree.teledrive.core.files.DriveFolderMapper
 import com.drdisagree.teledrive.core.telegram.RemoteDocument
 import com.drdisagree.teledrive.core.telegram.TelegramClient
 import com.drdisagree.teledrive.core.telegram.TelegramDownloadEvent
@@ -12,16 +13,30 @@
 import com.drdisagree.teledrive.core.telegram.TelegramUploadEvent
 import com.drdisagree.teledrive.data.local.dao.FolderDao
 import com.drdisagree.teledrive.data.local.dao.FolderTombstoneDao
+import com.drdisagree.teledrive.data.local.dao.IgnoreDao
 import com.drdisagree.teledrive.data.local.entity.FolderEntity
 import com.drdisagree.teledrive.data.local.entity.FolderTombstoneEntity
+import com.drdisagree.teledrive.data.local.entity.IgnoredFileEntity
 import com.drdisagree.teledrive.data.remote.telegram.ExtraFields
 import com.drdisagree.teledrive.data.remote.telegram.FolderStateCodec
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFolderEntry
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFolderState
 import com.drdisagree.teledrive.data.remote.telegram.RemoteFolderTombstone
+import com.drdisagree.teledrive.domain.model.UserPreferences
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import java.io.File
+import java.util.UUID
 import kotlinx.coroutines.flow.first
+import kotlinx.serialization.json.JsonArray
+import kotlinx.serialization.json.JsonElement
+import kotlinx.serialization.json.JsonNull
+import kotlinx.serialization.json.JsonPrimitive
+import kotlinx.serialization.json.Json
+import kotlinx.serialization.json.JsonObject
+import kotlinx.serialization.json.buildJsonArray
+import kotlinx.serialization.json.buildJsonObject
+import kotlinx.serialization.json.put
+import java.util.Base64
 import kotlinx.coroutines.sync.Mutex
 import kotlinx.coroutines.sync.withLock
 
@@ -34,6 +49,7 @@
     private val telegramClient: TelegramClient,
     private val folderDao: FolderDao,
     private val tombstoneDao: FolderTombstoneDao,
+    private val ignoreDao: IgnoreDao,
     private val settingsRepository: SettingsRepository,
     private val streamCrypto: StreamCrypto,
     private val wrappedKeyRepository: WrappedKeyRepository,
@@ -58,22 +74,29 @@
         val chatId = storageChatId()
         val existing = findStateDocuments(chatId)
         var remote: RemoteFolderState? = null
+        val remoteIgnored = mutableListOf<RemoteIgnoreList>()
         for (document in existing) {
             when (val read = read(document)) {
-                is RemoteFolderRead.Ok -> remote = combined(remote, read.state)
+                is RemoteFolderRead.Ok -> {
+                    remote = combined(remote, read.state)
+                    remoteIgnored += ignoreListIn(read.state.extra)
+                }
                 RemoteFolderRead.Unreadable -> SafeLog.w(TAG, "Folder state unreadable, replacing it")
                 RemoteFolderRead.Unavailable -> error("Folder state download failed")
             }
         }
+        // Other devices' ignores are folded in first, so this upload never drops them.
+        mergeIgnored(chatId, remoteIgnored)
+        val prefs = settingsRepository.preferences.first()
+        val ignoreSnapshot = ignoreDao.everything(chatId)
         val state = merged(chatId, remote).copy(
             indexMessageId = pointIndexAt ?: remote?.indexMessageId,
-            extra = remote?.extra.orEmpty()
+            extra = withIgnoreList(remote?.extra.orEmpty(), ignoreSnapshot, prefs)
         )
         applyLocally(chatId, state)
 
         val staging = File(storagePaths.cacheDir, RemoteFolderState.FILE_NAME)
         val payload = FolderStateCodec.encode(state).toByteArray(Charsets.UTF_8)
-        val prefs = settingsRepository.preferences.first()
         staging.writeBytes(
             if (prefs.encryptFiles && prefs.keyBackupCreated) seal(payload) else payload
         )
@@ -94,7 +117,29 @@
             staging.delete()
         }
         tombstoneDao.deleteOlderThan(deletionCutoff())
+        ignoreSnapshot.maxOfOrNull { it.updatedAt }?.let { ignoreDao.clearPending(chatId, it) }
+        ignoreDao.pruneRemoved(chatId, deletionCutoff())
         indexMessageId = state.indexMessageId
+    }
+
+    /** True while an ignore or un-ignore has not reached the channel yet. */
+    suspend fun hasPendingIgnoreChanges(): Boolean =
+        runCatching { ignoreDao.pendingCount(settingsRepository.preferences.first().storageChatId) > 0 }
+            .getOrDefault(false)
+
+    /**
+     * Brings in ignores made on other devices without touching folders, so a backup scan can make
+     * sure it is working from the latest list. Never publishes.
+     */
+    suspend fun pullIgnored(): Boolean = mutex.withLock {
+        val chatId = storageChatId()
+        val lists = mutableListOf<RemoteIgnoreList>()
+        for (document in findStateDocuments(chatId)) {
+            val read = read(document) as? RemoteFolderRead.Ok ?: continue
+            lists += ignoreListIn(read.state.extra)
+        }
+        mergeIgnored(chatId, lists)
+        true
     }
 
     /**
@@ -124,12 +169,15 @@
         if (folderDao.pendingPublishCount() > 0) return@withLock 0
         val chatId = storageChatId()
         var remote: RemoteFolderState? = null
+        val remoteIgnored = mutableListOf<RemoteIgnoreList>()
         for (document in findStateDocuments(chatId)) {
             val read = read(document) as? RemoteFolderRead.Ok ?: continue
             remote = combined(remote, read.state)
+            remoteIgnored += ignoreListIn(read.state.extra)
         }
         val found = remote ?: return@withLock 0
         indexMessageId = found.indexMessageId
+        mergeIgnored(chatId, remoteIgnored)
         applyLocally(chatId, merged(chatId, found))
     }
 
@@ -139,7 +187,8 @@
             if (event is TelegramDownloadEvent.Completed) localPath = event.localPath
         }
         val blob = localPath?.let(::File)?.takeIf { it.exists() }?.readBytes()
-            ?: return RemoteFolderRead.Unavailable
+        runCatching { telegramClient.deleteLocalCopy(document.remoteFileId) }
+        if (blob == null) return RemoteFolderRead.Unavailable
         val payload = unseal(blob) ?: return RemoteFolderRead.Unreadable
         return runCatching { FolderStateCodec.decode(payload) }
             .fold({ RemoteFolderRead.Ok(it) }, { RemoteFolderRead.Unreadable })
@@ -236,6 +285,180 @@
         return changed
     }
 
+    /**
+     * The ignore list rides inside the folder-state document's "extra" map, so a fresh install
+     * learns which files must never upload before its first backup scan.
+     *
+     * Format 2 ([IGNORED_V2_KEY]) keeps every field plus tombstones, so two devices merge instead
+     * of overwriting each other. When a key backup exists the list is sealed with the content key
+     * ([IGNORED_SEALED_KEY]) and no plaintext copy is written, so file names and paths never sit
+     * readable in Telegram even when file encryption is off. Without a key backup another device
+     * could never open it, so it stays readable, together with the old triple format
+     * ([IGNORED_EXTRA_KEY]) that earlier versions understand.
+     */
+    private fun withIgnoreList(
+        base: Map<String, JsonElement>,
+        entries: List<IgnoredFileEntity>,
+        prefs: UserPreferences
+    ): Map<String, JsonElement> {
+        val v2 = buildJsonArray { entries.forEach { add(it.toIgnoreJson()) } }
+        val sealKey = if (prefs.keyBackupCreated) {
+            runCatching { wrappedKeyRepository.get(CryptoKeys.CONTENT) }.getOrNull()
+        } else null
+        if (sealKey != null) {
+            val sealed = streamCrypto.encryptBytes(sealKey, v2.toString().toByteArray(Charsets.UTF_8))
+            return base - IGNORED_EXTRA_KEY - IGNORED_V2_KEY +
+                    (IGNORED_SEALED_KEY to JsonPrimitive(Base64.getEncoder().encodeToString(sealed)))
+        }
+        val legacy = buildJsonArray {
+            entries.filter { it.removedAt == null }.forEach { entry ->
+                add(JsonArray(listOf(
+                    entry.path?.let { JsonPrimitive(it) } ?: JsonNull,
+                    JsonPrimitive(entry.name),
+                    JsonPrimitive(entry.sizeBytes)
+                )))
+            }
+        }
+        // A sealed list from a device that has the key stays as it is; this one cannot read it.
+        return base + (IGNORED_V2_KEY to v2) + (IGNORED_EXTRA_KEY to legacy)
+    }
+
+    private fun IgnoredFileEntity.toIgnoreJson(): JsonObject = buildJsonObject {
+        put("i", id)
+        path?.let { put("p", it) }
+        relativePath?.let { put("r", it) }
+        relativePath?.substringBeforeLast('/', "")?.takeIf { it.isNotEmpty() }?.let { put("f", it) }
+        put("n", name)
+        put("s", sizeBytes)
+        contentHash?.let { put("h", it) }
+        put("c", createdAt)
+        put("u", updatedAt)
+        removedAt?.let { put("d", it) }
+    }
+
+    private class RemoteIgnoreList(
+        val entries: List<IgnoredFileEntity>,
+        /** Entries made by an older version: no id, no clock, no tombstones. */
+        val legacy: List<IgnoredFileEntity>,
+        /** The full list was readable, so anything local it lacks is news to the cloud. */
+        val complete: Boolean
+    )
+
+    private fun ignoreListIn(extra: Map<String, JsonElement>): List<RemoteIgnoreList> {
+        val lists = mutableListOf<RemoteIgnoreList>()
+        (extra[IGNORED_SEALED_KEY] as? JsonPrimitive)?.content?.let { sealed ->
+            val entries = runCatching {
+                val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return@runCatching null
+                val json = String(
+                    streamCrypto.decryptBytes(key, Base64.getDecoder().decode(sealed)),
+                    Charsets.UTF_8
+                )
+                parseIgnoreV2(Json.parseToJsonElement(json))
+            }.getOrNull()
+            if (entries == null) SafeLog.w(TAG, "Sealed ignore list unreadable on this device")
+            else lists += RemoteIgnoreList(entries, emptyList(), complete = true)
+        }
+        extra[IGNORED_V2_KEY]?.let { element ->
+            runCatching { parseIgnoreV2(element) }.getOrNull()?.let {
+                lists += RemoteIgnoreList(it, emptyList(), complete = true)
+            }
+        }
+        if (lists.isEmpty()) {
+            (extra[IGNORED_EXTRA_KEY] as? JsonArray)?.let { array ->
+                lists += RemoteIgnoreList(emptyList(), parseIgnoreLegacy(array), complete = false)
+            }
+        }
+        return lists
+    }
+
+    private fun parseIgnoreV2(element: JsonElement): List<IgnoredFileEntity> =
+        (element as? JsonArray).orEmpty().mapNotNull { item ->
+            val obj = item as? JsonObject ?: return@mapNotNull null
+            fun text(key: String) = (obj[key] as? JsonPrimitive)?.takeIf { it !is JsonNull }?.content
+            fun number(key: String) = text(key)?.toLongOrNull()
+            val id = text("i") ?: return@mapNotNull null
+            val name = text("n") ?: return@mapNotNull null
+            val size = number("s") ?: return@mapNotNull null
+            val created = number("c") ?: 0L
+            IgnoredFileEntity(
+                id = id,
+                chatId = null,
+                path = text("p"),
+                name = name,
+                sizeBytes = size,
+                contentHash = text("h"),
+                createdAt = created,
+                relativePath = text("r"),
+                updatedAt = number("u") ?: created,
+                removedAt = number("d"),
+                pendingPublish = false
+            )
+        }
+
+    private fun parseIgnoreLegacy(array: JsonArray): List<IgnoredFileEntity> =
+        array.mapNotNull { item ->
+            val triple = item as? JsonArray ?: return@mapNotNull null
+            if (triple.size != 3) return@mapNotNull null
+            val name = (triple[1] as? JsonPrimitive)?.content ?: return@mapNotNull null
+            val sizeBytes = (triple[2] as? JsonPrimitive)?.content?.toLongOrNull()
+                ?: return@mapNotNull null
+            val path = (triple[0] as? JsonPrimitive)?.takeIf { it !is JsonNull }?.content
+            IgnoredFileEntity(
+                id = UUID.nameUUIDFromBytes("$path|$name|$sizeBytes".toByteArray()).toString(),
+                chatId = null,
+                path = path,
+                name = name,
+                sizeBytes = sizeBytes,
+                contentHash = null,
+                createdAt = 0L,
+                relativePath = path?.let(::storageRelative),
+                updatedAt = 0L
+            )
+        }
+
+    /**
+     * Merges by entry id; the side changed last wins, removals included. Nothing is ever cleared
+     * wholesale any more, which is what used to wipe fresh ignores whenever an older list came
+     * back from the channel. Local entries the cloud lacks are queued for the next upload.
+     */
+    private suspend fun mergeIgnored(chatId: Long, lists: List<RemoteIgnoreList>) {
+        val local = ignoreDao.everything(chatId)
+        val byId = local.associateBy { it.id }
+        val incoming = mutableMapOf<String, IgnoredFileEntity>()
+        lists.flatMap { it.entries }.forEach { entry ->
+            val seen = incoming[entry.id]
+            if (seen == null || entry.updatedAt > seen.updatedAt) incoming[entry.id] = entry
+        }
+        val writes = mutableListOf<IgnoredFileEntity>()
+        incoming.values.forEach { remote ->
+            val mine = byId[remote.id]
+            if (mine == null || remote.updatedAt > mine.updatedAt) {
+                writes += remote.copy(chatId = chatId, pendingPublish = false)
+            }
+        }
+        lists.flatMap { it.legacy }.forEach { old ->
+            val known = old.id in byId || old.id in incoming || local.any {
+                it.name == old.name && it.sizeBytes == old.sizeBytes && it.path == old.path
+            } || writes.any { it.id == old.id }
+            if (!known) writes += old.copy(chatId = chatId, pendingPublish = true)
+        }
+        if (writes.isNotEmpty()) ignoreDao.upsertAll(writes)
+
+        if (lists.any { it.complete }) {
+            val cutoff = deletionCutoff()
+            val missing = local.filter {
+                it.id !in incoming && !it.pendingPublish && (it.removedAt ?: Long.MAX_VALUE) >= cutoff
+            }.map { it.id }
+            missing.chunked(SQL_BATCH).forEach { ignoreDao.markPending(it) }
+        } else if (lists.isEmpty() && local.isNotEmpty()) {
+            local.filterNot { it.pendingPublish }.map { it.id }
+                .chunked(SQL_BATCH).forEach { ignoreDao.markPending(it) }
+        }
+    }
+
+    private fun storageRelative(path: String): String =
+        DriveFolderMapper.relativeFolder(path, storagePaths.externalStorageRoot?.absolutePath)
+
     private fun hasNewerDescendant(
         folderId: String,
         deletedAt: Long,
@@ -319,6 +542,9 @@
 
     companion object {
         private const val TAG = "FolderStateSync"
+        private const val IGNORED_EXTRA_KEY = "ig"
+        private const val IGNORED_V2_KEY = "ig2"
+        private const val IGNORED_SEALED_KEY = "ig2e"
         private val MAGIC = byteArrayOf(0x54, 0x44, 0x46, 0x53) // "TDFS"
         private const val PAGE_SIZE = 100
         private const val SQL_BATCH = 500
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/IndexSnapshot.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/IndexSnapshot.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/IndexSnapshot.kt
@@ -1,5 +1,8 @@
 package com.drdisagree.teledrive.data.repository
 
+import com.drdisagree.teledrive.core.crypto.CryptoKeys
+import com.drdisagree.teledrive.core.crypto.StreamCrypto
+import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
 import com.drdisagree.teledrive.core.files.AppStoragePaths
 import com.drdisagree.teledrive.core.telegram.RemoteDocument
 import com.drdisagree.teledrive.core.telegram.TelegramClient
@@ -7,16 +10,23 @@
 import com.drdisagree.teledrive.core.telegram.TelegramUploadEvent
 import com.drdisagree.teledrive.data.remote.telegram.IndexSnapshotEntry
 import com.drdisagree.teledrive.data.remote.telegram.IndexSnapshotFile
+import com.drdisagree.teledrive.domain.repository.SettingsRepository
+import java.io.ByteArrayInputStream
+import java.io.ByteArrayOutputStream
 import java.io.File
 import java.security.MessageDigest
 import java.util.zip.GZIPInputStream
 import java.util.zip.GZIPOutputStream
+import kotlinx.coroutines.flow.first
 import kotlinx.serialization.json.Json
 
 class IndexSnapshot(
     private val storagePaths: AppStoragePaths,
     private val telegramClient: TelegramClient,
-    private val folderStateSynchronizer: FolderStateSynchronizer
+    private val folderStateSynchronizer: FolderStateSynchronizer,
+    private val settingsRepository: SettingsRepository,
+    private val streamCrypto: StreamCrypto,
+    private val wrappedKeyRepository: WrappedKeyRepository
 ) {
 
     private val json = Json { ignoreUnknownKeys = true; encodeDefaults = false }
@@ -34,9 +44,12 @@
         telegramClient.downloadDocument(document.remoteFileId).collect { event ->
             if (event is TelegramDownloadEvent.Completed) localPath = event.localPath
         }
-        val file = localPath?.let(::File)?.takeIf { it.exists() } ?: return emptyList()
+        val blob = localPath?.let(::File)?.takeIf { it.exists() }?.readBytes()
+        runCatching { telegramClient.deleteLocalCopy(document.remoteFileId) }
+        if (blob == null) return emptyList()
+        val gzipped = unseal(blob) ?: return emptyList()
         val snapshot = runCatching {
-            GZIPInputStream(file.inputStream()).use { input ->
+            GZIPInputStream(ByteArrayInputStream(gzipped)).use { input ->
                 json.decodeFromString(
                     IndexSnapshotFile.serializer(),
                     input.readBytes().toString(Charsets.UTF_8)
@@ -63,6 +76,7 @@
             folderStateSynchronizer.indexMessageId == newest.messageId
         ) return
 
+        val prefs = settingsRepository.preferences.first()
         val staging = File(storagePaths.cacheDir, IndexSnapshotFile.FILE_NAME)
         try {
             val payload = json.encodeToString(
@@ -72,7 +86,13 @@
                     entries = documents.sortedBy { it.messageId }.map(IndexSnapshotEntry::of)
                 )
             )
-            GZIPOutputStream(staging.outputStream()).use { it.write(payload.toByteArray(Charsets.UTF_8)) }
+            val gzipped = ByteArrayOutputStream().use { buffer ->
+                GZIPOutputStream(buffer).use { it.write(payload.toByteArray(Charsets.UTF_8)) }
+                buffer.toByteArray()
+            }
+            staging.writeBytes(
+                if (prefs.encryptFiles && prefs.keyBackupCreated) seal(gzipped) else gzipped
+            )
             var uploaded: RemoteDocument? = null
             telegramClient.uploadDocument(
                 chatId = chatId,
@@ -93,6 +113,21 @@
         }
     }
 
+    private fun seal(gzipped: ByteArray): ByteArray {
+        val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: error("Encryption key missing")
+        return MAGIC + streamCrypto.encryptBytes(key, gzipped)
+    }
+
+    private fun unseal(blob: ByteArray): ByteArray? {
+        if (!blob.copyOfRange(0, minOf(MAGIC.size, blob.size)).contentEquals(MAGIC)) {
+            return blob
+        }
+        val key = wrappedKeyRepository.get(CryptoKeys.CONTENT) ?: return null
+        return runCatching {
+            streamCrypto.decryptBytes(key, blob.copyOfRange(MAGIC.size, blob.size))
+        }.getOrNull()
+    }
+
     private fun fingerprintOf(documents: List<RemoteDocument>): String {
         val digest = MessageDigest.getInstance("SHA-256")
         documents.sortedBy { it.messageId }.forEach { document ->
@@ -105,6 +140,7 @@
     }
 
     private companion object {
+        val MAGIC = "TDIX".toByteArray(Charsets.US_ASCII)
         const val MIN_ENTRIES = 100
         const val REFRESH_SECONDS = 24L * 60 * 60
         const val FINGERPRINT_BYTES = 8
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/RepositoryModule.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/RepositoryModule.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/RepositoryModule.kt
@@ -6,6 +6,7 @@
 import com.drdisagree.teledrive.domain.repository.CacheRepository
 import com.drdisagree.teledrive.domain.repository.ChannelRepository
 import com.drdisagree.teledrive.domain.repository.ExclusionRepository
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.FileRepository
 import com.drdisagree.teledrive.domain.repository.KeyBackupRepository
 import com.drdisagree.teledrive.domain.repository.ProxyRepository
@@ -14,7 +15,6 @@
 import com.drdisagree.teledrive.domain.repository.TelegramAuthRepository
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
-import com.drdisagree.teledrive.core.files.MergedFolders
 import org.koin.core.module.dsl.singleOf
 import org.koin.dsl.bind
 import org.koin.dsl.module
@@ -26,7 +26,6 @@
     singleOf(::FolderOwnershipRepair)
     singleOf(::FileManifestPublisher)
     singleOf(::FolderPathResolver)
-    singleOf(::MergedFolders)
     singleOf(::FolderMerger)
     singleOf(::IndexSnapshot)
     singleOf(::FolderStateSynchronizer)
@@ -36,6 +35,7 @@
     singleOf(::TransferRepositoryImpl) bind TransferRepository::class
     singleOf(::BackupRepositoryImpl) bind BackupRepository::class
     singleOf(::ExclusionRepositoryImpl) bind ExclusionRepository::class
+    singleOf(::IgnoreRepositoryImpl) bind IgnoreRepository::class
     singleOf(::TelegramAuthRepositoryImpl) bind TelegramAuthRepository::class
     singleOf(::TelegramSession)
     singleOf(::ProxyRepositoryImpl) bind ProxyRepository::class
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/SyncRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/SyncRepositoryImpl.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/SyncRepositoryImpl.kt
@@ -150,7 +150,9 @@
             runCatching { folderStateSynchronizer.pull() }
                 .onFailure { SafeLog.w(TAG, "Folder state pull failed", it) }
             folderMerger.mergeDuplicates(chatId)
-            if (folderDao.pendingPublishCount() > 0) publishScheduler.kick()
+            if (folderDao.pendingPublishCount() > 0 ||
+                folderStateSynchronizer.hasPendingIgnoreChanges()
+            ) publishScheduler.kick()
             if (fileDao.fileCount(chatId) == 0) fromSnapshot = applySnapshot(chatId, quiet)
         }
 
@@ -331,7 +333,9 @@
             if (documents.any { it.isFolderState() }) {
                 runCatching { folderStateSynchronizer.pull() }
                     .onFailure { SafeLog.w(TAG, "Folder state pull failed", it) }
-                if (folderDao.pendingPublishCount() > 0) publishScheduler.kick()
+                if (folderDao.pendingPublishCount() > 0 ||
+                    folderStateSynchronizer.hasPendingIgnoreChanges()
+                ) publishScheduler.kick()
             }
 
             val files = documents.filter {
@@ -606,13 +610,7 @@
                 ReconcileResult.UPDATED
             }
 
-            else -> {
-                val liveId = entity.remoteFileId
-                if (liveId != null && liveId != existing.remoteFileId) {
-                    fileDao.setRemoteFileId(existing.id, liveId)
-                }
-                ReconcileResult.UNCHANGED
-            }
+            else -> ReconcileResult.UNCHANGED
         }
     }
 
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TransferRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TransferRepositoryImpl.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TransferRepositoryImpl.kt
@@ -19,6 +19,7 @@
 import com.drdisagree.teledrive.domain.model.TransferState
 import com.drdisagree.teledrive.domain.model.TransferTask
 import com.drdisagree.teledrive.domain.model.TransferType
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.usecase.ValidateUploadUseCase
@@ -38,7 +39,8 @@
     private val settingsRepository: SettingsRepository,
     private val validateUpload: ValidateUploadUseCase,
     private val storageInspector: StorageInspector,
-    private val backupSessionTracker: BackupSessionTracker
+    private val backupSessionTracker: BackupSessionTracker,
+    private val ignoreRepository: IgnoreRepository
 ) : TransferRepository {
 
     private val enqueueLock = Mutex()
@@ -150,6 +152,8 @@
         val limits = currentLimits()
         val prefs = settingsRepository.preferences.first()
         val availableBytes = storageInspector.availableBytes()
+        // Ignored files never enter the queue, whichever button or scan asked for them.
+        val ignored = ignoreRepository.snapshot()
         var queued = 0
         var waiting = 0
 
@@ -164,7 +168,8 @@
             for (fileId in chunk) {
                 if (fileId in alreadyQueued) continue
                 val entity = fileDao.byId(fileId) ?: continue
-                if (entity.localPath == null) continue
+                val entityPath = entity.localPath ?: continue
+                if (ignored.any { it.matches(entityPath, entity.name, entity.sizeBytes) }) continue
                 val scratch = if (prefs.encryptFiles) {
                     minOf(entity.sizeBytes, FileParts.PART_SIZE)
                 } else {
@@ -215,6 +220,9 @@
         if (entity.localPath == null) {
             return AppResult.Failure(AppError.NoLocalCopy)
         }
+        if (ignoreRepository.isIgnored(entity.localPath, entity.name, entity.sizeBytes)) {
+            return AppResult.Failure(AppError.UnsupportedOperation(IGNORED_MESSAGE))
+        }
         transferDao.unfinishedIdsForFiles(listOf(fileId)).firstOrNull()
             ?.let { return AppResult.Success(it) }
 
@@ -383,5 +391,7 @@
         private const val TAG = "TransferRepository"
         private const val STORAGE_MARGIN = 100L * 1024 * 1024
         private const val SQL_BATCH = 500
+        const val IGNORED_MESSAGE =
+            "This file is on the ignore list. Remove it from the ignore list to upload it."
     }
 }
```

</details>

<details><summary><code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TrashRepositoryImpl.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TrashRepositoryImpl.kt
+++ zip/shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/data/repository/TrashRepositoryImpl.kt
@@ -8,7 +8,6 @@
 import com.drdisagree.teledrive.core.publish.PublishScheduler
 import com.drdisagree.teledrive.core.telegram.TelegramClient
 import com.drdisagree.teledrive.core.telegram.TelegramException
-import com.drdisagree.teledrive.core.transfer.PreviewUploader
 import com.drdisagree.teledrive.data.local.dao.BackupDao
 import com.drdisagree.teledrive.data.local.dao.FileDao
 import com.drdisagree.teledrive.data.local.dao.FilePartDao
@@ -16,7 +15,6 @@
 import com.drdisagree.teledrive.data.local.dao.FolderTombstoneDao
 import com.drdisagree.teledrive.data.local.dao.PendingDeleteDao
 import com.drdisagree.teledrive.data.local.dao.ThumbnailDao
-import com.drdisagree.teledrive.data.local.entity.FileEntity
 import com.drdisagree.teledrive.data.local.entity.PendingDeleteEntity
 import com.drdisagree.teledrive.data.local.entity.FolderTombstoneEntity
 import com.drdisagree.teledrive.data.mapper.toDomain
@@ -167,22 +165,12 @@
         return AppResult.Success(Unit)
     }
 
-    private suspend fun iconsKeptElsewhere(entities: List<FileEntity>): Set<String> {
-        val deleting = entities.mapNotNull { it.iconFileId }.groupingBy { it }.eachCount()
-        if (deleting.isEmpty()) return emptySet()
-        val total = deleting.keys.toList().chunked(SQL_BATCH)
-            .flatMap { fileDao.iconReferences(it) }
-            .groupingBy { it }.eachCount()
-        return deleting.filter { (icon, count) -> (total[icon] ?: 0) > count }.keys
-    }
-
     override suspend fun deleteFilesPermanently(ids: List<String>): AppResult<Unit> {
         if (ids.isEmpty()) return AppResult.Success(Unit)
         transferRepository.cancelForFiles(ids)
         val entities = ids.chunked(SQL_BATCH).flatMap { fileDao.byIds(it) }
 
         val parts = ids.chunked(SQL_BATCH).flatMap { filePartDao.partsOfAll(it) }
-        val sharedIcons = iconsKeptElsewhere(entities)
         val remoteByChat = (
                 entities
                     .filter { it.chatId != null && it.messageId != null }
@@ -192,9 +180,8 @@
                             .map { it.chatId!! to it.messageId!! } +
                         entities
                             .filter { it.chatId != null && it.iconFileId != null }
-                            .filter { it.iconFileId !in sharedIcons }
                             .mapNotNull { entity ->
-                                val iconMsgId = entity.iconFileId?.let(PreviewUploader::messageIdOf)
+                                val iconMsgId = entity.iconFileId?.substringAfter(":", "")?.toLongOrNull()
                                 if (iconMsgId != null) entity.chatId!! to iconMsgId else null
                             }
                 )
@@ -266,8 +253,9 @@
 
     /** Only staging copies the app made are removed; the user's own files are never touched. */
     private fun deleteStagedCopy(file: File) {
-        val staging = File(storagePaths.filesDir, IMPORT_DIR)
-        if (!file.absolutePath.startsWith(staging.absolutePath + File.separator)) return
+        val roots = listOf(File(storagePaths.filesDir, IMPORT_DIR), File(storagePaths.filesDir, "notes"))
+        val candidate = file.canonicalFile
+        if (roots.none { candidate.path.startsWith(it.canonicalPath + File.separator) }) return
         secureFileDeleter.delete(file)
     }
 
```

</details>

<details><summary><code>shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/core/files/FileNameUtilsTest.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/core/files/FileNameUtilsTest.kt
+++ zip/shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/core/files/FileNameUtilsTest.kt
@@ -1,8 +1,6 @@
 package com.drdisagree.teledrive.core.files
 
 import org.junit.Assert.assertEquals
-import org.junit.Assert.assertFalse
-import org.junit.Assert.assertTrue
 import org.junit.Test
 
 class FileNameUtilsTest {
@@ -10,25 +8,6 @@
     @Test
     fun `sanitize strips invalid characters`() {
         assertEquals("a_b_c_.jpg", FileNameUtils.sanitize("a/b\\c?.jpg"))
-    }
-
-    @Test
-    fun `fit bytes keeps short names`() {
-        assertEquals("photo.jpg", FileNameUtils.fitBytes("photo.jpg", 255))
-    }
-
-    @Test
-    fun `fit bytes trims the base and keeps the extension`() {
-        val result = FileNameUtils.fitBytes("a".repeat(300) + ".jpg", 100)
-        assertEquals("a".repeat(96) + ".jpg", result)
-    }
-
-    @Test
-    fun `fit bytes counts multibyte characters and never splits them`() {
-        val emoji = String(Character.toChars(0x1F600))
-        val result = FileNameUtils.fitBytes(emoji.repeat(100) + ".png", 30)
-        assertEquals(emoji.repeat(6) + ".png", result)
-        assertTrue(result.encodeToByteArray().size <= 30)
     }
 
     @Test
@@ -50,17 +29,6 @@
     }
 
     @Test
-    fun `numbered copies of a name are recognised`() {
-        assertTrue(FileNameUtils.isCopyOf("photo.jpg", "photo.jpg"))
-        assertTrue(FileNameUtils.isCopyOf("photo (12).jpg", "photo.jpg"))
-        assertTrue(FileNameUtils.isCopyOf("notes (1)", "notes"))
-        assertFalse(FileNameUtils.isCopyOf("photo (a).jpg", "photo.jpg"))
-        assertFalse(FileNameUtils.isCopyOf("photo ().jpg", "photo.jpg"))
-        assertFalse(FileNameUtils.isCopyOf("photo (1).png", "photo.jpg"))
-        assertFalse(FileNameUtils.isCopyOf("photos (1).jpg", "photo.jpg"))
-    }
-
-    @Test
     fun `unique name returns original when free`() {
         assertEquals("free.txt", FileNameUtils.uniqueName("free.txt") { false })
     }
```

</details>

<details><summary><code>shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMergeTest.kt</code> diff</summary>

```diff
--- fork/shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMergeTest.kt
+++ zip/shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/data/repository/FolderStateMergeTest.kt
@@ -97,41 +97,9 @@
     }
 
     @Test
-    fun `a deleted folder with newer contents is kept so they stay nested`() {
+    fun `a newer child of a deleted folder moves to the root`() {
         val merged = merge(
             local = listOf(entry("child", "Kept", parentId = "parent", clock = 3_000)),
-            remote = RemoteFolderState(
-                folders = listOf(entry("parent", "Parent", clock = 1_000)),
-                deleted = listOf(RemoteFolderTombstone("parent", 2_000))
-            )
-        )
-
-        assertEquals("parent", merged.byId("child").parentId)
-        assertTrue(merged.deleted.isEmpty())
-    }
-
-    @Test
-    fun `a newer folder deep inside a deleted one keeps the whole chain`() {
-        val merged = merge(
-            local = emptyList(),
-            localDeleted = listOf(RemoteFolderTombstone("top", 2_000)),
-            remote = RemoteFolderState(
-                folders = listOf(
-                    entry("top", "Camera Roll", clock = 1_000),
-                    entry("year", "2022", parentId = "top", clock = 1_000),
-                    entry("month", "06", parentId = "year", clock = 3_000)
-                )
-            )
-        )
-
-        assertEquals("top", merged.byId("year").parentId)
-        assertEquals("year", merged.byId("month").parentId)
-    }
-
-    @Test
-    fun `a child of a folder deleted with nothing newer moves to the root`() {
-        val merged = merge(
-            local = listOf(entry("child", "Kept", parentId = "parent", clock = 1_500)),
             remote = RemoteFolderState(
                 folders = listOf(entry("parent", "Gone", clock = 1_000)),
                 deleted = listOf(RemoteFolderTombstone("parent", 2_000))
@@ -140,21 +108,6 @@
 
         assertNull(merged.byId("child").parentId)
         assertTrue(merged.folders.none { it.id == "parent" })
-    }
-
-    @Test
-    fun `a folder wrongly moved to the root goes back under its parent`() {
-        val merged = merge(
-            local = listOf(entry("month", "06", clock = 2_000)),
-            remote = RemoteFolderState(
-                folders = listOf(
-                    entry("year", "2022"),
-                    entry("month", "06", parentId = "year", clock = 2_000)
-                )
-            )
-        )
-
-        assertEquals("year", merged.byId("month").parentId)
     }
 
     @Test
```

</details>

<details><summary>deleted file content: <code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/files/MergedFolders.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.files

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class MergedFolders {

    private val survivors = MutableStateFlow<Map<String, String>>(emptyMap())

    fun record(mergedId: String, survivorId: String) {
        survivors.update { it + (mergedId to survivorId) }
    }

    fun survivorOf(folderId: String): String? {
        val map = survivors.value
        var current = map[folderId] ?: return null
        repeat(MAX_HOPS) {
            current = map[current] ?: return current
        }
        return current
    }

    private companion object {
        const val MAX_HOPS = 64
    }
}

```

</details>

<details><summary>deleted file content: <code>shared/src/commonMain/kotlin/com/drdisagree/teledrive/core/media/ThumbnailSupport.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.media

import com.drdisagree.teledrive.core.files.MimeTypes

object ThumbnailSupport {

    private val EMBEDDED_PREVIEW_EXTENSIONS = setOf(
        "epub",
        "docx", "docm", "dotx", "xlsx", "xlsm", "xltx", "pptx", "pptm", "ppsx", "potx",
        "odt", "ods", "odp", "odg", "ott", "ots", "otp"
    )

    fun supports(fileName: String, mimeType: String): Boolean =
        MimeTypes.isImage(mimeType) ||
                MimeTypes.isVideo(mimeType) ||
                MimeTypes.isAudio(mimeType) ||
                MimeTypes.isPdf(mimeType) ||
                MimeTypes.isText(mimeType) ||
                MimeTypes.isApk(mimeType, fileName) ||
                hasEmbeddedPreview(fileName)

    fun hasEmbeddedPreview(fileName: String): Boolean =
        fileName.substringAfterLast('.', "").lowercase() in EMBEDDED_PREVIEW_EXTENSIONS
}

```

</details>

<details><summary>deleted file content: <code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/AudioArtworkTest.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.media

import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.io.File
import java.nio.file.Files

class AudioArtworkTest {

    private val workDir: File = Files.createTempDirectory("artwork").toFile()
    private val image = byteArrayOf(9, 8, 7, 6, 5)

    @After
    fun tearDown() {
        workDir.deleteRecursively()
    }

    @Test
    fun `mp3 cover comes from the id3 apic frame`() {
        val frameBody = bytes {
            writeByte(0)
            writeBytes("image/jpeg"); writeByte(0)
            writeByte(3)
            writeBytes("front"); writeByte(0)
            write(image)
        }
        val tag = bytes {
            writeBytes("TIT2"); writeInt(3); writeShort(0); writeByte(0); writeBytes("hi")
            writeBytes("APIC"); writeInt(frameBody.size); writeShort(0); write(frameBody)
        }
        val file = write("a.mp3", bytes {
            writeBytes("ID3"); writeByte(3); writeByte(0); writeByte(0)
            write(syncSafe(tag.size))
            write(tag)
            write(ByteArray(16))
        })

        assertArrayEquals(image, AudioArtwork.extract(file))
    }

    @Test
    fun `flac cover comes from the picture block`() {
        val picture = bytes {
            writeInt(3)
            writeInt(9); writeBytes("image/png")
            writeInt(0)
            writeInt(1); writeInt(1); writeInt(24); writeInt(0)
            writeInt(image.size); write(image)
        }
        val file = write("a.flac", bytes {
            writeBytes("fLaC")
            write(byteArrayOf(0, 0, 0, 2)); write(ByteArray(2))
            write(byteArrayOf(0x86.toByte())); write(int24(picture.size)); write(picture)
        })

        assertArrayEquals(image, AudioArtwork.extract(file))
    }

    @Test
    fun `m4a cover comes from the covr atom`() {
        val data = atom("data", bytes { writeInt(13); writeInt(0); write(image) })
        val meta = atom("meta", bytes { writeInt(0); write(atom("ilst", atom("covr", data))) })
        val file = write("a.m4a", bytes {
            write(atom("ftyp", "M4A ".toByteArray()))
            write(atom("mdat", ByteArray(32)))
            write(atom("moov", atom("udta", meta)))
        })

        assertArrayEquals(image, AudioArtwork.extract(file))
    }

    @Test
    fun `audio without art gives nothing`() {
        assertNull(AudioArtwork.extract(write("a.wav", "RIFF0000WAVE".toByteArray())))
    }

    private fun atom(type: String, body: ByteArray): ByteArray = bytes {
        writeInt(body.size + 8); writeBytes(type); write(body)
    }

    private fun syncSafe(value: Int) = byteArrayOf(
        (value shr 21 and 0x7F).toByte(), (value shr 14 and 0x7F).toByte(),
        (value shr 7 and 0x7F).toByte(), (value and 0x7F).toByte()
    )

    private fun int24(value: Int) = byteArrayOf(
        (value shr 16).toByte(), (value shr 8).toByte(), value.toByte()
    )

    private fun bytes(block: DataOutputStream.() -> Unit): ByteArray =
        ByteArrayOutputStream().also { DataOutputStream(it).use(block) }.toByteArray()

    private fun write(name: String, content: ByteArray): File =
        File(workDir, name).apply { writeBytes(content) }
}

```

</details>

<details><summary>deleted file content: <code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/media/EmbeddedPreviewTest.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.media

import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.io.File
import java.nio.file.Files
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class EmbeddedPreviewTest {

    private val workDir: File = Files.createTempDirectory("embedded").toFile()
    private val image = byteArrayOf(1, 2, 3, 4)

    @After
    fun tearDown() {
        workDir.deleteRecursively()
    }

    @Test
    fun `epub cover comes from the cover-image item`() {
        val epub = zip(
            "book.epub",
            "META-INF/container.xml" to """<container><rootfiles><rootfile full-path="OEBPS/content.opf"/></rootfiles></container>""",
            "OEBPS/content.opf" to """<package xmlns="http://www.idpf.org/2007/opf"><manifest><item id="c" href="../images/front%20cover.jpg" media-type="image/jpeg" properties="cover-image"/></manifest></package>"""
        ) { it.putEntry("images/front cover.jpg", image) }

        assertArrayEquals(image, EmbeddedPreview.extract(epub, "book.epub"))
    }

    @Test
    fun `epub2 cover comes from the cover meta`() {
        val epub = zip(
            "book.epub",
            "META-INF/container.xml" to """<container><rootfiles><rootfile full-path="content.opf"/></rootfiles></container>""",
            "content.opf" to """<package><metadata><meta name="cover" content="img"/></metadata><manifest><item id="img" href="art.png" media-type="image/png"/></manifest></package>"""
        ) { it.putEntry("art.png", image) }

        assertArrayEquals(image, EmbeddedPreview.extract(epub, "book.epub"))
    }

    @Test
    fun `odf and office packages use their stored thumbnail`() {
        val odt = zip("a.odt") { it.putEntry("Thumbnails/thumbnail.png", image) }
        val docx = zip("a.docx") { it.putEntry("docProps/thumbnail.jpeg", image) }

        assertArrayEquals(image, EmbeddedPreview.extract(odt, "a.odt"))
        assertArrayEquals(image, EmbeddedPreview.extract(docx, "a.docx"))
    }

    @Test
    fun `packages without a preview give nothing`() {
        val docx = zip("a.docx", "word/document.xml" to "<w/>")

        assertNull(EmbeddedPreview.extract(docx, "a.docx"))
    }

    private fun zip(
        name: String,
        vararg texts: Pair<String, String>,
        extra: (ZipOutputStream) -> Unit = {}
    ): File {
        val file = File(workDir, name)
        ZipOutputStream(file.outputStream()).use { out ->
            texts.forEach { (path, text) -> out.putEntry(path, text.toByteArray()) }
            extra(out)
        }
        return file
    }

    private fun ZipOutputStream.putEntry(path: String, bytes: ByteArray) {
        putNextEntry(ZipEntry(path))
        write(bytes)
        closeEntry()
    }
}

```

</details>

<details><summary>deleted file content: <code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/PreviewUploaderTest.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.transfer

import com.drdisagree.teledrive.core.crypto.StreamCrypto
import com.drdisagree.teledrive.data.local.entity.FileEntity
import com.drdisagree.teledrive.data.repository.FileManifestPublisher
import com.drdisagree.teledrive.data.repository.SyncHarness
import com.drdisagree.teledrive.data.repository.TEST_CHAT
import com.drdisagree.teledrive.domain.model.BackupState
import com.drdisagree.teledrive.domain.model.FileCategory
import com.drdisagree.teledrive.testing.unused
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

class PreviewUploaderTest {

    private val harness = SyncHarness()
    private val database = harness.database
    private val telegram = harness.telegram
    private val workDir: File = Files.createTempDirectory("preview").toFile()
    private val thumbnail = File(workDir, "thumb.jpg").apply { writeText("jpeg") }

    @After
    fun tearDown() {
        harness.close()
        workDir.deleteRecursively()
    }

    @Test
    fun `replacing an apk swaps its icon and deletes the old one`() = runBlocking {
        insert("f1", "app.apk", "application/vnd.android.package-archive", icon = "old:500")

        uploader().attach("f1", TEST_CHAT, encrypt = false, thumbnail.absolutePath, "old:500")

        val icon = database.fileDao().byId("f1")?.iconFileId
        assertTrue(icon != null && icon != "old:500")
        assertTrue(500L in telegram.deletedMessages)
        assertTrue(10L in telegram.editedCaptions)
    }

    @Test
    fun `replacing a file keeps an icon that a copy still uses`() = runBlocking {
        insert("f1", "a.pdf", "application/pdf", icon = "old:500")
        insert("f2", "a (1).pdf", "application/pdf", icon = "old:500", messageId = 11)

        uploader().attach("f1", TEST_CHAT, encrypt = false, thumbnail.absolutePath, "old:500")

        assertNull(database.fileDao().byId("f1")?.iconFileId)
        assertEquals("old:500", database.fileDao().byId("f2")?.iconFileId)
        assertFalse(500L in telegram.deletedMessages)
    }

    @Test
    fun `plain non apk files get no separate icon`() = runBlocking {
        insert("f1", "a.pdf", "application/pdf", icon = null)

        uploader().attach("f1", TEST_CHAT, encrypt = false, thumbnail.absolutePath, null)

        assertNull(database.fileDao().byId("f1")?.iconFileId)
        assertTrue(telegram.uploads.isEmpty())
    }

    private fun uploader() = PreviewUploader(
        telegramClient = telegram,
        wrappedKeyRepository = unused(),
        streamCrypto = StreamCrypto(),
        thumbnailStore = unused(),
        storagePaths = harness.storagePaths,
        fileDao = database.fileDao(),
        thumbnailDao = database.thumbnailDao(),
        thumbnailMemoryCache = unused(),
        manifestPublisher = FileManifestPublisher(
            telegram, harness.codec, harness.folderPaths, database.filePartDao()
        )
    )

    private suspend fun insert(
        id: String,
        name: String,
        mimeType: String,
        icon: String?,
        messageId: Long = 10
    ) {
        database.fileDao().upsert(
            FileEntity(
                id = id,
                folderId = null,
                name = name,
                sizeBytes = 4,
                mimeType = mimeType,
                category = FileCategory.fromMimeType(mimeType),
                localPath = null,
                contentHash = null,
                chatId = TEST_CHAT,
                messageId = messageId,
                remoteFileId = "r$id",
                remoteUniqueId = "u$id",
                backupState = BackupState.BACKED_UP,
                iconFileId = icon,
                createdAt = 1,
                modifiedAt = 1,
                addedAt = 1
            )
        )
    }
}

```

</details>

<details><summary>deleted file content: <code>shared/src/desktopTest/kotlin/com/drdisagree/teledrive/core/transfer/TestPreviewUploader.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.transfer

import com.drdisagree.teledrive.core.crypto.StreamCrypto
import com.drdisagree.teledrive.core.media.ThumbnailMemoryCache
import com.drdisagree.teledrive.core.media.ThumbnailStore
import com.drdisagree.teledrive.core.telegram.TelegramClient
import com.drdisagree.teledrive.data.local.database.TeleDriveDatabase
import com.drdisagree.teledrive.data.remote.telegram.ManifestCodec
import com.drdisagree.teledrive.data.repository.ActiveChannel
import com.drdisagree.teledrive.data.repository.FileManifestPublisher
import com.drdisagree.teledrive.data.repository.FolderPathResolver
import com.drdisagree.teledrive.testing.unused

internal fun testPreviewUploader(
    database: TeleDriveDatabase,
    telegram: TelegramClient = unused(),
    thumbnails: ThumbnailStore = unused()
): PreviewUploader = PreviewUploader(
    telegramClient = telegram,
    wrappedKeyRepository = unused(),
    streamCrypto = StreamCrypto(),
    thumbnailStore = thumbnails,
    storagePaths = unused(),
    fileDao = database.fileDao(),
    thumbnailDao = database.thumbnailDao(),
    thumbnailMemoryCache = object : ThumbnailMemoryCache {
        override fun remove(fileId: String) = Unit
        override fun clear() = Unit
    },
    manifestPublisher = FileManifestPublisher(
        telegram,
        ManifestCodec(StreamCrypto(), unused()),
        FolderPathResolver(
            database.folderDao(),
            ActiveChannel(unused()),
            database.folderTombstoneDao()
        ),
        database.filePartDao()
    )
)

```

</details>

<details><summary>deleted file content: <code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/files/FileCopyFinder.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.files

import java.io.File

object FileCopyFinder {

    fun find(directory: File, fileName: String, sizeBytes: Long, contentHash: String): String? =
        directory.listFiles().orEmpty()
            .filter { it.isFile && it.length() == sizeBytes && FileNameUtils.isCopyOf(it.name, fileName) }
            .sortedBy { it.name.length }
            .firstOrNull { Hashing.sha256(it) == contentHash }
            ?.absolutePath
}

```

</details>

<details><summary>deleted file content: <code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/media/EmbeddedPreview.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.media

import org.w3c.dom.Element
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.URLDecoder
import java.util.zip.ZipFile
import javax.xml.parsers.DocumentBuilderFactory

object EmbeddedPreview {

    private const val MAX_IMAGE_BYTES = 16L * 1024 * 1024
    private const val MAX_XML_BYTES = 2L * 1024 * 1024

    private val PACKAGE_THUMBNAILS = listOf(
        "docProps/thumbnail.jpeg",
        "docProps/thumbnail.jpg",
        "docProps/thumbnail.png",
        "Thumbnails/thumbnail.png"
    )

    private val IMAGE_EXTENSIONS = setOf("jpg", "jpeg", "png", "gif", "webp", "bmp")

    fun extract(file: File, fileName: String): ByteArray? {
        if (!file.isFile || !ThumbnailSupport.hasEmbeddedPreview(fileName)) return null
        return runCatching {
            ZipFile(file).use { zip ->
                if (fileName.substringAfterLast('.').equals("epub", ignoreCase = true)) {
                    epubCover(zip)
                } else {
                    PACKAGE_THUMBNAILS.firstNotNullOfOrNull { readEntry(zip, it, MAX_IMAGE_BYTES) }
                }
            }
        }.getOrNull()
    }

    private fun epubCover(zip: ZipFile): ByteArray? {
        val container = readEntry(zip, "META-INF/container.xml", MAX_XML_BYTES)?.let(::parse)
            ?: return null
        val opfPath = container.elements("rootfile")
            .firstNotNullOfOrNull { it.getAttribute("full-path").takeIf(String::isNotBlank) }
            ?: return null
        val opf = readEntry(zip, opfPath, MAX_XML_BYTES)?.let(::parse) ?: return null
        val items = opf.elements("item")
        val coverId = opf.elements("meta")
            .firstOrNull { it.getAttribute("name") == "cover" }
            ?.getAttribute("content")
        val cover = items.firstOrNull { "cover-image" in it.getAttribute("properties").split(' ') }
            ?: items.firstOrNull { coverId != null && it.getAttribute("id") == coverId }
            ?: items.firstOrNull {
                it.getAttribute("media-type").startsWith("image/") &&
                        (it.getAttribute("id").contains("cover", ignoreCase = true) ||
                                it.getAttribute("href").contains("cover", ignoreCase = true))
            }
            ?: return null
        val href = URLDecoder.decode(cover.getAttribute("href"), "UTF-8")
        if (href.substringAfterLast('.').lowercase() !in IMAGE_EXTENSIONS &&
            !cover.getAttribute("media-type").startsWith("image/")
        ) return null
        return readEntry(zip, resolve(opfPath, href), MAX_IMAGE_BYTES)
    }

    private fun resolve(basePath: String, href: String): String {
        val parts = basePath.substringBeforeLast('/', "").split('/').filter(String::isNotEmpty)
            .toMutableList()
        for (segment in href.split('/')) {
            when (segment) {
                "", "." -> Unit
                ".." -> parts.removeLastOrNull()
                else -> parts += segment
            }
        }
        return parts.joinToString("/")
    }

    private fun readEntry(zip: ZipFile, name: String, limit: Long): ByteArray? {
        val entry = zip.getEntry(name) ?: return null
        if (entry.isDirectory || entry.size > limit) return null
        return zip.getInputStream(entry).use { input ->
            val output = ByteArrayOutputStream()
            val buffer = ByteArray(64 * 1024)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                output.write(buffer, 0, read)
                if (output.size() > limit) return null
            }
            output.toByteArray().takeIf { it.isNotEmpty() }
        }
    }

    private fun parse(bytes: ByteArray): Element? = runCatching {
        val factory = DocumentBuilderFactory.newInstance().apply {
            isNamespaceAware = true
            isExpandEntityReferences = false
            for (feature in DISABLED_FEATURES) runCatching { setFeature(feature, false) }
        }
        factory.newDocumentBuilder().parse(bytes.inputStream()).documentElement
    }.getOrNull()

    private fun Element.elements(localName: String): List<Element> {
        val nodes = getElementsByTagNameNS("*", localName)
        return (0 until nodes.length).mapNotNull { nodes.item(it) as? Element }
    }

    private val DISABLED_FEATURES = listOf(
        "http://xml.org/sax/features/external-general-entities",
        "http://xml.org/sax/features/external-parameter-entities",
        "http://apache.org/xml/features/nonvalidating/load-external-dtd"
    )
}

```

</details>

<details><summary>deleted file content: <code>shared/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/core/transfer/PendingPreview.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.transfer

import com.drdisagree.teledrive.data.local.entity.FileEntity

data class PendingPreview(
    val entity: FileEntity,
    val chatId: Long,
    val encrypt: Boolean,
    val thumbnailPath: String?,
    val previousIcon: String?,
    val contentChanged: Boolean,
    val supersededMessageId: Long?
)

```

</details>

<details><summary>deleted file content: <code>shared/src/jvmCommonTest/kotlin/com/drdisagree/teledrive/core/files/FileCopyFinderTest.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.core.files

import java.io.File
import java.nio.file.Files
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FileCopyFinderTest {

    private val dir: File = Files.createTempDirectory("copies").toFile()
    private val content = byteArrayOf(1, 2, 3)
    private val hash = Hashing.sha256(content.inputStream())!!

    @After
    fun tearDown() {
        dir.deleteRecursively()
    }

    @Test
    fun `a file with the same name and content is found`() {
        File(dir, "a.jpg").writeBytes(content)

        assertEquals(File(dir, "a.jpg").absolutePath, find())
    }

    @Test
    fun `a renamed copy with the same content is found`() {
        File(dir, "a.jpg").writeBytes(byteArrayOf(9, 9, 9))
        File(dir, "a (3).jpg").writeBytes(content)

        assertEquals(File(dir, "a (3).jpg").absolutePath, find())
    }

    @Test
    fun `different content or another name is not a copy`() {
        File(dir, "a.jpg").writeBytes(byteArrayOf(9, 9, 9))
        File(dir, "b.jpg").writeBytes(content)

        assertNull(find())
    }

    @Test
    fun `a missing folder finds nothing`() {
        assertNull(FileCopyFinder.find(File(dir, "missing"), "a.jpg", 3, hash))
    }

    private fun find() = FileCopyFinder.find(dir, "a.jpg", content.size.toLong(), hash)
}

```

</details>

---

# 6. ui (Compose)


## ui (Compose) — only in ZIP (4)

- `A` **ui/src/desktopTest/kotlin/com/drdisagree/teledrive/presentation/common/IgnoredVisibilityTest.kt** (+45 lines)
- `A` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/common/IgnoredVisibility.kt** (+20 lines)
- `A` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/duplicates/DuplicateViewModel.kt** (+203 lines)
- `A` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/duplicates/DuplicatesScreen.kt** (+443 lines)

## ui (Compose) — only in FORK (27)

- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/common/UserNotices.kt** (-16 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/DocumentPreview.kt** (-309 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/KeepHorizontalScroll.kt** (-32 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/SpreadsheetPreview.kt** (-225 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/BlockCollector.kt** (-37 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/CsvReader.kt** (-137 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocBlock.kt** (-23 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocumentContent.kt** (-7 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocumentFormat.kt** (-23 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocumentLimits.kt** (-12 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocxReader.kt** (-313 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/EpubReader.kt** (-53 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/HtmlBlocks.kt** (-449 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdfStyles.kt** (-147 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdfText.kt** (-330 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdpReader.kt** (-26 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdsReader.kt** (-102 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdtReader.kt** (-17 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/PptxReader.kt** (-163 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/RtfReader.kt** (-262 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/SheetContent.kt** (-8 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/TextRun.kt** (-12 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/XlsxReader.kt** (-249 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/XmlDom.kt** (-29 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/XmlElements.kt** (-45 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/ZipPackage.kt** (-93 lines)
- `D` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/theme/PureBlack.kt** (-17 lines)

## ui (Compose) — modified (51)

- `M` **ui/src/commonMain/composeResources/values-es/strings.xml** (+21 / -27)
- `M` **ui/src/commonMain/composeResources/values-id/strings.xml** (+21 / -27)
- `M` **ui/src/commonMain/composeResources/values-it/strings.xml** (+21 / -27)
- `M` **ui/src/commonMain/composeResources/values-pt-rBR/strings.xml** (+21 / -27)
- `M` **ui/src/commonMain/composeResources/values-ru/strings.xml** (+21 / -27)
- `M` **ui/src/commonMain/composeResources/values-zh-rCN/strings.xml** (+21 / -27)
- `M` **ui/src/commonMain/composeResources/values/strings.xml** (+35 / -27)
- `M` **ui/src/desktopTest/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModelTest.kt** (+2 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppUiState.kt** (+0 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppViewModel.kt** (+12 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/TeleDriveApp.kt** (+2 / -31)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionScreen.kt** (+13 / -10)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionType.kt** (+51 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionViewModel.kt** (+38 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/BackupStateBadge.kt** (+170 / -11)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileGridItem.kt** (+13 / -10)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileIcon.kt** (+0 / -41)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileListItem.kt** (+5 / -2)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileThumbnail.kt** (+22 / -4)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderGridItem.kt** (+8 / -0)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderRow.kt** (+5 / -0)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/QrCode.kt** (+0 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/di/SharedUiModule.kt** (+2 / -2)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesScreen.kt** (+45 / -13)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesUiState.kt** (+2 / -2)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesViewModel.kt** (+117 / -41)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryScreen.kt** (+11 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryViewModel.kt** (+37 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeScreen.kt** (+70 / -57)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeViewModel.kt** (+6 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/AppNavHost.kt** (+7 / -17)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/Route.kt** (+5 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingScreen.kt** (+155 / -17)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingStep.kt** (+2 / -0)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingUiState.kt** (+2 / -0)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModel.kt** (+47 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContent.kt** (+0 / -6)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContentResolver.kt** (+54 / -97)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewSequence.kt** (+2 / -0)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewViewModel.kt** (+20 / -25)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/proxy/ProxyScreen.kt** (+0 / -2)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchScreen.kt** (+1 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchViewModel.kt** (+1 / -10)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/AboutSection.kt** (+23 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsSectionScreen.kt** (+15 / -40)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsViewModel.kt** (+15 / -6)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/theme/Theme.kt** (+1 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransferThumbnail.kt** (+2 / -3)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersScreen.kt** (+71 / -2)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersViewModel.kt** (+10 / -1)
- `M` **ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/trash/TrashViewModel.kt** (+14 / -1)

<details><summary><code>ui/src/commonMain/composeResources/values-es/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values-es/strings.xml
+++ zip/ui/src/commonMain/composeResources/values-es/strings.xml
@@ -297,6 +297,8 @@
     <string name="home_status_offline">Sin conexión</string>
     <string name="home_status_rebuilding">Reconstruyendo índice…</string>
     <string name="home_status_syncing">Sincronizando…</string>
+    <string name="home_storage_percent">%1$d%</string>
+    <string name="home_storage_percent_min">&lt;1%</string>
     <string name="home_switched_drive">Cambiaste a %1$s</string>
     <string name="home_transfer_history">Historial de transferencias</string>
     <string name="home_transfer_history_subtitle">Subidas y descargas</string>
@@ -335,6 +337,9 @@
     <string name="files_files_exist_message">Reemplazar mueve los archivos existentes a la Papelera. Conservar ambos sube los archivos nuevos con un número añadido a cada nombre.</string>
     <string name="files_file_replace">Reemplazar</string>
     <string name="files_file_keep_both">Conservar ambos</string>
+    <string name="upload_damaged_title">Subida dañada</string>
+    <string name="upload_damaged_message_one">“%1$s” no se subió correctamente, así que se eliminó la copia dañada. El archivo de este dispositivo se conservó. Reinténtalo desde Transferencias.</string>
+    <string name="upload_damaged_message_many">Estos archivos no se subieron correctamente, así que se eliminaron las copias dañadas. Los archivos de este dispositivo se conservaron. Reinténtalos desde Transferencias.</string>
     <string name="files_import_preparing">Preparando archivos para subir…</string>
     <string name="files_import_restored">Se restauraron %1$d de la papelera</string>
     <string name="files_import_uploading">Subiendo %1$d</string>
@@ -377,9 +382,6 @@
     <string name="files_removed_local_copies">Se quitaron %1$d copias locales</string>
     <string name="files_kept_offline_copies">Se conservaron %1$d archivo(s) disponible(s) sin conexión</string>
     <string name="files_sync_result">%1$d nuevos, %2$d actualizados</string>
-    <string name="upload_damaged_title">Subida dañada</string>
-    <string name="upload_damaged_message_one">“%1$s” no se subió correctamente, así que se eliminó la copia dañada. El archivo de este dispositivo se conservó. Reinténtalo desde Transferencias.</string>
-    <string name="upload_damaged_message_many">Estos archivos no se subieron correctamente, así que se eliminaron las copias dañadas. Los archivos de este dispositivo se conservaron. Reinténtalos desde Transferencias.</string>
 
     <!-- File and folder info -->
     <string name="info_added">Agregado</string>
@@ -473,10 +475,6 @@
     <string name="preview_previous">Archivo anterior</string>
     <string name="preview_progress_bytes">%1$s de %2$s</string>
     <string name="preview_read_failed">No se pudo leer el archivo</string>
-    <string name="preview_document_failed">No se pudo leer este documento</string>
-    <string name="preview_document_empty">Este documento no tiene nada que mostrar</string>
-    <string name="preview_document_truncated">Solo se muestra la primera parte de este documento</string>
-    <string name="preview_slide">Diapositiva %1$d</string>
     <string name="preview_remove_favorites">Quitar de favoritos</string>
     <string name="preview_removed_favorites">Quitado de favoritos</string>
     <string name="preview_requires_download">Este archivo ocupa %1$s y no está descargado en este dispositivo.</string>
@@ -486,9 +484,6 @@
     <string name="preview_unarchive">Desarchivar</string>
     <string name="preview_unarchived">Desarchivado</string>
     <string name="preview_unhidden">Visible</string>
-    <string name="preview_play_in_another_app">Reproducir en otra app</string>
-    <string name="preview_no_player_app">Ninguna app de este dispositivo puede reproducir esto</string>
-    <string name="preview_stream_failed">No se pudo iniciar la transmisión</string>
 
     <!-- Player -->
     <string name="player_audio_track">Pista de audio</string>
@@ -502,6 +497,9 @@
     <string name="player_volume">Volumen</string>
     <string name="player_track_unsupported">No compatible con este dispositivo</string>
     <string name="player_codec_unsupported">Este dispositivo no puede decodificar este video. Descárgalo y reprodúcelo en otra app.</string>
+    <string name="preview_play_in_another_app">Reproducir en otra app</string>
+    <string name="preview_no_player_app">Ninguna app de este dispositivo puede reproducir esto</string>
+    <string name="preview_stream_failed">No se pudo iniciar la transmisión</string>
     <string name="player_exit_full_screen">Salir de pantalla completa</string>
     <string name="player_fewer_controls">Menos controles</string>
     <string name="player_full_screen">Pantalla completa</string>
@@ -610,10 +608,6 @@
     <string name="channels_rename_drive">Cambiar nombre de la unidad</string>
     <string name="channels_renames_channel_telegram_well">También cambia el nombre del canal en Telegram.</string>
     <string name="channels_renaming">Cambiando el nombre</string>
-    <string name="channels_change_picture">Cambiar imagen</string>
-    <string name="channels_choose_from_device">Elegir del dispositivo</string>
-    <string name="channels_remove_picture">Quitar imagen</string>
-    <string name="channels_updating_picture">Actualizando imagen…</string>
 
     <!-- Settings home -->
     <string name="settings">Ajustes</string>
@@ -659,7 +653,6 @@
     <string name="settings_add_another_folder">Agregar otra carpeta</string>
     <string name="settings_automatic_backup">Respaldo automático</string>
     <string name="settings_back_new_media_instantly">Respaldar archivos multimedia nuevos al instante</string>
-    <string name="settings_back_new_files_instantly">Hacer copia de archivos nuevos al instante</string>
     <string name="settings_backup_folders_title">Carpetas de respaldo</string>
     <string name="settings_group_style">Estilo</string>
     <string name="settings_group_layout">Diseño</string>
@@ -680,11 +673,8 @@
     <string name="settings_remove_backup_folder">¿Quitar la carpeta de respaldo?</string>
     <string name="settings_skip_files_larger_than">Omitir archivos mayores de</string>
     <string name="settings_uploads_photos_videos_soon">Sube fotos y videos en cuanto aparecen</string>
-    <string name="settings_uploads_new_files_soon">Sube los archivos nuevos y modificados en cuanto aparecen</string>
     <string name="settings_wi_fi_only">Respaldar solo con Wi-Fi</string>
     <string name="settings_wi_fi_only_summary">Los respaldos automáticos esperan a una red sin límite de datos</string>
-    <string name="settings_start_with_computer">Iniciar con el equipo</string>
-    <string name="settings_start_with_computer_summary">Se abre en la bandeja para que las copias sigan</string>
 
     <!-- Settings: storage -->
     <string name="settings_auto_clear_trash">Vaciado automático de la papelera</string>
@@ -702,8 +692,6 @@
     <string name="settings_clear_thumbnails_title">¿Borrar las miniaturas?</string>
     <string name="settings_free_up_space_started">Liberando espacio en segundo plano</string>
     <string name="settings_free_up_space_title">¿Liberar %1$s?</string>
-    <string name="settings_keep_folder_structure">Mantener estructura de carpetas</string>
-    <string name="settings_keep_folder_structure_summary">Recrea tus carpetas de TeleDrive al descargar. Si está desactivado, los archivos se guardan directamente en la carpeta TeleDrive.</string>
     <string name="settings_delete_after_upload">Eliminar la copia local después del respaldo</string>
     <string name="settings_delete_after_upload_summary">Quita el archivo de este dispositivo una vez guardado en el canal y si su hash sigue coincidiendo. Los archivos disponibles sin conexión nunca se quitan.</string>
     <string name="settings_gallery_previews_regenerated_browse">Las vistas previas de la galería se regenerarán mientras navegas. Tus archivos no se ven afectados.</string>
@@ -750,7 +738,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">Acceso directo a Archivados</string>
     <string name="settings_compact_layout">Diseño compacto</string>
-    <string name="settings_tighter_list_rows_without">Filas de lista más compactas, sin la línea de tamaño y fecha</string>
     <string name="settings_liquid_glass">Vidrio líquido</string>
     <string name="settings_liquid_glass_summary">Efecto de vidrio en la barra de navegación y las barras superiores.</string>
     <string name="settings_liquid_glass_battery_saver">Desactivar con ahorro de batería</string>
@@ -770,8 +757,6 @@
     <string name="settings_theme_color">Color del tema</string>
     <string name="settings_color_style">Estilo de color</string>
     <string name="settings_color_style_system">Sigue los colores del sistema</string>
-    <string name="settings_pure_black">Negro puro</string>
-    <string name="settings_pure_black_summary">Usa un fondo negro en el modo oscuro.</string>
     <string name="settings_app_icon_note_android">Algunos launchers eliminan el acceso directo de la pantalla de inicio al cambiar el icono.</string>
     <string name="settings_app_icon_note_desktop">Cambia el icono de la ventana y de la barra de tareas mientras TeleDrive está en ejecución.</string>
     <string name="language_system">Predeterminado del sistema</string>
@@ -782,6 +767,7 @@
     <string name="language_spanish">Español</string>
     <string name="language_indonesian">Bahasa Indonesia</string>
     <string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">Filas de lista más compactas, sin la línea de tamaño y fecha</string>
     <string name="theme_dark">Oscuro</string>
     <string name="theme_light">Claro</string>
     <string name="theme_system">Seguir el sistema</string>
@@ -943,9 +929,6 @@
     <string name="message_key_restored">Clave de cifrado restaurada, reindexando</string>
     <string name="message_moved_count">Se movieron %1$d</string>
     <string name="message_moved_to_trash">Movido a la papelera</string>
-    <string name="message_folder_deleted">Esta carpeta se eliminó</string>
-    <string name="message_folder_merged">Esta carpeta se combinó con otra carpeta del mismo nombre</string>
-    <string name="message_file_deleted">Este archivo se eliminó</string>
     <string name="message_moved_to_trash_count">%1$d movidos a la papelera</string>
     <string name="message_nothing_to_download">No hay nada que descargar</string>
     <string name="message_rebuild_done">Reconstruido: %1$d agregados, %2$d actualizados, %3$d quitados</string>
@@ -983,7 +966,6 @@
     <string name="error_timed_out">La operación agotó el tiempo de espera</string>
     <string name="error_transfer_incomplete">La transferencia no terminó</string>
     <string name="error_unknown">Algo salió mal</string>
-    <string name="error_image_unreadable">No se pudo leer esa imagen</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1034,6 +1016,15 @@
         <item>Bahasa Indonesia</item>
         <item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">Hacer copia de archivos nuevos al instante</string>
+    <string name="settings_uploads_new_files_soon">Sube los archivos nuevos y modificados en cuanto aparecen</string>
+    <string name="settings_start_with_computer">Iniciar con el equipo</string>
+    <string name="settings_start_with_computer_summary">Se abre en la bandeja para que las copias sigan</string>
+    <string name="channels_change_picture">Cambiar imagen</string>
+    <string name="channels_choose_from_device">Elegir del dispositivo</string>
+    <string name="channels_remove_picture">Quitar imagen</string>
+    <string name="channels_updating_picture">Actualizando imagen…</string>
+    <string name="error_image_unreadable">No se pudo leer esa imagen</string>
     <string-array name="launcher_icon_labels">
         <item>Clásico</item>
         <item>Claro</item>
@@ -1073,4 +1064,7 @@
         <item>Arcoíris</item>
         <item>Macedonia</item>
     </string-array>
+    <string name="about_section_in_app_updates">Actualizaciones en la app</string>
+    <string name="about_in_app_updates">Actualizaciones en la app</string>
+    <string name="about_in_app_updates_summary">Permitir comprobaciones y mostrar avisos de actualización en la app</string>
 </resources>
```

</details>

<details><summary><code>ui/src/commonMain/composeResources/values-id/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values-id/strings.xml
+++ zip/ui/src/commonMain/composeResources/values-id/strings.xml
@@ -286,6 +286,8 @@
     <string name="home_status_offline">Offline</string>
     <string name="home_status_rebuilding">Membangun ulang indeks…</string>
     <string name="home_status_syncing">Menyinkronkan…</string>
+    <string name="home_storage_percent">%1$d%%</string>
+    <string name="home_storage_percent_min">&lt;1%%</string>
     <string name="home_switched_drive">Beralih ke %1$s</string>
     <string name="home_transfer_history">Riwayat transfer</string>
     <string name="home_transfer_history_subtitle">Unggahan dan unduhan</string>
@@ -324,6 +326,9 @@
     <string name="files_files_exist_message">Ganti akan memindahkan file yang ada ke Tempat sampah. Simpan keduanya akan mengunggah file baru dengan tambahan nomor pada setiap namanya.</string>
     <string name="files_file_replace">Ganti</string>
     <string name="files_file_keep_both">Simpan keduanya</string>
+    <string name="upload_damaged_title">Unggahan rusak</string>
+    <string name="upload_damaged_message_one">"%1$s" tidak terunggah dengan benar, jadi salinan yang rusak dihapus. File di perangkat ini tetap disimpan. Coba lagi dari Transfer.</string>
+    <string name="upload_damaged_message_many">File ini tidak terunggah dengan benar, jadi salinan yang rusak dihapus. File di perangkat ini tetap disimpan. Coba lagi dari Transfer.</string>
     <string name="files_import_preparing">Menyiapkan file untuk diunggah…</string>
     <string name="files_import_restored">%1$d dipulihkan dari tempat sampah</string>
     <string name="files_import_uploading">Mengunggah %1$d</string>
@@ -366,9 +371,6 @@
     <string name="files_removed_local_copies">%1$d salinan lokal dihapus</string>
     <string name="files_kept_offline_copies">%1$d file tetap dipertahankan tersedia offline</string>
     <string name="files_sync_result">%1$d baru, %2$d diperbarui</string>
-    <string name="upload_damaged_title">Unggahan rusak</string>
-    <string name="upload_damaged_message_one">"%1$s" tidak terunggah dengan benar, jadi salinan yang rusak dihapus. File di perangkat ini tetap disimpan. Coba lagi dari Transfer.</string>
-    <string name="upload_damaged_message_many">File ini tidak terunggah dengan benar, jadi salinan yang rusak dihapus. File di perangkat ini tetap disimpan. Coba lagi dari Transfer.</string>
 
     <!-- File and folder info -->
     <string name="info_added">Ditambahkan</string>
@@ -462,10 +464,6 @@
     <string name="preview_previous">File sebelumnya</string>
     <string name="preview_progress_bytes">%1$s dari %2$s</string>
     <string name="preview_read_failed">Gagal membaca file</string>
-    <string name="preview_document_failed">Tidak dapat membaca dokumen ini</string>
-    <string name="preview_document_empty">Dokumen ini tidak memiliki isi untuk ditampilkan</string>
-    <string name="preview_document_truncated">Hanya bagian awal dokumen ini yang ditampilkan</string>
-    <string name="preview_slide">Slide %1$d</string>
     <string name="preview_remove_favorites">Hapus dari favorit</string>
     <string name="preview_removed_favorites">Dihapus dari favorit</string>
     <string name="preview_requires_download">File ini berukuran %1$s dan belum diunduh di perangkat ini.</string>
@@ -475,9 +473,6 @@
     <string name="preview_unarchive">Ekstrak arsip</string>
     <string name="preview_unarchived">Diekstrak</string>
     <string name="preview_unhidden">Tidak disembunyikan</string>
-    <string name="preview_play_in_another_app">Putar di aplikasi lain</string>
-    <string name="preview_no_player_app">Tidak ada aplikasi di perangkat ini yang bisa memutarnya</string>
-    <string name="preview_stream_failed">Tidak dapat memulai streaming</string>
 
     <!-- Player -->
     <string name="player_audio_track">Trek audio</string>
@@ -491,6 +486,9 @@
     <string name="player_volume">Volume</string>
     <string name="player_track_unsupported">Tidak didukung pada perangkat ini</string>
     <string name="player_codec_unsupported">Perangkat ini tidak dapat memecahkan kode video ini. Unduh dan putar di aplikasi lain.</string>
+    <string name="preview_play_in_another_app">Putar di aplikasi lain</string>
+    <string name="preview_no_player_app">Tidak ada aplikasi di perangkat ini yang bisa memutarnya</string>
+    <string name="preview_stream_failed">Tidak dapat memulai streaming</string>
     <string name="player_exit_full_screen">Keluar dari layar penuh</string>
     <string name="player_fewer_controls">Sedikit kontrol</string>
     <string name="player_full_screen">Layar penuh</string>
@@ -605,10 +603,6 @@
     <string name="channels_rename_drive">Ganti nama drive</string>
     <string name="channels_renames_channel_telegram_well">Ini juga akan mengganti nama channelnya langsung di Telegram.</string>
     <string name="channels_renaming">Mengganti nama</string>
-    <string name="channels_change_picture">Ubah gambar</string>
-    <string name="channels_choose_from_device">Pilih dari perangkat</string>
-    <string name="channels_remove_picture">Hapus gambar</string>
-    <string name="channels_updating_picture">Memperbarui gambar…</string>
 
     <!-- Settings home -->
     <string name="settings">Pengaturan</string>
@@ -654,7 +648,6 @@
     <string name="settings_add_another_folder">Tambah folder lain</string>
     <string name="settings_automatic_backup">Pencadangan otomatis</string>
     <string name="settings_back_new_media_instantly">Cadangkan file media baru secara instan</string>
-    <string name="settings_back_new_files_instantly">Cadangkan file baru seketika</string>
     <string name="settings_backup_folders_title">Folder pencadangan</string>
     <string name="settings_group_style">Gaya</string>
     <string name="settings_group_layout">Tata letak</string>
@@ -675,11 +668,8 @@
     <string name="settings_remove_backup_folder">Hapus folder cadangan?</string>
     <string name="settings_skip_files_larger_than">Lewati file yang lebih besar dari</string>
     <string name="settings_uploads_photos_videos_soon">Unggah foto dan video segera setelah mereka muncul</string>
-    <string name="settings_uploads_new_files_soon">Mengunggah file baru dan yang berubah segera setelah muncul</string>
     <string name="settings_wi_fi_only">Cadangkan hanya melalui Wi-Fi</string>
     <string name="settings_wi_fi_only_summary">Pencadangan otomatis akan menunggu hingga terhubung ke jaringan tanpa kuota data (unmetered)</string>
-    <string name="settings_start_with_computer">Mulai bersama komputer</string>
-    <string name="settings_start_with_computer_summary">Terbuka di tray agar pencadangan terus berjalan</string>
 
     <!-- Settings: storage -->
     <string name="settings_auto_clear_trash">Kosongkan tempat sampah otomatis</string>
@@ -697,8 +687,6 @@
     <string name="settings_clear_thumbnails_title">Hapus thumbnail?</string>
     <string name="settings_free_up_space_started">Mengosongkan ruang di latar belakang</string>
     <string name="settings_free_up_space_title">Kosongkan %1$s?</string>
-    <string name="settings_keep_folder_structure">Pertahankan struktur folder</string>
-    <string name="settings_keep_folder_structure_summary">Membuat ulang folder TeleDrive saat mengunduh. Jika nonaktif, file disimpan langsung di folder TeleDrive.</string>
     <string name="settings_delete_after_upload">Hapus salinan lokal setelah dicadangkan</string>
     <string name="settings_delete_after_upload_summary">Hapus file dari perangkat setelah tersimpan di channel dan jika hash-nya masih cocok. File yang dijadikan offline tidak akan pernah dihapus.</string>
     <string name="settings_gallery_previews_regenerated_browse">Pratinjau galeri akan dibuat ulang secara otomatis saat Anda menjelajah. File Anda tidak terpengaruh.</string>
@@ -745,7 +733,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">Pintasan ke Arsip</string>
     <string name="settings_compact_layout">Tata letak ringkas (compact)</string>
-    <string name="settings_tighter_list_rows_without">Baris daftar lebih rapat, tanpa informasi ukuran dan tanggal</string>
     <string name="settings_liquid_glass">Kaca cair</string>
     <string name="settings_liquid_glass_summary">Efek kaca pada bilah navigasi dan bilah atas.</string>
     <string name="settings_liquid_glass_battery_saver">Matikan saat penghemat baterai</string>
@@ -765,8 +752,6 @@
     <string name="settings_theme_color">Warna tema</string>
     <string name="settings_color_style">Gaya warna</string>
     <string name="settings_color_style_system">Mengikuti warna sistem</string>
-    <string name="settings_pure_black">Hitam pekat</string>
-    <string name="settings_pure_black_summary">Gunakan latar hitam pada mode gelap.</string>
     <string name="settings_app_icon_note_android">Beberapa launcher menghapus pintasan layar utama saat ikon diganti.</string>
     <string name="settings_app_icon_note_desktop">Mengganti ikon jendela dan taskbar selama TeleDrive berjalan.</string>
     <string name="language_system">Sistem Default</string>
@@ -777,6 +762,7 @@
     <string name="language_spanish">Español</string>
     <string name="language_indonesian">Bahasa Indonesia</string>
     <string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">Baris daftar lebih rapat, tanpa informasi ukuran dan tanggal</string>
     <string name="theme_dark">Gelap</string>
     <string name="theme_light">Terang</string>
     <string name="theme_system">Ikuti Sistem</string>
@@ -938,9 +924,6 @@
     <string name="message_key_restored">Kunci enkripsi berhasil dipulihkan, sedang mengindeks ulang...</string>
     <string name="message_moved_count">%1$d dipindahkan</string>
     <string name="message_moved_to_trash">Dipindahkan ke tempat sampah</string>
-    <string name="message_folder_deleted">Folder ini telah dihapus</string>
-    <string name="message_folder_merged">Folder ini digabungkan dengan folder lain yang bernama sama</string>
-    <string name="message_file_deleted">File ini telah dihapus</string>
     <string name="message_moved_to_trash_count">%1$d dipindahkan ke tempat sampah</string>
     <string name="message_nothing_to_download">Tidak ada file yang perlu diunduh</string>
     <string name="message_rebuild_done">Diindeks ulang: %1$d ditambah, %2$d diupdate, %3$d dihapus</string>
@@ -978,7 +961,6 @@
     <string name="error_timed_out">Proses sudah terlalu lama dan terputus (time out)</string>
     <string name="error_transfer_incomplete">Transfer tidak selesai dengan sempurna</string>
     <string name="error_unknown">Terjadi masalah tak terduga</string>
-    <string name="error_image_unreadable">Tidak dapat membaca gambar itu</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1029,6 +1011,15 @@
         <item>Bahasa Indonesia</item>
         <item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">Cadangkan file baru seketika</string>
+    <string name="settings_uploads_new_files_soon">Mengunggah file baru dan yang berubah segera setelah muncul</string>
+    <string name="settings_start_with_computer">Mulai bersama komputer</string>
+    <string name="settings_start_with_computer_summary">Terbuka di tray agar pencadangan terus berjalan</string>
+    <string name="channels_change_picture">Ubah gambar</string>
+    <string name="channels_choose_from_device">Pilih dari perangkat</string>
+    <string name="channels_remove_picture">Hapus gambar</string>
+    <string name="channels_updating_picture">Memperbarui gambar…</string>
+    <string name="error_image_unreadable">Tidak dapat membaca gambar itu</string>
     <string-array name="launcher_icon_labels">
         <item>Klasik</item>
         <item>Terang</item>
@@ -1068,4 +1059,7 @@
         <item>Pelangi</item>
         <item>Salad buah</item>
     </string-array>
+    <string name="about_section_in_app_updates">Pembaruan dalam aplikasi</string>
+    <string name="about_in_app_updates">Pembaruan dalam aplikasi</string>
+    <string name="about_in_app_updates_summary">Izinkan pemeriksaan pembaruan dan tampilkan pengingat di dalam aplikasi</string>
 </resources>
```

</details>

<details><summary><code>ui/src/commonMain/composeResources/values-it/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values-it/strings.xml
+++ zip/ui/src/commonMain/composeResources/values-it/strings.xml
@@ -297,6 +297,8 @@
     <string name="home_status_offline">Offline</string>
     <string name="home_status_rebuilding">Ricostruzione dell\'indice in corso…</string>
     <string name="home_status_syncing">Sincronizzazione in corso…</string>
+    <string name="home_storage_percent">%1$d %</string>
+    <string name="home_storage_percent_min">&lt;1%</string>
     <string name="home_switched_drive">Passato a %1$s</string>
     <string name="home_transfer_history">Cronologia trasferimenti</string>
     <string name="home_transfer_history_subtitle">Caricamenti e download</string>
@@ -335,6 +337,9 @@
     <string name="files_files_exist_message">Sostituisci sposta i file esistenti nel Cestino. Mantieni entrambi carica i nuovi file con un numero aggiunto a ciascun nome.</string>
     <string name="files_file_replace">Sostituisci</string>
     <string name="files_file_keep_both">Mantieni entrambi</string>
+    <string name="upload_damaged_title">Caricamento danneggiato</string>
+    <string name="upload_damaged_message_one">“%1$s” non è stato caricato correttamente, quindi la copia danneggiata è stata rimossa. Il file su questo dispositivo è stato conservato. Riprova da Trasferimenti.</string>
+    <string name="upload_damaged_message_many">Questi file non sono stati caricati correttamente, quindi le copie danneggiate sono state rimosse. I file su questo dispositivo sono stati conservati. Riprova da Trasferimenti.</string>
     <string name="files_import_preparing">Preparazione dei file per il caricamento…</string>
     <string name="files_import_restored">Ripristinati %1$d elementi dal cestino</string>
     <string name="files_import_uploading">Caricamento di %1$d elementi</string>
@@ -377,9 +382,6 @@
     <string name="files_removed_local_copies">Rimosse %1$d copie locali</string>
     <string name="files_kept_offline_copies">Mantenuti %1$d file disponibili offline</string>
     <string name="files_sync_result">%1$d nuovi, %2$d aggiornati</string>
-    <string name="upload_damaged_title">Caricamento danneggiato</string>
-    <string name="upload_damaged_message_one">“%1$s” non è stato caricato correttamente, quindi la copia danneggiata è stata rimossa. Il file su questo dispositivo è stato conservato. Riprova da Trasferimenti.</string>
-    <string name="upload_damaged_message_many">Questi file non sono stati caricati correttamente, quindi le copie danneggiate sono state rimosse. I file su questo dispositivo sono stati conservati. Riprova da Trasferimenti.</string>
 	
 	<!-- File and folder info -->
     <string name="info_added">Aggiunto</string>
@@ -473,10 +475,6 @@
     <string name="preview_previous">File precedente</string>
     <string name="preview_progress_bytes">%1$s di %2$s</string>
     <string name="preview_read_failed">Impossibile leggere il file</string>
-    <string name="preview_document_failed">Impossibile leggere questo documento</string>
-    <string name="preview_document_empty">Questo documento non ha nulla da mostrare</string>
-    <string name="preview_document_truncated">Viene mostrata solo la prima parte di questo documento</string>
-    <string name="preview_slide">Diapositiva %1$d</string>
     <string name="preview_remove_favorites">Rimuovi dai preferiti</string>
     <string name="preview_removed_favorites">Rimosso dai preferiti</string>
     <string name="preview_requires_download">Questo file è %1$s e non è stato scaricato su questo dispositivo.</string>
@@ -486,9 +484,6 @@
     <string name="preview_unarchive">Estrai archivio</string>
     <string name="preview_unarchived">Estratto</string>
     <string name="preview_unhidden">Reso visibile</string>
-    <string name="preview_play_in_another_app">Riproduci in un\'altra app</string>
-    <string name="preview_no_player_app">Nessuna app su questo dispositivo può riprodurlo</string>
-    <string name="preview_stream_failed">Impossibile avviare lo streaming</string>
 
     <!-- Player -->
     <string name="player_audio_track">Traccia audio</string>
@@ -502,6 +497,9 @@
     <string name="player_volume">Volume</string>
     <string name="player_track_unsupported">Non supportato su questo dispositivo</string>
     <string name="player_codec_unsupported">Questo dispositivo non è in grado di decodificare il video. Scaricalo e riproducilo con un\'altra app.</string>
+    <string name="preview_play_in_another_app">Riproduci in un\'altra app</string>
+    <string name="preview_no_player_app">Nessuna app su questo dispositivo può riprodurlo</string>
+    <string name="preview_stream_failed">Impossibile avviare lo streaming</string>
     <string name="player_exit_full_screen">Esci da schermo intero</string>
     <string name="player_fewer_controls">Meno controlli</string>
     <string name="player_full_screen">Schermo intero</string>
@@ -610,10 +608,6 @@
     <string name="channels_rename_drive">Rinomina drive</string>
     <string name="channels_renames_channel_telegram_well">Rinomina anche il canale su Telegram.</string>
     <string name="channels_renaming">Ridenominazione</string>
-    <string name="channels_change_picture">Cambia immagine</string>
-    <string name="channels_choose_from_device">Scegli dal dispositivo</string>
-    <string name="channels_remove_picture">Rimuovi immagine</string>
-    <string name="channels_updating_picture">Aggiornamento immagine…</string>
 
     <!-- Settings home -->
     <string name="settings">Impostazioni</string>
@@ -659,7 +653,6 @@
     <string name="settings_add_another_folder">Aggiungi un\'altra cartella</string>
     <string name="settings_automatic_backup">Backup automatico</string>
     <string name="settings_back_new_media_instantly">Esegui subito il backup dei nuovi file multimediali</string>
-    <string name="settings_back_new_files_instantly">Esegui subito il backup dei nuovi file</string>
     <string name="settings_backup_folders_title">Cartelle di backup</string>
     <string name="settings_group_style">Stile</string>
     <string name="settings_group_layout">Layout</string>
@@ -680,11 +673,8 @@
     <string name="settings_remove_backup_folder">Rimuovere la cartella di backup?</string>
     <string name="settings_skip_files_larger_than">Ignora file più grandi di</string>
     <string name="settings_uploads_photos_videos_soon">Carica foto e video non appena vengono rilevati</string>
-    <string name="settings_uploads_new_files_soon">Carica i file nuovi e modificati appena compaiono</string>
     <string name="settings_wi_fi_only">Esegui backup solo sotto Wi-Fi</string>
     <string name="settings_wi_fi_only_summary">I backup automatici richiedono una rete senza limiti di traffico</string>
-    <string name="settings_start_with_computer">Avvia con il computer</string>
-    <string name="settings_start_with_computer_summary">Si apre nell\'area di notifica così il backup continua</string>
 	
 	<!-- Settings: storage -->
     <string name="settings_auto_clear_trash">Svuotamento automatico</string>
@@ -702,8 +692,6 @@
     <string name="settings_clear_thumbnails_title">Eliminare le miniature?</string>
     <string name="settings_free_up_space_started">Liberazione di spazio in background</string>
     <string name="settings_free_up_space_title">Liberare %1$s ?</string>
-    <string name="settings_keep_folder_structure">Mantieni struttura delle cartelle</string>
-    <string name="settings_keep_folder_structure_summary">Ricrea le cartelle di TeleDrive durante il download. Se disattivato, i file vengono salvati direttamente nella cartella TeleDrive.</string>
     <string name="settings_delete_after_upload">Elimina copia locale dopo il backup</string>
     <string name="settings_delete_after_upload_summary">Rimuove il file dal dispositivo una volta archiviato nel canale, a condizione che l\'hash corrisponda ancora. I file disponibili offline non vengono mai rimossi.</string>
     <string name="settings_gallery_previews_regenerated_browse">Le anteprime nella galleria verranno rigenerate durante la navigazione. I tuoi file non verranno toccati.</string>
@@ -750,7 +738,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">Collegamento ad "Archiviati"</string>
     <string name="settings_compact_layout">Layout compatto</string>
-    <string name="settings_tighter_list_rows_without">Righe dell\'elenco più ravvicinate, senza l\'indicazione di dimensioni e data</string>
     <string name="settings_liquid_glass">Vetro liquido</string>
     <string name="settings_liquid_glass_summary">Effetto vetro sulla barra di navigazione e sulle barre superiori.</string>
     <string name="settings_liquid_glass_battery_saver">Disattiva con risparmio energetico</string>
@@ -770,8 +757,6 @@
     <string name="settings_theme_color">Colore del tema</string>
     <string name="settings_color_style">Stile colore</string>
     <string name="settings_color_style_system">Segue i colori di sistema</string>
-    <string name="settings_pure_black">Nero puro</string>
-    <string name="settings_pure_black_summary">Usa uno sfondo nero nel tema scuro.</string>
     <string name="settings_app_icon_note_android">Alcuni launcher rimuovono la scorciatoia dalla schermata Home quando l'icona cambia.</string>
     <string name="settings_app_icon_note_desktop">Cambia l'icona della finestra e della barra delle applicazioni mentre TeleDrive è in esecuzione.</string>
     <string name="language_system">Predefinito di sistema</string>
@@ -782,6 +767,7 @@
     <string name="language_spanish">Spagnolo</string>
     <string name="language_indonesian">Indonesiano</string>
 	<string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">Righe dell\'elenco più ravvicinate, senza l\'indicazione di dimensioni e data</string>
     <string name="theme_dark">Scuro</string>
     <string name="theme_light">Chiaro</string>
     <string name="theme_system">Segui le impostazioni di sistema</string>
@@ -943,9 +929,6 @@
     <string name="message_key_restored">Chiave di crittografia ripristinata, reindicizzazione in corso</string>
     <string name="message_moved_count">Spostati: %1$d</string>
     <string name="message_moved_to_trash">Spostato nel cestino</string>
-    <string name="message_folder_deleted">Questa cartella è stata eliminata</string>
-    <string name="message_folder_merged">Questa cartella è stata unita a un'altra cartella con lo stesso nome</string>
-    <string name="message_file_deleted">Questo file è stato eliminato</string>
     <string name="message_moved_to_trash_count">%1$d elementi spostati nel cestino</string>
     <string name="message_nothing_to_download">Nulla da scaricare</string>
     <string name="message_rebuild_done">Ricostruito: %1$d aggiunti, %2$d aggiornati, %3$d rimossi</string>
@@ -983,7 +966,6 @@
     <string name="error_timed_out">Operazione scaduta</string>
     <string name="error_transfer_incomplete">Trasferimento non completato</string>
     <string name="error_unknown">Qualcosa è andato storto</string>
-    <string name="error_image_unreadable">Impossibile leggere l\'immagine</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1034,6 +1016,15 @@
         <item>Bahasa Indonesia</item>
 		<item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">Esegui subito il backup dei nuovi file</string>
+    <string name="settings_uploads_new_files_soon">Carica i file nuovi e modificati appena compaiono</string>
+    <string name="settings_start_with_computer">Avvia con il computer</string>
+    <string name="settings_start_with_computer_summary">Si apre nell\'area di notifica così il backup continua</string>
+    <string name="channels_change_picture">Cambia immagine</string>
+    <string name="channels_choose_from_device">Scegli dal dispositivo</string>
+    <string name="channels_remove_picture">Rimuovi immagine</string>
+    <string name="channels_updating_picture">Aggiornamento immagine…</string>
+    <string name="error_image_unreadable">Impossibile leggere l\'immagine</string>
     <string-array name="launcher_icon_labels">
         <item>Classica</item>
         <item>Chiara</item>
@@ -1073,5 +1064,8 @@
         <item>Arcobaleno</item>
         <item>Macedonia</item>
     </string-array>
+    <string name="about_section_in_app_updates">Aggiornamenti in-app</string>
+    <string name="about_in_app_updates">Aggiornamenti in-app</string>
+    <string name="about_in_app_updates_summary">Consenti il controllo degli aggiornamenti e mostra avvisi nell'app</string>
 </resources>
 	
```

</details>

<details><summary><code>ui/src/commonMain/composeResources/values-pt-rBR/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values-pt-rBR/strings.xml
+++ zip/ui/src/commonMain/composeResources/values-pt-rBR/strings.xml
@@ -297,6 +297,8 @@
     <string name="home_status_offline">Offline</string>
     <string name="home_status_rebuilding">Reconstruindo índice…</string>
     <string name="home_status_syncing">Sincronizando…</string>
+    <string name="home_storage_percent">%1$d%</string>
+    <string name="home_storage_percent_min">&lt;1%</string>
     <string name="home_switched_drive">Alternado para %1$s</string>
     <string name="home_transfer_history">Histórico de transferências</string>
     <string name="home_transfer_history_subtitle">Envios e downloads</string>
@@ -335,6 +337,9 @@
     <string name="files_files_exist_message">Substituir move os arquivos existentes para a Lixeira. Manter ambos envia os novos arquivos com um número em cada nome.</string>
     <string name="files_file_replace">Substituir</string>
     <string name="files_file_keep_both">Manter ambos</string>
+    <string name="upload_damaged_title">Envio danificado</string>
+    <string name="upload_damaged_message_one">“%1$s” não foi enviado corretamente, então a cópia danificada foi removida. O arquivo neste dispositivo foi mantido. Tente novamente em Transferências.</string>
+    <string name="upload_damaged_message_many">Estes arquivos não foram enviados corretamente, então as cópias danificadas foram removidas. Os arquivos neste dispositivo foram mantidos. Tente novamente em Transferências.</string>
     <string name="files_import_preparing">Preparando arquivos para envio…</string>
     <string name="files_import_restored">%1$d restaurados da lixeira</string>
     <string name="files_import_uploading">Enviando %1$d</string>
@@ -377,9 +382,6 @@
     <string name="files_removed_local_copies">%1$d cópias locais removidas</string>
     <string name="files_kept_offline_copies">Mantidos %1$d arquivo(s) disponíveis off-line</string>
     <string name="files_sync_result">%1$d novos, %2$d atualizados</string>
-    <string name="upload_damaged_title">Envio danificado</string>
-    <string name="upload_damaged_message_one">“%1$s” não foi enviado corretamente, então a cópia danificada foi removida. O arquivo neste dispositivo foi mantido. Tente novamente em Transferências.</string>
-    <string name="upload_damaged_message_many">Estes arquivos não foram enviados corretamente, então as cópias danificadas foram removidas. Os arquivos neste dispositivo foram mantidos. Tente novamente em Transferências.</string>
 
     <!-- File and folder info -->
     <string name="info_added">Adicionado</string>
@@ -473,10 +475,6 @@
     <string name="preview_previous">Arquivo anterior</string>
     <string name="preview_progress_bytes">%1$s de %2$s</string>
     <string name="preview_read_failed">Não foi possível ler o arquivo</string>
-    <string name="preview_document_failed">Não foi possível ler este documento</string>
-    <string name="preview_document_empty">Este documento não tem nada para mostrar</string>
-    <string name="preview_document_truncated">Só a primeira parte deste documento é exibida</string>
-    <string name="preview_slide">Slide %1$d</string>
     <string name="preview_remove_favorites">Remover dos favoritos</string>
     <string name="preview_removed_favorites">Removido dos favoritos</string>
     <string name="preview_requires_download">Este arquivo tem %1$s e não foi baixado neste dispositivo.</string>
@@ -486,9 +484,6 @@
     <string name="preview_unarchive">Desarquivar</string>
     <string name="preview_unarchived">Desarquivado</string>
     <string name="preview_unhidden">Reexibido</string>
-    <string name="preview_play_in_another_app">Reproduzir em outro app</string>
-    <string name="preview_no_player_app">Nenhum app neste dispositivo consegue reproduzir isto</string>
-    <string name="preview_stream_failed">Não foi possível iniciar a transmissão</string>
 
     <!-- Player -->
     <string name="player_audio_track">Faixa de áudio</string>
@@ -502,6 +497,9 @@
     <string name="player_volume">Volume</string>
     <string name="player_track_unsupported">Não suportado neste dispositivo</string>
     <string name="player_codec_unsupported">Este dispositivo não consegue decodificar este vídeo. Baixe-o e reproduza-o em outro app.</string>
+    <string name="preview_play_in_another_app">Reproduzir em outro app</string>
+    <string name="preview_no_player_app">Nenhum app neste dispositivo consegue reproduzir isto</string>
+    <string name="preview_stream_failed">Não foi possível iniciar a transmissão</string>
     <string name="player_exit_full_screen">Sair da tela cheia</string>
     <string name="player_fewer_controls">Menos controles</string>
     <string name="player_full_screen">Tela cheia</string>
@@ -610,10 +608,6 @@
     <string name="channels_rename_drive">Renomear drive</string>
     <string name="channels_renames_channel_telegram_well">Também renomeia o canal no Telegram.</string>
     <string name="channels_renaming">Renomeando</string>
-    <string name="channels_change_picture">Alterar imagem</string>
-    <string name="channels_choose_from_device">Escolher do dispositivo</string>
-    <string name="channels_remove_picture">Remover imagem</string>
-    <string name="channels_updating_picture">Atualizando imagem…</string>
 
     <!-- Settings home -->
     <string name="settings">Configurações</string>
@@ -659,7 +653,6 @@
     <string name="settings_add_another_folder">Adicionar outra pasta</string>
     <string name="settings_automatic_backup">Backup automático</string>
     <string name="settings_back_new_media_instantly">Fazer backup de novas mídias imediatamente</string>
-    <string name="settings_back_new_files_instantly">Fazer backup de novos arquivos na hora</string>
     <string name="settings_backup_folders_title">Pastas de backup</string>
     <string name="settings_group_style">Estilo</string>
     <string name="settings_group_layout">Layout</string>
@@ -680,11 +673,8 @@
     <string name="settings_remove_backup_folder">Remover pasta de backup?</string>
     <string name="settings_skip_files_larger_than">Ignorar arquivos maiores que</string>
     <string name="settings_uploads_photos_videos_soon">Envia fotos e vídeos assim que forem adicionados</string>
-    <string name="settings_uploads_new_files_soon">Envia arquivos novos e alterados assim que aparecem</string>
     <string name="settings_wi_fi_only">Fazer backup apenas por Wi-Fi</string>
     <string name="settings_wi_fi_only_summary">Backups automáticos aguardam uma conexão não tarifada</string>
-    <string name="settings_start_with_computer">Iniciar com o computador</string>
-    <string name="settings_start_with_computer_summary">Abre na bandeja para o backup continuar</string>
 
     <!-- Settings: storage -->
     <string name="settings_auto_clear_trash">Limpar lixeira automaticamente</string>
@@ -702,8 +692,6 @@
     <string name="settings_clear_thumbnails_title">Limpar miniaturas?</string>
     <string name="settings_free_up_space_started">Liberando espaço em segundo plano</string>
     <string name="settings_free_up_space_title">Liberar %1$s?</string>
-    <string name="settings_keep_folder_structure">Manter estrutura de pastas</string>
-    <string name="settings_keep_folder_structure_summary">Recria suas pastas do TeleDrive ao baixar. Quando desativado, os arquivos são salvos direto na pasta TeleDrive.</string>
     <string name="settings_delete_after_upload">Excluir cópia local após o backup</string>
     <string name="settings_delete_after_upload_summary">Remove o arquivo deste dispositivo assim que ele estiver armazenado no canal e o hash ainda corresponder. Arquivos disponíveis off-line nunca são removidos.</string>
     <string name="settings_gallery_previews_regenerated_browse">As pré-visualizações da galeria serão geradas novamente conforme você navega. Seus arquivos não serão afetados.</string>
@@ -750,7 +738,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">Atalho para Arquivados</string>
     <string name="settings_compact_layout">Layout compacto</string>
-    <string name="settings_tighter_list_rows_without">Linhas de lista mais compactas, sem exibir tamanho e data</string>
     <string name="settings_liquid_glass">Vidro líquido</string>
     <string name="settings_liquid_glass_summary">Efeito de vidro na barra de navegação e nas barras superiores.</string>
     <string name="settings_liquid_glass_battery_saver">Desativar na economia de bateria</string>
@@ -770,8 +757,6 @@
     <string name="settings_theme_color">Cor do tema</string>
     <string name="settings_color_style">Estilo de cor</string>
     <string name="settings_color_style_system">Segue as cores do sistema</string>
-    <string name="settings_pure_black">Preto puro</string>
-    <string name="settings_pure_black_summary">Usa fundo preto no modo escuro.</string>
     <string name="settings_app_icon_note_android">Alguns launchers removem o atalho da tela inicial quando o ícone muda.</string>
     <string name="settings_app_icon_note_desktop">Muda o ícone da janela e da barra de tarefas enquanto o TeleDrive está em execução.</string>
     <string name="language_system">Padrão do sistema</string>
@@ -782,6 +767,7 @@
     <string name="language_spanish">Español</string>
     <string name="language_indonesian">Bahasa Indonesia</string>
     <string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">Linhas de lista mais compactas, sem exibir tamanho e data</string>
     <string name="theme_dark">Escuro</string>
     <string name="theme_light">Claro</string>
     <string name="theme_system">Seguir o sistema</string>
@@ -940,9 +926,6 @@
     <string name="message_key_restored">Chave de criptografia restaurada; reindexando</string>
     <string name="message_moved_count">%1$d movidos</string>
     <string name="message_moved_to_trash">Movido para a lixeira</string>
-    <string name="message_folder_deleted">Esta pasta foi excluída</string>
-    <string name="message_folder_merged">Esta pasta foi mesclada com outra pasta de mesmo nome</string>
-    <string name="message_file_deleted">Este arquivo foi excluído</string>
     <string name="message_moved_to_trash_count">%1$d movidos para a lixeira</string>
     <string name="message_nothing_to_download">Nada para baixar</string>
     <string name="message_rebuild_done">Reconstruído: %1$d adicionados, %2$d atualizados, %3$d removidos</string>
@@ -980,7 +963,6 @@
     <string name="error_timed_out">A operação expirou</string>
     <string name="error_transfer_incomplete">A transferência não foi concluída</string>
     <string name="error_unknown">Ocorreu um erro</string>
-    <string name="error_image_unreadable">Não foi possível ler essa imagem</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1031,6 +1013,15 @@
         <item>Bahasa Indonesia</item>
         <item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">Fazer backup de novos arquivos na hora</string>
+    <string name="settings_uploads_new_files_soon">Envia arquivos novos e alterados assim que aparecem</string>
+    <string name="settings_start_with_computer">Iniciar com o computador</string>
+    <string name="settings_start_with_computer_summary">Abre na bandeja para o backup continuar</string>
+    <string name="channels_change_picture">Alterar imagem</string>
+    <string name="channels_choose_from_device">Escolher do dispositivo</string>
+    <string name="channels_remove_picture">Remover imagem</string>
+    <string name="channels_updating_picture">Atualizando imagem…</string>
+    <string name="error_image_unreadable">Não foi possível ler essa imagem</string>
     <string-array name="launcher_icon_labels">
         <item>Clássico</item>
         <item>Claro</item>
@@ -1070,4 +1061,7 @@
         <item>Arco-íris</item>
         <item>Salada de frutas</item>
     </string-array>
+    <string name="about_section_in_app_updates">Atualizações no aplicativo</string>
+    <string name="about_in_app_updates">Atualizações no aplicativo</string>
+    <string name="about_in_app_updates_summary">Permitir verificação de atualizações e mostrar avisos no aplicativo</string>
 </resources>
```

</details>

<details><summary><code>ui/src/commonMain/composeResources/values-ru/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values-ru/strings.xml
+++ zip/ui/src/commonMain/composeResources/values-ru/strings.xml
@@ -325,6 +325,8 @@
     <string name="home_status_offline">Офлайн</string>
     <string name="home_status_rebuilding">Переиндексация…</string>
     <string name="home_status_syncing">Синхронизация…</string>
+    <string name="home_storage_percent">%1$d%</string>
+    <string name="home_storage_percent_min">&lt;1%</string>
     <string name="home_switched_drive">Переключено на %1$s</string>
     <string name="home_transfer_history">История передач</string>
     <string name="home_transfer_history_subtitle">Загрузки и скачивания</string>
@@ -363,6 +365,9 @@
     <string name="files_files_exist_message">При замене существующие файлы переместятся в корзину. Если оставить оба, новые файлы загрузятся с номером в названии.</string>
     <string name="files_file_replace">Заменить</string>
     <string name="files_file_keep_both">Оставить оба</string>
+    <string name="upload_damaged_title">Загрузка повреждена</string>
+    <string name="upload_damaged_message_one">«%1$s» загрузился с ошибкой, поэтому повреждённая копия удалена. Файл на этом устройстве сохранён. Повторите загрузку в разделе «Передачи».</string>
+    <string name="upload_damaged_message_many">Эти файлы загрузились с ошибкой, поэтому повреждённые копии удалены. Файлы на этом устройстве сохранены. Повторите загрузку в разделе «Передачи».</string>
     <string name="files_import_preparing">Подготовка файлов к загрузке…</string>
     <string name="files_import_restored">Восстановлено %1$d из корзины</string>
     <string name="files_import_uploading">Загрузка %1$d</string>
@@ -405,9 +410,6 @@
     <string name="files_removed_local_copies">Удалено локальных копий: %1$d</string>
     <string name="files_kept_offline_copies">Сохранено файлов, доступных офлайн: %1$d</string>
     <string name="files_sync_result">Новых: %1$d, обновлено: %2$d</string>
-    <string name="upload_damaged_title">Загрузка повреждена</string>
-    <string name="upload_damaged_message_one">«%1$s» загрузился с ошибкой, поэтому повреждённая копия удалена. Файл на этом устройстве сохранён. Повторите загрузку в разделе «Передачи».</string>
-    <string name="upload_damaged_message_many">Эти файлы загрузились с ошибкой, поэтому повреждённые копии удалены. Файлы на этом устройстве сохранены. Повторите загрузку в разделе «Передачи».</string>
 
     <!-- File and folder info -->
     <string name="info_added">Добавлен</string>
@@ -501,10 +503,6 @@
     <string name="preview_previous">Предыдущий файл</string>
     <string name="preview_progress_bytes">%1$s из %2$s</string>
     <string name="preview_read_failed">Не удалось прочитать файл</string>
-    <string name="preview_document_failed">Не удалось прочитать документ</string>
-    <string name="preview_document_empty">В этом документе нечего показать</string>
-    <string name="preview_document_truncated">Показана только первая часть документа</string>
-    <string name="preview_slide">Слайд %1$d</string>
     <string name="preview_remove_favorites">Убрать из избранного</string>
     <string name="preview_removed_favorites">Убрано из избранного</string>
     <string name="preview_requires_download">Этот файл весит %1$s и еще не скачан на устройство.</string>
@@ -514,9 +512,6 @@
     <string name="preview_unarchive">Разархивировать</string>
     <string name="preview_unarchived">Извлечено из архива</string>
     <string name="preview_unhidden">Отображено</string>
-    <string name="preview_play_in_another_app">Воспроизвести в другом приложении</string>
-    <string name="preview_no_player_app">На этом устройстве нет приложения для воспроизведения</string>
-    <string name="preview_stream_failed">Не удалось запустить трансляцию</string>
 
     <!-- Player -->
     <string name="player_audio_track">Аудиодорожка</string>
@@ -530,6 +525,9 @@
     <string name="player_volume">Громкость</string>
     <string name="player_track_unsupported">Не поддерживается на этом устройстве</string>
     <string name="player_codec_unsupported">Устройство не может декодировать это видео. Скачайте его и откройте в другом плеере.</string>
+    <string name="preview_play_in_another_app">Воспроизвести в другом приложении</string>
+    <string name="preview_no_player_app">На этом устройстве нет приложения для воспроизведения</string>
+    <string name="preview_stream_failed">Не удалось запустить трансляцию</string>
     <string name="player_exit_full_screen">Выйти из полноэкранного режима</string>
     <string name="player_fewer_controls">Меньше элементов управления</string>
     <string name="player_full_screen">Полный экран</string>
@@ -638,10 +636,6 @@
     <string name="channels_rename_drive">Переименовать диск</string>
     <string name="channels_renames_channel_telegram_well">Переименовывает канал также и в самом Telegram.</string>
     <string name="channels_renaming">Переименование</string>
-    <string name="channels_change_picture">Изменить изображение</string>
-    <string name="channels_choose_from_device">Выбрать на устройстве</string>
-    <string name="channels_remove_picture">Удалить изображение</string>
-    <string name="channels_updating_picture">Обновление изображения…</string>
 
     <!-- Settings home -->
     <string name="settings">Настройки</string>
@@ -687,7 +681,6 @@
     <string name="settings_add_another_folder">Добавить еще папку</string>
     <string name="settings_automatic_backup">Автоматический бэкап</string>
     <string name="settings_back_new_media_instantly">Мгновенный бэкап новых медиафайлов</string>
-    <string name="settings_back_new_files_instantly">Сразу сохранять новые файлы</string>
     <string name="settings_backup_folders_title">Папки для копирования</string>
     <string name="settings_group_style">Оформление</string>
     <string name="settings_group_layout">Макет</string>
@@ -708,11 +701,8 @@
     <string name="settings_remove_backup_folder">Удалить папку из бэкапа?</string>
     <string name="settings_skip_files_larger_than">Пропускать файлы крупнее</string>
     <string name="settings_uploads_photos_videos_soon">Загружает фото и видео сразу при их появлении</string>
-    <string name="settings_uploads_new_files_soon">Загружает новые и изменённые файлы сразу после появления</string>
     <string name="settings_wi_fi_only">Бэкап только по Wi-Fi</string>
     <string name="settings_wi_fi_only_summary">Автоматический бэкап ждет подключения к безлимитной сети</string>
-    <string name="settings_start_with_computer">Запускать вместе с компьютером</string>
-    <string name="settings_start_with_computer_summary">Открывается в трее, чтобы резервное копирование продолжалось</string>
 
     <!-- Settings: storage -->
     <string name="settings_auto_clear_trash">Автоочистка корзины</string>
@@ -730,8 +720,6 @@
     <string name="settings_clear_thumbnails_title">Очистить миниатюры?</string>
     <string name="settings_free_up_space_started">Место освобождается в фоновом режиме</string>
     <string name="settings_free_up_space_title">Освободить %1$s?</string>
-    <string name="settings_keep_folder_structure">Сохранять структуру папок</string>
-    <string name="settings_keep_folder_structure_summary">Воссоздаёт папки TeleDrive при скачивании. Если выключено, файлы сохраняются прямо в папку TeleDrive.</string>
     <string name="settings_delete_after_upload">Удалять локальную копию после бэкапа</string>
     <string name="settings_delete_after_upload_summary">Удаляет файл с этого устройства, когда он сохранён в канале и его хеш совпадает. Файлы, доступные офлайн, не удаляются.</string>
     <string name="settings_gallery_previews_regenerated_browse">Превью в галерее будут пересозданы по мере просмотра. Ваши файлы не затронуты.</string>
@@ -778,7 +766,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">Ярлык архива</string>
     <string name="settings_compact_layout">Компактный вид</string>
-    <string name="settings_tighter_list_rows_without">Компактные строки без размера и даты</string>
     <string name="settings_liquid_glass">Жидкое стекло</string>
     <string name="settings_liquid_glass_summary">Эффект стекла на панели навигации и верхних панелях.</string>
     <string name="settings_liquid_glass_battery_saver">Отключать при энергосбережении</string>
@@ -798,8 +785,6 @@
     <string name="settings_theme_color">Цвет темы</string>
     <string name="settings_color_style">Стиль цвета</string>
     <string name="settings_color_style_system">Следует системным цветам</string>
-    <string name="settings_pure_black">Чисто чёрный</string>
-    <string name="settings_pure_black_summary">Чёрный фон в тёмной теме.</string>
     <string name="settings_app_icon_note_android">Некоторые лаунчеры удаляют ярлык с главного экрана при смене значка.</string>
     <string name="settings_app_icon_note_desktop">Меняет значок окна и панели задач, пока TeleDrive запущен.</string>
     <string name="language_system">Системный (по умолчанию)</string>
@@ -810,6 +795,7 @@
     <string name="language_spanish">Español</string>
     <string name="language_indonesian">Bahasa Indonesia</string>
     <string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">Компактные строки без размера и даты</string>
     <string name="theme_dark">Тёмная</string>
     <string name="theme_light">Светлая</string>
     <string name="theme_system">Системная</string>
@@ -968,9 +954,6 @@
     <string name="message_key_restored">Ключ шифрования восстановлен, переиндексация</string>
     <string name="message_moved_count">Перемещено %1$d</string>
     <string name="message_moved_to_trash">Перемещено в корзину</string>
-    <string name="message_folder_deleted">Эта папка удалена</string>
-    <string name="message_folder_merged">Эта папка объединена с другой папкой с таким же именем</string>
-    <string name="message_file_deleted">Этот файл удалён</string>
     <string name="message_moved_to_trash_count">Перемещено в корзину: %1$d</string>
     <string name="message_nothing_to_download">Нечего скачивать</string>
     <string name="message_rebuild_done">Индексация: добавлено %1$d, обновлено %2$d, удалено %3$d</string>
@@ -1008,7 +991,6 @@
     <string name="error_timed_out">Время ожидания истекло</string>
     <string name="error_transfer_incomplete">Передача не завершилась</string>
     <string name="error_unknown">Что-то пошло не так</string>
-    <string name="error_image_unreadable">Не удалось прочитать изображение</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1059,6 +1041,15 @@
         <item>Bahasa Indonesia</item>
         <item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">Сразу сохранять новые файлы</string>
+    <string name="settings_uploads_new_files_soon">Загружает новые и изменённые файлы сразу после появления</string>
+    <string name="settings_start_with_computer">Запускать вместе с компьютером</string>
+    <string name="settings_start_with_computer_summary">Открывается в трее, чтобы резервное копирование продолжалось</string>
+    <string name="channels_change_picture">Изменить изображение</string>
+    <string name="channels_choose_from_device">Выбрать на устройстве</string>
+    <string name="channels_remove_picture">Удалить изображение</string>
+    <string name="channels_updating_picture">Обновление изображения…</string>
+    <string name="error_image_unreadable">Не удалось прочитать изображение</string>
     <string-array name="launcher_icon_labels">
         <item>Классический</item>
         <item>Светлый</item>
@@ -1098,4 +1089,7 @@
         <item>Радужный</item>
         <item>Фруктовый</item>
     </string-array>
+    <string name="about_section_in_app_updates">Обновления в приложении</string>
+    <string name="about_in_app_updates">Обновления в приложении</string>
+    <string name="about_in_app_updates_summary">Разрешить проверку обновлений и показывать уведомления в приложении</string>
 </resources>
```

</details>

<details><summary><code>ui/src/commonMain/composeResources/values-zh-rCN/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values-zh-rCN/strings.xml
+++ zip/ui/src/commonMain/composeResources/values-zh-rCN/strings.xml
@@ -283,6 +283,8 @@
     <string name="home_status_offline">离线</string>
     <string name="home_status_rebuilding">正在重建索引…</string>
     <string name="home_status_syncing">正在同步…</string>
+    <string name="home_storage_percent">%1$d%</string>
+    <string name="home_storage_percent_min">&lt;1%</string>
     <string name="home_switched_drive">已切换到 %1$s</string>
     <string name="home_transfer_history">传输记录</string>
     <string name="home_transfer_history_subtitle">上传与下载</string>
@@ -321,6 +323,9 @@
     <string name="files_files_exist_message">替换会把现有文件移到回收站。保留两者会上传名称带编号的新文件。</string>
     <string name="files_file_replace">替换</string>
     <string name="files_file_keep_both">保留两者</string>
+    <string name="upload_damaged_title">上传已损坏</string>
+    <string name="upload_damaged_message_one">“%1$s”未正确上传，已删除损坏的副本。此设备上的文件已保留。请在“传输”中重试。</string>
+    <string name="upload_damaged_message_many">这些文件未正确上传，已删除损坏的副本。此设备上的文件已保留。请在“传输”中重试。</string>
     <string name="files_import_preparing">正在准备上传文件…</string>
     <string name="files_import_restored">已从回收站恢复 %1$d 个</string>
     <string name="files_import_uploading">正在上传 %1$d 个</string>
@@ -363,9 +368,6 @@
     <string name="files_removed_local_copies">已移除 %1$d 个本地副本</string>
     <string name="files_kept_offline_copies">已保留 %1$d 个离线可用的文件</string>
     <string name="files_sync_result">%1$d 个新增，%2$d 个更新</string>
-    <string name="upload_damaged_title">上传已损坏</string>
-    <string name="upload_damaged_message_one">“%1$s”未正确上传，已删除损坏的副本。此设备上的文件已保留。请在“传输”中重试。</string>
-    <string name="upload_damaged_message_many">这些文件未正确上传，已删除损坏的副本。此设备上的文件已保留。请在“传输”中重试。</string>
 
     <!-- File and folder info -->
     <string name="info_added">添加时间</string>
@@ -459,10 +461,6 @@
     <string name="preview_previous">上一个文件</string>
     <string name="preview_progress_bytes">%1$s / %2$s</string>
     <string name="preview_read_failed">无法读取文件</string>
-    <string name="preview_document_failed">无法读取此文档</string>
-    <string name="preview_document_empty">此文档没有可显示的内容</string>
-    <string name="preview_document_truncated">仅显示此文档的开头部分</string>
-    <string name="preview_slide">幻灯片 %1$d</string>
     <string name="preview_remove_favorites">从收藏中移除</string>
     <string name="preview_removed_favorites">已从收藏中移除</string>
     <string name="preview_requires_download">此文件大小为 %1$s，且尚未下载到本设备。</string>
@@ -472,9 +470,6 @@
     <string name="preview_unarchive">取消归档</string>
     <string name="preview_unarchived">已取消归档</string>
     <string name="preview_unhidden">已取消隐藏</string>
-    <string name="preview_play_in_another_app">在其他应用中播放</string>
-    <string name="preview_no_player_app">此设备上没有可播放此文件的应用</string>
-    <string name="preview_stream_failed">无法开始串流</string>
 
     <!-- Player -->
     <string name="player_audio_track">音轨</string>
@@ -488,6 +483,9 @@
     <string name="player_volume">音量</string>
     <string name="player_track_unsupported">此设备不支持</string>
     <string name="player_codec_unsupported">此设备无法解码该视频，请下载后用其他应用播放。</string>
+    <string name="preview_play_in_another_app">在其他应用中播放</string>
+    <string name="preview_no_player_app">此设备上没有可播放此文件的应用</string>
+    <string name="preview_stream_failed">无法开始串流</string>
     <string name="player_exit_full_screen">退出全屏</string>
     <string name="player_fewer_controls">收起控制栏</string>
     <string name="player_full_screen">全屏</string>
@@ -596,10 +594,6 @@
     <string name="channels_rename_drive">重命名云端硬盘</string>
     <string name="channels_renames_channel_telegram_well">同时会在 Telegram 中重命名该频道。</string>
     <string name="channels_renaming">正在重命名</string>
-    <string name="channels_change_picture">更换图片</string>
-    <string name="channels_choose_from_device">从设备中选择</string>
-    <string name="channels_remove_picture">移除图片</string>
-    <string name="channels_updating_picture">正在更新图片…</string>
 
     <!-- Settings home -->
     <string name="settings">设置</string>
@@ -645,7 +639,6 @@
     <string name="settings_add_another_folder">添加其他文件夹</string>
     <string name="settings_automatic_backup">自动备份</string>
     <string name="settings_back_new_media_instantly">立即备份新的媒体文件</string>
-    <string name="settings_back_new_files_instantly">立即备份新文件</string>
     <string name="settings_backup_folders_title">备份文件夹</string>
     <string name="settings_group_style">风格</string>
     <string name="settings_group_layout">布局</string>
@@ -666,11 +659,8 @@
     <string name="settings_remove_backup_folder">移除备份文件夹？</string>
     <string name="settings_skip_files_larger_than">跳过大于以下大小的文件</string>
     <string name="settings_uploads_photos_videos_soon">照片和视频一出现就上传</string>
-    <string name="settings_uploads_new_files_soon">新文件或改动的文件出现后立即上传</string>
     <string name="settings_wi_fi_only">仅在 Wi-Fi 下备份</string>
     <string name="settings_wi_fi_only_summary">自动备份会等待不计量网络</string>
-    <string name="settings_start_with_computer">开机时启动</string>
-    <string name="settings_start_with_computer_summary">在托盘中启动，备份持续运行</string>
 
     <!-- Settings: storage -->
     <string name="settings_auto_clear_trash">自动清理回收站</string>
@@ -688,8 +678,6 @@
     <string name="settings_clear_thumbnails_title">清除缩略图？</string>
     <string name="settings_free_up_space_started">正在后台释放空间</string>
     <string name="settings_free_up_space_title">释放 %1$s？</string>
-    <string name="settings_keep_folder_structure">保留文件夹结构</string>
-    <string name="settings_keep_folder_structure_summary">下载时重建 TeleDrive 中的文件夹。关闭后，文件直接保存到 TeleDrive 文件夹。</string>
     <string name="settings_delete_after_upload">备份后删除本地副本</string>
     <string name="settings_delete_after_upload_summary">文件存入频道且哈希仍匹配后，将从本设备移除。离线可用的文件不会被移除。</string>
     <string name="settings_gallery_previews_regenerated_browse">浏览时会重新生成图库预览，你的文件不受影响。</string>
@@ -736,7 +724,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">已归档快捷入口</string>
     <string name="settings_compact_layout">紧凑布局</string>
-    <string name="settings_tighter_list_rows_without">更紧凑的列表行，不显示大小和日期</string>
     <string name="settings_liquid_glass">液态玻璃</string>
     <string name="settings_liquid_glass_summary">导航栏和顶部栏使用玻璃效果。</string>
     <string name="settings_liquid_glass_battery_saver">省电模式下关闭</string>
@@ -756,8 +743,6 @@
     <string name="settings_theme_color">主题颜色</string>
     <string name="settings_color_style">配色风格</string>
     <string name="settings_color_style_system">跟随系统颜色</string>
-    <string name="settings_pure_black">纯黑</string>
-    <string name="settings_pure_black_summary">深色模式下使用纯黑背景。</string>
     <string name="settings_app_icon_note_android">部分启动器会在图标更改时移除主屏幕快捷方式。</string>
     <string name="settings_app_icon_note_desktop">在 TeleDrive 运行时更改窗口和任务栏图标。</string>
     <string name="language_system">跟随系统</string>
@@ -768,6 +753,7 @@
     <string name="language_spanish">Español</string>
     <string name="language_indonesian">Bahasa Indonesia</string>
     <string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">更紧凑的列表行，不显示大小和日期</string>
     <string name="theme_dark">深色</string>
     <string name="theme_light">浅色</string>
     <string name="theme_system">跟随系统</string>
@@ -926,9 +912,6 @@
     <string name="message_key_restored">加密密钥已恢复，正在重建索引</string>
     <string name="message_moved_count">已移动 %1$d 项</string>
     <string name="message_moved_to_trash">已移入回收站</string>
-    <string name="message_folder_deleted">此文件夹已被删除</string>
-    <string name="message_folder_merged">此文件夹已与另一个同名文件夹合并</string>
-    <string name="message_file_deleted">此文件已被删除</string>
     <string name="message_moved_to_trash_count">已移入回收站 %1$d 项</string>
     <string name="message_nothing_to_download">没有可下载的内容</string>
     <string name="message_rebuild_done">重建完成：新增 %1$d 个，更新 %2$d 个，移除 %3$d 个</string>
@@ -966,7 +949,6 @@
     <string name="error_timed_out">操作超时</string>
     <string name="error_transfer_incomplete">传输未完成</string>
     <string name="error_unknown">出了点问题</string>
-    <string name="error_image_unreadable">无法读取该图片</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1017,6 +999,15 @@
         <item>Bahasa Indonesia</item>
         <item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">立即备份新文件</string>
+    <string name="settings_uploads_new_files_soon">新文件或改动的文件出现后立即上传</string>
+    <string name="settings_start_with_computer">开机时启动</string>
+    <string name="settings_start_with_computer_summary">在托盘中启动，备份持续运行</string>
+    <string name="channels_change_picture">更换图片</string>
+    <string name="channels_choose_from_device">从设备中选择</string>
+    <string name="channels_remove_picture">移除图片</string>
+    <string name="channels_updating_picture">正在更新图片…</string>
+    <string name="error_image_unreadable">无法读取该图片</string>
     <string-array name="launcher_icon_labels">
         <item>经典</item>
         <item>浅色</item>
@@ -1056,4 +1047,7 @@
         <item>彩虹</item>
         <item>水果沙拉</item>
     </string-array>
+    <string name="about_section_in_app_updates">应用内更新</string>
+    <string name="about_in_app_updates">应用内更新</string>
+    <string name="about_in_app_updates_summary">允许检查更新并在应用内显示更新提示</string>
 </resources>
```

</details>

<details><summary><code>ui/src/commonMain/composeResources/values/strings.xml</code> diff</summary>

```diff
--- fork/ui/src/commonMain/composeResources/values/strings.xml
+++ zip/ui/src/commonMain/composeResources/values/strings.xml
@@ -297,6 +297,8 @@
     <string name="home_status_offline">Offline</string>
     <string name="home_status_rebuilding">Rebuilding index…</string>
     <string name="home_status_syncing">Syncing…</string>
+    <string name="home_storage_percent">%1$d%</string>
+    <string name="home_storage_percent_min">&lt;1%</string>
     <string name="home_switched_drive">Switched to %1$s</string>
     <string name="home_transfer_history">Transfer history</string>
     <string name="home_transfer_history_subtitle">Uploads and downloads</string>
@@ -335,6 +337,9 @@
     <string name="files_files_exist_message">Replace moves the existing files to Trash. Keep both uploads the new files with a number added to each name.</string>
     <string name="files_file_replace">Replace</string>
     <string name="files_file_keep_both">Keep both</string>
+    <string name="upload_damaged_title">Upload damaged</string>
+    <string name="upload_damaged_message_one">“%1$s” didn't upload correctly, so the broken copy was removed. The file on this device was kept. Retry it from Transfers.</string>
+    <string name="upload_damaged_message_many">These files didn't upload correctly, so the broken copies were removed. The files on this device were kept. Retry them from Transfers.</string>
     <string name="files_import_preparing">Preparing files for upload…</string>
     <string name="files_import_restored">Restored %1$d from trash</string>
     <string name="files_import_uploading">Uploading %1$d</string>
@@ -377,9 +382,6 @@
     <string name="files_removed_local_copies">Removed %1$d local copies</string>
     <string name="files_kept_offline_copies">Kept %1$d file(s) that are available offline</string>
     <string name="files_sync_result">%1$d new, %2$d updated</string>
-    <string name="upload_damaged_title">Upload damaged</string>
-    <string name="upload_damaged_message_one">“%1$s” didn't upload correctly, so the broken copy was removed. The file on this device was kept. Retry it from Transfers.</string>
-    <string name="upload_damaged_message_many">These files didn't upload correctly, so the broken copies were removed. The files on this device were kept. Retry them from Transfers.</string>
 
     <!-- File and folder info -->
     <string name="info_added">Added</string>
@@ -468,15 +470,18 @@
     <string name="preview_open_link">Open link</string>
     <string name="preview_page_number">Page %1$d</string>
     <string name="preview_pdf_open_failed">Could not open PDF</string>
+    <string name="preview_pdf_password_title">Password required</string>
+    <string name="preview_pdf_password_message">Enter the password to open this PDF.</string>
+    <string name="preview_pdf_password_label">Password</string>
+    <string name="preview_pdf_password_wrong">Incorrect password. Try again.</string>
+    <string name="preview_pdf_unlock">Unlock</string>
+    <string name="preview_pdf_show_password">Show password</string>
+    <string name="preview_pdf_hide_password">Hide password</string>
     <string name="preview_playback_speed">Playback speed</string>
     <string name="preview_preparing">Preparing %1$s</string>
     <string name="preview_previous">Previous file</string>
     <string name="preview_progress_bytes">%1$s of %2$s</string>
     <string name="preview_read_failed">Could not read file</string>
-    <string name="preview_document_failed">Couldn't read this document</string>
-    <string name="preview_document_empty">This document has nothing to show</string>
-    <string name="preview_document_truncated">Only the first part of this document is shown</string>
-    <string name="preview_slide">Slide %1$d</string>
     <string name="preview_remove_favorites">Remove from favorites</string>
     <string name="preview_removed_favorites">Removed from favorites</string>
     <string name="preview_requires_download">This file is %1$s and is not downloaded on this device.</string>
@@ -486,9 +491,6 @@
     <string name="preview_unarchive">Unarchive</string>
     <string name="preview_unarchived">Unarchived</string>
     <string name="preview_unhidden">Unhidden</string>
-    <string name="preview_play_in_another_app">Play in another app</string>
-    <string name="preview_no_player_app">No app on this device can play this</string>
-    <string name="preview_stream_failed">Couldn\'t start the stream</string>
 
     <!-- Player -->
     <string name="player_audio_track">Audio track</string>
@@ -502,6 +504,9 @@
     <string name="player_volume">Volume</string>
     <string name="player_track_unsupported">Not supported on this device</string>
     <string name="player_codec_unsupported">This device cannot decode this video. Download it and play it in another app.</string>
+    <string name="preview_play_in_another_app">Play in another app</string>
+    <string name="preview_no_player_app">No app on this device can play this</string>
+    <string name="preview_stream_failed">Couldn\'t start the stream</string>
     <string name="player_exit_full_screen">Exit full screen</string>
     <string name="player_fewer_controls">Fewer controls</string>
     <string name="player_full_screen">Full screen</string>
@@ -610,10 +615,6 @@
     <string name="channels_rename_drive">Rename drive</string>
     <string name="channels_renames_channel_telegram_well">Renames the channel in Telegram as well.</string>
     <string name="channels_renaming">Renaming</string>
-    <string name="channels_change_picture">Change picture</string>
-    <string name="channels_choose_from_device">Choose from device</string>
-    <string name="channels_remove_picture">Remove picture</string>
-    <string name="channels_updating_picture">Updating picture…</string>
 
     <!-- Settings home -->
     <string name="settings">Settings</string>
@@ -659,7 +660,6 @@
     <string name="settings_add_another_folder">Add another folder</string>
     <string name="settings_automatic_backup">Automatic backup</string>
     <string name="settings_back_new_media_instantly">Back up new media instantly</string>
-    <string name="settings_back_new_files_instantly">Back up new files instantly</string>
     <string name="settings_backup_folders_title">Backup folders</string>
     <string name="settings_group_style">Style</string>
     <string name="settings_group_layout">Layout</string>
@@ -680,11 +680,8 @@
     <string name="settings_remove_backup_folder">Remove backup folder?</string>
     <string name="settings_skip_files_larger_than">Skip files larger than</string>
     <string name="settings_uploads_photos_videos_soon">Uploads photos and videos as soon as they appear</string>
-    <string name="settings_uploads_new_files_soon">Uploads new and changed files as soon as they appear</string>
     <string name="settings_wi_fi_only">Back up on Wi-Fi only</string>
     <string name="settings_wi_fi_only_summary">Automatic backups wait for an unmetered network</string>
-    <string name="settings_start_with_computer">Start with computer</string>
-    <string name="settings_start_with_computer_summary">Opens in the tray so backups keep running</string>
 
     <!-- Settings: storage -->
     <string name="settings_auto_clear_trash">Auto-clear trash</string>
@@ -702,8 +699,6 @@
     <string name="settings_clear_thumbnails_title">Clear thumbnails?</string>
     <string name="settings_free_up_space_started">Freeing up space in the background</string>
     <string name="settings_free_up_space_title">Free up %1$s?</string>
-    <string name="settings_keep_folder_structure">Keep folder structure</string>
-    <string name="settings_keep_folder_structure_summary">Recreates your TeleDrive folders when downloading. When off, files are saved directly in the TeleDrive folder.</string>
     <string name="settings_delete_after_upload">Delete local copy after backup</string>
     <string name="settings_delete_after_upload_summary">Removes the file from this device once it is stored in the channel and its hash still matches. Files available offline are never removed.</string>
     <string name="settings_gallery_previews_regenerated_browse">Gallery previews will be regenerated as you browse. Your files are not affected.</string>
@@ -750,7 +745,6 @@
     <!-- Settings: appearance -->
     <string name="settings_archived_shortcut">Archived shortcut</string>
     <string name="settings_compact_layout">Compact layout</string>
-    <string name="settings_tighter_list_rows_without">Tighter list rows without the size and date line</string>
     <string name="settings_liquid_glass">Liquid glass</string>
     <string name="settings_liquid_glass_summary">Glass effect on the navigation bar and toolbars.</string>
     <string name="settings_liquid_glass_battery_saver">Turn off in battery saver</string>
@@ -770,8 +764,6 @@
     <string name="settings_theme_color">Theme color</string>
     <string name="settings_color_style">Color style</string>
     <string name="settings_color_style_system">Follows system colors</string>
-    <string name="settings_pure_black">Pure black</string>
-    <string name="settings_pure_black_summary">Use a black background in dark mode.</string>
     <string name="settings_app_icon_note_android">Some launchers remove the home screen shortcut when the icon changes.</string>
     <string name="settings_app_icon_note_desktop">Changes the window and taskbar icon while TeleDrive is running.</string>
     <string name="language_system">System default</string>
@@ -782,6 +774,7 @@
     <string name="language_spanish">Español</string>
     <string name="language_indonesian">Bahasa Indonesia</string>
     <string name="language_italian">Italiano</string>
+    <string name="settings_tighter_list_rows_without">Tighter list rows without the size and date line</string>
     <string name="theme_dark">Dark</string>
     <string name="theme_light">Light</string>
     <string name="theme_system">Follow system</string>
@@ -943,9 +936,6 @@
     <string name="message_key_restored">Encryption key restored, reindexing</string>
     <string name="message_moved_count">Moved %1$d</string>
     <string name="message_moved_to_trash">Moved to trash</string>
-    <string name="message_folder_deleted">This folder was deleted</string>
-    <string name="message_folder_merged">This folder was merged with another folder of the same name</string>
-    <string name="message_file_deleted">This file was deleted</string>
     <string name="message_moved_to_trash_count">%1$d moved to trash</string>
     <string name="message_nothing_to_download">Nothing to download</string>
     <string name="message_rebuild_done">Rebuilt: %1$d added, %2$d updated, %3$d removed</string>
@@ -983,7 +973,6 @@
     <string name="error_timed_out">The operation timed out</string>
     <string name="error_transfer_incomplete">Transfer did not finish</string>
     <string name="error_unknown">Something went wrong</string>
-    <string name="error_image_unreadable">Couldn\'t read that image</string>
 
     <!-- Settings choice labels -->
     <string-array name="backup_interval_labels">
@@ -1034,6 +1023,22 @@
         <item>Bahasa Indonesia</item>
         <item>Italiano</item>
     </string-array>
+    <string name="settings_back_new_files_instantly">Back up new files instantly</string>
+    <string name="settings_uploads_new_files_soon">Uploads new and changed files as soon as they appear</string>
+    <string name="settings_start_with_computer">Start with computer</string>
+    <string name="settings_start_with_computer_summary">Opens in the tray so backups keep running</string>
+    <string name="channels_change_picture">Change picture</string>
+    <string name="channels_choose_from_device">Choose from device</string>
+    <string name="channels_remove_picture">Remove picture</string>
+    <string name="channels_updating_picture">Updating picture…</string>
+    <string name="error_image_unreadable">Couldn\'t read that image</string>
+    <string name="onboarding_skip">Skip</string>
+    <string name="onboarding_skip_encrypted_title">Skip key restore?</string>
+    <string name="onboarding_skip_encrypted_message">This drive has an encryption key backup. Without restoring it, encrypted files stay locked and the ignore list can't be read. New uploads won't be encrypted. You can restore the key later from Settings → Security.</string>
+    <string name="onboarding_skip_anyway">Skip anyway</string>
+    <string name="onboarding_security_title">Security</string>
+    <string name="onboarding_security_desc">Restore your encryption key if this drive has encrypted files, or set up encryption and app lock. You can change all of this later in Settings.</string>
+    <string name="onboarding_next">Next</string>
     <string-array name="launcher_icon_labels">
         <item>Classic</item>
         <item>Light</item>
@@ -1073,4 +1078,7 @@
         <item>Rainbow</item>
         <item>Fruit salad</item>
     </string-array>
+    <string name="about_section_in_app_updates">In-app updates</string>
+    <string name="about_in_app_updates">In-app updates</string>
+    <string name="about_in_app_updates_summary">Allow update checks and show update prompts inside the app</string>
 </resources>
```

</details>

<details><summary><code>ui/src/desktopTest/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModelTest.kt</code> diff</summary>

```diff
--- fork/ui/src/desktopTest/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModelTest.kt
+++ zip/ui/src/desktopTest/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModelTest.kt
@@ -53,7 +53,8 @@
             maintenanceScheduler = unused(),
             channelRepository = channels,
             standardFolderPaths = unused(),
-            platformCapabilities = FakeCapabilities
+            platformCapabilities = FakeCapabilities,
+            keyBackupRepository = unused()
         )
 
         auth.state.value = TelegramAuthState.Ready
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppUiState.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppUiState.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppUiState.kt
@@ -12,7 +12,6 @@
     val language: AppLanguage = AppLanguage.SYSTEM,
     val themeColor: ThemeColor? = null,
     val themeStyle: ThemeStyle = ThemeStyle.VIBRANT,
-    val pureBlack: Boolean = false,
     val liquidGlass: Boolean = false,
     val compactLayout: Boolean = false,
     val locked: Boolean = false
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/AppViewModel.kt
@@ -89,7 +89,6 @@
             language = prefs.language,
             themeColor = prefs.themeColor,
             themeStyle = prefs.themeStyle,
-            pureBlack = prefs.pureBlack,
             liquidGlass = prefs.liquidGlass && !paused,
             compactLayout = prefs.layoutDensity == LayoutDensity.COMPACT,
             locked = locked
@@ -103,7 +102,13 @@
             val started = telegramAuthRepository.startFromStoredCredentials()
             if (started is AppResult.Failure) _sessionBroken.value = true
         }
-        checkForUpdate()
+        settingsRepository.preferences
+            .map { it.inAppUpdatesEnabled }
+            .distinctUntilChanged()
+            .onEach { enabled ->
+                if (enabled) checkForUpdate() else _pendingUpdate.value = null
+            }
+            .launchIn(viewModelScope)
         telegramAuthRepository.sessionRevoked
             .onEach { if (uiState.value.onboardingComplete) _sessionRevoked.value = true }
             .launchIn(viewModelScope)
@@ -133,6 +138,7 @@
                 }
                 driveReady = true
                 syncRepository.syncOnStart()
+                backupRepository.restoreIgnoredFiles()
                 catchUpBackup()
                 viewModelScope.launch { syncRepository.catchUpWithRemote() }
                 startFollowing()
@@ -177,7 +183,10 @@
     fun checkForUpdate(force: Boolean = false) {
         viewModelScope.launch {
             val prefs = settingsRepository.preferences.first()
-            if (!prefs.onboardingComplete) return@launch
+            if (!prefs.onboardingComplete || !prefs.inAppUpdatesEnabled) {
+                _pendingUpdate.value = null
+                return@launch
+            }
             val elapsed = System.currentTimeMillis() - prefs.lastUpdateCheckAt
             if (!force && elapsed < UPDATE_CHECK_INTERVAL_MS) return@launch
 
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/TeleDriveApp.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/TeleDriveApp.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/TeleDriveApp.kt
@@ -114,12 +114,6 @@
 import kotlinx.coroutines.withTimeoutOrNull
 import org.jetbrains.compose.resources.stringResource
 import org.koin.compose.viewmodel.koinViewModel
-import com.drdisagree.teledrive.presentation.common.CollectSnackbarMessages
-import com.drdisagree.teledrive.presentation.common.UserNotices
-import org.koin.compose.koinInject
-import androidx.compose.ui.unit.Dp
-import androidx.compose.material3.SnackbarHostState
-import androidx.compose.material3.SnackbarHost
 import com.drdisagree.teledrive.presentation.common.platformConfiguration
 import com.drdisagree.teledrive.presentation.navigation.isReadyForNavigation
 
@@ -191,12 +185,7 @@
 
     val liquidGlass = state.liquidGlass && liquidGlassSupported
 
-    TeleDriveTheme(
-        darkTheme = darkTheme,
-        themeColor = state.themeColor,
-        themeStyle = state.themeStyle,
-        pureBlack = state.pureBlack
-    ) {
+    TeleDriveTheme(darkTheme = darkTheme, themeColor = state.themeColor, themeStyle = state.themeStyle) {
         CompositionLocalProvider(
             (LocalLocaleList as ProvidableCompositionLocal<LocaleList>) provides targetLocaleList,
             LocalCompactLayout provides state.compactLayout,
@@ -416,26 +405,8 @@
                     )
                 }
             }
-            NoticeHost(
-                bottomInset = if (!useRail && isTopLevel) BottomBarHeight else 0.dp,
-                modifier = Modifier.align(Alignment.BottomCenter)
-            )
-        }
-    }
-}
-
-@Composable
-private fun NoticeHost(bottomInset: Dp, modifier: Modifier = Modifier) {
-    val notices = koinInject<UserNotices>()
-    val hostState = remember { SnackbarHostState() }
-    CollectSnackbarMessages(notices.messages, hostState)
-    val inset by animateDpAsState(targetValue = bottomInset, label = "noticeInset")
-    SnackbarHost(
-        hostState = hostState,
-        modifier = modifier
-            .windowInsetsPadding(WindowInsets.navigationBars)
-            .padding(bottom = inset)
-    )
+        }
+    }
 }
 
 /** A single pill slides between items instead of each item drawing its own indicator. */
@@ -625,7 +596,7 @@
     }
 }
 
-internal fun navigateTopLevel(
+private fun navigateTopLevel(
     navController: NavHostController,
     tabSwitch: TabSwitch,
     from: Int,
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionScreen.kt
@@ -121,7 +121,7 @@
                             text = if (selectionMode) {
                                 stringResource(Res.string.common_selection_count, selectionCount)
                             } else {
-                                stringResource(viewModel.type.titleRes)
+                                viewModel.type.plainTitle ?: stringResource(viewModel.type.titleRes!!)
                             },
                             maxLines = 1,
                             overflow = TextOverflow.Ellipsis
@@ -183,14 +183,16 @@
                                             }
                                         )
                                     }
-                                    IconButton(onClick = viewModel::removeFromCollection) {
-                                        Icon(
-                                            Icons.Filled.RemoveCircleOutline,
-                                            contentDescription = stringResource(
-                                                Res.string.collection_remove_from,
-                                                stringResource(viewModel.type.titleRes)
+                                    if (viewModel.type.canRemoveFrom) {
+                                        IconButton(onClick = viewModel::removeFromCollection) {
+                                            Icon(
+                                                Icons.Filled.RemoveCircleOutline,
+                                                contentDescription = stringResource(
+                                                    Res.string.collection_remove_from,
+                                                    viewModel.type.plainTitle ?: stringResource(viewModel.type.titleRes!!)
+                                                )
                                             )
-                                        )
+                                        }
                                     }
                                     IconButton(onClick = { confirmTrash = true }) {
                                         Icon(
@@ -223,9 +225,9 @@
                 icon = viewModel.type.icon,
                 title = stringResource(
                     Res.string.collection_empty_title,
-                    stringResource(viewModel.type.titleRes).lowercase()
+                    viewModel.type.plainTitle ?: stringResource(viewModel.type.titleRes!!).lowercase()
                 ),
-                description = stringResource(viewModel.type.emptyMessageRes),
+                description = viewModel.type.plainEmptyMessage ?: stringResource(viewModel.type.emptyMessageRes!!),
                 modifier = Modifier.padding(padding)
             )
             return@GlassScaffold
@@ -312,6 +314,7 @@
                             else onOpenFile(file.id, viewModel.previewSequence)
                         },
                         onLongClick = { viewModel.toggleSelection(file.id) },
+                        onUploadClick = { viewModel.uploadNow(file.id) },
                         showFavorite = viewModel.type != CollectionType.FAVORITES,
                         showAvailableOffline = !offline,
                         status = if (offline) {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionType.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionType.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionType.kt
@@ -1,9 +1,13 @@
 package com.drdisagree.teledrive.presentation.collection
 
 import androidx.compose.material.icons.Icons
+import androidx.compose.material.icons.filled.Android
 import androidx.compose.material.icons.filled.Archive
+import androidx.compose.material.icons.filled.Description
 import androidx.compose.material.icons.filled.OfflinePin
+import androidx.compose.material.icons.filled.Photo
 import androidx.compose.material.icons.filled.Star
+import androidx.compose.material.icons.filled.VideoLibrary
 import androidx.compose.material.icons.filled.VisibilityOff
 import androidx.compose.ui.graphics.vector.ImageVector
 import com.drdisagree.teledrive.resources.Res
@@ -22,10 +26,13 @@
 import org.jetbrains.compose.resources.StringResource
 
 enum class CollectionType(
-    val titleRes: StringResource,
-    val subtitleRes: StringResource,
+    val titleRes: StringResource?,
+    val subtitleRes: StringResource?,
     val icon: ImageVector,
-    val emptyMessageRes: StringResource
+    val emptyMessageRes: StringResource?,
+    val plainTitle: String? = null,
+    val plainSubtitle: String? = null,
+    val plainEmptyMessage: String? = null
 ) {
     FAVORITES(
         titleRes = Res.string.collection_favorites_title,
@@ -50,5 +57,46 @@
         subtitleRes = Res.string.collection_hidden_subtitle,
         icon = Icons.Filled.VisibilityOff,
         emptyMessageRes = Res.string.collection_hidden_empty
+    ),
+    DOCUMENTS(
+        titleRes = null,
+        subtitleRes = null,
+        icon = Icons.Filled.Description,
+        emptyMessageRes = null,
+        plainTitle = "Documents",
+        plainSubtitle = "All indexed documents",
+        plainEmptyMessage = "Indexed PDF, text and office files appear here."
+    ),
+    APKS(
+        titleRes = null,
+        subtitleRes = null,
+        icon = Icons.Filled.Android,
+        emptyMessageRes = null,
+        plainTitle = "APKs",
+        plainSubtitle = "All installed and saved APK files",
+        plainEmptyMessage = "APK files on this device appear here."
+    ),
+    PHOTOS(
+        titleRes = null,
+        subtitleRes = null,
+        icon = Icons.Filled.Photo,
+        emptyMessageRes = null,
+        plainTitle = "Photos",
+        plainSubtitle = "All indexed photos",
+        plainEmptyMessage = "Photos on this device appear here."
+    ),
+    VIDEOS(
+        titleRes = null,
+        subtitleRes = null,
+        icon = Icons.Filled.VideoLibrary,
+        emptyMessageRes = null,
+        plainTitle = "Videos",
+        plainSubtitle = "All indexed videos",
+        plainEmptyMessage = "Videos on this device appear here."
     )
 }
+
+/** Classic collections whose rows can be removed from the collection with one tap. */
+val CollectionType.canRemoveFrom: Boolean
+    get() = this == CollectionType.FAVORITES || this == CollectionType.AVAILABLE_OFFLINE ||
+            this == CollectionType.ARCHIVED || this == CollectionType.HIDDEN
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/collection/CollectionViewModel.kt
@@ -6,16 +6,20 @@
 import androidx.navigation.toRoute
 import androidx.paging.PagingData
 import androidx.paging.cachedIn
+import androidx.paging.filter
 import com.drdisagree.teledrive.domain.model.DriveFile
 import com.drdisagree.teledrive.domain.model.DriveFolder
+import com.drdisagree.teledrive.domain.model.FileCategory
 import com.drdisagree.teledrive.domain.model.FileQuerySpec
 import com.drdisagree.teledrive.domain.model.FileSortField
 import com.drdisagree.teledrive.domain.model.SortDirection
 import com.drdisagree.teledrive.domain.model.TransferState
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.FileRepository
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
 import com.drdisagree.teledrive.domain.usecase.MakeAvailableOfflineUseCase
+import com.drdisagree.teledrive.presentation.common.hideMissingIgnored
 import com.drdisagree.teledrive.presentation.navigation.Route
 import com.drdisagree.teledrive.presentation.preview.PreviewSequence
 import kotlinx.coroutines.flow.Flow
@@ -33,6 +37,7 @@
 class CollectionViewModel(
     savedStateHandle: SavedStateHandle,
     private val fileRepository: FileRepository,
+    private val ignoreRepository: IgnoreRepository,
     private val trashRepository: TrashRepository,
     private val transferRepository: TransferRepository,
     private val makeAvailableOffline: MakeAvailableOfflineUseCase
@@ -53,6 +58,8 @@
         CollectionType.AVAILABLE_OFFLINE -> fileRepository.observeAvailableOfflineFolders()
         CollectionType.ARCHIVED -> fileRepository.observeArchivedFolders()
         CollectionType.HIDDEN -> fileRepository.observeHiddenFolders()
+
+        else -> flowOf(emptyList())
     }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
 
     private val _allSelected = MutableStateFlow(false)
@@ -61,6 +68,13 @@
     private var rangeBase: Pair<Set<String>, Set<String>>? = null
 
     private val spec = FileQuerySpec(
+        categories = when (type) {
+            CollectionType.DOCUMENTS -> listOf(FileCategory.DOCUMENT)
+            CollectionType.PHOTOS -> listOf(FileCategory.IMAGE)
+            CollectionType.VIDEOS -> listOf(FileCategory.VIDEO)
+            else -> emptyList()
+        },
+        extension = if (type == CollectionType.APKS) "apk" else null,
         favoritesOnly = type == CollectionType.FAVORITES,
         availableOfflineOnly = type == CollectionType.AVAILABLE_OFFLINE,
         hiddenOnly = type == CollectionType.HIDDEN,
@@ -72,6 +86,13 @@
     )
 
     val previewSequence = PreviewSequence(
+        categories = when (type) {
+            CollectionType.DOCUMENTS -> listOf(FileCategory.DOCUMENT)
+            CollectionType.PHOTOS -> listOf(FileCategory.IMAGE)
+            CollectionType.VIDEOS -> listOf(FileCategory.VIDEO)
+            else -> emptyList()
+        },
+        extension = if (type == CollectionType.APKS) "apk" else null,
         favoritesOnly = type == CollectionType.FAVORITES,
         availableOfflineOnly = type == CollectionType.AVAILABLE_OFFLINE,
         hiddenOnly = type == CollectionType.HIDDEN,
@@ -80,8 +101,12 @@
         sortDirection = SortDirection.DESCENDING
     )
 
-    val files: Flow<PagingData<DriveFile>> = fileRepository.pagedFiles(spec)
-        .cachedIn(viewModelScope)
+    private val ignoredEntries = ignoreRepository.observeAll()
+        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
+    private val unfilteredFiles = fileRepository.pagedFiles(spec).cachedIn(viewModelScope)
+    val files: Flow<PagingData<DriveFile>> = combine(unfilteredFiles, ignoredEntries) { data, ignored ->
+        data.filter { !it.hideMissingIgnored(ignored) }
+    }
 
     /** Files on their way down, keyed by id; a null progress means not started yet. */
     val downloads: StateFlow<Map<String, Float?>> =
@@ -129,7 +154,9 @@
     /** Selects every file in this collection, including pages not loaded yet. */
     fun selectAll() {
         viewModelScope.launch {
-            _selection.update { fileRepository.fileIds(spec).toSet() }
+            val ids = fileRepository.fileIds(spec)
+            val visible = fileRepository.getFiles(ids).filterNot { it.hideMissingIgnored(ignoredEntries.value) }
+            _selection.update { visible.map { it.id }.toSet() }
             _folderSelection.update { folders.value.map { folder -> folder.id }.toSet() }
             _allSelected.update { true }
         }
@@ -151,6 +178,7 @@
     }
 
     fun removeFromCollection() {
+        if (!type.canRemoveFrom) return
         val ids = _selection.value.toList()
         val folderIds = _folderSelection.value.toList()
         clearSelection()
@@ -173,8 +201,15 @@
                     if (ids.isNotEmpty()) fileRepository.setFilesHidden(ids, false)
                     folderIds.forEach { fileRepository.setFolderHidden(it, false) }
                 }
+
+                else -> Unit
             }
         }
+    }
+
+    /** Uploads one file on demand, straight from its red corner marker. */
+    fun uploadNow(fileId: String) {
+        viewModelScope.launch { transferRepository.enqueueUpload(fileId) }
     }
 
     fun trashSelected() {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/BackupStateBadge.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/BackupStateBadge.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/BackupStateBadge.kt
@@ -1,15 +1,29 @@
 package com.drdisagree.teledrive.presentation.components
 
+import androidx.compose.animation.AnimatedContent
+import androidx.compose.animation.core.tween
+import androidx.compose.animation.fadeIn
+import androidx.compose.animation.fadeOut
+import androidx.compose.animation.scaleIn
+import androidx.compose.animation.scaleOut
+import androidx.compose.animation.togetherWith
+import androidx.compose.foundation.clickable
+import androidx.compose.foundation.layout.Row
 import androidx.compose.foundation.layout.size
+import androidx.compose.foundation.layout.width
 import androidx.compose.material.icons.Icons
+import androidx.compose.material.icons.filled.CloudDone
 import androidx.compose.material.icons.filled.CloudOff
 import androidx.compose.material.icons.filled.CloudQueue
 import androidx.compose.material.icons.filled.CloudUpload
 import androidx.compose.material.icons.filled.ErrorOutline
 import androidx.compose.material3.Icon
 import androidx.compose.material3.MaterialTheme
+import androidx.compose.material3.Text
 import androidx.compose.runtime.Composable
+import androidx.compose.ui.Alignment
 import androidx.compose.ui.Modifier
+import androidx.compose.ui.graphics.Color
 import org.jetbrains.compose.resources.stringResource
 import androidx.compose.ui.unit.dp
 import com.drdisagree.teledrive.resources.Res
@@ -19,13 +33,59 @@
 import com.drdisagree.teledrive.resources.common_backup_uploading
 import com.drdisagree.teledrive.domain.model.BackupState
 import com.drdisagree.teledrive.domain.model.DriveFile
-
-/** A file already in Telegram draws nothing: a badge on every row would carry no information. */
+import com.drdisagree.teledrive.domain.model.DriveFolder
+
+/** Green used for the "already in the channel" marker on files and folders. */
+internal val UploadedGreen = Color(0xFF2E9E5B)
+
+/** Yellow used for files on the ignore list: kept in the folder, never uploaded. */
+internal val IgnoredYellow = Color(0xFFF2B705)
+
+private const val BADGE_FADE_MS = 220
+
+/**
+ * A row whose message already exists in the channel is backed up even if its state column lags
+ * behind (for example a stale QUEUED left over from an interrupted session). Uploads in flight
+ * keep their own marker.
+ */
+internal val DriveFile.effectiveBackupState: BackupState
+    get() = when {
+        backupState == BackupState.UPLOADING -> BackupState.UPLOADING
+        messageId != null -> BackupState.BACKED_UP
+        else -> backupState
+    }
+
+/**
+ * A small corner marker for the backup state: green when the copy lives in the channel, red when
+ * it does not, yellow when the file is on the ignore list. Tapping the red marker uploads just
+ * that one file; the yellow one does nothing.
+ */
 @Composable
-fun BackupStateBadge(file: DriveFile, modifier: Modifier = Modifier) {
-    if (file.backupState == BackupState.BACKED_UP) return
-
-    val (icon, tint, label) = when (file.backupState) {
+fun BackupStateBadge(
+    file: DriveFile,
+    modifier: Modifier = Modifier,
+    onUploadClick: (() -> Unit)? = null,
+    ignored: Boolean = false
+) {
+    val state = file.effectiveBackupState
+    val canUpload = !ignored && (state == BackupState.NONE || state == BackupState.FAILED)
+    val clickable = if (canUpload && onUploadClick != null) {
+        Modifier.clickable(onClickLabel = "Upload this item") {
+            onUploadClick()
+        }
+    } else {
+        Modifier
+    }
+
+    val (icon, tint, label) = when {
+        ignored -> Triple(Icons.Filled.CloudOff, IgnoredYellow, "Ignored")
+        else -> when (state) {
+        BackupState.BACKED_UP -> Triple(
+            Icons.Filled.CloudDone,
+            UploadedGreen,
+            "Uploaded"
+        )
+
         BackupState.UPLOADING -> Triple(
             Icons.Filled.CloudUpload,
             MaterialTheme.colorScheme.tertiary,
@@ -46,14 +106,113 @@
 
         else -> Triple(
             Icons.Filled.CloudOff,
-            MaterialTheme.colorScheme.outline,
+            MaterialTheme.colorScheme.error,
             stringResource(Res.string.common_backup_not_backed_up)
         )
-    }
-    Icon(
-        imageVector = icon,
-        contentDescription = label,
-        modifier = modifier.size(18.dp),
-        tint = tint
-    )
+        }
+    }
+    AnimatedContent(
+        targetState = Triple(icon, tint, label),
+        transitionSpec = {
+            (fadeIn(tween(BADGE_FADE_MS)) + scaleIn(tween(BADGE_FADE_MS), initialScale = 0.6f))
+                .togetherWith(fadeOut(tween(BADGE_FADE_MS / 2)))
+        },
+        contentKey = { it.third },
+        modifier = modifier.then(clickable),
+        label = "backupBadge"
+    ) { (currentIcon, currentTint, currentLabel) ->
+        Icon(
+            imageVector = currentIcon,
+            contentDescription = currentLabel,
+            modifier = Modifier.size(18.dp),
+            tint = currentTint
+        )
+    }
 }
+
+private enum class FolderBackupMarker { PENDING, UPLOADED, NONE }
+
+/**
+ * The folder's corner marker for both the list and the grid: red with the pending count while
+ * any file underneath (subfolders included) is missing from the channel, green once everything
+ * is uploaded, nothing for a folder with no files at all. Changes cross-fade instead of popping,
+ * so a folder that finishes uploading turns green smoothly rather than blinking.
+ */
+@Composable
+fun FolderBackupIndicator(
+    folder: DriveFolder,
+    modifier: Modifier = Modifier,
+    onUploadClick: (() -> Unit)? = null
+) {
+    val hasFiles = folder.subtreeFileCount > 0 || folder.fileCount > 0
+    val marker = when {
+        folder.notBackedUpCount > 0 -> FolderBackupMarker.PENDING
+        hasFiles -> FolderBackupMarker.UPLOADED
+        else -> FolderBackupMarker.NONE
+    }
+    AnimatedContent(
+        targetState = marker,
+        transitionSpec = {
+            (fadeIn(tween(BADGE_FADE_MS)) + scaleIn(tween(BADGE_FADE_MS), initialScale = 0.6f))
+                .togetherWith(
+                    fadeOut(tween(BADGE_FADE_MS / 2)) +
+                            scaleOut(tween(BADGE_FADE_MS / 2), targetScale = 0.6f)
+                )
+        },
+        modifier = modifier,
+        label = "folderBackupBadge"
+    ) { current ->
+        when (current) {
+            FolderBackupMarker.PENDING -> FolderBackupBadge(
+                pendingCount = folder.notBackedUpCount,
+                onUploadClick = onUploadClick
+            )
+
+            FolderBackupMarker.UPLOADED -> Icon(
+                imageVector = Icons.Filled.CloudDone,
+                contentDescription = "No backup pending",
+                modifier = Modifier.size(18.dp),
+                tint = UploadedGreen
+            )
+
+            FolderBackupMarker.NONE -> Unit
+        }
+    }
+}
+
+/**
+ * Corner marker for folders: red with the number of pending files when some are not uploaded,
+ * green when every indexed file is already in the channel. Tapping uploads the folder alone.
+ */
+@Composable
+fun FolderBackupBadge(
+    pendingCount: Int,
+    modifier: Modifier = Modifier,
+    onUploadClick: (() -> Unit)? = null
+) {
+    if (pendingCount <= 0) return
+    val clickable = if (onUploadClick != null) {
+        Modifier.clickable(onClickLabel = "Upload this item") {
+            onUploadClick()
+        }
+    } else {
+        Modifier
+    }
+    Row(
+        verticalAlignment = Alignment.CenterVertically,
+        modifier = modifier.then(clickable)
+    ) {
+        Icon(
+            imageVector = Icons.Filled.CloudOff,
+            contentDescription = stringResource(Res.string.common_backup_not_backed_up),
+            modifier = Modifier.size(18.dp),
+            tint = MaterialTheme.colorScheme.error
+        )
+        Text(
+            text = pendingCount.toString(),
+            style = MaterialTheme.typography.labelSmall,
+            color = MaterialTheme.colorScheme.error,
+            modifier = Modifier.width(16.dp)
+        )
+    }
+}
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileGridItem.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileGridItem.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileGridItem.kt
@@ -47,7 +47,10 @@
     onLongClick: () -> Unit,
     modifier: Modifier = Modifier,
     compact: Boolean = false,
-    checked: Boolean = selected
+    onUploadClick: (() -> Unit)? = null,
+    checked: Boolean = selected,
+    /** Ignored files keep their tile and show a yellow marker instead of green or red. */
+    ignored: Boolean = false
 ) {
     Column(
         modifier = modifier
@@ -82,15 +85,15 @@
                     tint = MaterialTheme.colorScheme.primary
                 )
             }
-            if (file.backupState != BackupState.BACKED_UP) {
-                BackupStateBadge(
-                    file = file,
-                    modifier = Modifier
-                        .align(Alignment.BottomEnd)
-                        .padding(6.dp)
-                        .alpha(BADGE_ALPHA)
-                )
-            }
+            BackupStateBadge(
+                file = file,
+                onUploadClick = onUploadClick,
+                ignored = ignored,
+                modifier = Modifier
+                    .align(Alignment.BottomEnd)
+                    .padding(6.dp)
+                    .alpha(if (file.effectiveBackupState == BackupState.BACKED_UP) BADGE_ALPHA else 1f)
+            )
         }
         if (!compact) {
             Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileIcon.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileIcon.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileIcon.kt
@@ -1,23 +1,14 @@
 package com.drdisagree.teledrive.presentation.components
 
 import androidx.compose.material.icons.Icons
-import androidx.compose.material.icons.automirrored.outlined.Article
 import androidx.compose.material.icons.automirrored.outlined.InsertDriveFile
-import androidx.compose.material.icons.automirrored.outlined.MenuBook
-import androidx.compose.material.icons.outlined.Android
 import androidx.compose.material.icons.outlined.Archive
 import androidx.compose.material.icons.outlined.AudioFile
-import androidx.compose.material.icons.outlined.Code
 import androidx.compose.material.icons.outlined.Description
 import androidx.compose.material.icons.outlined.Image
-import androidx.compose.material.icons.outlined.PictureAsPdf
-import androidx.compose.material.icons.outlined.Slideshow
-import androidx.compose.material.icons.outlined.TableChart
 import androidx.compose.material.icons.outlined.VideoFile
 import androidx.compose.ui.graphics.vector.ImageVector
-import com.drdisagree.teledrive.core.files.MimeTypes
 import com.drdisagree.teledrive.domain.model.FileCategory
-import com.drdisagree.teledrive.presentation.preview.document.DocumentFormat
 
 fun iconFor(category: FileCategory): ImageVector = when (category) {
     FileCategory.IMAGE -> Icons.Outlined.Image
@@ -27,35 +18,3 @@
     FileCategory.ARCHIVE -> Icons.Outlined.Archive
     FileCategory.OTHER -> Icons.AutoMirrored.Outlined.InsertDriveFile
 }
-
-fun iconFor(
-    fileName: String,
-    mimeType: String = MimeTypes.fromFileName(fileName),
-    category: FileCategory = FileCategory.fromMimeType(mimeType)
-): ImageVector {
-    val extension = fileName.substringAfterLast('.', "").lowercase()
-    return when {
-        MimeTypes.isPdf(mimeType) || extension == "pdf" -> Icons.Outlined.PictureAsPdf
-        MimeTypes.isApk(mimeType, fileName) -> Icons.Outlined.Android
-        else -> when (DocumentFormat.of(fileName)) {
-            DocumentFormat.XLSX, DocumentFormat.ODS, DocumentFormat.CSV, DocumentFormat.TSV ->
-                Icons.Outlined.TableChart
-            DocumentFormat.PPTX, DocumentFormat.ODP -> Icons.Outlined.Slideshow
-            DocumentFormat.EPUB -> Icons.AutoMirrored.Outlined.MenuBook
-            DocumentFormat.DOCX, DocumentFormat.ODT, DocumentFormat.RTF -> Icons.Outlined.Description
-            null -> when {
-                extension in codeExtensions -> Icons.Outlined.Code
-                MimeTypes.isText(mimeType) || MimeTypes.isTextName(fileName) ->
-                    Icons.AutoMirrored.Outlined.Article
-                else -> iconFor(category)
-            }
-        }
-    }
-}
-
-private val codeExtensions = setOf(
-    "json", "jsonc", "xml", "yaml", "yml", "toml", "ini", "html", "htm", "css", "scss", "less",
-    "js", "mjs", "cjs", "jsx", "tsx", "dart", "py", "java", "kt", "kts", "swift", "c", "h", "cpp",
-    "hpp", "cc", "cs", "go", "rs", "rb", "php", "sh", "bash", "zsh", "fish", "bat", "cmd", "ps1",
-    "sql", "gradle", "lua", "r", "pl", "scala", "groovy", "vue", "svelte", "proto", "graphql", "gql"
-)
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileListItem.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileListItem.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileListItem.kt
@@ -48,7 +48,10 @@
     showFavorite: Boolean = true,
     showAvailableOffline: Boolean = true,
     status: (@Composable () -> Unit)? = null,
-    checked: Boolean = selected
+    onUploadClick: (() -> Unit)? = null,
+    checked: Boolean = selected,
+    /** Ignored files keep their row and show a yellow marker instead of green or red. */
+    ignored: Boolean = false
 ) {
     val compact = LocalCompactLayout.current
     val background = if (selected) {
@@ -139,6 +142,6 @@
             status()
         }
         Spacer(Modifier.width(8.dp))
-        BackupStateBadge(file = file)
+        BackupStateBadge(file = file, onUploadClick = onUploadClick, ignored = ignored)
     }
 }
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileThumbnail.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileThumbnail.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FileThumbnail.kt
@@ -24,8 +24,8 @@
 import androidx.compose.ui.layout.ContentScale
 import androidx.compose.ui.unit.dp
 import coil3.compose.AsyncImage
+import com.drdisagree.teledrive.core.files.MimeTypes
 import com.drdisagree.teledrive.core.media.ThumbnailModel
-import com.drdisagree.teledrive.core.media.ThumbnailSupport
 import com.drdisagree.teledrive.domain.model.DriveFile
 import com.drdisagree.teledrive.domain.model.FileCategory
 import com.drdisagree.teledrive.presentation.common.Formatters
@@ -38,7 +38,11 @@
     contentDescription: String? = file.name
 ) {
     // Text can carry one too: a note holding a link previews as that link.
-    val supportsThumbnail = ThumbnailSupport.supports(file.name, file.mimeType)
+    val supportsThumbnail = file.category == FileCategory.IMAGE ||
+            file.category == FileCategory.VIDEO ||
+            MimeTypes.isText(file.mimeType) ||
+            MimeTypes.isApk(file.mimeType, file.name) ||
+            MimeTypes.isPdf(file.mimeType)
     var failed by remember(file.id) { mutableStateOf(false) }
 
     BoxWithConstraints(
@@ -49,7 +53,8 @@
         val badgeSize = (shortestSide * BADGE_RATIO).coerceIn(18.dp, 44.dp)
         val showDuration = shortestSide >= DURATION_MIN_SIDE
 
-        if (supportsThumbnail && (file.hasLocalCopy || file.hasRemoteCopy) && !failed) {
+        val showsImage = supportsThumbnail && (file.hasLocalCopy || file.hasRemoteCopy) && !failed
+        if (showsImage) {
             AsyncImage(
                 model = ThumbnailModel(file.id),
                 contentDescription = contentDescription,
@@ -57,9 +62,21 @@
                 contentScale = contentScale,
                 onError = { failed = true }
             )
+            if (MimeTypes.isPdf(file.mimeType) && showDuration) {
+                Text(
+                    text = "PDF",
+                    style = MaterialTheme.typography.labelSmall,
+                    color = Color.White,
+                    modifier = Modifier
+                        .align(Alignment.BottomStart)
+                        .padding(4.dp)
+                        .background(color = PDF_RED, shape = RoundedCornerShape(4.dp))
+                        .padding(horizontal = 4.dp, vertical = 1.dp)
+                )
+            }
         } else {
             Icon(
-                imageVector = iconFor(file.name, file.mimeType, file.category),
+                imageVector = iconFor(file.category),
                 contentDescription = contentDescription,
                 modifier = Modifier.size(28.dp),
                 tint = MaterialTheme.colorScheme.onSurfaceVariant
@@ -97,5 +114,6 @@
 }
 
 private val SCRIM = Color.Black.copy(alpha = 0.45f)
+private val PDF_RED = Color(0xFFD93025)
 private const val BADGE_RATIO = 0.34f
 private val DURATION_MIN_SIDE = 72.dp
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderGridItem.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderGridItem.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderGridItem.kt
@@ -44,6 +44,7 @@
     onClick: () -> Unit,
     onLongClick: () -> Unit,
     modifier: Modifier = Modifier,
+    onUploadClick: (() -> Unit)? = null,
     checked: Boolean = selected
 ) {
     Column(
@@ -83,6 +84,13 @@
                     tint = MaterialTheme.colorScheme.primary
                 )
             }
+            FolderBackupIndicator(
+                folder = folder,
+                onUploadClick = onUploadClick,
+                modifier = Modifier
+                    .align(Alignment.BottomEnd)
+                    .padding(6.dp)
+            )
         }
         Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
             Row(verticalAlignment = Alignment.CenterVertically) {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderRow.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderRow.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/FolderRow.kt
@@ -44,6 +44,7 @@
     showFavorite: Boolean = true,
     showAvailableOffline: Boolean = true,
     onLongClick: () -> Unit = {},
+    onUploadClick: (() -> Unit)? = null,
     checked: Boolean = selected
 ) {
     val compact = LocalCompactLayout.current
@@ -122,5 +123,9 @@
                 tint = MaterialTheme.colorScheme.secondary
             )
         }
+        if (folder.subtreeFileCount > 0 || folder.fileCount > 0 || folder.notBackedUpCount > 0) {
+            Spacer(Modifier.width(8.dp))
+            FolderBackupIndicator(folder = folder, onUploadClick = onUploadClick)
+        }
     }
 }
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/QrCode.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/QrCode.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/components/QrCode.kt
@@ -5,7 +5,6 @@
 import androidx.compose.runtime.Composable
 import androidx.compose.runtime.remember
 import androidx.compose.ui.Modifier
-import androidx.compose.ui.geometry.Offset
 import androidx.compose.ui.geometry.Size
 import androidx.compose.ui.graphics.Canvas
 import androidx.compose.ui.graphics.Color
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/di/SharedUiModule.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/di/SharedUiModule.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/di/SharedUiModule.kt
@@ -3,6 +3,7 @@
 import com.drdisagree.teledrive.presentation.AppViewModel
 import com.drdisagree.teledrive.presentation.channels.ChannelsViewModel
 import com.drdisagree.teledrive.presentation.collection.CollectionViewModel
+import com.drdisagree.teledrive.presentation.duplicates.DuplicateViewModel
 import com.drdisagree.teledrive.presentation.files.FileClipboard
 import com.drdisagree.teledrive.presentation.files.FilesViewModel
 import com.drdisagree.teledrive.presentation.gallery.GalleryViewModel
@@ -20,16 +21,15 @@
 import org.koin.core.module.dsl.singleOf
 import org.koin.core.module.dsl.viewModelOf
 import org.koin.dsl.module
-import com.drdisagree.teledrive.presentation.common.UserNotices
 
 val sharedUiModule = module {
     singleOf(::PreviewContentResolver)
     singleOf(::FileClipboard)
-    single { UserNotices() }
     viewModelOf(::AppViewModel)
     viewModelOf(::PreviewViewModel)
     viewModelOf(::ChannelsViewModel)
     viewModelOf(::CollectionViewModel)
+    viewModelOf(::DuplicateViewModel)
     viewModelOf(::FilesViewModel)
     viewModelOf(::GalleryViewModel)
     viewModelOf(::HomeViewModel)
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesScreen.kt
@@ -5,7 +5,6 @@
 import androidx.compose.foundation.layout.heightIn
 import com.drdisagree.teledrive.presentation.components.glass.GlassDropdownMenu
 import androidx.compose.animation.AnimatedVisibility
-import androidx.compose.animation.animateColorAsState
 import androidx.compose.animation.core.animateDpAsState
 import androidx.compose.animation.core.animateFloatAsState
 import androidx.compose.animation.fadeIn
@@ -37,6 +36,7 @@
 import androidx.compose.material.icons.automirrored.filled.Sort
 import androidx.compose.material.icons.filled.Add
 import androidx.compose.material.icons.filled.Archive
+import androidx.compose.material.icons.filled.Block
 import androidx.compose.material.icons.filled.CleaningServices
 import androidx.compose.material.icons.filled.Close
 import androidx.compose.material.icons.filled.ContentCopy
@@ -105,8 +105,6 @@
 import androidx.compose.ui.semantics.Role
 import androidx.compose.ui.text.style.TextOverflow
 import androidx.compose.ui.unit.dp
-import androidx.lifecycle.Lifecycle
-import androidx.lifecycle.compose.LocalLifecycleOwner
 import androidx.lifecycle.compose.collectAsStateWithLifecycle
 import androidx.paging.LoadState
 import androidx.paging.compose.LazyPagingItems
@@ -114,8 +112,6 @@
 import androidx.paging.compose.itemKey
 import com.drdisagree.teledrive.domain.model.DriveFile
 import com.drdisagree.teledrive.domain.model.DriveFolder
-import com.drdisagree.teledrive.domain.model.FileSortField
-import com.drdisagree.teledrive.domain.model.SortDirection
 import com.drdisagree.teledrive.domain.model.ViewMode
 import com.drdisagree.teledrive.presentation.common.AppBackHandler
 import com.drdisagree.teledrive.presentation.common.CollectSnackbarMessages
@@ -261,7 +257,6 @@
     onNewNote: (String?) -> Unit,
     onEditNote: (String, String) -> Unit,
     onBack: (() -> Unit)?,
-    onReplaceFolder: (String) -> Unit,
     viewModel: FilesViewModel = koinViewModel()
 ) {
     val state by viewModel.uiState.collectAsStateWithLifecycle()
@@ -296,13 +291,6 @@
     val deleteConsentLauncher = LocalDeleteConsentLauncher.current
 
     CollectSnackbarMessages(viewModel.messages, snackbarHostState)
-    val lifecycleOwner = LocalLifecycleOwner.current
-    LaunchedEffect(state.folderGone) {
-        if (!state.folderGone) return@LaunchedEffect
-        val survivor = viewModel.onFolderGone()
-        lifecycleOwner.lifecycle.currentStateFlow.first { it.isAtLeast(Lifecycle.State.RESUMED) }
-        if (survivor != null) onReplaceFolder(survivor) else onBack?.invoke()
-    }
     LaunchedEffect(Unit) {
         viewModel.deleteConsentRequests.collect { request ->
             deleteConsentLauncher.launch(request) { granted ->
@@ -446,6 +434,20 @@
                     children = organize
                 )
             )
+            if (filesOnly) {
+                add(
+                    MenuAction(
+                        label = if (state.allSelectedIgnored) "Remove ignore" else "Mark as ignore",
+                        icon = Icons.Filled.Block
+                    ) {
+                        if (state.allSelectedIgnored) {
+                            viewModel.unignoreSelected()
+                        } else {
+                            viewModel.ignoreSelected()
+                        }
+                    }
+                )
+            }
             if (editableNote) {
                 add(
                     MenuAction(
@@ -1227,6 +1229,7 @@
 ) {
     val columns = if (state.viewMode == ViewMode.GRID) state.gridSize else 1
     val keyboard = rememberKeyboardCollection(gridState, columns)
+    val ignoredEntries by viewModel.ignoredEntries.collectAsStateWithLifecycle()
     val itemCount = state.folders.size + files.itemCount
     val toggleAt: (Int) -> Unit = { index ->
         if (index < state.folders.size) {
@@ -1386,6 +1389,7 @@
                         folder = folder,
                         selected = folderSelected,
                         checked = folderSelected && ticks,
+                        onUploadClick = { viewModel.uploadFolderNow(folder.id) },
                         onClick = {
                             if (state.selectionMode && !pointer) {
                                 viewModel.toggleFolderSelection(folder.id)
@@ -1405,6 +1409,7 @@
                         folder = folder,
                         selected = folderSelected,
                         checked = folderSelected && ticks,
+                        onUploadClick = { viewModel.uploadFolderNow(folder.id) },
                         onClick = {
                             if (state.selectionMode && !pointer) {
                                 viewModel.toggleFolderSelection(folder.id)
@@ -1437,11 +1442,19 @@
                 }
                 val selected = file.id in state.selection
                 val highlighted = file.id == highlightedFileId
+                // Ignored files stay in the index but never offer an upload button.
+                val ignored = file.hasLocalCopy && !file.hasRemoteCopy && ignoredEntries.any {
+                    it.matches(file.localPath.orEmpty(), file.name, file.sizeBytes)
+                }
+                val uploadClick: (() -> Unit)? =
+                    if (ignored) null else ({ viewModel.uploadNow(file.id) })
                 if (state.viewMode == ViewMode.GRID) {
                     FileGridItem(
                         file = file,
                         selected = selected,
                         checked = selected && ticks,
+                        onUploadClick = uploadClick,
+                        ignored = ignored,
                         onClick = {
                             if (state.selectionMode && !pointer) viewModel.toggleSelection(file.id)
                             else onOpenFile(
@@ -1467,6 +1480,9 @@
                         selected = selected,
                         checked = selected && ticks,
                         selectionMode = state.selectionMode,
+                        onUploadClick = uploadClick,
+                        ignored = ignored,
+                        status = if (ignored) IgnoredStatus else null,
                         onClick = {
                             if (state.selectionMode && !pointer) viewModel.toggleSelection(file.id)
                             else onOpenFile(
@@ -1593,3 +1609,19 @@
 private const val FOCUS_FILL_SCALE = 0.25f
 private val FOCUS_OUTLINE_WIDTH = 3.dp
 private val FOCUS_TINT_RADIUS = 18.dp
+
+private val IgnoredStatus: @Composable () -> Unit = { IgnoredChip() }
+
+/** Marks a file kept in the index but excluded from every backup until un-ignored. */
+@Composable
+private fun IgnoredChip() {
+    Text(
+        text = "Ignored",
+        style = MaterialTheme.typography.labelSmall,
+        color = MaterialTheme.colorScheme.onSurfaceVariant,
+        modifier = Modifier
+            .clip(MaterialTheme.shapes.small)
+            .background(MaterialTheme.colorScheme.surfaceVariant)
+            .padding(horizontal = 6.dp, vertical = 2.dp)
+    )
+}
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesUiState.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesUiState.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesUiState.kt
@@ -20,8 +20,8 @@
     val sortDirection: SortDirection = SortDirection.ASCENDING,
     val showHidden: Boolean = false,
     val loaded: Boolean = false,
-    val folderGone: Boolean = false,
-    val capabilities: SelectionCapabilities = SelectionCapabilities()
+    val capabilities: SelectionCapabilities = SelectionCapabilities(),
+    val allSelectedIgnored: Boolean = false
 ) {
     val selectionMode: Boolean get() = selection.isNotEmpty() || folderSelection.isNotEmpty()
     val selectionCount: Int get() = selection.size + folderSelection.size
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/files/FilesViewModel.kt
@@ -1,12 +1,12 @@
 package com.drdisagree.teledrive.presentation.files
 
-import com.drdisagree.teledrive.core.files.MergedFolders
 import androidx.lifecycle.SavedStateHandle
 import androidx.lifecycle.ViewModel
 import androidx.lifecycle.viewModelScope
 import androidx.navigation.toRoute
 import androidx.paging.PagingData
 import androidx.paging.cachedIn
+import androidx.paging.filter
 import com.drdisagree.teledrive.core.common.AppResult
 import com.drdisagree.teledrive.core.files.DeleteConsentRequest
 import com.drdisagree.teledrive.core.files.FileImporter
@@ -14,6 +14,7 @@
 import com.drdisagree.teledrive.core.files.ImportedFile
 import com.drdisagree.teledrive.core.files.MimeTypes
 import com.drdisagree.teledrive.core.files.PendingShare
+import com.drdisagree.teledrive.domain.model.BackupState
 import com.drdisagree.teledrive.domain.model.DriveFile
 import com.drdisagree.teledrive.domain.model.DriveFolder
 import com.drdisagree.teledrive.domain.model.FileQuerySpec
@@ -21,14 +22,16 @@
 import com.drdisagree.teledrive.domain.model.SortDirection
 import com.drdisagree.teledrive.domain.model.UserPreferences
 import com.drdisagree.teledrive.domain.repository.FileRepository
+import com.drdisagree.teledrive.domain.model.IgnoredFile
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.SyncRepository
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
 import com.drdisagree.teledrive.domain.usecase.MakeAvailableOfflineUseCase
+import com.drdisagree.teledrive.presentation.common.hideMissingIgnored
 import com.drdisagree.teledrive.presentation.common.ListPosition
 import com.drdisagree.teledrive.presentation.common.UiText
-import com.drdisagree.teledrive.presentation.common.UserNotices
 import com.drdisagree.teledrive.presentation.common.toUiText
 import com.drdisagree.teledrive.presentation.components.GridZoomLevel
 import com.drdisagree.teledrive.presentation.components.SelectionCapabilities
@@ -58,8 +61,6 @@
 import com.drdisagree.teledrive.resources.files_root_name
 import com.drdisagree.teledrive.resources.files_share_needs_local
 import com.drdisagree.teledrive.resources.files_sync_result
-import com.drdisagree.teledrive.resources.message_folder_deleted
-import com.drdisagree.teledrive.resources.message_folder_merged
 import com.drdisagree.teledrive.resources.message_moved_count
 import com.drdisagree.teledrive.resources.message_moved_to_trash_count
 import com.drdisagree.teledrive.resources.message_nothing_to_download
@@ -96,6 +97,7 @@
 class FilesViewModel(
     savedStateHandle: SavedStateHandle,
     private val fileRepository: FileRepository,
+    private val ignoreRepository: IgnoreRepository,
     private val trashRepository: TrashRepository,
     private val transferRepository: TransferRepository,
     private val settingsRepository: SettingsRepository,
@@ -103,9 +105,7 @@
     private val fileImporter: FileImporter,
     private val pendingShare: PendingShare,
     private val makeAvailableOffline: MakeAvailableOfflineUseCase,
-    private val clipboard: FileClipboard,
-    private val notices: UserNotices,
-    private val mergedFolders: MergedFolders
+    private val clipboard: FileClipboard
 ) : ViewModel() {
 
     private val folderId: String? = savedStateHandle.toRoute<Route.Files>().folderId
@@ -186,24 +186,47 @@
             )
         }.distinctUntilChanged()
 
-    val pagedFiles: Flow<PagingData<DriveFile>> = querySpec
+    /** Lets rows show "Ignored" and hide their upload button. */
+    val ignoredEntries: StateFlow<List<IgnoredFile>> = ignoreRepository.observeAll()
+        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
+
+    private val unfilteredFiles = querySpec
         .flatMapLatest { fileRepository.pagedFiles(it) }
         .cachedIn(viewModelScope)
 
-    /**
-     * Follows the selected rows, so an action taken from the menu updates the menu that is still
-     * open.
-     */
-    private val selectionCapabilities: Flow<Pair<Set<String>, SelectionCapabilities>> = selection
+    val pagedFiles: Flow<PagingData<DriveFile>> = combine(unfilteredFiles, ignoredEntries) { data, ignored ->
+        data.filter { !it.hideMissingIgnored(ignored) }
+    }
+
+    private data class SelectionState(
+        val ids: Set<String>,
+        val capabilities: SelectionCapabilities,
+        val ignored: Boolean
+    )
+
+    /** Follows the selected rows, so an action taken from the menu updates the menu still open. */
+    private val selectionState: Flow<SelectionState> = selection
         .flatMapLatest { ids ->
             if (ids.isEmpty()) {
-                flowOf(ids to SelectionCapabilities.of(emptyList()))
+                flowOf(SelectionState(ids, SelectionCapabilities.of(emptyList()), ignored = false))
             } else {
                 flow {
                     fileRepository.reconcileLocalCopies(ids.toList())
                     emitAll(
-                        fileRepository.observeFilesByIds(ids.toList())
-                            .map { files -> ids to SelectionCapabilities.of(files) }
+                        combine(
+                            fileRepository.observeFilesByIds(ids.toList()),
+                            ignoreRepository.observeAll()
+                        ) { files, ignored ->
+                            SelectionState(
+                                ids = ids,
+                                capabilities = SelectionCapabilities.of(files),
+                                ignored = files.isNotEmpty() && files.all { file ->
+                                    ignored.any {
+                                        it.matches(file.localPath.orEmpty(), file.name, file.sizeBytes)
+                                    }
+                                }
+                            )
+                        }
                     )
                 }
             }
@@ -211,7 +234,7 @@
 
     val uiState: StateFlow<FilesUiState> = combine(
         settingsRepository.preferences,
-        selectionCapabilities,
+        selectionState,
         folderSelection,
         currentFolder,
         combine(settingsRepository.preferences, currentFolder) { prefs, folder ->
@@ -225,15 +248,15 @@
                 sortDirection = prefs.sortDirection
             )
         }
-    ) { prefs: UserPreferences, selectionState, selectedFolders, folder, folders ->
-        val (selected, capabilities) = selectionState
+    ) { prefs: UserPreferences, selection, selectedFolders, folder, folders ->
         FilesUiState(
+            allSelectedIgnored = selection.ignored,
             folderId = folderId,
             folderName = folder?.name?.let(UiText::Plain)
                 ?: UiText.Resource(Res.string.files_root_name),
             breadcrumbs = breadcrumbsFor(folder),
             folders = folders,
-            selection = selected,
+            selection = selection.ids,
             folderSelection = selectedFolders,
             viewMode = prefs.viewMode,
             gridSize = prefs.gridSize,
@@ -241,28 +264,9 @@
             sortDirection = prefs.sortDirection,
             showHidden = prefs.showHiddenFiles,
             loaded = true,
-            folderGone = folderId != null && (folder == null || folder.isTrashed),
-            capabilities = capabilities
+            capabilities = selection.capabilities
         )
     }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FilesUiState())
-
-    private var folderGoneNoticed = false
-
-    suspend fun onFolderGone(): String? {
-        val survivor = folderId
-            ?.let(mergedFolders::survivorOf)
-            ?.takeIf { id -> fileRepository.getFolder(id)?.isTrashed == false }
-        if (!folderGoneNoticed) {
-            folderGoneNoticed = true
-            notices.post(
-                UiText.Resource(
-                    if (survivor != null) Res.string.message_folder_merged
-                    else Res.string.message_folder_deleted
-                )
-            )
-        }
-        return survivor
-    }
 
     private fun folderFlow(): Flow<DriveFolder?> =
         folderId?.let { fileRepository.observeFolder(it) }
@@ -306,7 +310,8 @@
         viewModelScope.launch {
             val ids = fileRepository.fileIds(querySpec.first())
             folderSelection.update { uiState.value.folders.map { folder -> folder.id }.toSet() }
-            selection.update { ids.toSet() }
+            val visibleIds = fileRepository.getFiles(ids).filterNot { it.hideMissingIgnored(ignoredEntries.value) }.map { it.id }
+            selection.update { visibleIds.toSet() }
             _allSelected.update { true }
             _clickSelection.update { false }
         }
@@ -455,6 +460,77 @@
                 }
             )
         }
+    }
+
+    /** Uploads one file on demand, straight from its red corner marker. */
+    fun uploadNow(fileId: String) = launchMessage {
+        val result = transferRepository.enqueueUpload(fileId)
+        if (result is AppResult.Failure) {
+            _messages.tryEmit(result.error.toUiText())
+        } else {
+            _messages.tryEmit(UiText.Resource(Res.string.files_queued_for_upload, 1))
+        }
+    }
+
+    /** Uploads every pending file under this folder, and only this folder. */
+    fun uploadFolderNow(folderId: String) = launchMessage {
+        val ids = fileRepository.fileIdsInTree(folderId)
+        val files = fileRepository.getFiles(ids)
+        val pending = files.filter {
+            it.backupState != BackupState.BACKED_UP && it.hasLocalCopy
+        }
+        if (pending.isEmpty()) {
+            _messages.tryEmit(UiText.Resource(Res.string.files_queued_for_upload, 0))
+            return@launchMessage
+        }
+        var failures = 0
+        pending.forEach { file ->
+            if (transferRepository.enqueueUpload(file.id) is AppResult.Failure) failures++
+        }
+        _messages.tryEmit(
+            if (failures == 0) {
+                UiText.Resource(Res.string.files_queued_for_upload, pending.size)
+            } else {
+                UiText.Resource(Res.string.files_queued_partial, pending.size - failures, failures)
+            }
+        )
+    }
+
+    fun ignoreSelected() {
+        val ids = selection.value.toList()
+        clearSelection()
+        viewModelScope.launch {
+            val files = fileRepository.getFiles(ids)
+            files.forEach { file ->
+                ignoreRepository.add(file.localPath, file.name, file.sizeBytes, file.contentHash)
+            }
+            // Uploads already waiting in the queue stop too; files with a cloud copy are left
+            // alone, since anything queued for them may be a download.
+            runCatching {
+                transferRepository.cancelForFiles(files.filter { !it.hasRemoteCopy }.map { it.id })
+            }
+            if (files.isNotEmpty()) {
+                _messages.tryEmit(UiText.Plain(files.size.toString() + " will not upload again"))
+            }
+        }
+    }
+
+    fun unignoreSelected() {
+        val ids = selection.value.toList()
+        clearSelection()
+        viewModelScope.launch {
+            val files = fileRepository.getFiles(ids)
+            files.forEach { file ->
+                ignoreRepository.removeMatching(file.localPath, file.name, file.sizeBytes)
+            }
+            if (files.isNotEmpty()) {
+                _messages.tryEmit(UiText.Plain(files.size.toString() + " will upload again"))
+            }
+        }
+    }
+
+    private fun launchMessage(block: suspend () -> Unit) {
+        viewModelScope.launch { block() }
     }
 
     fun downloadSelected() {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryScreen.kt
@@ -46,8 +46,6 @@
 import androidx.compose.material.icons.outlined.Photo
 import androidx.compose.material.icons.outlined.PhotoLibrary
 import androidx.compose.material3.ButtonGroupDefaults
-import androidx.compose.material3.DropdownMenu
-import androidx.compose.material3.DropdownMenuItem
 import androidx.compose.material3.ExperimentalMaterial3Api
 import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
 import androidx.compose.material3.Icon
@@ -88,7 +86,6 @@
 import androidx.lifecycle.compose.collectAsStateWithLifecycle
 import androidx.paging.compose.collectAsLazyPagingItems
 import androidx.paging.compose.itemKey
-import com.drdisagree.teledrive.domain.model.FileSortField
 import com.drdisagree.teledrive.domain.model.MediaAlbum
 import com.drdisagree.teledrive.domain.model.ViewMode
 import com.drdisagree.teledrive.presentation.common.AppBackHandler
@@ -105,6 +102,7 @@
 import com.drdisagree.teledrive.presentation.components.EmptyState
 import com.drdisagree.teledrive.presentation.components.FastScroller
 import com.drdisagree.teledrive.presentation.components.FastScrollerGutter
+import com.drdisagree.teledrive.presentation.common.isIgnoredBy
 import com.drdisagree.teledrive.presentation.components.FileGridItem
 import com.drdisagree.teledrive.presentation.components.FileListItem
 import com.drdisagree.teledrive.presentation.components.FolderInfoSheet
@@ -403,6 +401,8 @@
     viewModel: GalleryViewModel = koinViewModel()
 ) {
     val state by viewModel.uiState.collectAsStateWithLifecycle()
+    val ignoredEntries by viewModel.ignoredEntries.collectAsStateWithLifecycle()
+    val allSelectedIgnored by viewModel.allSelectedIgnored.collectAsStateWithLifecycle()
     val media = viewModel.pagedMedia.collectAsLazyPagingItems()
     val refreshing by viewModel.refreshing.collectAsStateWithLifecycle()
     var confirmTrash by remember { mutableStateOf(false) }
@@ -533,6 +533,12 @@
             )
         }
         val actions = buildList {
+            add(
+                MenuAction(
+                    label = if (allSelectedIgnored) "Remove ignore" else "Mark as ignore",
+                    icon = Icons.Filled.VisibilityOff
+                ) { viewModel.setSelectedIgnored(!allSelectedIgnored) }
+            )
             if (state.selection.size == 1) {
                 add(
                     MenuAction(
@@ -1069,6 +1075,7 @@
                                             val file = item.file
                                             FileListItem(
                                                 file = file,
+                                                ignored = file.isIgnoredBy(ignoredEntries),
                                                 selected = file.id in state.selection,
                                                 checked = file.id in state.selection && ticks,
                                                 selectionMode = state.selectionMode,
@@ -1153,6 +1160,7 @@
                                             val file = item.file
                                             FileGridItem(
                                                 file = file,
+                                                ignored = file.isIgnoredBy(ignoredEntries),
                                                 selected = file.id in state.selection,
                                                 checked = file.id in state.selection && ticks,
                                                 compact = true,
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/gallery/GalleryViewModel.kt
@@ -6,6 +6,7 @@
 import androidx.navigation.toRoute
 import androidx.paging.PagingData
 import androidx.paging.cachedIn
+import androidx.paging.filter
 import androidx.paging.map
 import com.drdisagree.teledrive.core.common.AppError
 import com.drdisagree.teledrive.core.common.AppResult
@@ -18,13 +19,15 @@
 import com.drdisagree.teledrive.domain.model.GalleryEntry
 import com.drdisagree.teledrive.domain.model.MediaAlbum
 import com.drdisagree.teledrive.domain.model.SortDirection
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.FileRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.SyncRepository
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
 import com.drdisagree.teledrive.domain.usecase.MakeAvailableOfflineUseCase
-import com.drdisagree.teledrive.presentation.common.Formatters
+import com.drdisagree.teledrive.presentation.common.hideMissingIgnored
+import com.drdisagree.teledrive.presentation.common.isIgnoredBy
 import com.drdisagree.teledrive.presentation.common.ListPosition
 import com.drdisagree.teledrive.presentation.common.UiText
 import com.drdisagree.teledrive.presentation.common.toUiText
@@ -66,6 +69,7 @@
 class GalleryViewModel(
     savedStateHandle: SavedStateHandle,
     private val fileRepository: FileRepository,
+    private val ignoreRepository: IgnoreRepository,
     private val trashRepository: TrashRepository,
     private val transferRepository: TransferRepository,
     private val settingsRepository: SettingsRepository,
@@ -148,11 +152,24 @@
         )
     }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PreviewSequence())
 
-    val pagedMedia: Flow<PagingData<GalleryListItem>> = spec
+    val ignoredEntries = ignoreRepository.observeAll()
+        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
+
+    private val unfilteredMedia: Flow<PagingData<GalleryListItem>> = spec
         .flatMapLatest { current ->
             pagedItems(current)
         }
         .cachedIn(viewModelScope)
+
+    val pagedMedia = combine(unfilteredMedia, ignoredEntries) { data, ignored ->
+        data.filter { item -> item !is GalleryListItem.Media || !item.file.hideMissingIgnored(ignored) }
+    }
+
+    val allSelectedIgnored = combine(selection, ignoredEntries) { ids, ignored ->
+        ids.isNotEmpty() && fileRepository.getFiles(ids.toList()).let { files ->
+            files.size == ids.size && files.all { it.isIgnoredBy(ignored) }
+        }
+    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)
 
     private val selectionCapabilities: Flow<Pair<Set<String>, SelectionCapabilities>> = selection
         .flatMapLatest { ids ->
@@ -292,7 +309,9 @@
 
     fun selectAll() {
         viewModelScope.launch {
-            selection.update { fileRepository.fileIds(spec.first()).toSet() }
+            val ids = fileRepository.fileIds(spec.first())
+            val visible = fileRepository.getFiles(ids).filterNot { it.hideMissingIgnored(ignoredEntries.value) }
+            selection.update { visible.map { it.id }.toSet() }
             _allSelected.update { true }
             _clickSelection.update { false }
         }
@@ -352,6 +371,21 @@
         _messages.tryEmit(UiText.Resource(Res.string.files_cut_count, ids.size))
     }
 
+    fun setSelectedIgnored(ignored: Boolean) {
+        val ids = selection.value.toList()
+        clearSelection()
+        viewModelScope.launch {
+            val files = fileRepository.getFiles(ids)
+            files.forEach { file ->
+                if (ignored) ignoreRepository.add(file.localPath, file.name, file.sizeBytes, file.contentHash)
+                else ignoreRepository.removeMatching(file.localPath, file.name, file.sizeBytes)
+            }
+            if (ignored) {
+                runCatching { transferRepository.cancelForFiles(files.filter { !it.hasRemoteCopy }.map { it.id }) }
+            }
+        }
+    }
+
     fun trashSelected() {
         val ids = selection.value.toList()
         clearSelection()
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeScreen.kt
@@ -32,6 +32,7 @@
 import androidx.compose.material.icons.filled.CloudOff
 import androidx.compose.material.icons.filled.CloudSync
 import androidx.compose.material.icons.filled.CloudUpload
+import androidx.compose.material.icons.filled.ContentCopy
 import androidx.compose.material.icons.filled.Delete
 import androidx.compose.material.icons.filled.Folder
 import androidx.compose.material.icons.filled.Lock
@@ -86,7 +87,6 @@
 import com.drdisagree.teledrive.domain.model.BackupSessionStatus
 import com.drdisagree.teledrive.domain.model.FileSortField
 import com.drdisagree.teledrive.domain.model.SortDirection
-import com.drdisagree.teledrive.domain.model.FileCategory
 import com.drdisagree.teledrive.domain.model.StorageSlice
 import com.drdisagree.teledrive.presentation.collection.CollectionType
 import com.drdisagree.teledrive.presentation.common.AgeBucket
@@ -107,7 +107,6 @@
 import com.drdisagree.teledrive.presentation.components.PermissionWarningCard
 import com.drdisagree.teledrive.presentation.components.VerticalScrollbar
 import com.drdisagree.teledrive.presentation.components.chartColor
-import com.drdisagree.teledrive.presentation.components.iconFor
 import com.drdisagree.teledrive.presentation.components.keyboardCollection
 import com.drdisagree.teledrive.presentation.components.keyboardCollectionItem
 import com.drdisagree.teledrive.presentation.components.label
@@ -162,11 +161,14 @@
 import com.drdisagree.teledrive.resources.home_status_offline
 import com.drdisagree.teledrive.resources.home_status_syncing
 import com.drdisagree.teledrive.resources.home_status_rebuilding
+import com.drdisagree.teledrive.resources.home_storage_percent
+import com.drdisagree.teledrive.resources.home_storage_percent_min
 import com.drdisagree.teledrive.resources.home_sync_now
 import com.drdisagree.teledrive.resources.home_transfer_history
 import com.drdisagree.teledrive.resources.home_transfer_history_subtitle
 import com.drdisagree.teledrive.resources.home_waiting_count
 import com.drdisagree.teledrive.resources.trash
+import kotlin.math.roundToInt
 import kotlin.time.Duration.Companion.milliseconds
 import kotlinx.coroutines.delay
 import org.jetbrains.compose.resources.pluralStringResource
@@ -182,8 +184,7 @@
     onOpenTrash: () -> Unit,
     onOpenChannels: () -> Unit,
     onOpenCollection: (CollectionType) -> Unit,
-    onOpenAllFiles: () -> Unit,
-    onOpenCategory: (FileCategory) -> Unit,
+    onOpenDuplicates: () -> Unit,
     onOpenBackupSettings: () -> Unit,
     onOpenSecuritySettings: () -> Unit,
     viewModel: HomeViewModel = koinViewModel()
@@ -460,8 +461,6 @@
                             Spacer(Modifier.height(8.dp))
                             StorageCard(
                                 slices = state.storage,
-                                onOpenAllFiles = onOpenAllFiles,
-                                onOpenCategory = onOpenCategory,
                                 modifier = Modifier.focusable(
                                     enabled = LocalPlatformCapabilities.current.usesRemoteControl
                                 )
@@ -477,6 +476,7 @@
                             activeTransferCount = state.activeTransferCount,
                             offlineBytes = state.offlineBytes,
                             onOpenCollection = onOpenCollection,
+                            onOpenDuplicates = onOpenDuplicates,
                             onOpenTransfers = onOpenTransfers,
                             onOpenTrash = onOpenTrash
                         )
@@ -495,11 +495,24 @@
     activeTransferCount: Int,
     offlineBytes: Long,
     onOpenCollection: (CollectionType) -> Unit,
+    onOpenDuplicates: () -> Unit,
     onOpenTransfers: () -> Unit,
     onOpenTrash: () -> Unit
 ) {
+    val classic = listOf(
+        CollectionType.FAVORITES,
+        CollectionType.AVAILABLE_OFFLINE,
+        CollectionType.ARCHIVED,
+        CollectionType.HIDDEN
+    )
+    val sections = listOf(
+        CollectionType.DOCUMENTS,
+        CollectionType.APKS,
+        CollectionType.PHOTOS,
+        CollectionType.VIDEOS
+    )
     GroupedList(horizontalPadding = 0.dp) {
-        CollectionType.entries.forEach { collection ->
+        classic.forEach { collection ->
             val visible = when (collection) {
                 CollectionType.ARCHIVED -> showArchived
                 CollectionType.HIDDEN -> showHidden
@@ -508,7 +521,7 @@
             add(visible = visible) {
                 CollectionRow(
                     icon = collection.icon,
-                    title = stringResource(collection.titleRes),
+                    title = collection.plainTitle ?: stringResource(collection.titleRes!!),
                     subtitle = if (
                         collection == CollectionType.AVAILABLE_OFFLINE && offlineBytes > 0
                     ) {
@@ -517,11 +530,29 @@
                             Formatters.bytes(offlineBytes)
                         )
                     } else {
-                        stringResource(collection.subtitleRes)
+                        collection.plainSubtitle ?: stringResource(collection.subtitleRes!!)
                     },
                     onClick = { onOpenCollection(collection) }
                 )
             }
+        }
+        sections.forEach { collection ->
+            add {
+                CollectionRow(
+                    icon = collection.icon,
+                    title = collection.plainTitle ?: stringResource(collection.titleRes!!),
+                    subtitle = collection.plainSubtitle ?: stringResource(collection.subtitleRes!!),
+                    onClick = { onOpenCollection(collection) }
+                )
+            }
+        }
+        add {
+            CollectionRow(
+                icon = Icons.Filled.ContentCopy,
+                title = "Duplicates",
+                subtitle = "Find and clean up copies of the same file",
+                onClick = onOpenDuplicates
+            )
         }
         add {
             CollectionRow(
@@ -901,12 +932,7 @@
 }
 
 @Composable
-private fun StorageCard(
-    slices: List<StorageSlice>,
-    onOpenAllFiles: () -> Unit,
-    onOpenCategory: (FileCategory) -> Unit,
-    modifier: Modifier = Modifier
-) {
+private fun StorageCard(slices: List<StorageSlice>, modifier: Modifier = Modifier) {
     val totalBytes = remember(slices) { slices.sumOf { it.totalBytes } }
     val totalFiles = remember(slices) { slices.sumOf { it.fileCount } }
     if (totalBytes <= 0L) return
@@ -914,18 +940,12 @@
     Card(
         modifier = modifier.fillMaxWidth(),
         colors = CardDefaults.cardColors(
-            containerColor = MaterialTheme.colorScheme.surfaceContainer
+            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
         ),
         shape = MaterialTheme.shapes.extraLarge
     ) {
-        Column(modifier = Modifier.padding(vertical = 8.dp)) {
-            Column(
-                modifier = Modifier
-                    .fillMaxWidth()
-                    .clickable(role = Role.Button, onClick = onOpenAllFiles)
-                    .semantics(mergeDescendants = true) {}
-                    .padding(horizontal = 20.dp, vertical = 12.dp)
-            ) {
+        Column(modifier = Modifier.padding(20.dp)) {
+            Column(modifier = Modifier.semantics(mergeDescendants = true) {}) {
                 Text(
                     text = Formatters.bytes(totalBytes),
                     style = MaterialTheme.typography.headlineSmall,
@@ -937,27 +957,19 @@
                     color = MaterialTheme.colorScheme.onSurfaceVariant
                 )
             }
-            Spacer(Modifier.height(4.dp))
-            StorageBar(
-                slices = slices,
-                totalBytes = totalBytes,
-                modifier = Modifier.padding(horizontal = 20.dp)
-            )
-            Spacer(Modifier.height(12.dp))
-            StorageLegend(slices = slices, onOpenCategory = onOpenCategory)
+            Spacer(Modifier.height(16.dp))
+            StorageBar(slices = slices, totalBytes = totalBytes)
+            Spacer(Modifier.height(16.dp))
+            StorageLegend(slices = slices, totalBytes = totalBytes)
         }
     }
 }
 
 /** Every slice keeps a sliver, so nothing vanishes entirely. */
 @Composable
-private fun StorageBar(
-    slices: List<StorageSlice>,
-    totalBytes: Long,
-    modifier: Modifier = Modifier
-) {
+private fun StorageBar(slices: List<StorageSlice>, totalBytes: Long) {
     Row(
-        modifier = modifier
+        modifier = Modifier
             .fillMaxWidth()
             .height(BAR_HEIGHT),
         horizontalArrangement = Arrangement.spacedBy(BAR_GAP)
@@ -979,19 +991,21 @@
     @Composable get() = MaterialTheme.typography.bodyLarge
 
 @Composable
-private fun StorageLegend(
-    slices: List<StorageSlice>,
-    onOpenCategory: (FileCategory) -> Unit
-) {
-    val counts = slices.map { slice ->
-        pluralStringResource(Res.plurals.file_count, slice.fileCount, slice.fileCount)
+private fun StorageLegend(slices: List<StorageSlice>, totalBytes: Long) {
+    val percents = slices.map { slice ->
+        val percent = slice.totalBytes * 100f / totalBytes
+        if (percent < 1f) {
+            stringResource(Res.string.home_storage_percent_min)
+        } else {
+            stringResource(Res.string.home_storage_percent, percent.roundToInt())
+        }
     }
     val sizes = slices.map { Formatters.bytes(it.totalBytes) }
     val style = LegendTextStyle
     val measurer = rememberTextMeasurer()
     val density = LocalDensity.current
-    val countWidth = with(density) {
-        counts.maxOf { measurer.measure(it, style).size.width }.toDp()
+    val percentWidth = with(density) {
+        percents.maxOf { measurer.measure(it, style).size.width }.toDp()
     }
     val sizeWidth = with(density) {
         sizes.maxOf { measurer.measure(it, style).size.width }.toDp()
@@ -1002,16 +1016,15 @@
             Row(
                 modifier = Modifier
                     .fillMaxWidth()
-                    .clickable(role = Role.Button) { onOpenCategory(slice.category) }
                     .semantics(mergeDescendants = true) {}
-                    .padding(horizontal = 20.dp, vertical = LEGEND_ROW_GAP),
+                    .padding(vertical = LEGEND_ROW_GAP),
                 verticalAlignment = Alignment.CenterVertically
             ) {
-                Icon(
-                    imageVector = iconFor(slice.category),
-                    contentDescription = null,
-                    tint = slice.category.chartColor(),
-                    modifier = Modifier.size(LEGEND_ICON)
+                Box(
+                    modifier = Modifier
+                        .size(LEGEND_DOT)
+                        .clip(CircleShape)
+                        .background(slice.category.chartColor())
                 )
                 Spacer(Modifier.width(12.dp))
                 Text(
@@ -1024,12 +1037,12 @@
                 )
                 Spacer(Modifier.width(16.dp))
                 Text(
-                    text = counts[index],
+                    text = percents[index],
                     style = style,
                     color = MaterialTheme.colorScheme.onSurfaceVariant,
                     maxLines = 1,
                     textAlign = TextAlign.End,
-                    modifier = Modifier.width(countWidth)
+                    modifier = Modifier.width(percentWidth)
                 )
                 Spacer(Modifier.width(16.dp))
                 Text(
@@ -1087,6 +1100,6 @@
 private const val RECOVERED_VISIBLE_MS = 2_000L
 private val BAR_HEIGHT = 14.dp
 private val BAR_GAP = 3.dp
-private val LEGEND_ICON = 20.dp
+private val LEGEND_DOT = 12.dp
 private const val MIN_SLICE = 0.02f
-private val LEGEND_ROW_GAP = 12.dp
+private val LEGEND_ROW_GAP = 6.dp
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/home/HomeViewModel.kt
@@ -1,5 +1,6 @@
 package com.drdisagree.teledrive.presentation.home
 
+import com.drdisagree.teledrive.presentation.common.hideMissingIgnored
 import androidx.lifecycle.ViewModel
 import androidx.lifecycle.viewModelScope
 import com.drdisagree.teledrive.core.common.AppResult
@@ -19,6 +20,7 @@
 import com.drdisagree.teledrive.domain.model.UserPreferences
 import com.drdisagree.teledrive.domain.repository.BackupRepository
 import com.drdisagree.teledrive.domain.repository.ChannelRepository
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.FileRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.SyncRepository
@@ -55,6 +57,7 @@
 @OptIn(ExperimentalCoroutinesApi::class)
 class HomeViewModel(
     private val fileRepository: FileRepository,
+    private val ignoreRepository: IgnoreRepository,
     private val transferRepository: TransferRepository,
     private val backupRepository: BackupRepository,
     private val syncRepository: SyncRepository,
@@ -131,7 +134,9 @@
 
     val uiState: StateFlow<HomeUiState> = combine(
         countsAndStorage,
-        fileRepository.observeRecent(12),
+        combine(fileRepository.observeRecent(12), ignoreRepository.observeAll()) { files, ignored ->
+            files.filterNot { it.hideMissingIgnored(ignored) }
+        },
         fileRepository.observeFavoriteFolders(),
         transferRepository.observeActiveCount(),
         combine(
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/AppNavHost.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/AppNavHost.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/AppNavHost.kt
@@ -15,10 +15,10 @@
 import com.drdisagree.teledrive.resources.album_not_in_folder
 import com.drdisagree.teledrive.presentation.channels.ChannelsScreen
 import com.drdisagree.teledrive.presentation.collection.CollectionScreen
+import com.drdisagree.teledrive.presentation.duplicates.DuplicatesScreen
 import com.drdisagree.teledrive.presentation.files.FilesScreen
 import com.drdisagree.teledrive.presentation.gallery.GalleryScreen
 import com.drdisagree.teledrive.presentation.home.HomeScreen
-import com.drdisagree.teledrive.presentation.navigateTopLevel
 import com.drdisagree.teledrive.presentation.platform.LocalPlatformScreens
 import com.drdisagree.teledrive.presentation.navigation.NavigationTransitions.isPeerSwitch
 import com.drdisagree.teledrive.presentation.navigation.NavigationTransitions.movesForward
@@ -101,15 +101,7 @@
                     onOpenTrash = { navController.navigateOnce(Route.Trash) },
                     onOpenChannels = { navController.navigateOnce(Route.Channels) },
                     onOpenCollection = { navController.navigateOnce(Route.Collection(it.name)) },
-                    onOpenAllFiles = {
-                        navigateTopLevel(
-                            navController,
-                            tabSwitch,
-                            TopLevelDestination.HOME.ordinal,
-                            TopLevelDestination.FILES
-                        )
-                    },
-                    onOpenCategory = { navController.navigateOnce(Route.Search(it.name)) },
+                    onOpenDuplicates = { navController.navigateOnce(Route.Duplicates) },
                     onOpenBackupSettings = {
                         navController.navigateOnce(
                             Route.SettingsSection(SettingsSectionType.BACKUP.name)
@@ -139,7 +131,7 @@
                     onOpenFile = { id, sequence ->
                         navController.navigateOnce(sequence.routeFor(id))
                     },
-                    onOpenSearch = { navController.navigateOnce(Route.Search()) },
+                    onOpenSearch = { navController.navigateOnce(Route.Search) },
                     onNewNote = { folderId ->
                         navController.navigateOnce(Route.NoteEditor(folderId = folderId))
                     },
@@ -148,12 +140,7 @@
                             Route.NoteEditor(fileId = fileId, title = title)
                         )
                     },
-                    onBack = if (isRoot) null else ({ navController.popBackStackOnce() }),
-                    onReplaceFolder = { survivorId ->
-                        navController.navigate(Route.Files(survivorId)) {
-                            popUpTo(filesRoute) { inclusive = true }
-                        }
-                    }
+                    onBack = if (isRoot) null else ({ navController.popBackStackOnce() })
                 )
             }
         }
@@ -199,6 +186,9 @@
         }
         composable<Route.Transfers> {
             TransfersScreen(onBack = { navController.popBackStackOnce() })
+        }
+        composable<Route.Duplicates> {
+            DuplicatesScreen(onBack = { navController.popBackStackOnce() })
         }
         composable<Route.Search> {
             SearchScreen(
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/Route.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/Route.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/navigation/Route.kt
@@ -34,6 +34,7 @@
         val filterByFolder: Boolean = false,
         val nameQuery: String? = null,
         val categories: String? = null,
+        val extension: String? = null,
         val favoritesOnly: Boolean = false,
         val availableOfflineOnly: Boolean = false,
         val hiddenOnly: Boolean = false,
@@ -46,7 +47,7 @@
     data object Transfers : Route
 
     @Serializable
-    data class Search(val category: String? = null) : Route
+    data object Search : Route
 
     @Serializable
     data object Trash : Route
@@ -66,6 +67,9 @@
     data class Collection(val type: String) : Route
 
     @Serializable
+    data object Duplicates : Route
+
+    @Serializable
     data object Settings : Route
 
     @Serializable
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingScreen.kt
@@ -70,6 +70,8 @@
 import androidx.compose.material3.OutlinedTextFieldDefaults
 import androidx.compose.material3.RadioButton
 import androidx.compose.material3.Scaffold
+import androidx.compose.material3.SnackbarHost
+import androidx.compose.material3.SnackbarHostState
 import androidx.compose.material3.Surface
 import androidx.compose.material3.Switch
 import androidx.compose.material3.Text
@@ -81,6 +83,7 @@
 import androidx.compose.runtime.getValue
 import androidx.compose.runtime.mutableStateOf
 import androidx.compose.runtime.remember
+import androidx.compose.runtime.rememberUpdatedState
 import androidx.compose.runtime.saveable.rememberSaveable
 import androidx.compose.runtime.setValue
 import androidx.compose.ui.Alignment
@@ -111,9 +114,11 @@
 import com.drdisagree.teledrive.core.telegram.CodeDeliveryChannel
 import com.drdisagree.teledrive.domain.model.Country
 import com.drdisagree.teledrive.domain.model.DriveChannel
+import com.drdisagree.teledrive.presentation.common.CollectSnackbarMessages
 import com.drdisagree.teledrive.presentation.common.UiText
 import com.drdisagree.teledrive.presentation.common.resolve
 import com.drdisagree.teledrive.presentation.components.ChannelAvatar
+import com.drdisagree.teledrive.presentation.components.ConfirmDialog
 import com.drdisagree.teledrive.presentation.components.FocusRingHost
 import com.drdisagree.teledrive.presentation.components.QrCode
 import com.drdisagree.teledrive.presentation.components.VerticalScrollbar
@@ -122,6 +127,8 @@
 import com.drdisagree.teledrive.presentation.platform.LocalPlatformCapabilities
 import com.drdisagree.teledrive.presentation.platform.LocalSystemScreens
 import com.drdisagree.teledrive.presentation.platform.LocalTelegramLinkOpener
+import com.drdisagree.teledrive.presentation.settings.SecuritySection
+import com.drdisagree.teledrive.presentation.settings.SettingsViewModel
 import com.drdisagree.teledrive.resources.Res
 import com.drdisagree.teledrive.resources.app_name
 import com.drdisagree.teledrive.resources.backup
@@ -215,6 +222,13 @@
 import com.drdisagree.teledrive.resources.onboarding_two_step_verification
 import com.drdisagree.teledrive.resources.onboarding_verify
 import com.drdisagree.teledrive.resources.onboarding_where_i_get_these
+import com.drdisagree.teledrive.resources.onboarding_skip_encrypted_title
+import com.drdisagree.teledrive.resources.onboarding_skip_encrypted_message
+import com.drdisagree.teledrive.resources.onboarding_skip_anyway
+import com.drdisagree.teledrive.resources.onboarding_skip
+import com.drdisagree.teledrive.resources.onboarding_security_title
+import com.drdisagree.teledrive.resources.onboarding_security_desc
+import com.drdisagree.teledrive.resources.onboarding_next
 import org.jetbrains.compose.resources.painterResource
 import org.jetbrains.compose.resources.stringResource
 import org.koin.compose.koinInject
@@ -234,7 +248,20 @@
         return
     }
 
-    Scaffold { padding ->
+    val snackbarHostState = remember { SnackbarHostState() }
+
+    if (state.confirmSkipEncrypted) {
+        ConfirmDialog(
+            title = stringResource(Res.string.onboarding_skip_encrypted_title),
+            message = stringResource(Res.string.onboarding_skip_encrypted_message),
+            confirmLabel = stringResource(Res.string.onboarding_skip_anyway),
+            destructive = true,
+            onConfirm = viewModel::confirmSkip,
+            onDismiss = viewModel::cancelSkip
+        )
+    }
+
+    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
         Column(
             modifier = Modifier
                 .fillMaxSize()
@@ -244,7 +271,16 @@
             Spacer(Modifier.height(20.dp))
             StepHeader(
                 step = state.step,
-                modifier = Modifier.padding(horizontal = PAGE_PADDING)
+                modifier = Modifier.padding(horizontal = PAGE_PADDING),
+                action = if (
+                    state.step == OnboardingStep.CHANNEL_SELECT &&
+                    state.channels.isNotEmpty() &&
+                    state.selectedChatId != null
+                ) {
+                    {
+                        SkipButton(enabled = !state.working, onClick = viewModel::skipChannel)
+                    }
+                } else null
             )
             BoxWithConstraints(modifier = Modifier.weight(1f)) {
                 val availableHeight = maxHeight
@@ -352,6 +388,11 @@
                                     onContinue = viewModel::confirmChannel
                                 )
 
+                                OnboardingStep.SECURITY -> SecurityStep(
+                                    snackbarHostState = snackbarHostState,
+                                    onNext = viewModel::finishSecurity
+                                )
+
                                 OnboardingStep.BACKUP_SETUP -> BackupSetupStep(
                                     state = state,
                                     onDcim = viewModel::setBackupDcim,
@@ -425,9 +466,12 @@
                     )
                     .selectable(
                         selected = selected,
-                        enabled = !single,
+                        enabled = !working,
                         role = Role.RadioButton,
-                        onClick = { onSelect(channel.chatId) }
+                        onClick = {
+                            onSelect(channel.chatId)
+                            onContinue()
+                        }
                     )
                     .padding(horizontal = 16.dp, vertical = 14.dp)
             ) {
@@ -478,9 +522,78 @@
     }
 }
 
+/** Top-right "Skip" on the drive step: opens the drive with uploads left unencrypted. */
 @OptIn(ExperimentalMaterial3ExpressiveApi::class)
 @Composable
-private fun StepHeader(step: OnboardingStep, modifier: Modifier = Modifier) {
+private fun SkipButton(enabled: Boolean, onClick: () -> Unit) {
+    FilledTonalButton(
+        onClick = onClick,
+        enabled = enabled,
+        shapes = ButtonDefaults.shapes(),
+        contentPadding = PaddingValues(start = 18.dp, end = 10.dp, top = 6.dp, bottom = 6.dp)
+    ) {
+        Text(stringResource(Res.string.onboarding_skip), style = MaterialTheme.typography.labelLarge)
+        Spacer(Modifier.width(2.dp))
+        Icon(
+            Icons.AutoMirrored.Filled.KeyboardArrowRight,
+            contentDescription = null,
+            modifier = Modifier.size(20.dp)
+        )
+    }
+}
+
+/**
+ * The Settings → Security screen, shown inside setup so the key backup can be restored (and the
+ * drive indexed with it) before anything is backed up. Everything here stays editable in Settings.
+ */
+@Composable
+private fun SecurityStep(snackbarHostState: SnackbarHostState, onNext: () -> Unit) {
+    val settingsViewModel: SettingsViewModel = koinViewModel()
+    val settingsState by settingsViewModel.uiState.collectAsStateWithLifecycle()
+    val keyBackupWorking by settingsViewModel.keyBackupWorking.collectAsStateWithLifecycle()
+    CollectSnackbarMessages(settingsViewModel.messages, snackbarHostState)
+
+    Column(
+        modifier = Modifier
+            .fillMaxWidth()
+            .padding(vertical = PAGE_VERTICAL_PADDING)
+    ) {
+        Column(modifier = Modifier.padding(horizontal = PAGE_PADDING)) {
+            HeroShape(icon = Icons.Filled.Lock, iconPainter = null)
+            Spacer(Modifier.height(24.dp))
+            StepTitle(
+                title = stringResource(Res.string.onboarding_security_title),
+                description = stringResource(Res.string.onboarding_security_desc)
+            )
+        }
+        Spacer(Modifier.height(20.dp))
+        if (settingsState.loading) {
+            Box(
+                modifier = Modifier.fillMaxWidth().padding(24.dp),
+                contentAlignment = Alignment.Center
+            ) { CircularProgressIndicator() }
+        } else {
+            SecuritySection(settingsState, settingsViewModel)
+        }
+        Spacer(Modifier.height(24.dp))
+        Column(modifier = Modifier.padding(horizontal = PAGE_PADDING)) {
+            BigButton(
+                label = stringResource(Res.string.onboarding_next),
+                onClick = onNext,
+                enabled = !keyBackupWorking,
+                loading = keyBackupWorking
+            )
+        }
+    }
+}
+
+@OptIn(ExperimentalMaterial3ExpressiveApi::class)
+@Composable
+private fun StepHeader(
+    step: OnboardingStep,
+    modifier: Modifier = Modifier,
+    action: (@Composable () -> Unit)? = null
+) {
     val capabilities = LocalPlatformCapabilities.current
     val counted = OnboardingStep.counted(
         includePermissions = capabilities.requiresPermissions,
@@ -488,17 +601,25 @@
     )
     val stepNumber = step.displayNumber(counted)
     val totalSteps = counted.size
-    Column(modifier = modifier.semantics(mergeDescendants = true) {}) {
-        Surface(
-            shape = RoundedCornerShape(100),
-            color = MaterialTheme.colorScheme.secondaryContainer
+    Column(modifier = modifier) {
+        Row(
+            verticalAlignment = Alignment.CenterVertically,
+            modifier = Modifier.fillMaxWidth().heightIn(min = 40.dp)
         ) {
-            Text(
-                text = stringResource(Res.string.onboarding_step_counter, stepNumber, totalSteps),
-                style = MaterialTheme.typography.labelLarge,
-                color = MaterialTheme.colorScheme.onSecondaryContainer,
-                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
-            )
+            Surface(
+                shape = RoundedCornerShape(100),
+                color = MaterialTheme.colorScheme.secondaryContainer,
+                modifier = Modifier.semantics(mergeDescendants = true) {}
+            ) {
+                Text(
+                    text = stringResource(Res.string.onboarding_step_counter, stepNumber, totalSteps),
+                    style = MaterialTheme.typography.labelLarge,
+                    color = MaterialTheme.colorScheme.onSecondaryContainer,
+                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
+                )
+            }
+            Spacer(Modifier.weight(1f))
+            action?.invoke()
         }
         Spacer(Modifier.height(14.dp))
         LinearWavyProgressIndicator(
@@ -1346,12 +1467,29 @@
     var mediaGranted by remember { mutableStateOf(mediaAccess()) }
 
     var allFilesGranted by remember { mutableStateOf(permissionChecker.hasAllFilesAccess()) }
+    fun batteryAccess(): Boolean = permissionChecker.isGranted(AppPermission.UNRESTRICTED_BATTERY)
+    // Set once the battery popup is shown; coming back from it (allowed or not) moves on.
+    var batteryAsked by rememberSaveable { mutableStateOf(false) }
+
+    // Storage first, then the battery popup once, then the next step.
+    fun proceed() {
+        if (!batteryAsked && !batteryAccess()) {
+            batteryAsked = true
+            systemScreens.openBatteryOptimization()
+        } else {
+            onResolved()
+        }
+    }
+
+    val currentWorking by rememberUpdatedState(working)
+    val currentOnResolved by rememberUpdatedState(onResolved)
     val lifecycleOwner = LocalLifecycleOwner.current
     DisposableEffect(lifecycleOwner) {
         val observer = LifecycleEventObserver { _, event ->
             if (event == Lifecycle.Event.ON_RESUME) {
                 mediaGranted = mediaAccess()
                 allFilesGranted = permissionChecker.hasAllFilesAccess()
+                if (batteryAsked && !currentWorking) currentOnResolved()
             }
         }
         lifecycleOwner.lifecycle.addObserver(observer)
@@ -1376,7 +1514,7 @@
                 when {
                     askForMedia -> permissionRequester.request(mediaPermissions) { mediaRequested = true }
                     !allFilesGranted -> systemScreens.openAllFilesAccess()
-                    else -> onResolved()
+                    else -> proceed()
                 }
             }
         )
@@ -1389,7 +1527,7 @@
             )
             Spacer(Modifier.height(4.dp))
             OutlinedButton(
-                onClick = onResolved,
+                onClick = { proceed() },
                 shapes = ButtonDefaults.shapes(),
                 enabled = !working,
                 modifier = Modifier.fillMaxWidth()
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingStep.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingStep.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingStep.kt
@@ -10,6 +10,7 @@
     PASSWORD,
     PERMISSIONS,
     CHANNEL_SELECT,
+    SECURITY,
     BACKUP_SETUP,
     DONE;
 
@@ -27,6 +28,7 @@
             add(CODE)
             if (includePermissions) add(PERMISSIONS)
             add(CHANNEL_SELECT)
+            add(SECURITY)
             if (includeBackup) add(BACKUP_SETUP)
         }
     }
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingUiState.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingUiState.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingUiState.kt
@@ -23,6 +23,8 @@
     val channels: List<DriveChannel> = emptyList(),
     val selectedChatId: Long? = null,
     val channelCreated: Boolean = false,
+    /** Skip was tapped on a drive that holds a key backup; asks before going on unencrypted. */
+    val confirmSkipEncrypted: Boolean = false,
     val backupDcim: Boolean = true,
     val cameraFolderAvailable: Boolean = true,
     val backupConditionsAvailable: Boolean = true,
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/onboarding/OnboardingViewModel.kt
@@ -10,6 +10,7 @@
 import com.drdisagree.teledrive.core.transfer.MaintenanceScheduler
 import com.drdisagree.teledrive.domain.model.Country
 import com.drdisagree.teledrive.domain.repository.ChannelRepository
+import com.drdisagree.teledrive.domain.repository.KeyBackupRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.SyncRepository
 import com.drdisagree.teledrive.domain.repository.TelegramAuthRepository
@@ -40,7 +41,8 @@
     private val maintenanceScheduler: MaintenanceScheduler,
     private val channelRepository: ChannelRepository,
     private val standardFolderPaths: StandardFolderPaths,
-    private val platformCapabilities: PlatformCapabilities
+    private val platformCapabilities: PlatformCapabilities,
+    private val keyBackupRepository: KeyBackupRepository
 ) : ViewModel() {
 
     private val _uiState = MutableStateFlow(
@@ -261,6 +263,7 @@
      * gets one.
      */
     fun onPermissionsResolved() {
+        if (_uiState.value.working) return
         _uiState.update { it.copy(working = true, error = null) }
         viewModelScope.launch { loadOrCreateDrive() }
     }
@@ -326,7 +329,12 @@
 
     fun selectChannel(chatId: Long) = _uiState.update { it.copy(selectedChatId = chatId) }
 
+    /**
+     * Tapping a drive opens the security step, so the key backup can be restored (or encryption
+     * set up) before anything is indexed or backed up.
+     */
     fun confirmChannel() {
+        if (_uiState.value.working) return
         val chatId = _uiState.value.selectedChatId ?: run {
             advancePastChannel()
             return
@@ -334,10 +342,45 @@
         _uiState.update { it.copy(working = true) }
         viewModelScope.launch {
             channelRepository.switchTo(chatId, index = false)
-            _uiState.update { it.copy(working = false) }
-            advancePastChannel()
-        }
-    }
+            _uiState.update { it.copy(working = false, step = OnboardingStep.SECURITY) }
+        }
+    }
+
+    /** Opens the highlighted drive without the security step: uploads stay unencrypted. */
+    fun skipChannel() {
+        if (_uiState.value.working) return
+        val chatId = _uiState.value.selectedChatId
+        _uiState.update { it.copy(working = true) }
+        viewModelScope.launch {
+            if (chatId != null) channelRepository.switchTo(chatId, index = false)
+            // A drive that already holds a key backup has encrypted files; skipping leaves them
+            // locked, so ask first.
+            val hasKeyBackup = chatId != null && withTimeoutOrNull(KEY_BACKUP_CHECK_MS.milliseconds) {
+                keyBackupRepository.backupHint()
+            } is AppResult.Success
+            if (hasKeyBackup) {
+                _uiState.update { it.copy(working = false, confirmSkipEncrypted = true) }
+            } else {
+                proceedUnencrypted()
+            }
+        }
+    }
+
+    fun confirmSkip() {
+        _uiState.update { it.copy(confirmSkipEncrypted = false, working = true) }
+        viewModelScope.launch { proceedUnencrypted() }
+    }
+
+    fun cancelSkip() = _uiState.update { it.copy(confirmSkipEncrypted = false) }
+
+    private suspend fun proceedUnencrypted() {
+        settingsRepository.update { it.copy(encryptFiles = false) }
+        _uiState.update { it.copy(working = false) }
+        advancePastChannel()
+    }
+
+    /** Leaves the security step; whatever was set there is already saved. */
+    fun finishSecurity() = advancePastChannel()
 
     private fun advancePastChannel() {
         if (platformCapabilities.supportsAutoBackup) {
@@ -409,6 +452,7 @@
 
     private companion object {
         const val COUNTRY_LOAD_TIMEOUT_MS = 8_000L
+        const val KEY_BACKUP_CHECK_MS = 20_000L
         const val DEFAULT_DRIVE_LABEL = ""
     }
 }
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContent.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContent.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContent.kt
@@ -2,8 +2,6 @@
 
 import org.jetbrains.compose.resources.StringResource
 import com.drdisagree.teledrive.core.media.MediaPart
-import com.drdisagree.teledrive.presentation.preview.document.DocumentContent
-import com.drdisagree.teledrive.presentation.preview.document.SheetContent
 
 sealed interface PreviewContent {
 
@@ -27,10 +25,6 @@
 
     data class PlainText(val text: String, val truncated: Boolean) : PreviewContent
 
-    data class Document(val content: DocumentContent) : PreviewContent
-
-    data class Spreadsheet(val sheets: List<SheetContent>) : PreviewContent
-
     data class Archive(val entries: List<ArchiveEntry>, val format: String) : PreviewContent
 
     data class RequiresDownload(val sizeBytes: Long) : PreviewContent
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContentResolver.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContentResolver.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewContentResolver.kt
@@ -6,20 +6,6 @@
 import kotlinx.coroutines.launch
 import com.drdisagree.teledrive.resources.Res
 import com.drdisagree.teledrive.resources.preview_archive_failed
-import com.drdisagree.teledrive.resources.preview_document_empty
-import com.drdisagree.teledrive.resources.preview_document_failed
-import com.drdisagree.teledrive.presentation.preview.document.CsvReader
-import com.drdisagree.teledrive.presentation.preview.document.DocumentContent
-import com.drdisagree.teledrive.presentation.preview.document.DocumentFormat
-import com.drdisagree.teledrive.presentation.preview.document.DocxReader
-import com.drdisagree.teledrive.presentation.preview.document.EpubReader
-import com.drdisagree.teledrive.presentation.preview.document.OdpReader
-import com.drdisagree.teledrive.presentation.preview.document.OdsReader
-import com.drdisagree.teledrive.presentation.preview.document.OdtReader
-import com.drdisagree.teledrive.presentation.preview.document.PptxReader
-import com.drdisagree.teledrive.presentation.preview.document.RtfReader
-import com.drdisagree.teledrive.presentation.preview.document.SheetContent
-import com.drdisagree.teledrive.presentation.preview.document.XlsxReader
 import com.drdisagree.teledrive.resources.preview_fetch_failed
 import com.drdisagree.teledrive.resources.preview_no_copy_available
 import com.drdisagree.teledrive.resources.preview_no_preview_for_type
@@ -135,9 +121,7 @@
         // never starts unasked.
         val autoFetchable = file.sizeBytes <= AUTO_PREVIEW_LIMIT &&
                 (MimeTypes.isImage(file.mimeType) ||
-                        isTextFile(file) ||
-                        MimeTypes.isPdf(file.mimeType) ||
-                        DocumentFormat.of(file.name) != null ||
+                        MimeTypes.isText(file.mimeType) ||
                         MimeTypes.isApk(file.mimeType, file.name))
         if (!autoFetchable) {
             emit(PreviewContent.RequiresDownload(file.sizeBytes))
@@ -149,11 +133,10 @@
         }
         if (cached == null) {
             emit(PreviewContent.Failed(Res.string.preview_fetch_failed))
+        } else if (cached.encrypted) {
+            emit(fromEncryptedCache(file, cached.file))
         } else {
-            emit(fromLocal(file, cached.absolutePath))
-            if (file.isEncrypted && MimeTypes.isImage(file.mimeType)) {
-                runCatching { thumbnailStore.storeFromDecrypted(file.id, cached) }
-            }
+            emit(fromLocal(file, cached.file.absolutePath))
         }
     }
         .catch { failure ->
@@ -169,56 +152,16 @@
         }
     }
 
-    private fun fromLocal(file: DriveFile, path: String): PreviewContent {
-        val format = DocumentFormat.of(file.name)
-        return when {
-            MimeTypes.isImage(file.mimeType) -> PreviewContent.Image(File(path))
-            MimeTypes.isVideo(file.mimeType) -> PreviewContent.LocalMedia(path, isAudio = false)
-            MimeTypes.isAudio(file.mimeType) -> PreviewContent.LocalMedia(path, isAudio = true)
-            MimeTypes.isPdf(file.mimeType) -> PreviewContent.Pdf(path)
-            format != null -> readDocument(format, path, file.name)
-            isTextFile(file) -> readText(path)
-            MimeTypes.isArchive(file.mimeType) -> readArchive(file, path)
-            MimeTypes.isApk(file.mimeType, file.name) -> readApk(path)
-            else -> PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
-        }
-    }
-
-    private fun isTextFile(file: DriveFile): Boolean =
-        MimeTypes.isText(file.mimeType) || MimeTypes.isTextName(file.name)
-
-    private fun readDocument(format: DocumentFormat, path: String, name: String): PreviewContent = runCatching {
-        val source = File(path)
-        when (format) {
-            DocumentFormat.DOCX -> document(DocxReader.read(source))
-            DocumentFormat.ODT -> document(OdtReader.read(source))
-            DocumentFormat.PPTX -> document(PptxReader.read(source))
-            DocumentFormat.ODP -> document(OdpReader.read(source))
-            DocumentFormat.EPUB -> document(EpubReader.read(source))
-            DocumentFormat.RTF -> document(RtfReader.read(source))
-            DocumentFormat.XLSX -> spreadsheet(XlsxReader.read(source))
-            DocumentFormat.ODS -> spreadsheet(OdsReader.read(source))
-            DocumentFormat.CSV -> spreadsheet(CsvReader.read(source, ',', name))
-            DocumentFormat.TSV -> spreadsheet(CsvReader.read(source, '\t', name))
-        }
-    }.getOrElse { failure ->
-        SafeLog.w(TAG, "Document preview failed", failure)
-        PreviewContent.Failed(Res.string.preview_document_failed)
-    }
-
-    private fun document(content: DocumentContent): PreviewContent =
-        if (content.blocks.isEmpty()) {
-            PreviewContent.Unsupported(Res.string.preview_document_empty)
-        } else {
-            PreviewContent.Document(content)
-        }
-
-    private fun spreadsheet(sheets: List<SheetContent>): PreviewContent =
-        if (sheets.all { sheet -> sheet.rows.all { row -> row.all(String::isBlank) } }) {
-            PreviewContent.Unsupported(Res.string.preview_document_empty)
-        } else {
-            PreviewContent.Spreadsheet(sheets.filter { it.rows.isNotEmpty() }.ifEmpty { sheets })
-        }
+    private fun fromLocal(file: DriveFile, path: String): PreviewContent = when {
+        MimeTypes.isImage(file.mimeType) -> PreviewContent.Image(File(path))
+        MimeTypes.isVideo(file.mimeType) -> PreviewContent.LocalMedia(path, isAudio = false)
+        MimeTypes.isAudio(file.mimeType) -> PreviewContent.LocalMedia(path, isAudio = true)
+        MimeTypes.isPdf(file.mimeType) -> PreviewContent.Pdf(path)
+        MimeTypes.isText(file.mimeType) -> readText(path)
+        MimeTypes.isArchive(file.mimeType) -> readArchive(file, path)
+        MimeTypes.isApk(file.mimeType, file.name) -> readApk(path)
+        else -> PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
+    }
 
     private fun readApk(path: String): PreviewContent = runCatching {
         val file = File(path)
@@ -263,31 +206,44 @@
         }.getOrElse { PreviewContent.Failed(Res.string.preview_archive_failed) }
     }
 
+    private data class CachedPreview(val file: File, val encrypted: Boolean)
+
+    private fun fromEncryptedCache(file: DriveFile, cached: File): PreviewContent = runCatching {
+        val key = wrappedKeyRepository.get(CryptoKeys.CACHE) ?: error("Cache key missing")
+        val bytes = java.io.ByteArrayOutputStream().also { output ->
+            cached.inputStream().buffered().use { streamCrypto.decryptStream(key, it, output) }
+        }.toByteArray()
+        when {
+            MimeTypes.isImage(file.mimeType) -> PreviewContent.Image(bytes)
+            MimeTypes.isText(file.mimeType) -> PreviewContent.PlainText(
+                String(bytes.copyOf(minOf(bytes.size, TEXT_LIMIT)), Charsets.UTF_8), bytes.size > TEXT_LIMIT
+            )
+            MimeTypes.isApk(file.mimeType, file.name) -> {
+                val temp = File.createTempFile("apk-preview-", ".apk", storagePaths.cacheDir)
+                try { temp.writeBytes(bytes); readApk(temp.absolutePath) } finally { temp.delete() }
+            }
+            else -> PreviewContent.Unsupported(Res.string.preview_no_preview_for_type)
+        }
+    }.getOrElse { PreviewContent.Failed(Res.string.preview_read_failed) }
+
     private suspend fun fetchToCache(
         file: DriveFile,
         onProgress: suspend (Long, Long) -> Unit
-    ): File? {
+    ): CachedPreview? {
         val previewDir = File(storagePaths.cacheDir, "previews").apply { mkdirs() }
         val version = file.remoteUniqueId ?: file.messageId?.toString()
-        val prefix = "${file.id}-$version-"
-        val name = FileNameUtils.fitBytes(
-            FileNameUtils.sanitize(file.name),
-            MAX_FILE_NAME_BYTES - prefix.encodeToByteArray().size
-        )
-        val target = File(previewDir, prefix + name)
+        val safeName = FileNameUtils.sanitize(file.name)
+        val sealCache = file.isEncrypted
+        val targetName = if (sealCache) "${file.id}-$version-$safeName.cache" else "${file.id}-$version-$safeName"
+        val target = File(previewDir, targetName)
         if (target.exists() && target.length() > 0) {
             cacheDao.touch(target.absolutePath, System.currentTimeMillis())
-            return target
+            return CachedPreview(target, sealCache)
         }
         dropOlderPreviews(file.id, target)
 
-        val remoteFileId = file.remoteFileId
-        if (remoteFileId == null) {
-            SafeLog.w(TAG, "Preview fetch skipped for ${file.id}: no remote file")
-            return null
-        }
         var tdlibPath: String? = null
-        telegramClient.downloadDocument(remoteFileId)
+        telegramClient.downloadDocument(file.remoteFileId ?: return null)
             .collect { event ->
                 when (event) {
                     is TelegramDownloadEvent.Progress ->
@@ -298,34 +254,36 @@
             }
         val source = tdlibPath?.let(::File)?.takeIf { it.exists() }
         if (source == null) {
-            SafeLog.w(
-                TAG,
-                "Preview fetch for ${file.id} ended without a file, path=${tdlibPath != null}"
-            )
+            runCatching { telegramClient.deleteLocalCopy(file.remoteFileId ?: return@runCatching) }
             return null
         }
 
         val success = runCatching {
             if (file.isEncrypted) {
-                val key = wrappedKeyRepository.get(CryptoKeys.CONTENT)
+                val contentKey = wrappedKeyRepository.get(CryptoKeys.CONTENT)
                     ?: error("Encryption key missing")
+                val cacheKey = wrappedKeyRepository.getOrCreate(CryptoKeys.CACHE)
+                val plainBuffer = java.io.ByteArrayOutputStream()
                 source.inputStream().buffered().use { input ->
-                    target.outputStream().buffered().use { output ->
-                        streamCrypto.decryptStream(key, input, output)
+                    streamCrypto.decryptStream(contentKey, input, plainBuffer)
+                }
+                val plainBytes = plainBuffer.toByteArray()
+                runCatching { thumbnailStore.storeFromDecryptedBytes(file.id, plainBytes) }
+                java.io.ByteArrayInputStream(plainBytes).use { plainIn ->
+                    target.outputStream().buffered().use { out ->
+                        streamCrypto.encryptStream(cacheKey, plainIn, out)
                     }
                 }
             } else {
                 source.copyTo(target, overwrite = true)
             }
-        }.onFailure { failure ->
-            SafeLog.w(TAG, "Preview copy failed for ${file.id}, encrypted=${file.isEncrypted}", failure)
         }.isSuccess
 
+        runCatching { telegramClient.deleteLocalCopy(file.remoteFileId ?: return@runCatching) }
         if (!success) {
             target.delete()
             return null
         }
-        runCatching { telegramClient.deleteLocalCopy(file.remoteFileId ?: return@runCatching) }
         val now = System.currentTimeMillis()
         cacheDao.upsert(
             CacheEntryEntity(
@@ -333,12 +291,12 @@
                 fileId = file.id,
                 type = CacheEntryType.PREVIEW,
                 sizeBytes = target.length(),
-                encrypted = false,
+                encrypted = sealCache,
                 createdAt = now,
                 lastAccessAt = now
             )
         )
-        return target
+        return CachedPreview(target, sealCache)
     }
 
     private suspend fun dropOlderPreviews(fileId: String, current: File) {
@@ -352,7 +310,6 @@
 
     companion object {
         private const val TAG = "PreviewContent"
-        private const val MAX_FILE_NAME_BYTES = 255
         private const val AUTO_PREVIEW_LIMIT = 10L * 1024 * 1024
         private const val TEXT_LIMIT = 256 * 1024
     }
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewSequence.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewSequence.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewSequence.kt
@@ -11,6 +11,7 @@
     val filterByFolder: Boolean = false,
     val nameQuery: String? = null,
     val categories: List<FileCategory> = emptyList(),
+    val extension: String? = null,
     val favoritesOnly: Boolean = false,
     val availableOfflineOnly: Boolean = false,
     val hiddenOnly: Boolean = false,
@@ -26,6 +27,7 @@
         nameQuery = nameQuery,
         categories = categories.takeIf { it.isNotEmpty() }
             ?.joinToString(CATEGORY_SEPARATOR) { it.name },
+        extension = extension,
         favoritesOnly = favoritesOnly,
         availableOfflineOnly = availableOfflineOnly,
         hiddenOnly = hiddenOnly,
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/PreviewViewModel.kt
@@ -14,17 +14,17 @@
 import com.drdisagree.teledrive.domain.model.FileSortField
 import com.drdisagree.teledrive.domain.model.LinkMetadata
 import com.drdisagree.teledrive.domain.model.SortDirection
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.domain.repository.FileRepository
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
+import com.drdisagree.teledrive.presentation.common.hideMissingIgnored
 import com.drdisagree.teledrive.presentation.common.UiText
-import com.drdisagree.teledrive.presentation.common.UserNotices
 import com.drdisagree.teledrive.presentation.common.toUiText
 import com.drdisagree.teledrive.presentation.navigation.Route
 import com.drdisagree.teledrive.resources.Res
 import com.drdisagree.teledrive.resources.message_download_queued
-import com.drdisagree.teledrive.resources.message_file_deleted
 import com.drdisagree.teledrive.resources.message_moved_to_trash
 import com.drdisagree.teledrive.resources.message_renamed
 import com.drdisagree.teledrive.resources.message_upload_queued
@@ -52,7 +52,6 @@
 import kotlinx.coroutines.flow.flow
 import kotlinx.coroutines.flow.flowOf
 import kotlinx.coroutines.flow.map
-import kotlinx.coroutines.flow.onEach
 import kotlinx.coroutines.flow.stateIn
 import kotlinx.coroutines.flow.update
 import kotlinx.coroutines.launch
@@ -61,13 +60,13 @@
 class PreviewViewModel(
     savedStateHandle: SavedStateHandle,
     private val fileRepository: FileRepository,
+    private val ignoreRepository: IgnoreRepository,
     private val trashRepository: TrashRepository,
     private val transferRepository: TransferRepository,
     private val settingsRepository: SettingsRepository,
     private val contentResolver: PreviewContentResolver,
     private val mediaSourceFactory: MediaSourceFactory,
-    private val localStreamServer: LocalStreamServer,
-    private val notices: UserNotices
+    private val localStreamServer: LocalStreamServer
 ) : ViewModel() {
 
     private val route: Route.Preview = savedStateHandle.toRoute()
@@ -82,8 +81,6 @@
     val infoTarget: StateFlow<DriveFile?> = _infoTarget.asStateFlow()
 
     private val contentCache = mutableMapOf<String, StateFlow<PreviewContent>>()
-
-    private val removedHere = mutableSetOf<String>()
 
     init {
         viewModelScope.launch {
@@ -105,6 +102,7 @@
                     filterByFolder = route.filterByFolder,
                     categories = categories,
                     nameQuery = route.nameQuery,
+                    extension = route.extension,
                     favoritesOnly = route.favoritesOnly,
                     availableOfflineOnly = route.availableOfflineOnly,
                     hiddenOnly = route.hiddenOnly,
@@ -136,7 +134,13 @@
                     sortDirection = prefs.sortDirection
                 )
             }
+            val ignored = ignoreRepository.snapshot()
+            if (target.hideMissingIgnored(ignored)) {
+                _uiState.update { it.copy(closed = true) }
+                return@launch
+            }
             val siblings = fileRepository.observeFiles(spec).first()
+                .filterNot { it.hideMissingIgnored(ignored) }
             val files = if (siblings.any { it.id == target.id }) siblings else listOf(target)
             _uiState.update {
                 it.copy(
@@ -213,21 +217,7 @@
 
     fun observeFile(fileId: String): Flow<DriveFile?> = flow {
         fileRepository.reconcileLocalCopies(listOf(fileId))
-        emitAll(
-            fileRepository.observeFile(fileId).onEach { file ->
-                if (file == null || file.isTrashed) onFileGone(fileId)
-            }
-        )
-    }
-
-    private fun onFileGone(fileId: String) {
-        if (fileId in removedHere) return
-        val files = _uiState.value.files
-        if (files.none { it.id == fileId }) return
-        removedHere += fileId
-        notices.post(UiText.Resource(Res.string.message_file_deleted))
-        val remaining = files.filterNot { it.id == fileId }
-        _uiState.update { it.copy(files = remaining, closed = remaining.isEmpty()) }
+        emitAll(fileRepository.observeFile(fileId))
     }
 
     fun download(file: DriveFile) {
@@ -344,7 +334,6 @@
     }
 
     fun moveToTrash(file: DriveFile) {
-        removedHere += file.id
         viewModelScope.launch {
             trashRepository.moveFilesToTrash(listOf(file.id))
             _messages.tryEmit(UiText.Resource(Res.string.message_moved_to_trash))
@@ -368,10 +357,16 @@
     }
 
     private val linkCache = mutableMapOf<String, LinkMetadata?>()
+    private val linkCacheMutex = kotlinx.coroutines.sync.Mutex()
 
     suspend fun linkPreview(url: String): LinkMetadata? {
-        if (linkCache.containsKey(url)) return linkCache[url]
-        return fileRepository.linkPreview(url).also { linkCache[url] = it }
+        linkCacheMutex.lock()
+        try {
+            if (linkCache.containsKey(url)) return linkCache[url]
+            return fileRepository.linkPreview(url).also { linkCache[url] = it }
+        } finally {
+            linkCacheMutex.unlock()
+        }
     }
 
     fun showInfo(file: DriveFile) {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/proxy/ProxyScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/proxy/ProxyScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/proxy/ProxyScreen.kt
@@ -6,11 +6,9 @@
 import androidx.compose.animation.core.FastOutSlowInEasing
 import androidx.compose.animation.core.animateDpAsState
 import androidx.compose.animation.core.tween
-import androidx.compose.foundation.clickable
 import androidx.compose.foundation.layout.Arrangement
 import androidx.compose.foundation.layout.Box
 import androidx.compose.foundation.layout.Column
-import androidx.compose.foundation.layout.ExperimentalLayoutApi
 import androidx.compose.foundation.layout.PaddingValues
 import androidx.compose.foundation.layout.Row
 import androidx.compose.foundation.layout.Spacer
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchScreen.kt
@@ -412,7 +412,7 @@
                 onClick = { viewModel.setNotBackedUpOnly(!state.filters.notBackedUpOnly) },
                 label = stringResource(Res.string.app_not_backed_up)
             )
-            FileCategory.entries.forEach { category ->
+            FileCategory.entries.filter { it != FileCategory.OTHER }.forEach { category ->
                 SearchFilterChip(
                     selected = state.filters.category == category,
                     onClick = {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/search/SearchViewModel.kt
@@ -1,9 +1,7 @@
 package com.drdisagree.teledrive.presentation.search
 
-import androidx.lifecycle.SavedStateHandle
 import androidx.lifecycle.ViewModel
 import androidx.lifecycle.viewModelScope
-import androidx.navigation.toRoute
 import com.drdisagree.teledrive.domain.model.FileCategory
 import com.drdisagree.teledrive.domain.model.FileQuerySpec
 import com.drdisagree.teledrive.domain.model.FileSortField
@@ -12,7 +10,6 @@
 import com.drdisagree.teledrive.domain.repository.TransferRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
 import com.drdisagree.teledrive.domain.usecase.MakeAvailableOfflineUseCase
-import com.drdisagree.teledrive.presentation.navigation.Route
 import kotlinx.coroutines.ExperimentalCoroutinesApi
 import kotlinx.coroutines.FlowPreview
 import kotlinx.coroutines.NonCancellable
@@ -36,7 +33,6 @@
 /** Queries only the local index; nothing remote happens while typing. */
 @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
 class SearchViewModel(
-    savedStateHandle: SavedStateHandle,
     private val fileRepository: FileRepository,
     private val trashRepository: TrashRepository,
     private val transferRepository: TransferRepository,
@@ -48,12 +44,7 @@
     val clickSelection: StateFlow<Boolean> = _clickSelection.asStateFlow()
 
     private val query = MutableStateFlow("")
-    private val filters = MutableStateFlow(
-        SearchFilters(
-            category = savedStateHandle.toRoute<Route.Search>().category
-                ?.let { name -> FileCategory.entries.firstOrNull { it.name == name } }
-        )
-    )
+    private val filters = MutableStateFlow(SearchFilters())
     private val searching = MutableStateFlow(false)
 
     private val results = combine(
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/AboutSection.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/AboutSection.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/AboutSection.kt
@@ -12,6 +12,7 @@
 import androidx.compose.material.icons.filled.Autorenew
 import androidx.compose.material.icons.filled.Code
 import androidx.compose.material.icons.filled.Coffee
+import androidx.compose.material.icons.filled.SystemUpdateAlt
 import androidx.compose.material.icons.filled.Update
 import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
 import androidx.compose.material3.LoadingIndicator
@@ -34,8 +35,10 @@
 import com.drdisagree.teledrive.resources.about_checking
 import com.drdisagree.teledrive.resources.about_donate
 import com.drdisagree.teledrive.resources.about_donate_summary
+import com.drdisagree.teledrive.resources.about_in_app_updates
+import com.drdisagree.teledrive.resources.about_in_app_updates_summary
+import com.drdisagree.teledrive.resources.about_section_in_app_updates
 import com.drdisagree.teledrive.resources.about_section_project
-import com.drdisagree.teledrive.resources.about_section_updates
 import com.drdisagree.teledrive.resources.about_source_code
 import com.drdisagree.teledrive.resources.about_source_code_summary
 import com.drdisagree.teledrive.resources.about_tagline
@@ -88,9 +91,26 @@
         )
     }
 
-    SettingsSectionTitle(stringResource(Res.string.about_section_updates))
+    SettingsSectionTitle(stringResource(Res.string.about_section_in_app_updates))
     SettingsGroup {
         add {
+            SettingsSwitchRow(
+                title = stringResource(Res.string.about_in_app_updates),
+                icon = Icons.Filled.SystemUpdateAlt,
+                subtitle = stringResource(Res.string.about_in_app_updates_summary),
+                checked = state.preferences.inAppUpdatesEnabled,
+                onChange = { enabled ->
+                    if (!enabled) viewModel.dismissUpdate()
+                    viewModel.update {
+                        it.copy(
+                            inAppUpdatesEnabled = enabled,
+                            updateCheckEnabled = if (enabled) it.updateCheckEnabled else false
+                        )
+                    }
+                }
+            )
+        }
+        add(visible = state.preferences.inAppUpdatesEnabled) {
             SettingsClickRow(
                 title = stringResource(Res.string.about_check_updates),
                 icon = Icons.Filled.Update,
@@ -109,7 +129,7 @@
                 } else null
             )
         }
-        add {
+        add(visible = state.preferences.inAppUpdatesEnabled) {
             SettingsSwitchRow(
                 title = stringResource(Res.string.about_auto_check),
                 icon = Icons.Filled.Autorenew,
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsSectionScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsSectionScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsSectionScreen.kt
@@ -156,8 +156,6 @@
 import com.drdisagree.teledrive.resources.settings_grid_view
 import com.drdisagree.teledrive.resources.settings_hidden_shortcut
 import com.drdisagree.teledrive.resources.settings_hides_app_screenshots_screen
-import com.drdisagree.teledrive.resources.settings_keep_folder_structure
-import com.drdisagree.teledrive.resources.settings_keep_folder_structure_summary
 import com.drdisagree.teledrive.resources.settings_key_backup_stored
 import com.drdisagree.teledrive.resources.settings_language
 import com.drdisagree.teledrive.resources.settings_liquid_glass
@@ -186,8 +184,6 @@
 import com.drdisagree.teledrive.resources.settings_removes_session_stored_api
 import com.drdisagree.teledrive.resources.settings_require_fingerprint_screen_lock
 import com.drdisagree.teledrive.resources.settings_required_before_encrypt
-import com.drdisagree.teledrive.resources.settings_pure_black
-import com.drdisagree.teledrive.resources.settings_pure_black_summary
 import com.drdisagree.teledrive.resources.settings_restore_encryption_key
 import com.drdisagree.teledrive.resources.settings_restores_file_list
 import com.drdisagree.teledrive.resources.settings_retry_attempts
@@ -744,16 +740,6 @@
         }
         add {
             SettingsSwitchRow(
-                title = stringResource(Res.string.settings_keep_folder_structure),
-                subtitle = stringResource(Res.string.settings_keep_folder_structure_summary),
-                checked = prefs.keepFolderStructure,
-                onChange = { value ->
-                    viewModel.update { it.copy(keepFolderStructure = value) }
-                }
-            )
-        }
-        add {
-            SettingsSwitchRow(
                 title = stringResource(Res.string.settings_delete_after_upload),
                 subtitle = stringResource(Res.string.settings_delete_after_upload_summary),
                 checked = prefs.deleteAfterUpload,
@@ -823,7 +809,7 @@
 }
 
 @Composable
-private fun SecuritySection(state: SettingsUiState, viewModel: SettingsViewModel) {
+internal fun SecuritySection(state: SettingsUiState, viewModel: SettingsViewModel) {
     val encryptionOffMessage = UiText.Resource(Res.string.settings_encryption_stays_off)
     val prefs = state.preferences
     val deviceOwnerGate = LocalDeviceOwnerGate.current
@@ -1090,7 +1076,53 @@
         )
     }
 
-    SettingsGroup(stringResource(Res.string.settings_language)) {
+    if (iconOptions != null) {
+        SettingsGroup(stringResource(Res.string.settings_app_icon)) {
+            add {
+                LauncherIconPicker(
+                    options = iconOptions,
+                    labels = iconLabels,
+                    selected = prefs.launcherIcon,
+                    onSelect = { choice -> viewModel.update { it.copy(launcherIcon = choice) } }
+                )
+            }
+        }
+    }
+    SettingsGroup(stringResource(Res.string.settings_theme_color)) {
+        add {
+            ThemeColorPicker(
+                colors = themeColors,
+                labels = colorLabels,
+                selected = themeColor,
+                style = prefs.themeStyle,
+                onSelect = { choice -> viewModel.update { it.copy(themeColor = choice) } }
+            )
+        }
+        add {
+            SettingsClickRow(
+                title = stringResource(Res.string.settings_color_style),
+                subtitle = if (themeColor == ThemeColor.AUTO) {
+                    stringResource(Res.string.settings_color_style_system)
+                } else {
+                    styleLabels.first { it.first == prefs.themeStyle }.second
+                },
+                enabled = themeColor != ThemeColor.AUTO,
+                onClick = { showStyleDialog = true }
+            )
+        }
+    }
+    SettingsGroup(stringResource(Res.string.settings_group_style)) {
+        add {
+            SettingsClickRow(
+                title = stringResource(Res.string.settings_theme),
+                subtitle = when (prefs.theme) {
+                    AppTheme.LIGHT -> stringResource(Res.string.theme_light)
+                    AppTheme.DARK -> stringResource(Res.string.theme_dark)
+                    AppTheme.SYSTEM -> stringResource(Res.string.theme_system)
+                },
+                onClick = { showThemeDialog = true }
+            )
+        }
         add {
             SettingsClickRow(
                 title = stringResource(Res.string.settings_language),
@@ -1107,63 +1139,6 @@
                 onClick = { showLanguageDialog = true }
             )
         }
-    }
-    if (iconOptions != null) {
-        SettingsGroup(stringResource(Res.string.settings_app_icon)) {
-            add {
-                LauncherIconPicker(
-                    options = iconOptions,
-                    labels = iconLabels,
-                    selected = prefs.launcherIcon,
-                    onSelect = { choice -> viewModel.update { it.copy(launcherIcon = choice) } }
-                )
-            }
-        }
-    }
-    SettingsGroup(stringResource(Res.string.settings_theme_color)) {
-        add {
-            ThemeColorPicker(
-                colors = themeColors,
-                labels = colorLabels,
-                selected = themeColor,
-                style = if (themeColor == ThemeColor.AUTO) ThemeStyle.VIBRANT else prefs.themeStyle,
-                onSelect = { choice -> viewModel.update { it.copy(themeColor = choice) } }
-            )
-        }
-        add {
-            SettingsClickRow(
-                title = stringResource(Res.string.settings_color_style),
-                subtitle = if (themeColor == ThemeColor.AUTO) {
-                    stringResource(Res.string.settings_color_style_system)
-                } else {
-                    styleLabels.first { it.first == prefs.themeStyle }.second
-                },
-                enabled = themeColor != ThemeColor.AUTO,
-                onClick = { showStyleDialog = true }
-            )
-        }
-    }
-    SettingsGroup(stringResource(Res.string.settings_group_style)) {
-        add {
-            SettingsClickRow(
-                title = stringResource(Res.string.settings_theme),
-                subtitle = when (prefs.theme) {
-                    AppTheme.LIGHT -> stringResource(Res.string.theme_light)
-                    AppTheme.DARK -> stringResource(Res.string.theme_dark)
-                    AppTheme.SYSTEM -> stringResource(Res.string.theme_system)
-                },
-                onClick = { showThemeDialog = true }
-            )
-        }
-        add {
-            SettingsSwitchRow(
-                title = stringResource(Res.string.settings_pure_black),
-                subtitle = stringResource(Res.string.settings_pure_black_summary),
-                checked = prefs.pureBlack,
-                enabled = prefs.theme != AppTheme.LIGHT,
-                onChange = { value -> viewModel.update { it.copy(pureBlack = value) } }
-            )
-        }
         add(visible = liquidGlassSupported) {
             SettingsSwitchRow(
                 title = stringResource(Res.string.settings_liquid_glass),
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/settings/SettingsViewModel.kt
@@ -136,8 +136,10 @@
             ) {
                 transferScheduler.rekick(current.allowMeteredTransfers)
             }
-            if (current.updateCheckEnabled != previous.updateCheckEnabled) {
-                maintenanceScheduler.scheduleUpdateCheck(current.updateCheckEnabled)
+            val currentUpdates = current.inAppUpdatesEnabled && current.updateCheckEnabled
+            val previousUpdates = previous.inAppUpdatesEnabled && previous.updateCheckEnabled
+            if (currentUpdates != previousUpdates) {
+                maintenanceScheduler.scheduleUpdateCheck(currentUpdates)
             }
             backupRepository.syncActiveSessionWithSelection()
             rescheduleWork()
@@ -162,7 +164,7 @@
             wifiOnly = prefs.backupWifiOnly,
             chargingOnly = prefs.backupChargingOnly,
             instantBackup = prefs.instantBackupEnabled,
-            updateChecks = prefs.updateCheckEnabled
+            updateChecks = prefs.inAppUpdatesEnabled && prefs.updateCheckEnabled
         )
     }
 
@@ -235,7 +237,8 @@
                     settingsRepository.update {
                         it.copy(
                             keyBackupCreated = true,
-                            encryptFiles = if (enableEncryption) true else it.encryptFiles
+                            encryptFiles = if (enableEncryption) true else it.encryptFiles,
+                            encryptThumbnails = if (enableEncryption) true else it.encryptThumbnails
                         )
                     }
                     _messages.tryEmit(UiText.Resource(Res.string.message_key_backup_saved))
@@ -248,7 +251,7 @@
 
     /** Only callable once a key backup exists. */
     fun enableEncryption() {
-        update { it.copy(encryptFiles = true) }
+        update { it.copy(encryptFiles = true, encryptThumbnails = true) }
     }
 
     fun disableEncryption() {
@@ -276,7 +279,13 @@
             when (result) {
                 is AppResult.Success -> {
                     if (result.value) {
-                        settingsRepository.update { it.copy(keyBackupCreated = true) }
+                        settingsRepository.update {
+                            it.copy(
+                                keyBackupCreated = true,
+                                encryptFiles = true,
+                                encryptThumbnails = true
+                            )
+                        }
                         _messages.tryEmit(UiText.Resource(Res.string.message_key_restored))
                         syncRepository.fullResync()
                     } else {
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/theme/Theme.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/theme/Theme.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/theme/Theme.kt
@@ -14,17 +14,15 @@
     darkTheme: Boolean = systemDarkTheme(),
     themeColor: ThemeColor? = null,
     themeStyle: ThemeStyle = ThemeStyle.VIBRANT,
-    pureBlack: Boolean = false,
     content: @Composable () -> Unit
 ) {
     val useSystem = themeColor == null || themeColor == ThemeColor.AUTO
-    val baseScheme = (if (useSystem) platformColorScheme(darkTheme) else null)
+    val colorScheme = (if (useSystem) platformColorScheme(darkTheme) else null)
         ?: rememberDynamicColorScheme(
             seedColor = (themeColor ?: ThemeColor.BLUE).seedColor,
             isDark = darkTheme,
             style = themeStyle.paletteStyle
         )
-    val colorScheme = if (darkTheme && pureBlack) baseScheme.toPureBlack() else baseScheme
 
     PlatformThemeSideEffects(darkTheme)
 
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransferThumbnail.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransferThumbnail.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransferThumbnail.kt
@@ -19,7 +19,6 @@
 import coil3.compose.AsyncImage
 import com.drdisagree.teledrive.core.files.MimeTypes
 import com.drdisagree.teledrive.core.media.ThumbnailModel
-import com.drdisagree.teledrive.core.media.ThumbnailSupport
 import com.drdisagree.teledrive.domain.model.FileCategory
 import com.drdisagree.teledrive.domain.model.TransferTask
 import com.drdisagree.teledrive.presentation.components.iconFor
@@ -34,7 +33,7 @@
         FileCategory.fromMimeType(MimeTypes.fromFileName(transfer.displayName))
     }
     val canHaveThumbnail = transfer.fileId != null &&
-            ThumbnailSupport.supports(transfer.displayName, MimeTypes.fromFileName(transfer.displayName))
+            (category == FileCategory.IMAGE || category == FileCategory.VIDEO || MimeTypes.isApk(MimeTypes.fromFileName(transfer.displayName), transfer.displayName))
     var failed by remember(transfer.fileId) { mutableStateOf(false) }
 
     Box(
@@ -55,7 +54,7 @@
             )
         } else {
             Icon(
-                imageVector = iconFor(transfer.displayName),
+                imageVector = iconFor(category),
                 contentDescription = null,
                 modifier = Modifier.size(22.dp),
                 tint = MaterialTheme.colorScheme.onSurfaceVariant
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersScreen.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersScreen.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersScreen.kt
@@ -1,5 +1,7 @@
 package com.drdisagree.teledrive.presentation.transfers
 
+import androidx.compose.foundation.ExperimentalFoundationApi
+import androidx.compose.foundation.combinedClickable
 import com.drdisagree.teledrive.presentation.components.glass.GlassDropdownMenu
 import androidx.compose.foundation.focusable
 import androidx.compose.foundation.indication
@@ -22,6 +24,7 @@
 import androidx.compose.material.icons.Icons
 import androidx.compose.material.icons.automirrored.filled.ArrowBack
 import androidx.compose.material.icons.filled.Cancel
+import androidx.compose.material.icons.filled.DeleteOutline
 import androidx.compose.material.icons.filled.MoreVert
 import androidx.compose.material.icons.filled.Pause
 import androidx.compose.material.icons.filled.PlayArrow
@@ -75,6 +78,7 @@
 import com.drdisagree.teledrive.resources.Res
 import com.drdisagree.teledrive.resources.common_actions
 import com.drdisagree.teledrive.resources.common_back
+import com.drdisagree.teledrive.resources.common_move_trash
 import com.drdisagree.teledrive.resources.common_cancel
 import com.drdisagree.teledrive.resources.common_clear
 import com.drdisagree.teledrive.resources.common_dismiss
@@ -283,6 +287,7 @@
                         primaryLabel = stringResource(Res.string.common_pause),
                         onPrimary = { viewModel.pause(transfer.id) },
                         onCancel = { viewModel.cancel(transfer.id) },
+                        onTrashFile = transfer.fileId?.let { { viewModel.deleteTaskFile(transfer) } },
                         actionsFocusable = actionsFocusable(transfer),
                         modifier = itemModifier(transfer)
                     )
@@ -294,6 +299,7 @@
                         primaryLabel = stringResource(Res.string.common_resume),
                         onPrimary = { viewModel.resume(transfer.id) },
                         onCancel = { viewModel.cancel(transfer.id) },
+                        onTrashFile = transfer.fileId?.let { { viewModel.deleteTaskFile(transfer) } },
                         actionsFocusable = actionsFocusable(transfer),
                         modifier = itemModifier(transfer)
                     )
@@ -305,12 +311,19 @@
                         primaryLabel = stringResource(Res.string.common_retry),
                         onPrimary = { viewModel.retry(transfer.id) },
                         onCancel = { viewModel.cancel(transfer.id) },
+                        onTrashFile = transfer.fileId?.let { { viewModel.deleteTaskFile(transfer) } },
                         actionsFocusable = actionsFocusable(transfer),
                         modifier = itemModifier(transfer)
                     )
                 }
                 section("finished", finishedTitle, state.completed, state.completedTotal) { transfer ->
-                    TransferRow(transfer = transfer, modifier = itemModifier(transfer))
+                    TransferRow(
+                        transfer = transfer,
+                        onCancel = { viewModel.cancel(transfer.id) },
+                        onTrashFile = transfer.fileId?.let { { viewModel.deleteTaskFile(transfer) } },
+                        actionsFocusable = actionsFocusable(transfer),
+                        modifier = itemModifier(transfer)
+                    )
                 }
             }
             VerticalScrollbar(listState, PaddingValues(top = padding.calculateTopPadding(), bottom = padding.calculateBottomPadding()))
@@ -385,6 +398,7 @@
     return "$speed · $eta"
 }
 
+@OptIn(ExperimentalFoundationApi::class)
 @Composable
 private fun TransferRow(
     transfer: TransferTask,
@@ -392,19 +406,68 @@
     primaryLabel: String? = null,
     onPrimary: (() -> Unit)? = null,
     onCancel: (() -> Unit)? = null,
+    onTrashFile: (() -> Unit)? = null,
     actionsFocusable: Boolean = true,
     modifier: Modifier = Modifier
 ) {
     val interactionSource = remember { MutableInteractionSource() }
     val actions = Modifier.focusProperties { canFocus = actionsFocusable }
+    var menuOpen by remember { mutableStateOf(false) }
     Card(
         shape = MaterialTheme.shapes.large,
         modifier = modifier
             .semantics(mergeDescendants = true) {}
             .clip(MaterialTheme.shapes.large)
-            .indication(interactionSource, ripple())
+            .combinedClickable(
+                onClick = {},
+                onLongClick = { menuOpen = true },
+                interactionSource = interactionSource,
+                indication = ripple()
+            )
             .focusable(interactionSource = interactionSource)
     ) {
+        GlassDropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
+            if (primaryIcon != null && primaryLabel != null && onPrimary != null) {
+                DropdownMenuItem(
+                    text = { Text(primaryLabel) },
+                    leadingIcon = { Icon(primaryIcon, null) },
+                    onClick = {
+                        menuOpen = false
+                        onPrimary()
+                    }
+                )
+            }
+            if (onCancel != null) {
+                DropdownMenuItem(
+                    text = {
+                        Text(
+                            stringResource(
+                                if (transfer.state.isTerminal) {
+                                    Res.string.common_dismiss
+                                } else {
+                                    Res.string.common_cancel
+                                }
+                            )
+                        )
+                    },
+                    leadingIcon = { Icon(Icons.Filled.Cancel, null) },
+                    onClick = {
+                        menuOpen = false
+                        onCancel()
+                    }
+                )
+            }
+            if (onTrashFile != null) {
+                DropdownMenuItem(
+                    text = { Text(stringResource(Res.string.common_move_trash)) },
+                    leadingIcon = { Icon(Icons.Filled.DeleteOutline, null) },
+                    onClick = {
+                        menuOpen = false
+                        onTrashFile()
+                    }
+                )
+            }
+        }
         Column(modifier = Modifier.padding(14.dp)) {
             Row(verticalAlignment = Alignment.CenterVertically) {
                 TransferThumbnail(transfer = transfer)
@@ -443,6 +506,12 @@
                         overflow = TextOverflow.Ellipsis
                     )
                 }
+                IconButton(onClick = { menuOpen = true }, modifier = actions) {
+                    Icon(
+                        imageVector = Icons.Filled.MoreVert,
+                        contentDescription = stringResource(Res.string.common_actions)
+                    )
+                }
                 if (primaryIcon != null && onPrimary != null) {
                     IconButton(onClick = onPrimary, modifier = actions) {
                         Icon(primaryIcon, contentDescription = primaryLabel)
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/transfers/TransfersViewModel.kt
@@ -5,6 +5,7 @@
 import com.drdisagree.teledrive.domain.model.TransferSection
 import com.drdisagree.teledrive.domain.model.TransferTask
 import com.drdisagree.teledrive.domain.repository.TransferRepository
+import com.drdisagree.teledrive.domain.repository.TrashRepository
 import kotlinx.coroutines.flow.SharingStarted
 import kotlinx.coroutines.flow.StateFlow
 import kotlinx.coroutines.flow.combine
@@ -12,7 +13,8 @@
 import kotlinx.coroutines.launch
 
 class TransfersViewModel(
-    private val transferRepository: TransferRepository
+    private val transferRepository: TransferRepository,
+    private val trashRepository: TrashRepository
 ) : ViewModel() {
 
     private val rows = combine(
@@ -70,6 +72,13 @@
 
     fun clearFinished() = launch { transferRepository.clearFinished() }
 
+    /** Long-press delete: the file goes to trash, its transfer row is dropped. */
+    fun deleteTaskFile(task: TransferTask) = launch {
+        val fileId = task.fileId ?: return@launch
+        transferRepository.cancel(task.id)
+        trashRepository.moveFilesToTrash(listOf(fileId))
+    }
+
     private fun launch(block: suspend () -> Unit) {
         viewModelScope.launch { block() }
     }
```

</details>

<details><summary><code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/trash/TrashViewModel.kt</code> diff</summary>

```diff
--- fork/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/trash/TrashViewModel.kt
+++ zip/ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/trash/TrashViewModel.kt
@@ -15,6 +15,8 @@
 import com.drdisagree.teledrive.domain.model.TrashItem
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import com.drdisagree.teledrive.domain.repository.TrashRepository
+import com.drdisagree.teledrive.domain.repository.FileRepository
+import com.drdisagree.teledrive.domain.repository.IgnoreRepository
 import com.drdisagree.teledrive.presentation.common.UiText
 import com.drdisagree.teledrive.presentation.common.toUiText
 import kotlinx.coroutines.NonCancellable
@@ -32,7 +34,9 @@
 
 class TrashViewModel(
     private val trashRepository: TrashRepository,
-    private val settingsRepository: SettingsRepository
+    private val settingsRepository: SettingsRepository,
+    private val fileRepository: FileRepository,
+    private val ignoreRepository: IgnoreRepository
 ) : ViewModel() {
 
     private val selection = MutableStateFlow<Set<String>>(emptySet())
@@ -175,10 +179,19 @@
             working.value = UiText.PluralResource(Res.plurals.trash_restoring_items, total, total)
             var failed = 0
             withContext(NonCancellable) {
+                // Copies removed by the duplicate cleanup were ignored by exact path; restoring
+                // one means the user wants it back, so it backs up again.
+                val restoredPaths = if (fileIds.isEmpty()) emptyList() else runCatching {
+                    fileRepository.getFiles(fileIds).mapNotNull { it.localPath }
+                }.getOrDefault(emptyList())
                 if (fileIds.isNotEmpty() &&
                     trashRepository.restoreFiles(fileIds) is AppResult.Failure
                 ) {
                     failed += fileIds.size
+                } else {
+                    restoredPaths.forEach { path ->
+                        runCatching { ignoreRepository.removePathOnly(path) }
+                    }
                 }
                 folderIds.forEach { folderId ->
                     if (trashRepository.restoreFolder(folderId) is AppResult.Failure) failed++
```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/common/UserNotices.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.common

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class UserNotices {

    private val _messages = MutableSharedFlow<UiText>(extraBufferCapacity = 4)
    val messages: SharedFlow<UiText> = _messages.asSharedFlow()

    fun post(message: UiText) {
        _messages.tryEmit(message)
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/KeepHorizontalScroll.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.Velocity

@Composable
fun Modifier.keepHorizontalScroll(): Modifier {
    val connection = remember {
        object : NestedScrollConnection {
            var scrolled = false

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                if (consumed.x != 0f) scrolled = true
                return if (scrolled) Offset(available.x, 0f) else Offset.Zero
            }

            override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
                val kept = if (scrolled) Velocity(available.x, 0f) else Velocity.Zero
                scrolled = false
                return kept
            }
        }
    }
    return nestedScroll(connection)
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/BlockCollector.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

internal class BlockCollector {

    private val blocks = mutableListOf<DocBlock>()
    private var imageBytes = 0L

    var truncated = false
        private set

    val isFull: Boolean
        get() = blocks.size >= DocumentLimits.MAX_BLOCKS

    fun add(block: DocBlock) {
        if (isFull) {
            truncated = true
            return
        }
        when (block) {
            is DocBlock.Paragraph -> if (block.runs.all { it.text.isBlank() } && block.listMarker == null) return
            is DocBlock.Heading -> if (block.runs.all { it.text.isBlank() }) return
            is DocBlock.Image -> {
                if (imageBytes + block.bytes.size > DocumentLimits.MAX_IMAGE_TOTAL_BYTES) return
                imageBytes += block.bytes.size
            }
            else -> Unit
        }
        blocks += block
    }

    fun markTruncated() {
        truncated = true
    }

    fun build(): DocumentContent = DocumentContent(blocks.toList(), truncated)
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocBlock.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

sealed interface DocBlock {

    data class Heading(val level: Int, val runs: List<TextRun>) : DocBlock

    data class Paragraph(
        val runs: List<TextRun>,
        val listMarker: String? = null,
        val indent: Int = 0,
        val quote: Boolean = false,
        val preformatted: Boolean = false
    ) : DocBlock

    data class Table(val rows: List<List<List<TextRun>>>) : DocBlock

    class Image(val bytes: ByteArray) : DocBlock

    data class SlideHeader(val number: Int) : DocBlock

    data object Divider : DocBlock
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocumentContent.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

data class DocumentContent(
    val blocks: List<DocBlock>,
    val truncated: Boolean = false
)

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocumentFormat.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

enum class DocumentFormat(vararg val extensions: String) {
    DOCX("docx", "docm", "dotx", "dotm"),
    ODT("odt", "ott"),
    PPTX("pptx", "pptm", "ppsx", "ppsm", "potx"),
    ODP("odp", "otp"),
    XLSX("xlsx", "xlsm", "xltx", "xltm"),
    ODS("ods", "ots"),
    CSV("csv"),
    TSV("tsv", "tab"),
    EPUB("epub"),
    RTF("rtf");

    companion object {
        fun of(fileName: String): DocumentFormat? {
            val extension = fileName.substringAfterLast('.', "").lowercase()
            if (extension.isEmpty()) return null
            return entries.firstOrNull { extension in it.extensions }
        }
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/DocumentLimits.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

internal object DocumentLimits {
    const val MAX_BLOCKS = 5000
    const val MAX_ROWS = 5000
    const val MAX_COLUMNS = 200
    const val MAX_CELL_CHARS = 2000
    const val MAX_PART_BYTES = 48L * 1024 * 1024
    const val MAX_IMAGE_BYTES = 8L * 1024 * 1024
    const val MAX_IMAGE_TOTAL_BYTES = 48L * 1024 * 1024
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/EpubReader.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import java.io.File

internal object EpubReader {

    private data class Item(val path: String, val mediaType: String)

    fun read(file: File): DocumentContent = ZipPackage(file).use { pkg ->
        val opfPath = runCatching { pkg.xml("META-INF/container.xml") }.getOrNull()
            ?.descendants("rootfile")
            ?.firstNotNullOfOrNull { it.attr("full-path") }
            ?: pkg.names.firstOrNull { it.endsWith(".opf", ignoreCase = true) }
            ?: error("Missing package document")
        val opf = pkg.xml(opfPath) ?: error("Missing package document")
        val baseDir = ZipPackage.normalize(opfPath).substringBeforeLast('/', "")

        val manifest = opf.child("manifest")?.children("item").orEmpty().mapNotNull { item ->
            val id = item.attr("id") ?: return@mapNotNull null
            val href = item.attr("href") ?: return@mapNotNull null
            id to Item(ZipPackage.resolve(baseDir, href), item.attr("media-type").orEmpty())
        }.toMap()

        val spine = opf.child("spine")?.children("itemref").orEmpty()
            .mapNotNull { it.attr("idref")?.let(manifest::get) }
            .ifEmpty { manifest.values.toList() }
            .filter(::isDocument)

        val out = BlockCollector()
        opf.child("metadata")?.descendants("title")?.firstOrNull()?.textContent?.trim()
            ?.takeIf { it.isNotEmpty() }
            ?.let { out.add(DocBlock.Heading(1, listOf(TextRun(it)))) }

        spine.forEachIndexed { index, item ->
            if (out.isFull) {
                out.markTruncated()
                return@forEachIndexed
            }
            val bytes = runCatching { pkg.bytes(item.path) }.getOrNull() ?: return@forEachIndexed
            if (index > 0) out.add(DocBlock.Divider)
            runCatching { HtmlBlocks.append(bytes, item.path, pkg, out) }
        }
        out.build()
    }

    private fun isDocument(item: Item): Boolean {
        val type = item.mediaType.lowercase()
        if (type == "application/xhtml+xml" || type == "text/html") return true
        val extension = item.path.substringAfterLast('.', "").lowercase()
        return type.isEmpty() && extension in setOf("xhtml", "html", "htm")
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdpReader.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import java.io.File

internal object OdpReader {

    fun read(file: File): DocumentContent = ZipPackage(file).use { pkg ->
        val content = pkg.xml("content.xml") ?: error("Missing content.xml")
        val stylesRoot = runCatching { pkg.xml("styles.xml") }.getOrNull()
        val styles = OdfStyles(listOfNotNull(stylesRoot, content))
        val presentation = content.child("body")?.child("presentation")
            ?: error("Missing presentation body")
        val out = BlockCollector()
        val text = OdfText(pkg, styles, out)
        presentation.children("page").forEachIndexed { index, page ->
            if (out.isFull) {
                out.markTruncated()
                return@forEachIndexed
            }
            out.add(DocBlock.SlideHeader(index + 1))
            runCatching { text.shapes(page) }
        }
        out.build()
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdsReader.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import org.w3c.dom.Element
import java.io.File

internal object OdsReader {

    fun read(file: File): List<SheetContent> = ZipPackage(file).use { pkg ->
        val content = pkg.xml("content.xml") ?: error("Missing content.xml")
        val spreadsheet = content.child("body")?.child("spreadsheet")
            ?: error("Missing spreadsheet body")
        val text = OdfText(pkg, OdfStyles(emptyList()), BlockCollector())
        spreadsheet.children("table").mapIndexedNotNull { index, table ->
            runCatching { sheet(table, index, text) }.getOrNull()
        }
    }

    private fun sheet(table: Element, index: Int, text: OdfText): SheetContent {
        val rows = mutableListOf<List<String>>()
        var truncated = false
        var stopped = false
        var pendingEmptyRows = 0L

        fun cellText(cell: Element): String {
            val value = text.plainText(cell).ifEmpty {
                cell.attr("value")
                    ?: cell.attr("date-value")
                    ?: cell.attr("time-value")
                    ?: cell.attr("boolean-value")
                    ?: cell.attr("string-value")
                    ?: ""
            }
            if (value.length > DocumentLimits.MAX_CELL_CHARS) {
                truncated = true
                return value.take(DocumentLimits.MAX_CELL_CHARS)
            }
            return value
        }

        fun row(row: Element) {
            val cells = mutableListOf<String>()
            var pendingEmptyCells = 0L
            for (cell in row.children()) {
                if (cell.tag != "table-cell" && cell.tag != "covered-table-cell") continue
                val repeat = (cell.attr("number-columns-repeated")?.toLongOrNull() ?: 1L).coerceAtLeast(1L)
                val value = cellText(cell)
                if (value.isEmpty()) {
                    pendingEmptyCells += repeat
                    continue
                }
                val room = DocumentLimits.MAX_COLUMNS - cells.size
                if (pendingEmptyCells >= room) {
                    truncated = true
                    break
                }
                repeat(pendingEmptyCells.toInt()) { cells += "" }
                pendingEmptyCells = 0
                val left = DocumentLimits.MAX_COLUMNS - cells.size
                if (repeat > left) truncated = true
                repeat(minOf(repeat, left.toLong()).toInt()) { cells += value }
                if (cells.size >= DocumentLimits.MAX_COLUMNS) break
            }
            val repeatRows = (row.attr("number-rows-repeated")?.toLongOrNull() ?: 1L).coerceAtLeast(1L)
            if (cells.isEmpty()) {
                pendingEmptyRows += repeatRows
                return
            }
            val room = DocumentLimits.MAX_ROWS - rows.size
            if (pendingEmptyRows >= room) {
                truncated = true
                stopped = true
                return
            }
            repeat(pendingEmptyRows.toInt()) { rows.add(emptyList()) }
            pendingEmptyRows = 0
            val left = DocumentLimits.MAX_ROWS - rows.size
            if (repeatRows > left) {
                truncated = true
                stopped = true
            }
            repeat(minOf(repeatRows, left.toLong()).toInt()) { rows += cells.toList() }
        }

        fun walk(container: Element) {
            for (child in container.children()) {
                if (stopped) return
                when (child.tag) {
                    "table-row" -> runCatching { row(child) }
                    "table-header-rows", "table-rows", "table-row-group" -> walk(child)
                }
            }
        }

        walk(table)
        return SheetContent(
            name = table.attr("name") ?: "Sheet ${index + 1}",
            rows = rows,
            truncated = truncated
        )
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/OdtReader.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import java.io.File

internal object OdtReader {

    fun read(file: File): DocumentContent = ZipPackage(file).use { pkg ->
        val content = pkg.xml("content.xml") ?: error("Missing content.xml")
        val stylesRoot = runCatching { pkg.xml("styles.xml") }.getOrNull()
        val styles = OdfStyles(listOfNotNull(stylesRoot, content))
        val body = content.child("body")?.child("text") ?: error("Missing text body")
        val out = BlockCollector()
        OdfText(pkg, styles, out).blocks(body)
        out.build()
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/SheetContent.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

data class SheetContent(
    val name: String,
    val rows: List<List<String>>,
    val truncated: Boolean = false
)

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/TextRun.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

data class TextRun(
    val text: String,
    val bold: Boolean = false,
    val italic: Boolean = false,
    val underline: Boolean = false,
    val strike: Boolean = false,
    val monospace: Boolean = false,
    val url: String? = null
)

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/XmlDom.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import org.w3c.dom.Element
import org.xml.sax.InputSource
import java.io.ByteArrayInputStream
import java.io.StringReader
import javax.xml.parsers.DocumentBuilderFactory

internal object XmlDom {

    private val features = listOf(
        "http://xml.org/sax/features/external-general-entities" to false,
        "http://xml.org/sax/features/external-parameter-entities" to false,
        "http://apache.org/xml/features/nonvalidating/load-external-dtd" to false
    )

    fun parse(bytes: ByteArray): Element {
        val factory = DocumentBuilderFactory.newInstance().apply {
            isNamespaceAware = true
            isValidating = false
            runCatching { isExpandEntityReferences = false }
        }
        features.forEach { (name, value) -> runCatching { factory.setFeature(name, value) } }
        val builder = factory.newDocumentBuilder()
        builder.setEntityResolver { _, _ -> InputSource(StringReader("")) }
        return builder.parse(ByteArrayInputStream(bytes)).documentElement
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/XmlElements.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import org.w3c.dom.Element
import org.w3c.dom.Node

internal val Element.tag: String
    get() = localName ?: nodeName.substringAfter(':')

internal fun Element.children(): List<Element> {
    val nodes = childNodes
    return (0 until nodes.length).mapNotNull { nodes.item(it) as? Element }
}

internal fun Element.children(tag: String): List<Element> = children().filter { it.tag == tag }

internal fun Element.child(tag: String): Element? = children().firstOrNull { it.tag == tag }

internal fun Element.descendants(tag: String): List<Element> {
    val found = mutableListOf<Element>()
    fun walk(node: Element) {
        node.children().forEach { child ->
            if (child.tag == tag) found += child
            walk(child)
        }
    }
    walk(this)
    return found
}

internal fun Element.attr(name: String): String? {
    val attributes = attributes
    for (index in 0 until attributes.length) {
        val attribute = attributes.item(index)
        val local = attribute.localName ?: attribute.nodeName.substringAfter(':')
        if (local == name) return attribute.nodeValue
    }
    return null
}

internal fun Element.attr(namespace: String, name: String): String? =
    getAttributeNodeNS(namespace, name)?.value

internal fun Node.isText(): Boolean =
    nodeType == Node.TEXT_NODE || nodeType == Node.CDATA_SECTION_NODE

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/preview/document/ZipPackage.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.preview.document

import org.w3c.dom.Element
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.File
import java.util.zip.ZipFile

internal class ZipPackage(file: File) : Closeable {

    private val zip = ZipFile(file)

    private val entries = zip.entries().asSequence()
        .filterNot { it.isDirectory }
        .associateBy { it.name.trimStart('/') }

    val names: Set<String>
        get() = entries.keys

    fun exists(path: String): Boolean = normalize(path) in entries

    fun bytes(path: String, limit: Long = DocumentLimits.MAX_PART_BYTES): ByteArray? {
        val entry = entries[normalize(path)] ?: return null
        if (entry.size > limit) return null
        zip.getInputStream(entry).use { input ->
            val output = ByteArrayOutputStream()
            val buffer = ByteArray(16 * 1024)
            var total = 0L
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                total += count
                if (total > limit) return null
                output.write(buffer, 0, count)
            }
            return output.toByteArray()
        }
    }

    fun xml(path: String): Element? = bytes(path)?.let(XmlDom::parse)

    fun image(path: String): ByteArray? {
        val extension = path.substringAfterLast('.', "").lowercase()
        if (extension !in IMAGE_EXTENSIONS) return null
        return bytes(path, DocumentLimits.MAX_IMAGE_BYTES)
    }

    fun relationships(part: String): Map<String, Relationship> {
        val normalized = normalize(part)
        val dir = normalized.substringBeforeLast('/', "")
        val name = normalized.substringAfterLast('/')
        val relsPath = if (dir.isEmpty()) "_rels/$name.rels" else "$dir/_rels/$name.rels"
        val root = runCatching { xml(relsPath) }.getOrNull() ?: return emptyMap()
        return root.children("Relationship").mapNotNull { rel ->
            val id = rel.attr("Id") ?: return@mapNotNull null
            val target = rel.attr("Target") ?: return@mapNotNull null
            val external = rel.attr("TargetMode") == "External"
            id to Relationship(
                target = if (external) target else resolve(dir, target),
                type = rel.attr("Type").orEmpty().substringAfterLast('/'),
                external = external
            )
        }.toMap()
    }

    override fun close() {
        zip.close()
    }

    data class Relationship(val target: String, val type: String, val external: Boolean)

    companion object {
        private val IMAGE_EXTENSIONS = setOf("png", "jpg", "jpeg", "gif", "bmp", "webp")

        fun normalize(path: String): String = path.replace('\\', '/').trimStart('/')

        fun resolve(baseDir: String, target: String): String {
            val decoded = runCatching { java.net.URLDecoder.decode(target, "UTF-8") }.getOrDefault(target)
            val clean = decoded.substringBefore('#')
            val start = if (clean.startsWith("/")) emptyList() else baseDir.split('/').filter { it.isNotEmpty() }
            val segments = ArrayDeque(start)
            clean.split('/').forEach { segment ->
                when (segment) {
                    "", "." -> Unit
                    ".." -> segments.removeLastOrNull()
                    else -> segments.addLast(segment)
                }
            }
            return segments.joinToString("/")
        }
    }
}

```

</details>

<details><summary>deleted file content: <code>ui/src/jvmCommonMain/kotlin/com/drdisagree/teledrive/presentation/theme/PureBlack.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.presentation.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

fun ColorScheme.toPureBlack(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = lerp(surfaceContainerLow, Color.Black, 0.6f),
    surfaceContainer = lerp(surfaceContainer, Color.Black, 0.5f),
    surfaceContainerHigh = lerp(surfaceContainerHigh, Color.Black, 0.4f),
    surfaceContainerHighest = lerp(surfaceContainerHighest, Color.Black, 0.3f)
)

```

</details>

---

# 7. desktop


## desktop — only in FORK (4)

- `D` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/BoundedTelegramByteSource.kt** (-88 lines)
- `D` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/player/VlcFrameGrabber.kt** (-148 lines)
- `D` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPdfDocument.kt** (-61 lines)
- `D` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPdfPreview.kt** (-171 lines)

## desktop — modified (8)

- `M` **desktop/build.gradle.kts** (+0 / -1)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/Main.kt** (+1 / -1)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/di/DesktopModules.kt** (+5 / -1)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/files/DesktopDownloadWriter.kt** (+9 / -31)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/DesktopThumbnailStore.kt** (+23 / -150)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/MediaStreamServer.kt** (+2 / -6)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/player/DesktopMediaPlayer.kt** (+0 / -3)
- `M` **desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPreviewScreen.kt** (+6 / -26)

<details><summary><code>desktop/build.gradle.kts</code> diff</summary>

```diff
--- fork/desktop/build.gradle.kts
+++ zip/desktop/build.gradle.kts
@@ -58,7 +58,6 @@
     implementation(libs.jna.platform)
     implementation(libs.vlcj)
     implementation(libs.metadata.extractor)
-    implementation(libs.pdfbox)
     testImplementation(libs.junit)
     testImplementation(libs.koin.test)
 }
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/Main.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/Main.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/Main.kt
@@ -121,7 +121,7 @@
             wifiOnly = prefs.backupWifiOnly,
             chargingOnly = prefs.backupChargingOnly,
             instantBackup = prefs.instantBackupEnabled,
-            updateChecks = prefs.updateCheckEnabled
+            updateChecks = prefs.inAppUpdatesEnabled && prefs.updateCheckEnabled
         )
     }
     val autoStart = getKoin().get<DesktopAutoStart>()
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/di/DesktopModules.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/di/DesktopModules.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/di/DesktopModules.kt
@@ -56,6 +56,8 @@
 import com.drdisagree.teledrive.data.local.database.MIGRATION_16_17
 import com.drdisagree.teledrive.data.local.database.MIGRATION_17_18
 import com.drdisagree.teledrive.data.local.database.MIGRATION_18_19
+import com.drdisagree.teledrive.data.local.database.MIGRATION_19_20
+import com.drdisagree.teledrive.data.local.database.MIGRATION_20_21
 import com.drdisagree.teledrive.data.local.database.MIGRATION_1_2
 import com.drdisagree.teledrive.data.local.database.MIGRATION_2_3
 import com.drdisagree.teledrive.data.local.database.MIGRATION_3_4
@@ -202,7 +204,9 @@
                 MIGRATION_15_16,
                 MIGRATION_16_17,
                 MIGRATION_17_18,
-                MIGRATION_18_19
+                MIGRATION_18_19,
+                MIGRATION_19_20,
+                MIGRATION_20_21
             )
             .setDriver(BundledSQLiteDriver())
             .setQueryCoroutineContext(Dispatchers.IO)
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/files/DesktopDownloadWriter.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/files/DesktopDownloadWriter.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/files/DesktopDownloadWriter.kt
@@ -1,7 +1,6 @@
 package com.drdisagree.teledrive.desktop.files
 
 import com.drdisagree.teledrive.core.files.DownloadWriter
-import com.drdisagree.teledrive.core.files.FileCopyFinder
 import com.drdisagree.teledrive.core.files.FileNameUtils
 import com.drdisagree.teledrive.core.files.FilePartialDownload
 import com.drdisagree.teledrive.core.files.PartialDownload
@@ -20,23 +19,16 @@
         mimeType: String,
         folderPath: String?,
         body: (OutputStream) -> Unit
-    ): String? {
-        val destination = runCatching {
-            val target = directoryFor(folderPath)
-            target.mkdirs()
-            val unique = FileNameUtils.uniqueName(FileNameUtils.sanitize(fileName)) { candidate ->
-                File(target, candidate).exists()
-            }
-            File(target, unique)
-        }.getOrNull() ?: return null
-        return runCatching {
-            destination.outputStream().use(body)
-            destination.absolutePath
-        }.getOrElse {
-            destination.delete()
-            null
+    ): String? = runCatching {
+        val target = directoryFor(folderPath)
+        target.mkdirs()
+        val unique = FileNameUtils.uniqueName(FileNameUtils.sanitize(fileName)) { candidate ->
+            File(target, candidate).exists()
         }
-    }
+        val destination = File(target, unique)
+        destination.outputStream().use(body)
+        destination.absolutePath
+    }.getOrNull()
 
     override fun openPartial(
         fileName: String,
@@ -51,20 +43,6 @@
         val target = directoryFor(folderPath)
         target.mkdirs()
         target.usableSpace.takeIf { it > 0 }
-    }.getOrNull()
-
-    override fun findCopy(
-        fileName: String,
-        folderPath: String?,
-        sizeBytes: Long,
-        contentHash: String
-    ): String? = runCatching {
-        FileCopyFinder.find(
-            directoryFor(folderPath),
-            FileNameUtils.sanitize(fileName),
-            sizeBytes,
-            contentHash
-        )
     }.getOrNull()
 
     private fun directoryFor(folderPath: String?): File {
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/DesktopThumbnailStore.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/DesktopThumbnailStore.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/DesktopThumbnailStore.kt
@@ -1,6 +1,5 @@
 package com.drdisagree.teledrive.desktop.media
 
-import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.core.crypto.CryptoKeys
 import com.drdisagree.teledrive.core.crypto.StreamCrypto
 import com.drdisagree.teledrive.core.crypto.WrappedKeyRepository
@@ -15,8 +14,6 @@
 import com.drdisagree.teledrive.data.local.dao.ThumbnailDao
 import com.drdisagree.teledrive.data.local.entity.FileEntity
 import com.drdisagree.teledrive.data.local.entity.ThumbnailEntity
-import com.drdisagree.teledrive.desktop.media.player.VlcFrameGrabber
-import com.drdisagree.teledrive.desktop.media.player.VlcPlayback
 import com.drdisagree.teledrive.domain.repository.SettingsRepository
 import java.awt.Color
 import java.awt.Image
@@ -24,21 +21,11 @@
 import java.io.ByteArrayInputStream
 import java.io.ByteArrayOutputStream
 import java.io.File
-import java.util.concurrent.ConcurrentHashMap
 import javax.imageio.ImageIO
 import com.drdisagree.teledrive.core.media.ApkIconExtractor
-import com.drdisagree.teledrive.core.media.AudioArtwork
-import com.drdisagree.teledrive.core.media.EmbeddedPreview
-import com.drdisagree.teledrive.core.media.ThumbnailSupport
-import org.apache.pdfbox.Loader
-import org.apache.pdfbox.rendering.ImageType
-import org.apache.pdfbox.rendering.PDFRenderer
-import kotlinx.coroutines.Dispatchers
-import kotlinx.coroutines.NonCancellable
 import kotlinx.coroutines.flow.first
 import kotlinx.coroutines.sync.Semaphore
 import kotlinx.coroutines.sync.withPermit
-import kotlinx.coroutines.withContext
 
 /**
  * Cache files are sealed when thumbnail encryption is on; non-images fall back to the thumbnail
@@ -55,46 +42,26 @@
 ) : ThumbnailStore {
 
     private val generationSemaphore = Semaphore(3)
-    private val videoSemaphore = Semaphore(2)
-    private val streamSemaphore = Semaphore(1)
-    private val streamServer = MediaStreamServer(responseLimit = STREAM_RESPONSE_BYTES)
-    private val streamFailures = ConcurrentHashMap.newKeySet<String>()
 
     override suspend fun thumbnailBytes(fileId: String): ByteArray? {
         if (!settingsRepository.preferences.first().linkPreviews && isNote(fileId)) {
             thumbnailDao.delete(fileId)
             return null
         }
-        cachedBytes(fileId)?.let { return it }
-        val isVideo = fileDao.byId(fileId)?.let { MimeTypes.isVideo(it.mimeType) } == true
-        val semaphore = if (isVideo) videoSemaphore else generationSemaphore
-        return semaphore.withPermit { generate(fileId) }
-            ?: streamVideoThumbnail(fileId)
-    }
-
-    private suspend fun cachedBytes(fileId: String): ByteArray? {
-        val cached = thumbnailDao.byFileId(fileId) ?: return null
-        val file = File(cached.path)
-        if (!file.exists()) {
+        thumbnailDao.byFileId(fileId)?.let { cached ->
+            val file = File(cached.path)
+            if (file.exists()) {
+                thumbnailDao.touch(fileId, System.currentTimeMillis())
+                val raw = file.readBytes()
+                return if (cached.encrypted) {
+                    runCatching {
+                        streamCrypto.decryptBytes(thumbnailKey(), raw)
+                    }.getOrNull()
+                } else raw
+            }
             thumbnailDao.delete(fileId)
-            return null
-        }
-        thumbnailDao.touch(fileId, System.currentTimeMillis())
-        val raw = file.readBytes()
-        return if (cached.encrypted) {
-            runCatching { streamCrypto.decryptBytes(thumbnailKey(), raw) }.getOrNull()
-        } else raw
-    }
-
-    override suspend fun telegramThumbnailFile(fileId: String): File? {
-        val bytes = thumbnailBytes(fileId) ?: return null
-        val jpeg = runCatching { ImageIO.read(ByteArrayInputStream(bytes)) }.getOrNull()
-            ?.let { scaleDown(it, TELEGRAM_EDGE) }
-            ?.let(::toJpeg)
-            ?.takeIf { it.size <= TELEGRAM_MAX_BYTES }
-            ?: return null
-        val dir = File(storagePaths.cacheDir, "upload-thumbs").apply { mkdirs() }
-        return runCatching { File(dir, "$fileId.tg.jpg").apply { writeBytes(jpeg) } }.getOrNull()
+        }
+        return generationSemaphore.withPermit { generate(fileId) }
     }
 
     override suspend fun uploadThumbnailFile(fileId: String): File? {
@@ -118,9 +85,10 @@
             val file = File(path)
             when {
                 !file.exists() -> null
-                MimeTypes.isText(entity.mimeType) -> if (entity.isEncrypted) null else linkThumbnail(file)
-                MimeTypes.isVideo(entity.mimeType) -> decodeVideoThumbnail(file)
-                else -> decodeFileThumbnail(file, entity.mimeType, entity.name)
+                MimeTypes.isText(entity.mimeType) -> linkThumbnail(file)
+                MimeTypes.isImage(entity.mimeType) -> decodeImageThumbnail(file)
+                MimeTypes.isApk(entity.mimeType, file.name) -> decodeApkIcon(file)
+                else -> null
             }
         }
 
@@ -140,9 +108,9 @@
     override suspend fun storeFromDecrypted(fileId: String, plain: File) {
         if (thumbnailDao.byFileId(fileId)?.let { File(it.path).exists() } == true) return
         val entity = fileDao.byId(fileId) ?: return
+        if (!MimeTypes.isImage(entity.mimeType)) return
         generationSemaphore.withPermit {
-            val image = decodeFileThumbnail(plain, entity.mimeType, entity.name)
-                ?: return@withPermit
+            val image = decodeImageThumbnail(plain) ?: return@withPermit
             save(fileId, toJpeg(image))
         }
     }
@@ -190,53 +158,19 @@
         return File(imagePath).takeIf { it.exists() }?.let(::decodeImageThumbnail)
     }
 
-    private fun decodeFileThumbnail(file: File, mimeType: String, fileName: String): BufferedImage? =
-        runCatching {
-            when {
-                MimeTypes.isImage(mimeType) -> decodeImageThumbnail(file)
-                MimeTypes.isApk(mimeType, fileName) -> decodeApkIcon(file)
-                MimeTypes.isPdf(mimeType) -> decodePdfThumbnail(file)
-                MimeTypes.isAudio(mimeType) -> AudioArtwork.extract(file)?.let(::decodeBytesThumbnail)
-                ThumbnailSupport.hasEmbeddedPreview(fileName) ->
-                    EmbeddedPreview.extract(file, fileName)?.let(::decodeBytesThumbnail)
-                else -> null
-            }
-        }.getOrNull()
-
-    private fun decodePdfThumbnail(file: File): BufferedImage? =
-        Loader.loadPDF(file).use { document ->
-            if (document.numberOfPages <= 0) return null
-            val page = document.getPage(0).cropBox
-            val scale = MAX_DIMENSION / maxOf(page.width, page.height, 1f)
-            PDFRenderer(document).renderImage(0, scale, ImageType.RGB)
-        }
-
-    private fun decodeBytesThumbnail(bytes: ByteArray): BufferedImage? =
-        ImageIO.read(ByteArrayInputStream(bytes))?.let(::scaleDown)
-
     private fun decodeApkIcon(file: File): BufferedImage? {
         val bytes = ApkIconExtractor.extractIconBytes(file) ?: return null
         return runCatching { ImageIO.read(ByteArrayInputStream(bytes)) }.getOrNull()
     }
 
-    private suspend fun decodeVideoThumbnail(file: File): BufferedImage? =
-        withContext(Dispatchers.IO) {
-            runCatching { VlcFrameGrabber.grab(file) }.getOrNull()?.let(::scaleDown)
-        }
-
-    private fun decodeImageThumbnail(file: File): BufferedImage? =
-        runCatching { ImageIO.read(file) }.getOrNull()?.let(::scaleDown)
-
-    private fun scaleDown(
-        original: BufferedImage,
-        maxEdge: Int = MAX_DIMENSION
-    ): BufferedImage? = runCatching {
-        if (original.width <= maxEdge && original.height <= maxEdge) {
+    private fun decodeImageThumbnail(file: File): BufferedImage? = runCatching {
+        val original = ImageIO.read(file) ?: return null
+        if (original.width <= MAX_DIMENSION && original.height <= MAX_DIMENSION) {
             return@runCatching original
         }
         val scale = minOf(
-            maxEdge.toDouble() / original.width,
-            maxEdge.toDouble() / original.height
+            MAX_DIMENSION.toDouble() / original.width,
+            MAX_DIMENSION.toDouble() / original.height
         )
         val targetW = (original.width * scale).toInt().coerceAtLeast(1)
         val targetH = (original.height * scale).toInt().coerceAtLeast(1)
@@ -293,73 +227,12 @@
         return runCatching { telegramClient.fetchThumbnail(chatId, messageId) }.getOrNull()
     }
 
-    private suspend fun streamVideoThumbnail(fileId: String): ByteArray? {
-        if (!VlcPlayback.available || fileId in streamFailures) return null
-        val entity = fileDao.byId(fileId) ?: return null
-        val remoteFileId = entity.remoteFileId ?: return null
-        if (!MimeTypes.isVideo(entity.mimeType) || entity.isEncrypted || entity.partCount > 0) {
-            return null
-        }
-        return streamSemaphore.withPermit {
-            cachedBytes(fileId)?.let { return@withPermit it }
-            withContext(Dispatchers.IO + NonCancellable) { grabFromStream(entity, remoteFileId) }
-        }
-    }
-
-    private suspend fun grabFromStream(entity: FileEntity, remoteFileId: String): ByteArray? {
-        val info = runCatching { telegramClient.resolveFile(remoteFileId) }.getOrNull()
-            ?: return null
-        val fileId = info.fileId
-        if (info.isDownloadingActive || telegramClient.isFileClaimed(fileId)) return null
-        val alreadyCached = info.isDownloadingCompleted || info.downloadedPrefixSize > 0
-        val claimsBefore = telegramClient.fileClaimCount(fileId)
-        val interfered = {
-            telegramClient.isFileClaimed(fileId) ||
-                telegramClient.fileClaimCount(fileId) != claimsBefore
-        }
-        val startedAt = System.currentTimeMillis()
-        var source: BoundedTelegramByteSource? = null
-        val image = try {
-            val url = streamServer.serve(entity.name, entity.mimeType) {
-                BoundedTelegramByteSource(
-                    telegramClient,
-                    remoteFileId,
-                    STREAM_BUDGET_BYTES,
-                    interfered
-                ).also { source = it }
-            }
-            runCatching { VlcFrameGrabber.grabStream(url) }.getOrNull()
-        } finally {
-            streamServer.stop()
-            if (!alreadyCached && !interfered()) {
-                runCatching { telegramClient.deleteLocalCopy(remoteFileId) }
-            }
-        }
-        val scaled = image?.let(::scaleDown)
-        SafeLog.d(
-            TAG,
-            "stream thumbnail ${entity.id}: ${if (scaled != null) "ok" else "failed"}, " +
-                "${(source?.requestedBytes ?: 0) / 1024} KiB requested of " +
-                "${entity.sizeBytes / 1024} KiB in ${System.currentTimeMillis() - startedAt} ms"
-        )
-        if (scaled == null) {
-            if (!interfered()) streamFailures += entity.id
-            return null
-        }
-        return save(entity.id, toJpeg(scaled))
-    }
-
     private fun thumbnailKey(): ByteArray =
         wrappedKeyRepository.getOrCreate(CryptoKeys.THUMBNAIL)
 
     private companion object {
         const val LINK_NOTE_LIMIT = 8L * 1024
         const val MAX_DIMENSION = 512
-        const val TELEGRAM_EDGE = 320
-        const val TELEGRAM_MAX_BYTES = 200 * 1024
         const val IMAGE_SCALE_MODE = Image.SCALE_SMOOTH
-        const val TAG = "DesktopThumbnailStore"
-        const val STREAM_RESPONSE_BYTES = 512L * 1024L
-        const val STREAM_BUDGET_BYTES = 16L * 1024L * 1024L
     }
 }
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/MediaStreamServer.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/MediaStreamServer.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/MediaStreamServer.kt
@@ -16,7 +16,7 @@
  * Players probe with parallel connections, so one source is shared and reads serialized; separate
  * sources would fight over TDLib's single ranged download.
  */
-class MediaStreamServer(private val responseLimit: Long? = null) {
+class MediaStreamServer {
 
     private var server: HttpServer? = null
     private var active: ActiveStream? = null
@@ -64,11 +64,7 @@
 
     private fun respond(exchange: HttpExchange, stream: ActiveStream) {
         val size = lockedRead(stream) { stream.source.size() }
-        val requested = parseRange(exchange.requestHeaders.getFirst("Range"), size)
-        val range = if (responseLimit != null && requested != null) {
-            val (from, to) = requested
-            from to minOf(to, from + responseLimit - 1)
-        } else requested
+        val range = parseRange(exchange.requestHeaders.getFirst("Range"), size)
         val start = range?.first ?: 0L
         val end = range?.second ?: (size - 1)
         val length = end - start + 1
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/player/DesktopMediaPlayer.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/player/DesktopMediaPlayer.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/player/DesktopMediaPlayer.kt
@@ -1,6 +1,5 @@
 package com.drdisagree.teledrive.desktop.media.player
 
-import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.presentation.components.glass.GlassDropdownMenu
 import androidx.compose.animation.AnimatedVisibility
 import androidx.compose.animation.fadeIn
@@ -168,7 +167,6 @@
                 }
 
                 override fun error(mediaPlayer: MediaPlayer) {
-                    SafeLog.w(TAG, "VLC playback error")
                     playing = false
                     finished = true
                     buffering = false
@@ -719,7 +717,6 @@
     )
 }
 
-private const val TAG = "DesktopMediaPlayer"
 private const val VOLUME_STEP = 10
 private const val MAX_VOLUME = 200
 private const val CONTROLS_HIDE_DELAY_MS = 3_000L
```

</details>

<details><summary><code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPreviewScreen.kt</code> diff</summary>

```diff
--- fork/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPreviewScreen.kt
+++ zip/desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPreviewScreen.kt
@@ -1,6 +1,5 @@
 package com.drdisagree.teledrive.desktop.ui
 
-import com.drdisagree.teledrive.core.common.SafeLog
 import com.drdisagree.teledrive.presentation.components.glass.GlassDropdownMenu
 import androidx.compose.animation.AnimatedContent
 import androidx.compose.animation.AnimatedVisibility
@@ -115,8 +114,6 @@
 import com.drdisagree.teledrive.presentation.platform.LocalFileRevealer
 import com.drdisagree.teledrive.presentation.platform.LocalUrlOpener
 import com.drdisagree.teledrive.presentation.preview.PreviewContent
-import com.drdisagree.teledrive.presentation.preview.DocumentPreview
-import com.drdisagree.teledrive.presentation.preview.SpreadsheetPreview
 import com.drdisagree.teledrive.presentation.preview.PreviewViewModel
 import com.drdisagree.teledrive.resources.Res
 import com.drdisagree.teledrive.resources.common_actions
@@ -616,10 +613,7 @@
                         contentScale = ContentScale.Fit,
                         onState = { state ->
                             when (state) {
-                                is AsyncImagePainter.State.Error -> {
-                                    SafeLog.w(TAG, "Image decode failed", state.result.throwable)
-                                    undecodable = true
-                                }
+                                is AsyncImagePainter.State.Error -> undecodable = true
                                 is AsyncImagePainter.State.Success ->
                                     imageSize = state.painter.intrinsicSize
 
@@ -649,24 +643,11 @@
                 )
             }
 
-            is PreviewContent.Pdf -> DesktopPdfPreview(path = current.path) {
-                OpenExternallyState(
-                    icon = Icons.Filled.PictureAsPdf,
-                    file = file,
-                    path = current.path,
-                    snackbarHostState = snackbarHostState
-                )
-            }
-
-            is PreviewContent.Document -> DocumentPreview(
-                content = current.content,
-                contentPadding = PaddingValues(24.dp),
-                onOpenUrl = { url -> urlOpener.open(url) }
-            )
-
-            is PreviewContent.Spreadsheet -> SpreadsheetPreview(
-                sheets = current.sheets,
-                contentPadding = PaddingValues(0.dp)
+            is PreviewContent.Pdf -> OpenExternallyState(
+                icon = Icons.Filled.PictureAsPdf,
+                file = file,
+                path = current.path,
+                snackbarHostState = snackbarHostState
             )
 
             is PreviewContent.StreamedMedia -> if (VlcPlayback.available) {
@@ -951,5 +932,4 @@
     Desktop.getDesktop().open(target)
 }.isSuccess
 
-private const val TAG = "DesktopPreview"
 private const val MAX_ZOOM = 6f
```

</details>

<details><summary>deleted file content: <code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/media/BoundedTelegramByteSource.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.desktop.media

import com.drdisagree.teledrive.core.media.MediaByteSource
import com.drdisagree.teledrive.core.telegram.TelegramClient
import com.drdisagree.teledrive.core.telegram.TelegramFileInfo
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull

internal class BoundedTelegramByteSource(
    private val telegramClient: TelegramClient,
    private val remoteFileId: String,
    private val byteBudget: Long = Long.MAX_VALUE,
    private val interfered: () -> Boolean = { false }
) : MediaByteSource {

    private var fileId: Int = 0
    private var totalSize: Long = -1

    @Volatile
    var requestedBytes: Long = 0
        private set

    override suspend fun size(): Long {
        resolve()
        return totalSize
    }

    override suspend fun read(position: Long, count: Int): ByteArray {
        resolve()
        val toRead = minOf(count.toLong(), totalSize - position)
        if (toRead <= 0) return ByteArray(0)
        readDownloaded(position, toRead)?.let { return it }
        if (interfered() || requestedBytes + toRead > byteBudget) return ByteArray(0)
        val limit = minOf(
            maxOf(toRead, CHUNK_BYTES),
            totalSize - position,
            byteBudget - requestedBytes
        )
        telegramClient.requestFileRange(fileId, position, limit)
        requestedBytes += limit
        awaitAvailable(position, toRead)
        return telegramClient.readFilePart(fileId, position, toRead)
    }

    private suspend fun readDownloaded(position: Long, count: Long): ByteArray? = runCatching {
        telegramClient.readFilePart(fileId, position, count).takeIf { it.isNotEmpty() }
    }.getOrNull()

    private suspend fun resolve() {
        if (totalSize >= 0) return
        val info = telegramClient.resolveFile(remoteFileId)
        fileId = info.fileId
        totalSize = info.sizeBytes
    }

    private suspend fun awaitAvailable(position: Long, count: Long) {
        withTimeout(BUFFER_TIMEOUT_MS.milliseconds) {
            while (!covers(telegramClient.getFileInfo(fileId), position, count)) {
                withTimeoutOrNull(RECHECK_INTERVAL_MS.milliseconds) {
                    telegramClient.fileUpdates(fileId).first { covers(it, position, count) }
                }
            }
        }
    }

    private fun covers(info: TelegramFileInfo, position: Long, count: Long): Boolean {
        if (info.isDownloadingCompleted) return true
        val start = info.downloadOffset
        val end = start + info.downloadedPrefixSize
        return position >= start && position + count <= end
    }

    override fun close() {
        if (fileId != 0 && !interfered()) {
            runCatching { runBlocking { telegramClient.cancelFileDownload(fileId) } }
        }
    }

    private companion object {
        const val CHUNK_BYTES = 512L * 1024L
        const val BUFFER_TIMEOUT_MS = 30_000L
        const val RECHECK_INTERVAL_MS = 500L
    }
}

```

</details>

<details><summary>deleted file content: <code>desktop/src/main/kotlin/com/drdisagree/teledrive/desktop/ui/DesktopPdfDocument.kt</code></summary>

```kotlin
package com.drdisagree.teledrive.desktop.ui

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.withContext
import org.apache.pdfbox.Loader
import org.apache.pdfbox.pdmodel.PDDocument
import org.apache.pdfbox.rendering.ImageType
import org.apache.pdfbox.rendering.PDFRenderer
import java.io.Closeable
import java.io.File
import java.util.concurrent.Executors

class DesktopPdfDocument private constructor(private val document: PDDocument) : Closeable {

    private val executor = Executors.newSingleThreadExecutor { task ->
        Thread(task, "pdf-render").apply { isDaemon = true }
    }
    private val dispatcher = executor.asCoroutineDispatcher()
    private val renderer = PDFRenderer(document).apply { isSubsamplingAllowed = true }
    private val cache = object : LinkedHashMap<Pair<Int, Int>, ImageBitmap>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Pair<Int, Int>, ImageBitmap>?): Boolean =
            size > CACHED_PAGES
    }

    val pageSizes: List<Size> = (0 until document.numberOfPages).map { index ->
        val page = document.getPage(index)
        val box = page.cropBox
        if (page.rotation % 180 != 0) Size(box.height, box.width) else Size(box.width, box.height)
    }

    suspend fun render(index: Int, widthPx: Int): ImageBitmap = withContext(dispatcher) {
        val width = widthPx.coerceIn(1, MAX_RENDER_WIDTH)
        cache[index to width] ?: run {
            val scale = width / pageSizes[index].width
            renderer.renderImage(index, scale, ImageType.RGB).toComposeImageBitmap()
                .also { cache[index to width] = it }
        }
    }

    override fun close() {
        executor.execute {
            cache.clear()
            document.close()
        }
        executor.shutdown()
    }

    companion object {
        private const val CACHED_PAGES = 12
        private const val MAX_RENDER_WIDTH = 4096

        suspend fun open(file: File): DesktopPdfDocument = withContext(Dispatchers.IO) {
            DesktopPdfDocument(Loader.loadPDF(file))
        }
    }
}

```

</details>
