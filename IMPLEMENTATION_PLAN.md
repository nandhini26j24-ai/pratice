# IMPLEMENTATION_PLAN.md — SUVIA (Tamil & English Proverb Learning App)

> **Status:** Draft — awaiting approval before writing any app code.  
> **App Name:** SUVIA  
> **Stack:** Native Android · **Java** · **XML Layouts** · **SQLite** (`SQLiteOpenHelper`) · Material 3  
> **Strictly Excluded:** Flutter, Dart, and web technologies (no WebView, HTML, CSS, or JavaScript).

---

## 1. Goal

**SUVIA** is an offline-first native Android application for discovering, reading, searching, and practicing **Tamil and English proverbs** (பழமொழிகள் & Proverbs). Users can browse curated bilingual proverbs, view Tamil script alongside English transliteration, literal meaning, and usage examples, filter by category, bookmark favorites, take short meaning quizzes, and track daily learning streaks — all stored locally in **SQLite** with zero login or internet requirement.

### Definition of Done
- Installs and runs on Android (minSdk 24, targetSdk 35) built purely with **Java + XML + SQLite**.
- Comes pre-populated with a curated starter dataset of bilingual Tamil–English proverbs stored in SQLite on first launch.
- Supports browsing, searching, category filtering, bookmarking, daily proverb highlight, a multiple-choice quiz with local score history, and light/dark Material 3 themes.
- Compiles cleanly (`./gradlew assembleDebug`), passes unit tests (`./gradlew test`), and produces a release APK/AAB in `apk/`.

---

## 2. Screens & Bottom Navigation

### Bottom Navigation Items (4 tabs)
1. **Home** (`HomeFragment`) — Daily featured proverb card (Tamil + English), quick category chips, learning streak summary, and "Random Proverb" button.
2. **Browse** (`BrowseFragment`) — Full searchable list of Tamil & English proverbs with category filter chips (Wisdom, Hard Work, Friendship, Family, Nature, Education, Patience).
3. **Favorites** (`FavoritesFragment`) — Saved/bookmarked proverbs with quick unbookmark and share actions.
4. **Quiz** (`QuizFragment`) — Multiple-choice proverb meaning quiz with instant feedback, score summary, and recent attempt history stored in SQLite.

### Secondary Screens (Activities / Dialogs / Sheets)
- **Proverb Detail** (`ProverbDetailActivity`) — Full view with Tamil text, English transliteration, English equivalent/meaning, explanation, usage example, bookmark toggle, share button (plain-text Android `Intent.ACTION_SEND`), and Previous/Next navigation.
- **Add / Edit Proverb** (`AddProverbActivity`) — Optional user-contributed proverb form (validation + insert/update into SQLite) accessible from Browse/Home toolbar.
- **Settings** (`SettingsActivity`) — Theme mode (System / Light / Dark), Tamil text size preference (`SharedPreferences`), and Reset Quiz History option with confirmation dialog.

---

## 3. Data Model & SQLite Persistence (Offline-First)

Database name: `suvia_proverbs.db` (version `1`), managed by `SuviaDbHelper extends SQLiteOpenHelper`.

### Table 1: `proverbs`
| Column | Type | Constraints | Description |
|---|---|---|---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Unique proverb ID |
| `tamil_text` | `TEXT` | `NOT NULL` | Original Tamil proverb (UTF-8) |
| `transliteration` | `TEXT` | `NOT NULL` | Phonetic English transliteration |
| `english_text` | `TEXT` | `NOT NULL` | Direct English proverb or translation |
| `meaning` | `TEXT` | `NOT NULL` | Short plain-English explanation |
| `example_usage` | `TEXT` | `DEFAULT ''` | Example sentence/context |
| `category` | `TEXT` | `NOT NULL` | e.g., `Wisdom`, `Hard Work`, `Patience`, `Friendship` |
| `is_favorite` | `INTEGER` | `NOT NULL DEFAULT 0` | `0` = false, `1` = true |
| `is_custom` | `INTEGER` | `NOT NULL DEFAULT 0` | `0` = seeded, `1` = user-added |
| `created_at` | `INTEGER` | `NOT NULL` | Unix epoch millis |

### Table 2: `quiz_attempts`
| Column | Type | Constraints | Description |
|---|---|---|---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Attempt ID |
| `score` | `INTEGER` | `NOT NULL` | Correct answers count |
| `total_questions` | `INTEGER` | `NOT NULL` | Total questions in round |
| `completed_at` | `INTEGER` | `NOT NULL` | Unix epoch millis |

### Table 3: `study_log`
| Column | Type | Constraints | Description |
|---|---|---|---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Log row ID |
| `study_date` | `TEXT` | `NOT NULL UNIQUE` | ISO date (`YYYY-MM-DD`) for streak tracking |
| `proverbs_viewed` | `INTEGER` | `NOT NULL DEFAULT 1` | Count viewed on that date |

### Indexing & Seed Data
- Indexes on `proverbs(category)` and `proverbs(is_favorite)` for fast filtering.
- `ProverbSeedData.java` seeds **30–50 curated Tamil & English proverbs** inside a single SQLite transaction in `onCreate()`.
- All queries use parameterized selection arguments (`?`) to prevent SQL injection.
- User preferences (theme mode, text scale, daily proverb ID/date) use Android `SharedPreferences`.

---

## 4. Theme & Project Structure

### Material 3 XML Theme (Light + Dark)
- **Light Palette:** Warm Ivory background (`#FBF8F3`), Deep Indigo-Teal primary (`#1B4D5C`), Terracotta/Gold accent (`#C2782E`), Charcoal text (`#1E2428`).
- **Dark Palette:** Deep Slate background (`#121619`), Soft Teal primary (`#7CC4D4`), Warm Amber accent (`#E8B06E`), Off-white text (`#ECEFF1`).
- **Typography:** Android system sans-serif for English + reliable Tamil Unicode rendering (`Noto Sans Tamil` fallback / bundled font in `res/font/` if needed).
- **Accessibility:** Minimum `48dp` touch targets, high-contrast color pairs, `contentDescription` on icon buttons, scalable `sp` text sizes.

### Planned Native Android Folder Structure (inside `Source-Code/`)
```text
Source-Code/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew / gradlew.bat
└── app/
    ├── build.gradle
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── java/com/suvia/proverbs/
        │   │   ├── MainActivity.java
        │   │   ├── ui/
        │   │   │   ├── home/HomeFragment.java
        │   │   │   ├── browse/BrowseFragment.java
        │   │   │   ├── browse/ProverbAdapter.java
        │   │   │   ├── favorites/FavoritesFragment.java
        │   │   │   ├── quiz/QuizFragment.java
        │   │   │   ├── detail/ProverbDetailActivity.java
        │   │   │   ├── form/AddProverbActivity.java
        │   │   │   └── settings/SettingsActivity.java
        │   │   ├── data/
        │   │   │   ├── SuviaDbHelper.java
        │   │   │   ├── ProverbRepository.java
        │   │   │   └── ProverbSeedData.java
        │   │   ├── model/
        │   │   │   ├── Proverb.java
        │   │   │   ├── QuizAttempt.java
        │   │   │   └── StudyDay.java
        │   │   └── util/
        │   │       ├── PrefsManager.java
        │   │       └── StreakCalculator.java
        │   └── res/
        │       ├── layout/
        │       │   ├── activity_main.xml
        │       │   ├── activity_proverb_detail.xml
        │       │   ├── activity_add_proverb.xml
        │       │   ├── activity_settings.xml
        │       │   ├── fragment_home.xml
        │       │   ├── fragment_browse.xml
        │       │   ├── fragment_favorites.xml
        │       │   ├── fragment_quiz.xml
        │       │   └── item_proverb_card.xml
        │       ├── menu/
        │       │   ├── bottom_nav_menu.xml
        │       │   └── main_toolbar_menu.xml
        │       ├── drawable/
        │       ├── values/
        │       │   ├── colors.xml
        │       │   ├── strings.xml
        │       │   └── themes.xml
        │       └── values-night/
        │           └── themes.xml
        └── test/java/com/suvia/proverbs/
            ├── StreakCalculatorTest.java
            └── QuizScoringTest.java
```

---

## 5. Milestones (M1 – M6)

| Milestone | Scope | Deliverable | Screenshot | Verification |
|---|---|---|---|---|
| **M1 — Android Project Skeleton & Theme** | Initialize native Android Gradle/Java/XML project in `Source-Code/` (`com.suvia.proverbs`), Material 3 light/dark XML themes, `MainActivity` + `BottomNavigationView` with 4 placeholder fragments. | Compiling Android app shell with bottom navigation & light/dark theme. | `assets/screenshots/01-suvia-shell.png` | `./gradlew assembleDebug` + `lintDebug` |
| **M2 — SQLite Database & Seed Data** | Implement `Proverb`, `QuizAttempt`, `StudyDay` models, `SuviaDbHelper`, `ProverbRepository`, and `ProverbSeedData` (30–50 Tamil & English proverbs). | Offline SQLite persistence ready with CRUD, search, category filter, and unit tests for streak/helper logic. | `assets/screenshots/02-suvia-home.png` | `./gradlew test` + `assembleDebug` |
| **M3 — Home & Browse Screens** | Build `HomeFragment` (daily proverb card, streak badge, category shortcuts, random proverb) and `BrowseFragment` (`RecyclerView` + `ProverbAdapter`, live search, category filter chips). | Full browsing, searching, and filtering over SQLite records. | `assets/screenshots/03-suvia-browse.png` | `./gradlew test` + `assembleDebug` |
| **M4 — Proverb Detail, Favorites & Sharing** | Build `ProverbDetailActivity` (Tamil + transliteration + meaning + example + Prev/Next + share `Intent`), bookmark toggle synced with SQLite, and `FavoritesFragment`. | End-to-end reading, bookmarking, and sharing workflow. | `assets/screenshots/04-suvia-detail-favorites.png` | `./gradlew test` + `assembleDebug` |
| **M5 — Quiz & Learning Progress** | Build `QuizFragment` (5-question multiple-choice quiz generated from SQLite, instant right/wrong feedback, save score to `quiz_attempts`, display recent history) + daily streak logging in `study_log`. | Interactive offline quiz with persistent score history & streak counter. | `assets/screenshots/05-suvia-quiz.png` | `./gradlew test` + `assembleDebug` |
| **M6 — Add Proverb, Settings & Polish** | Build `AddProverbActivity` (input validation + save custom proverb to SQLite), `SettingsActivity` (Light/Dark/System theme, Tamil font size, reset quiz history), accessibility & empty-state polish, and release build prep. | Complete offline SUVIA app ready for release APK/AAB in `apk/`. | `assets/screenshots/06-suvia-settings.png` | `./gradlew test lintDebug assembleRelease bundleRelease` |

---

## 6. Verification Strategy

At every milestone:
1. Build verification: `./gradlew assembleDebug` (0 errors).
2. Unit tests: `./gradlew test` (all JUnit tests passing).
3. Static checks: `./gradlew lintDebug` (no critical errors or missing resource issues).
4. Manual device/emulator verification via `adb` (when Android SDK/emulator is available) and real screenshot saved to `assets/screenshots/`.
5. Never commit `local.properties`, `.gradle/`, `build/`, `.idea/`, `*.iml`, keystores, or `.log` files.

---

## 7. Risks & Open Questions

1. **Existing Flutter template files in `Source-Code/`:** Currently `Source-Code/` contains the starter Flutter project (`lib/`, `pubspec.yaml`, `web/`, etc.). **Decision needed:** Should we archive/remove the Flutter files in `Source-Code/` when starting M1, or place the native Android Java/XML project in a clean `Source-Code/` after removing them?
2. **Local build toolchain:** In the Step 1 audit, `flutter`, `adb`, and `python` were not found on `PATH`. We should verify whether **JDK 17+** and the **Android SDK / Android Studio** are installed before M1 so Gradle builds and emulator screenshots can run.
3. **Tamil font rendering:** Some emulators/older Android devices render Tamil cleanly with system fonts, while others benefit from bundling `Noto Sans Tamil` in `res/font/`. Confirm if you'd like a bundled font or system default.
4. **Git remote divergence:** `origin/main` currently holds `008a240 Initial commit` (unrelated history from local `main`). Resolve this before pushing further milestones (merge with `--allow-unrelated-histories`, push to a new branch, or overwrite `origin/main` intentionally).
5. **App Package ID:** Proposed package ID is `com.suvia.proverbs` (minSdk 24, targetSdk 35). Confirm if you prefer a different package name.
