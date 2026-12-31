# apk/

Built APK files for **SUVIA** (`com.suvia.proverbs`) are automatically copied here after a Gradle build.

## Output Locations

- **Debug APK:** `d:\greatest\apk\SUVIA-debug.apk`
- **Release APK:** `d:\greatest\apk\SUVIA-1.0.0.apk`

## How to Build

```powershell
cd ..\SUVIA
gradle assembleDebug      # copies -> ..\apk\SUVIA-debug.apk
gradle assembleRelease    # copies -> ..\apk\SUVIA-1.0.0.apk
```

Or open `d:\greatest\SUVIA` in **Android Studio** and click **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

## Install on a Connected Android Phone

```powershell
adb install -r "d:\greatest\apk\SUVIA-debug.apk"
```

> **Status:** `SUVIA-debug.apk` has been built with Gradle 8.5 (JDK 17, Android SDK 34) and is ready to install.
