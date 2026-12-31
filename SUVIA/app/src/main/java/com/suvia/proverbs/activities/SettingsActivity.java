package com.suvia.proverbs.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.suvia.proverbs.R;
import com.suvia.proverbs.utils.LanguageManager;

/**
 * Settings screen allowing the user to switch app language (English / Tamil)
 * and toggle between light and dark theme.
 */
public class SettingsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "suvia_prefs";
    private static final String KEY_DARK_MODE = "dark_mode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LanguageManager.applySavedLanguage(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        MaterialToolbar toolbar = findViewById(R.id.settings_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Language selector
        RadioGroup languageGroup = findViewById(R.id.rg_language);
        RadioButton rbEnglish = findViewById(R.id.rb_lang_english);
        RadioButton rbTamil = findViewById(R.id.rb_lang_tamil);

        String savedLang = LanguageManager.getSavedLanguage(this);
        if (LanguageManager.LANG_TAMIL.equals(savedLang)) {
            rbTamil.setChecked(true);
        } else {
            rbEnglish.setChecked(true);
        }

        languageGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String newLang = (checkedId == R.id.rb_lang_tamil)
                    ? LanguageManager.LANG_TAMIL
                    : LanguageManager.LANG_ENGLISH;
            if (!newLang.equals(LanguageManager.getSavedLanguage(this))) {
                LanguageManager.setLanguage(this, newLang);
            }
        });

        // Dark mode toggle
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isDark = prefs.getBoolean(KEY_DARK_MODE, false);

        MaterialSwitch switchDark = findViewById(R.id.switch_dark_mode);
        switchDark.setChecked(isDark);
        switchDark.setOnCheckedChangeListener((buttonView, checked) -> {
            prefs.edit().putBoolean(KEY_DARK_MODE, checked).apply();
            AppCompatDelegate.setDefaultNightMode(
                    checked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
        });
    }
}
