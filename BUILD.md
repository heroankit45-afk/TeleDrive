# Building the APK

One command builds the signed universal Android release APK (`arm64-v8a`, `armeabi-v7a`, `x86`,
`x86_64`). It installs as an update over every earlier personal build.

## You need

- **JDK 21**: Temurin or the JDK bundled with Android Studio.
- **Android SDK**:
  - Point `ANDROID_HOME` at it, or create `local.properties` with
    `sdk.dir=/path/to/Android/Sdk`.
  - Accept the licenses once: `sdkmanager --licenses`.
  - Missing SDK platforms and build tools download automatically on the first build.
- An internet connection for the first build, which downloads Gradle and the dependencies.

## Build

```bash
./gradlew :android:assembleRelease
```

The same Android-only Gradle task can be run from Windows with `gradlew.bat :android:assembleRelease`.

The universal Android APK is written to `android/build/outputs/apk/release/`, as the file ending in
`universal-release.apk`.

## Defaults

- **ABI:** Universal Android APK (`arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64`), with compressed
  native libraries (`compressNativeLibs=true` in `gradle.properties`). Pass `-PonlyAbi=arm64-v8a`
  if you want a single-ABI APK instead.
- **Signing:** the personal key in `android/personal-signing/` (`signing.properties`).
  - If you set the `KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`
    environment variables, they are used instead.

## Optional: FFmpeg audio decoder

The GitHub build adds `-PwithFfmpegDecoder` so videos with AC3, E-AC3 or DTS audio play their
sound. That decoder has to be compiled first; see `.github/actions/build-ffmpeg-decoder`.
Without it the app builds and works normally; only those audio formats stay silent.
