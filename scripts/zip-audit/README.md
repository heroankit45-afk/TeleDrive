# Reproducible audit harness — `new source code.zip` (TeleDrive 1.9.2)

This folder runs **the zip's own source files** (unmodified where they have no Android/KMP
dependency) plus **line-for-line ports** of the Android-only pieces, so every finding in
`../compare-zip-vs-master.md` can be reproduced without Android Studio.

```
FileNameUtils.kt   StreamCrypto.kt   PassphraseKdf.kt   KeyBackupCodec.kt   MimeTypes.kt
        ^ copied verbatim from new source code.zip (shared/src/...)

CryptoAndNamingHarness.kt   crypto round-trip, tampering, seek, key-backup, sanitize/uniqueName
ArchiveHarness.kt           ZIP-bomb via APK icon extraction, hostile entry names, tree depth
StreamServerHarness.kt      parseRange + real socket for LocalStreamServer/MediaStreamServer
DownloadPathHarness.kt      DesktopDownloadWriter.directoryFor zip-slip, case/byte-length defects
```

## How to run

```bash
# 1. JDK (any 17+; the sandbox used jdk4py because maven/gradle are blocked here)
pip install --break-system-packages jdk4py
export JAVA_HOME=$(python3 -c 'import jdk4py;print(jdk4py.JAVA_HOME)')
export PATH=$JAVA_HOME/bin:$PATH

# 2. Kotlin compiler (canonical zip via npm mirror — no maven needed)
mkdir -p /tmp/kotlinc && cd /tmp/kotlinc
curl -sSL -o kotlin.tgz https://registry.npmjs.org/kotlin-compiler/-/kotlin-compiler-2.5.0.tgz
tar xzf kotlin.tgz

# 3. Compile + run each harness (they need the small `actual` stubs, see below)
```

The copies need two one-line `actual` stubs because the originals are KMP `expect` declarations:

```kotlin
// core/common/PlatformLog.jvm.kt
internal fun logDebug(tag: String, message: String) { println("D/$tag: $message") }
internal fun logWarn(tag: String, message: String, throwable: Throwable?) { System.err.println("W/$tag: $message") }
internal fun logError(tag: String, message: String, throwable: Throwable?) { System.err.println("E/$tag: $message") }

// core/files/PlatformMimeTypes.jvm.kt
internal fun platformMimeTypeFromExtension(extension: String): String? = null
```

`ArchiveHarness.kt` / `StreamServerHarness.kt` / `DownloadPathHarness.kt` are **self-contained**
(JDK only) and run with just `kotlinc -include-runtime -d x.jar <file>`.

## Results obtained in the audit sandbox (JDK 25.0.5.1, Kotlin 2.5.0)

| Harness | Result |
|---|---|
| `CryptoAndNamingHarness` | 77 checks, **5 failures** — all failures are naming/MIME defects (lone surrogate at 255, `uniqueName` → 259 chars, uppercase extension, SVG/JPEG MIME gaps) |
| `ArchiveHarness` | 20,569-byte APK → **20 MiB** heap in 76 ms (1019×, no cap); `../../etc/passwd` / 60 KB names listed verbatim; 1 MB name → 500,001 segments; 200k recursion → `StackOverflowError` |
| `StreamServerHarness` | `bytes=-0` → `Content-Range: bytes 1000-999/1000` accepted as 206; multi-range silently truncated; `token=*.part` accepted from any directory |
| `DownloadPathHarness` | folder `..` / `../..` / `a/../../b` **escape the TeleDrive download root** |

> These are ports. If you change the zip's code, re-copy the four `*.kt` originals and re-run; the
> harness files contain no TeleDrive logic of their own except the clearly marked ports.
