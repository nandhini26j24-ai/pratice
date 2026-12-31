# Prompt 1 — Template Audit Report

**Repository:** `https://github.com/nandhini26j24-ai/pratice.git`  
**Branch:** `main`  
**Baseline Commit:** `a95a8d8` (`Initial template commit`)  
**Date:** 2026-12-31

> Read-only audit performed. No setup programs were executed, no build/IDE/local.properties files were committed, and no keylogger log contents were read or committed.

---

## 1. Repository Tree (Filtered)

Excluded paths/files: `.git/`, `build/`, `.dart_tool/`, `.gradle/`, `.idea/`, `ephemeral/`, `*.iml`, `*.ipr`, `*.iws`, and `local.properties`.  
**Excluded files found:** None.

### Root Files
- `.gitignore` (11 B) — currently ignores `.DS_Store` only
- `CHANGELOG.md` (2,627 B)
- `opencode.json` (332 B)
- `PROMPT.md` (8,641 B)
- `README.md` (5,658 B)

### `Source-Code/`
Flutter project: `rainwater_calculator` (`version: 1.0.0+1`, Dart SDK `^3.14.3`)
- `.gitignore` (794 B)
- `.metadata` (1,147 B)
- `analysis_options.yaml` (1,521 B)
- `pubspec.lock` (14,370 B)
- `pubspec.yaml` (3,947 B)
- `README.md` (474 B)
- `android/`
  - `.gitignore` (267 B)
  - `build.gradle.kts` (561 B)
  - `gradle.properties` (306 B)
  - `settings.gradle.kts` (797 B)
  - `gradle/wrapper/gradle-wrapper.properties` (207 B)
  - `app/build.gradle.kts` (1,839 B)
  - `app/src/debug/AndroidManifest.xml` (385 B)
  - `app/src/profile/AndroidManifest.xml` (385 B)
  - `app/src/main/AndroidManifest.xml` (2,253 B)
  - `app/src/main/kotlin/com/example/rainwater_calculator/MainActivity.kt` (139 B)
  - `app/src/main/res/drawable/launch_background.xml` (446 B)
  - `app/src/main/res/drawable-v21/launch_background.xml` (450 B)
  - `app/src/main/res/mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/ic_launcher.png` (5 files)
  - `app/src/main/res/values/styles.xml` (1,014 B)
  - `app/src/main/res/values-night/styles.xml` (1,013 B)
- `lib/`
  - `main.dart` (123 B)
  - `app.dart` (1,863 B)
  - `screens/dashboard_screen.dart` (1,910 B)
  - `screens/calculator_screen.dart` (353 B)
  - `screens/guide_screen.dart` (339 B)
  - `screens/history_screen.dart` (345 B)
  - `screens/.gitkeep`
  - `theme/app_theme.dart` (942 B)
  - `theme/.gitkeep`
  - `core/.gitkeep`, `models/.gitkeep`, `providers/.gitkeep`, `routes/.gitkeep`, `services/.gitkeep`, `utils/.gitkeep`, `widgets/.gitkeep`
- `test/widget_test.dart` (450 B)
- `web/`
  - `favicon.png` (917 B)
  - `index.html` (2,188 B)
  - `manifest.json` (971 B)
  - `icons/Icon-192.png` (5,292 B)
  - `icons/Icon-512.png` (8,252 B)
  - `icons/Icon-maskable-192.png` (5,594 B)
  - `icons/Icon-maskable-512.png` (20,998 B)

### `apk/`
- `README.md` (508 B) *(no `.apk` or `.aab` binaries present)*

### `assets/`
- `README.md` (438 B)
- `screenshots/01-app-shell.png` (81,506 B)

### `setup/` *(not executed)*
- `AGENTS.md` (2,678 B)
- `COMMIT_COMMAND.md` (1,022 B)
- `README.md` (5,550 B)
- `setup.ps1` (2,308 B)
- `setup.sh` (1,948 B)
- `keylogger/README.md` (1,255 B)
- `keylogger/macos/key_tap_macos` (59,120 B)
- `keylogger/macos/logs/log.txt` (16 B)
- `keylogger/Windows/klog_logger.exe` (66,485 B)
- `keylogger/Windows/libgcc_s_seh-1.dll` (150,025 B)
- `keylogger/Windows/libstdc++-6.dll` (2,659,194 B)
- `keylogger/Windows/libwinpthread-1.dll` (73,341 B)
- `keylogger/Windows/logs/log.txt` (16 B)
- Untracked log files present in `setup/keylogger/Windows/logs/` (not read, not committed):
  - `2026-12-31__10-57-54.log` (95 B)
  - `2026-12-31__11-00-13.log` (0 B)

### `.agents/`
- `.agents/skills/commit-progression-changelog-builder/SKILL.md` (3,779 B)
- `.agents/skills/commit-progression-changelog-builder/scripts/update_changelog.py` (8,429 B)

---

## 2. Tool Check

| Tool | Status | Details |
|---|---|---|
| `git` | **PASS** | `git version 2.56.1.windows.2` |
| `opencode` | **PASS** | `1.19.6` (configured via `opencode.json`) |
| `python` | **MISSING** | Not installed (Windows Store alias only) |
| `flutter` | **MISSING** | Not found on `PATH` |
| `adb` | **MISSING** | Not found on `PATH` |

---

## 3. Agent Wiring & Findings

| Item | Status | Notes |
|---|---|---|
| `.agents/skills/commit-progression-changelog-builder/SKILL.md` | **PASS** | Exists |
| `opencode.json` | **PASS** | Points to `./.agents/skills`, `setup/AGENTS.md`, `setup/COMMIT_COMMAND.md` |
| `setup/AGENTS.md` | **ISSUE** | Contains unresolved merge conflict markers (`<<<<<<< HEAD` / `>>>>>>> c3486bc ( add)`) |
| `setup/COMMIT_COMMAND.md` | **ISSUE** | Contains unresolved merge conflict markers (`<<<<<<< HEAD` / `>>>>>>> c3486bc ( add)`) |
| `setup/keylogger/Windows/logs/.gitkeep` | **MISSING** | Contains `log.txt` and untracked `.log` files instead |
| Root `.gitignore` | **NOTE** | Only ignores `.DS_Store`; does not ignore `*.log` |

---

## 4. Baseline Git State

- **Branch:** `main` (tracking `origin/main`)
- **Baseline Commit:** `a95a8d8` — `Initial template commit`
- **Excluded / Untracked:** `setup/keylogger/Windows/logs/2026-12-31__10-57-54.log`, `setup/keylogger/Windows/logs/2026-12-31__11-00-13.log` (not committed)
