# Upstream improvements to adopt — and hardening the ignore list (keep it)

Scope: the user's **zip (`new source code.zip`, 1.9.2/18)** and the current **fork HEAD
(`af2d2b4`, code 1.7.1/13)** compared against the **developer's post-zip line**, i.e. the 61
commits `799d1258…ce2692e` on `Mahmud0808/TeleDrive` (52 non-merge).

Method: every non-merge commit's **added source lines** were matched verbatim against the zip
tree and against the fork tree. Result per commit = `have` (all added lines present),
`part` (some), `no` (none/file missing). Anything claimed below is from that matcher or from a
direct file read; nothing is inferred from commit titles.

> **Two earlier claims are retracted** (they were in `mechanism-comparison.md` §3 and are now fixed
> there): the zip's `file_paths.xml` **does not** expose a `files/` root, and the zip's `OpenLink.kt`
> **does** filter `http/https`. Both fixes (`4129dbab`, `b9dfd68c`) are **already inside the zip**.

---

## 1. What the zip already contains (do not re-do)

| Commit | Change | Evidence |
|---|---|---|
| `4129dbab` | FileProvider scoped to `imports/ notes/ previews/ drive-photos/` (no `files/`) | `file_paths.xml` in zip: 7 entries, no `files-path path="."` |
| `b9dfd68c` | Link opening limited to http/https | `OpenLink.kt` identical to fork's fixed version; `PdfPreview` guard present |
| `4d1912093` | Wipe staging dirs on logout | `AndroidLocalDataWiper` has `CACHE_DIRECTORIES` + `scratchDirs()` in `CacheRepositoryImpl` |
| `34c7e7d9` | Download byte-count + SHA-256 verification | `verifyDownload()` present in zip `TransferExecutor` |
| `ebc288a8a` | Delete old key backup only **after** the new one uploads | key-backup ordering in zip |
| `d515c104e` | Encrypted media previews + PDF thumbnails | zip-only `PdfPasswordException`, PDFium 2.0.3 path |
| UI batch | app-icon styles, theme colour/style, settings sections, nav-rail, tab animation, glass rounding, sort-menu anchor, selection reset, toolbar gap, stream-server injection, string grouping, player controls | all `have` in zip |

That is **21 of 52** commits fully present, **6 partially**, **24 absent**, 1 non-code.

## 2. Improvements to adopt — ordered by value, with the actual mechanism

### Tier A — correctness / security (adopt regardless of the ignore list)

**A-1 `ea4f2166c` — wipe the *right* directories (zip has the buggy v1).**
Mechanism today in the zip: `APP_DIRECTORIES = imports, previews, notes, logs, drive-photos` are
deleted under **`filesDir`**, `CACHE_DIRECTORIES = upload-thumbs, thumbnail-sources, teledrive-log.txt`
under **`cacheDir`**. But `ChannelRepositoryImpl` writes channel photos to
`File(cacheDir, "drive-photos/…")` and `DebugLogRecorder` writes to `File(filesDir, "logs")`.
→ on logout the zip **never deletes channel-photo JPEGs** (they can contain the user's own chosen
channel picture) and keeps draft previews under `cacheDir/previews`. The corrected upstream commit
swaps them: `APP_DIRECTORIES = imports, previews, notes`, `CACHE_ENTRIES = drive-photos, teledrive-log.txt`.
*Port:* take that diff verbatim; it is 6 lines. Also add `cache/previews` (present in both apps,
never wiped by either — see F-6).

**A-2 `dbdf56515e` — byte-based preview cache name cap (zip misses filenames >255 *bytes*).**
Zip builds `targetName = "${id}-${version}-${sanitize(name)}"`; `sanitize` caps at **255 chars**, not
bytes, so a 100-char CJK/emoji name (300–400 bytes) produces `ENAMETOOLONG` → preview always fails,
tap does nothing, error only in log. Upstream adds `FileNameUtils.fitBytes(name, maxBytes)` which
walks code points and keeps the extension. *Port:* `FileNameUtils.fitBytes` + the 6-line call site in
`PreviewContentResolver.fetchToCache` (`MAX_FILE_NAME_BYTES = 255` minus prefix bytes). Add the three
unit tests — they cover surrogate pairs, which is exactly the failing case.

**A-3 `ce2692ed` + `28b36258` — file-id format migration.**
Mechanism: `remoteFileId` is a TDLib id blob written by one client version. When another client
(TDLib 1.8.56 vs the newer build) syncs, it **reuses** the stored blob because `remoteUniqueId`
matches (`keepingRemoteIdOf`), then every download fails with "file not found" until a manual
`fullResync`. Upstream adds `RemoteFileIdFormat.version()/sameFormat()` and only reuses the id when
the format version matches; otherwise the fresh id from the channel wins. *Port:* 13-line
`RemoteFileIdFormat` + the 4-line guard. **This is the bug that explains "downloads suddenly fail
after another device synced".**

**A-4 `41637ab7e` + `b1f3f5d22` — deleted/merged folders come back.**
Mechanism: `FolderStateMerge` + `MergedFolders` track `preTrashParentId` and keep a trashed folder
that gained newer children **out of the root merge**, and merge duplicate folders created by two
devices instead of leaving orphans. Zip's merge takes the newest list wholesale → folders the user
deleted on phone A reappear on phone B, and two folders with the same name stay split. *Port:* the
`MergedFolders` + `FolderMerger` pair and the merge tests (`FolderMergeSyncTest`).

**A-5 `4ddb0d864` — foreground reconnect.**
Zip keeps a dead TDLib session after Doze/OEM kill: every action silently fails until process death.
Upstream's `ForegroundReconnector` (47 lines) re-auths on `ON_START` and exposes readiness, so the
first tap after unlocking works. *Port:* `ForegroundReconnector` + the `MainActivity`/`Application`
wiring.

**A-6 build/CI — `9e4e88c0a` review build type, `38720c8df` parallel + single-ABI installs,
and the deleted arm64 CI.**
The fork has the arm64 check workflow the zip deleted (`.github/workflows/arm64-check.yml`, cert
fingerprint assert `be8e588d…`); keep it. Adopt from upstream only the *build* half: `parallel=true`,
`configureondemand`, per-ABI dev installs, a `review` type with R8 + debug signing. Cheap build-time
win, no behavioural risk.

### Tier B — user-visible features the zip lacks (all already in the fork, none in the zip)

Zip-only users have no document/EPUB/spreadsheet viewer, no DOCX/XLSX/ODT/RTF/HtmlBlocks, no audio
artwork, no embedded previews, no desktop video thumbnails, no `VlcFrameGrabber`, no 320-px inline
Telegram thumb (`telegramThumbnailFile` was removed), and `storeFromDecrypted` is dead. If the
forward path is "fork + zip's ignore list", nothing from Tier B needs porting — **do not merge the
zip's removals**, they would delete live fork features.

Genuinely new in the zip worth keeping: **ignore list**, **duplicates screen** (`DuplicateViewModel`
203 + `DuplicatesScreen` 443), `ApkIconUploader` (101), 6 translated READMEs, `KeyBackupWarning`
banner (also in fork), sealed `.tde` icon sidecar.

UI-only upstream work the zip lacks (nice-to-have, `no` in both trees or zip-lacking):
`a13b33675` pure black (fork **has**), `5c06d5b0e` storage-breakdown deep links + coloured category
icons, `d77d65eb8` swipe between files, `a10c76336` playback/stream failure logs,
`1ffc6a744` default style in colour previews, `1cc2e8ae5` language group, `7bd70668a` tab animation
from inside a folder, `24bc5c53b`/`3d440cccb` already in zip.

### Tier C — partially present, finish them

| Commit | Zip state | What's missing |
|---|---|---|
| `3e08f1a36` liquid glass | 35/37, 96/103, 40/52 lines | later glass fixes (`a58063238` present, `d64ff57e1`/`c8266fd48` partial) |
| `4b24b9a1f` desktop scrollbars | 87/88, 29/30 | one line each |
| `8a42cfb61` reuse identical copies + flat download | 7/27, 3/6, 2/10 | `keepFolderStructure` pref, `findCopy`, writer plumbing (fork has it) |
| `e325c144b` encrypted thumbs for more types | 13/44, 4/34 | `ThumbnailSupport`/`EmbeddedPreview`/`AudioArtwork`; zip removed them |
| `3d51aaf87` link thumbnails | zip has the skip part, not `AndroidThumbnailStore` | link-preview thumbnail removal |
| `93f544b04` document viewer | 4/10 in `PreviewScreen` | whole viewer (fork has it) |

---

## 3. Ignore list — improvements and fixes (feature stays, gets hardened)

Feature map in the zip: `IgnoredFileEntity` (Room, `ignored_files`, DB v21) → `IgnoreDao`
(7 statements) → `IgnoreRepositoryImpl` (159 lines) → `FolderStateSynchronizer.mergeIgnored()` →
serialized into the folder-state document's `extra` as `ig` (legacy triples) / `ig2` (full
records + tombstones) / `igs` (sealed, when `keyBackupCreated`).

### 3.1 Bugs proven by running the zip's own SQL

Run against the exact `IgnoreDao` statements (SQLite):

| # | Bug | Proof |
|---|---|---|
| **P-1** | One un-ignore un-ignores **every same-name+size file** | `removeMatching` is `path = :path OR (name = :name AND sizeBytes = :sizeBytes)`. Seed `A=/DCIM/IMG_1.jpg 2048`, `B=/Download/IMG_1.jpg 2048`, `C=other.jpg`; un-ignore A → **2 rows tombstoned**, only C still ignored. User un-ignored one photo, a *different* photo started uploading again (or vice versa: it stays ignored, see I-1). |
| **P-2** | Tombstones can never be pruned while a device is offline-pending | `pruneRemoved` requires `pendingPublish = 0`; rows stay 180 days otherwise. Harmless but grows the folder-state document unboundedly for users who ignore/un-ignore often. |
| **P-3** | Two devices ignoring the *same* file create **two different rows** → un-ignore on one device doesn't converge | `IgnoreRepositoryImpl.insert()` uses `UUID.randomUUID()`; only the **legacy** path uses `nameUUIDFromBytes(path|name|size)`. Seed `dev1-uuid` + `dev2-uuid` (same path), un-ignore on dev 1 → dev 1's row tombstoned, **`dev2-uuid` still ignores the file on both**. |
| **P-4** | Legacy entries enter with `updatedAt = 0` and can never be superseded | merge rule is `remote.updatedAt > mine.updatedAt`; `0 > 0` is false, so a legacy row survives every publish while `ig` keeps being re-emitted. |
| **P-5** | Sealed and plaintext copies coexist | `withIgnoreList` **subtracts** `ig`/`ig2` when it can seal, but only *adds* when it cannot — a device with a key backup that later loses the key keeps `igs` and starts writing `ig2` again; other devices then see two lists and merge both. |
| **P-6** | Trust: no authentication at all | `mergeIgnored` accepts any `ig2`/`igs` payload from any document whose caption starts `teledrive.folders`. Anyone who can post in the storage channel (or a forged channel id) can suppress the user's uploads silently — a *remote mute switch*. With `keyBackupCreated` the list is AES-GCM sealed but **the GCM tag only proves knowledge of the content key, not authorship**: any device with the key can rewrite it. |

### 3.2 Performance

| # | Issue | Mechanism |
|---|---|---|
| **Q-1** | Backup scan is **O(files × ignored)** | `BackupRepositoryImpl` loads `snapshot()` once per scan (good), but `TransferExecutor.executeUpload` calls `isIgnored()` **per upload**, and `isIgnored()` does `ignoreDao.all(chatId)` → a full Room query per file. With 20 k files and a 500-entry list that is 20 k queries + 10 M string compares. |
| **Q-2** | `refreshFromCloud()` is called on every scan, exempt for 15 min | fine, but the **whole folder-state document is downloaded** (and unsealed) just to read `extra`; on a 1 000-folder drive that is a multi-MB fetch before every scan. |
| **Q-3** | Every ignore toggle = one full state-document **re-upload** (dedupe of old messages by delete) | `publishScheduler.kick()` for each `add/remove`; the drainer batches, but a "clean all duplicates" of 200 copies enqueues 200 rows → one 200-row document. Acceptable, but no rate-limit. |

### 3.3 Fix plan (keep the feature, change these)

Ordered, each independently shippable:

1. **F-1 — path-only un-ignore.** Make `removeMatching` take a `pathOnly` flag and use
   `AND path = :path` when set. `FilesViewModel`/`GalleryViewModel` un-ignore then touches only the
   tapped file. (Fixes P-1; 1 DAO statement + 2 call sites.)
2. **F-2 — content-hash identity.** Add `contentHash` to the primary key material:
   `id = nameUUIDFromBytes(path|name|size|hash)` for *new* entries, keep random UUIDs only when no
   hash is available; on merge, if two ids share `(relativePath, name, size, hash)` keep the newest
   and tombstone the other. (Fixes P-3; self-heals duplicates already in the channel.)
3. **F-3 — clock for legacy rows.** On import of an `ig` triple assign `createdAt = now` and
   `updatedAt = now`, not 0; then P-4 disappears and old lists age out.
4. **F-4 — single format, no coexistence.** Write **only** `igs` when a key backup exists; when
   reading, prefer `igs` and *ignore* `ig2` if `igs` decodes; only fall back to `ig`/`ig2` when no
   `igs` at all. (Fixes P-5; 10 lines in `ignoreListIn`.)
5. **F-5 — sign the list.** Since the content key is already available, append an HMAC-SHA256 of
   the payload keyed with a **separate** `CryptoKeys.IGNORE_AUTH` key; reject a list whose MAC
   fails instead of merging it. This does not stop a key-holding device, but it stops any poster
   who only has channel access (the realistic forgery path, P-6). Cheaper alternative if a new key
   is too invasive: require the payload to arrive only from the **storage chat's newest document
   authored by a message the app itself uploaded** (id set the app keeps).
6. **F-6 — bound the list.** Cap entries at, say, 5 000; when over, drop oldest **tombstones** first,
   then oldest path-only entries. Prune tombstones at 30 days instead of 180 (they only guard
   against a stale cloud copy, which the merge already resolves by clock).
7. **F-7 — cache the snapshot per drain.** Pass the `snapshot()` into the transfer executor (or keep
   a 30 s memoised `all(chatId)`) so `isIgnored()` doesn't re-query per file. (Fixes Q-1; biggest
   real-world win on large libraries.)
8. **F-8 — make the trust boundary visible.** Add a settings row "N files are never uploaded (list
   synced to your storage channel)" with a *local-only* mode toggle that skips publishing entirely.
   A user who does not want paths in Telegram at all can still use the feature.
9. **F-9 — empty-path guard.** `add()` accepts `path == null` and `matches()` then falls back to
   name+size for **every** file (relative path absent too) — a null-path entry ignores all files
   with that name/size. Reject `path == null && relativePath == null` at insert.
10. **F-10 — tests.** Port `IgnoreUpgradeMigrationTest` and add cases for P-1..P-5; the zip ships the
    migration test but no merge/identity tests.

### 3.4 Interaction with the rest of the backup pipeline (keep in mind)

* `releaseLocalCopy` deletes the original after upload when `deleteAfterUpload` is on; an ignored file
  is never uploaded, so it is **never deleted** — correct, but the duplicates screen's
  "N moved to Trash · freed" message counts ignored copies too (they are trashed, not freed).
* `restoreIgnoredRows()` re-creates folder rows for ignored files at restore time. It skips a file
  when a `pathOnly` entry matches — but with P-1's over-tombstoning, a file can be *un*-ignored
  silently and then restored into the wrong folder.
* The ignore snapshot is folded into the same document as folders; a failed publish therefore also
  delays new ignores reaching other devices. `hasPendingIgnoreChanges()` gates the drainer, so a
  permanently failing document upload blocks **all** publishing, not just the list.

---

## 4. One-paragraph recommendation

Keep the ignore list; fix F-1, F-3, F-7, F-9 first (they are small, and F-1/F-9 are correctness
bugs a user can hit today). Then A-1, A-2, A-3 (real data-loss/UX bugs ported straight from
upstream), then F-2/F-4/F-5 if the list is ever shared across devices, then F-6/F-8 for scale and
privacy. Do **not** port the zip's removals into the fork (document viewer, preview uploader,
`telegramThumbnailFile`, desktop PDF/VLC, CI workflows) — those are the fork's live features.
