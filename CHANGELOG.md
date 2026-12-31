# Changelog

All notable commit-by-commit progressions for this project are documented in this file (most recent first).

---

## [0475ff5] - 2026-12-31 13:25:12 IST

- **Progression**: `d06f243` --> `0475ff5`
- **Old Commit Hash**: `d06f243`
- **New Commit Hash**: `0475ff5`
- **Timestamp (IST)**: `2026-12-31 13:25:12 IST`
- **Commit Message**: `docs(readme): update SUVIA installation path to root apk/ directory`

### Progression Summary
Updated SUVIA/README.md installation steps to point to d:\greatest\apk\SUVIA-debug.apk.
Aligned USB File Transfer and adb install commands with the new Gradle copy tasks.
Also noted the automatic release APK destination (apk/SUVIA-1.0.0.apk).

### Keylogger Report
Keylogger log files in setup/keylogger/Windows/logs/ were not read or committed.
Only the staged SUVIA/README.md update is recorded in this commit.
---

## [e2f5726] - 2026-12-31 13:25:11 IST

- **Progression**: `79440af` --> `e2f5726`
- **Old Commit Hash**: `79440af`
- **New Commit Hash**: `e2f5726`
- **Timestamp (IST)**: `2026-12-31 13:25:11 IST`
- **Commit Message**: `docs(apk): update APK README for SUVIA native Android builds`

### Progression Summary
Replaced legacy Flutter template notes in apk/README.md with SUVIA native Android build instructions.
Documented exact output paths (apk/SUVIA-debug.apk and apk/SUVIA-1.0.0.apk) and adb install command.
Recorded successful Gradle 8.5 build status without committing the binary APK artifact.

### Keylogger Report
Keylogger log files in setup/keylogger/Windows/logs/ were not read or committed.
Only the staged apk/README.md update is recorded in this commit.
---

## [d2a7328] - 2026-12-31 13:25:11 IST

- **Progression**: `c988faf` --> `d2a7328`
- **Old Commit Hash**: `c988faf`
- **New Commit Hash**: `d2a7328`
- **Timestamp (IST)**: `2026-12-31 13:25:11 IST`
- **Commit Message**: `build(gradle): auto-copy debug and release APKs to root apk/ directory`

### Progression Summary
Configured copyDebugApk and copyReleaseApk tasks in SUVIA/app/build.gradle.
Automatically copies assembled debug builds to apk/SUVIA-debug.apk and release builds to apk/SUVIA-1.0.0.apk.
Verified end-to-end with Gradle 8.5 (JDK 17, Android SDK 34) via assembleDebug.

### Keylogger Report
Keylogger log files in setup/keylogger/Windows/logs/ were not read or committed.
Only the staged Gradle build configuration change is recorded in this commit.
---

## [45c66e1] - 2026-12-31 11:12:00 IST

- **Progression**: `a95a8d8` --> `45c66e1`
- **Old Commit Hash**: `a95a8d8`
- **New Commit Hash**: `45c66e1`
- **Timestamp (IST)**: `2026-12-31 11:12:00 IST`
- **Commit Message**: `docs(audit): add prompt 1 template audit report`

### Progression Summary
Added `AUDIT_PROMPT_1.md` capturing the read-only Step 1 template audit for `Source-Code/`, `apk/`, `assets/`, `setup/`, and `.agents/`.
Documented the tool check (`git` and `opencode` available; `python`, `flutter`, and `adb` missing on `PATH`).
Flagged unresolved merge conflict markers in `setup/AGENTS.md` and `setup/COMMIT_COMMAND.md`, plus the missing `.gitkeep` in `setup/keylogger/Windows/logs/`.

### Keylogger Report
Two untracked log files exist in `setup/keylogger/Windows/logs/` (`2026-12-31__10-57-54.log` and `2026-12-31__11-00-13.log`).
Their contents were not read or committed, and no setup or keylogger programs were executed during this audit.

---

## [a2b4a70] - 2026-12-10 23:51:22 IST

- **Progression**: `a46535e` --> `57bde24` --> `a2b4a70`
- **Old Commit Hash**: `a46535e`
- **New Commit Hash**: `a2b4a70`
- **Timestamp (IST)**: `2026-12-10 23:51:22 IST`
- **Commit Message**: `chore(template): single-copy agent layout and 5-step build prompt`

### Progression Summary
Removed the duplicate root .agents/, keylogger/ and .opencode/commands copies so setup/ is the single home for the agent.
Added a root opencode.json that registers the nested skill, loads setup/AGENTS.md and defines /commit from setup/COMMIT_COMMAND.md.
Renamed the app folder SRC/ to Source-Code/ and rewrote PROMPT.md as a five-step build plan with commit checkpoints, screenshots, APK and AAB output.
Deleted the 53.63 MB apk/app-release.apk artifact and repointed setup docs, SKILL.md and update_changelog.py to setup/ paths.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-10__22-20-26.log (6.8 KB) covers this session in VS Code on application-02.
It records the OpenCode chat asking which files matter, the request to stop duplicating the agent, and the SRC to Source-Code rename.
It also shows edits to PROMPT.md, README.md and COMMIT_COMMAND.md, plus typing /commit.
A newer log, 2026-12-10__23-00-00.log, is empty, and no root keylogger/ logs exist because that folder was removed.

---

## [a46535e] - 2026-12-10 22:34:40 IST

- **Progression**: `None (Initial Commit)` --> `a46535e`
- **Old Commit Hash**: `None (Initial Commit)`
- **New Commit Hash**: `a46535e`
- **Timestamp (IST)**: `2026-12-10 22:34:40 IST`
- **Commit Message**: `first commit on the opencode`

### Progression Summary
Added the commit-progression-changelog-builder skill and the /commit slash command.
Documented the mandatory two-commit changelog workflow in AGENTS.md and PROMPT.md.
Promoted the keylogger to keylogger/ with logs/.gitkeep tracked and binaries/logs ignored.
Captured the initial project template (docs, assets, APK) in the repository's first commit.

### Keylogger Report
keylogger/Windows/logs/ contains only .gitkeep; no promoted-keylogger .log exists for this session.
The active keylogger is klog_main.exe (pid 11636) running from setup/keylogger/Windows/, writing to setup logs.
Its newest log, 2026-12-10__22-20-26.log, records the VS Code edits and git add/commit typing behind this commit.
No root-path keylog matched this commit; start the promoted keylogger/Windows copy to populate that folder.

---
