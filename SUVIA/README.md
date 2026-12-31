# SUVIA — Tamil & English Proverb Learning App

> **Application Name:** SUVIA (`சுவியா`)  
> **Application ID:** `com.suvia.proverbs`  
> **Platform:** Native Android (Java, XML, SQLite)  
> **Version:** `1.0.0` (`minSdk 24` · `targetSdk 34` · `compileSdk 34`)  
> **Offline Support:** 100% Offline — no account, registration, or `INTERNET` permission required.

---

## Overview

**SUVIA** is an offline-first native Android application designed to help users discover, understand, search, and practice **Tamil and English proverbs** (பழமொழிகள் & Proverbs). It pairs 100 curated bilingual proverbs with transliteration, Tamil and English meanings, practical usage examples, saved favourites, daily rotation, and a multiple-choice quiz tracker — all stored locally on the device using **SQLite**.

---

## Features

- **Welcome Screen (`WelcomeActivity`):** Clean launcher screen featuring the SUVIA icon, bilingual tagline, and **Get Started** button (restores saved language and dark mode immediately).
- **Home Screen (`HomeFragment`):**
  - **Proverb of the Day:** Rotates once per calendar day and stays consistent throughout the day.
  - **Random Proverb:** Fetches a random proverb directly from SQLite and opens its details.
  - **Quick Search & Category Chips:** Jump straight to filtered results in Browse (using canonical category keys so filtering works in both English and Tamil UI modes).
  - **Explore Quick Actions:** 2×2 grid for Categories, Favourites, Quiz, and Settings.
- **Categories Grid (`CategoriesActivity`):** 2-column grid loaded from SQLite (`All`, `Wisdom`, `Hard Work`, `Patience`, `Friendship`, `Family`, `Education`).
- **Proverb List & Instant Bilingual Search (`BrowseFragment`):** Live search across Tamil text, transliteration, English equivalent, Tamil meaning, English meaning, and category, with result counts, clear buttons, and empty-state feedback.
- **Proverb Details (`ProverbDetailActivity`):** Displays Tamil proverb, transliteration, English equivalent, meanings in both languages, usage example, Save Favourite toggle, and plain-text Share action (`Intent.ACTION_SEND`).
- **Persistent Favourites (`FavoritesFragment`):** Inline heart toggles on cards and a dedicated Favourites tab backed by SQLite so saved proverbs persist across app restarts.
- **Interactive Quiz (`QuizFragment`):**
  - 32 unique Tamil & English multiple-choice questions (16 Meaning + 16 Missing Word), 4 options each.
  - One question at a time with instant correct/incorrect highlighting, explanations, live score, **Restart Quiz** button, and **Play Again**.
- **Quiz History & Best Score:** Saves every completed quiz attempt and timestamp to SQLite and displays the best score and recent attempts in both Quiz and Settings.
- **Language Switching & Dark Mode (`SettingsActivity`):** Persistent English / தமிழ் (Tamil) UI switching and light cream / dark green theme toggle, plus **Clear Quiz History** confirmation and **About SUVIA**.

---

## End Users

- **Students & Exam Learners** studying Tamil literature, idioms, and bilingual equivalents.
- **Language Learners** building vocabulary and cultural understanding in Tamil or English.
- **Parents & Educators** sharing short daily wisdom and usage examples with children.
- **General Readers** looking for a fast, distraction-free, offline proverb companion.

---

## Technical Flow

```mermaid
flowchart TD
    W["WelcomeActivity\n(Apply Language + Theme)"] --> M["MainActivity\n(Bottom Navigation Host)"]
    M --> H["HomeFragment\n(Daily + Random + Quick Actions)"]
    M --> B["BrowseFragment\n(Live Search + Category Filter)"]
    M --> F["FavoritesFragment\n(Saved Proverbs)"]
    M --> Q["QuizFragment\n(10-Question MCQ Round)"]

    H --> C["CategoriesActivity\n(2-Column SQLite Grid)"]
    C --> B
    H --> S["SettingsActivity\n(Language, Theme, Quiz History)"]

    H --> D["ProverbDetailActivity\n(Meanings, Example, Share, Fav)"]
    B --> D
    F --> D

    B --> DB[("SQLite: suvia_proverbs.db\ncategories • proverbs • favourites • quiz_results")]
    F --> DB
    Q --> DB
    C --> DB
    D --> DB
    S --> DB
    H --> P[("SharedPreferences: suvia_prefs\nlanguage • dark_mode • daily_proverb")]
    S --> P
```

### Database Schema (`suvia_proverbs.db`, v4)
- `categories` — `id`, `name` (UNIQUE), `tamil_name`, `subtitle`
- `proverbs` — `id`, `tamil_text`, `transliteration`, `english_text`, `tamil_meaning`, `meaning`, `example_usage`, `category`, `is_favorite`
- `favourites` — `id`, `proverb_id` (UNIQUE FK → `proverbs.id` `ON DELETE CASCADE`), `saved_at`
- `quiz_results` — `id`, `score`, `total_questions`, `completed_at`

---

## Technologies Used

| Layer | Technology |
|---|---|
| **Language** | Java 17 |
| **UI & Layouts** | Android XML Layouts, Material Components 3 (`MaterialCardView`, `MaterialButton`, `ChipGroup`, `BottomNavigationView`) |
| **Database** | SQLite (`SQLiteOpenHelper`) |
| **Preferences** | Android `SharedPreferences` (language, dark mode, daily proverb state) |
| **Localization** | Android resource qualifiers (`values/strings.xml`, `values-ta/strings.xml`) + `AppCompatDelegate.setApplicationLocales` |
| **Build System** | Gradle (`8.5`), Android Gradle Plugin (`8.2.2`) |
| **Testing** | JUnit 4 + Java 17 data/logic verification harness |

*(Strictly native Android — no Flutter, Dart, WebView, or web technologies.)*

---

## Project Structure

```text
SUVIA/
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/suvia/proverbs/
│   │   ├── activities/      # WelcomeActivity, MainActivity, CategoriesActivity, ProverbDetailActivity, SettingsActivity
│   │   ├── adapters/        # ProverbAdapter, CategoryAdapter
│   │   ├── database/        # SuviaDbHelper, ProverbSeedData (100), QuizQuestionData (32)
│   │   ├── fragments/       # HomeFragment, BrowseFragment, FavoritesFragment, QuizFragment
│   │   ├── models/          # Proverb, Category, QuizQuestion, QuizResult
│   │   └── utils/           # LanguageManager, DailyProverbManager
│   └── res/
│       ├── drawable/        # App icon & vector icons
│       ├── layout/          # Activity, Fragment & RecyclerView card XML layouts
│       ├── menu/            # Bottom navigation menu
│       ├── values/          # Light theme, colors, styles, English strings
│       ├── values-night/    # Dark theme
│       └── values-ta/       # Tamil UI translations
├── build.gradle
├── settings.gradle
├── gradle.properties
└── README.md
```

---

## Installation Steps

### 1. Prerequisites
- **JDK 17** (with `JAVA_HOME` configured)
- **Android SDK** (`compileSdk 34`, `build-tools 34.0.0`, `platform-tools`) with `ANDROID_HOME` configured
- **Android Studio** (recommended) or **Gradle 8.5+**

### 2. Build the Debug APK
**Using Android Studio:**
1. Open the `SUVIA/` folder in Android Studio.
2. Wait for Gradle Sync to complete.
3. Click **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

**Using PowerShell / Terminal:**
```powershell
cd SUVIA
gradle assembleDebug
```
The generated APK will be copied automatically to:
```text
d:\greatest\apk\SUVIA-debug.apk
```
*(Release builds copy to `d:\greatest\apk\SUVIA-1.0.0.apk`.)*

### 3. Install on an Android Phone via USB
- **Option A — File Transfer:** Connect your phone with a USB data cable, select **File Transfer (MTP)**, copy `SUVIA-debug.apk` to **Downloads**, tap it in your File Manager, allow **Install unknown apps** if prompted, and tap **Install**.
- **Option B — ADB Command:** Enable **Developer options → USB debugging** on your phone, connect via USB, and run:
  ```powershell
  adb devices
  adb install -r "d:\greatest\apk\SUVIA-debug.apk"
  ```
