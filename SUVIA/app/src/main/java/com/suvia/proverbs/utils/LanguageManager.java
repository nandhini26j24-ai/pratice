package com.suvia.proverbs.utils;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

/**
 * Saves and applies the selected app language ("en" for English, "ta" for Tamil)
 * across all activities and fragments in SUVIA.
 */
public class LanguageManager {

    public static final String LANG_ENGLISH = "en";
    public static final String LANG_TAMIL = "ta";

    private static final String PREFS_NAME = "suvia_prefs";
    private static final String KEY_LANGUAGE = "app_language";

    public static String getSavedLanguage(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_LANGUAGE, LANG_ENGLISH);
    }

    public static void setLanguage(Context context, String languageCode) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_LANGUAGE, languageCode).apply();
        applyLocale(languageCode);
    }

    public static void applySavedLanguage(Context context) {
        applyLocale(getSavedLanguage(context));
    }

    private static void applyLocale(String languageCode) {
        LocaleListCompat locales = LocaleListCompat.forLanguageTags(languageCode);
        AppCompatDelegate.setApplicationLocales(locales);
    }
}
