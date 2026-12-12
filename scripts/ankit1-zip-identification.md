# Dropbox `ankit 1.zip` — identification and security notes

File: `/ankit 1.zip` (Dropbox root), 48,494,872 B, rev `016626b2c805e440…`, sha256
`a372c7ba006e3ed068dbc4c08413c950599028ba0974e1b975e3b0c9312fdec5`, client-modified
2026-12-10T02:33:30Z. Extracted to `/tmp/ankitxt/TeleDrive`.

## What it is

Not an app build, not a different project — a **source snapshot of the same app**, TeleDrive
(`com.drdisagree.teledrive`, Mahmud0808's KMP client), packaged with one built APK inside.

| Fact | Value |
|---|---|
| Root folder in zip | `TeleDrive/` |
| Entries / files | 1 398 / 1 074 (861 `.kt`) |
| Uncompressed | 52.3 MB (46.1 MB of it is the APK) |
| `appVersion` / code (toml) | **1.9.0 / 15** — the same as upstream commit `799d1258` |
| DB schema version | 21 (ignore-list + duplicates migration included) |
| APK | `apk/TeleDrive-1.9.0-universal.apk`, 46 068 778 B, ABIs `arm64-v8a armeabi-v7a x86 x86_64` |
| APK package | `com.drdisagree.teledrive` |
| APK signer | `O=heroankit45, CN=TeleDrive Personal`, SHA-256 `BE:8E:58:8D:…:F8:8E:36`, self-signed, valid to 2066-11-26, v2 APK signature block |

## Which line of the tree it is

Three-way check (files present) against the two trees already in this workspace:

| Feature set | fork `ce2692e` (1.7.1/pre-upstream) | **ankit 1** | zip `new source code` (1.9.2/18) |
|---|---|---|---|
| ignore list + duplicates screen | ✗ | ✓ | ✓ |
| document / EPUB / spreadsheet viewer (`DocumentPreview`, `SpreadsheetPreview`, `document/`) | ✗ | **✓** | ✗ |
| `AudioArtwork`, `EmbeddedPreview`, `ThumbnailSupport` | ✗ (post-zip) | **✓** | ✗ |
| `MergedFolders`, `ForegroundReconnector`, `KeepHorizontalScroll` | ✓ | ✓ | ✗ |
| `PdfDocumentLoader` / `PdfPasswordException` | ✗ | ✗ | ✓ |
| `IgnoreUpgradeMigrationTest` | ✗ | ✗ | ✓ |
| `RemoteFileIdFormat` (file-id migration, upstream `28b36258`) | ✗ | ✗ | ✗ |
| `.github/workflows/` | build, pages, release | build, pages, release | build + 3 custom (arm64 check) |
| README translations | ✗ | 6 in root + 6 in `docs/` | 6 in `docs/` |
| `BUILD.md` | ✗ | ✓ | ✗ |

So it is a **third snapshot**: `1.9.0` content, i.e. close to upstream just before the 1.9.2
repackaging, but with the document viewer and the media-thumbnail stack from later commits and
without the zip's PDF-password work. `diff -rq` counts: **171 entries differ vs the fork**,
**57 vs zip 1.9.2**.

## ⚠️ Security: signing material is inside the archive

```
android/personal-signing/teledrive-personal.p12      2 598 B   PKCS#12, alias `teledrive`
android/personal-signing/signing.properties            208 B   storePassword/keyPassword in plaintext
android/personal-signing/README.md                     548 B
```

Verified (values never printed):

* the keystore **opens with the password stored in the same folder**;
* its certificate is **identical** to the APK's signer
  (`O=heroankit45, CN=TeleDrive Personal`, `BE:8E:58:8D:…:F8:8E:36`, valid 2026-12-06 → 2066-11-26);
* alias in `signing.properties` matches the keystore alias `teledrive`.

Consequences:

1. The key is **no longer secret** if this zip was shared/uploaded anywhere (Dropbox link, chat,
   CI artifact). Treat the `heroankit45` personal signing identity as compromised.
2. Anyone holding this file can produce an APK that **Android accepts as an update** over the
   installed `com.drdisagree.teledrive` (same application id + same signing cert), i.e. a
   sideload-update path into the user's data.
3. A new keypair must be generated to re-establish a genuine trust boundary; the old one should
   only be kept to sign a final "bridge" update.
4. `.gitignore` in this snapshot does **not** ignore `android/personal-signing/` — only
   `TeleDrive-*.zip`, so a `git add .` would commit the keystore too.

## Lineage notes (verified, not inferred)

* Upstream `28b36258`/`ce2692ed` (file-id-format migration) is in **none** of the three trees — this
  workspace's fork has it only as a manual port, not as the upstream object.
* The fork's `.github/workflows` no longer contains `arm64-check.yml`, even though earlier notes here
  quoted its fingerprint assertion; that content came from upstream `799d1258`, not from the fork
  HEAD. The same fingerprint is what this APK carries.
* Ignore-list mechanics in this snapshot are the same as zip 1.9.2: `Daos` still use
  `removeMatching(path OR name+size)` and the `PATH_ONLY_SIZE = -1` sentinel, so the bugs proven
  earlier (P-1 over-tombstoning, P-3 random-UUID divergence) apply here unchanged.
