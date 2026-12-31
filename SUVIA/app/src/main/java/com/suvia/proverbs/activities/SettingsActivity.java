package com.suvia.proverbs.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.QuizResult;
import com.suvia.proverbs.utils.LanguageManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Offline Settings screen containing Language Selection, Dark Mode toggle,
 * SQLite Quiz History (with Best Score & Clear History), and About SUVIA.
 */
public class SettingsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "suvia_prefs";
    private static final String KEY_DARK_MODE = "dark_mode";

    private SuviaDbHelper dbHelper;
    private TextView bestScoreView;
    private TextView historyListView;
    private MaterialButton clearHistoryButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LanguageManager.applySavedLanguage(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        MaterialToolbar toolbar = findViewById(R.id.settings_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new SuviaDbHelper(this);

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

        // Quiz History section
        bestScoreView = findViewById(R.id.tv_settings_best_score);
        historyListView = findViewById(R.id.tv_settings_history_list);
        clearHistoryButton = findViewById(R.id.btn_clear_quiz_history);

        clearHistoryButton.setOnClickListener(v -> confirmClearHistory());
        loadQuizHistory();
    }

    private void loadQuizHistory() {
        QuizResult best = dbHelper.getBestQuizResult();
        if (best != null) {
            bestScoreView.setText(getString(R.string.quiz_best_score, best.getScore(), best.getTotalQuestions()));
        } else {
            bestScoreView.setText(R.string.quiz_best_none);
        }

        List<QuizResult> history = dbHelper.getAllQuizResults();
        clearHistoryButton.setEnabled(!history.isEmpty());

        if (history.isEmpty()) {
            historyListView.setText(R.string.quiz_no_history);
            return;
        }

        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
        StringBuilder sb = new StringBuilder();
        int limit = Math.min(10, history.size());
        for (int i = 0; i < limit; i++) {
            QuizResult r = history.get(i);
            sb.append("• ")
                    .append(r.getScore()).append("/").append(r.getTotalQuestions())
                    .append("  (").append(fmt.format(new Date(r.getCompletedAt()))).append(")");
            if (i < limit - 1) {
                sb.append("\n");
            }
        }
        historyListView.setText(sb.toString());
    }

    private void confirmClearHistory() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_clear_history_title)
                .setMessage(R.string.dialog_clear_history_msg)
                .setNegativeButton(R.string.action_cancel, null)
                .setPositiveButton(R.string.action_clear, (dialog, which) -> {
                    dbHelper.clearQuizResults();
                    loadQuizHistory();
                })
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
