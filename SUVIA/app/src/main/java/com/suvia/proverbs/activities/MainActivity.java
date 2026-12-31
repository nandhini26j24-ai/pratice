package com.suvia.proverbs.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.suvia.proverbs.R;
import com.suvia.proverbs.fragments.BrowseFragment;
import com.suvia.proverbs.fragments.FavoritesFragment;
import com.suvia.proverbs.fragments.HomeFragment;
import com.suvia.proverbs.fragments.QuizFragment;
import com.suvia.proverbs.utils.LanguageManager;

/**
 * Main entry activity hosting the top toolbar, fragment container, and bottom navigation.
 */
public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY = "extra_category";

    private static final String PREFS_NAME = "suvia_prefs";
    private static final String KEY_DARK_MODE = "dark_mode";

    private MaterialToolbar toolbar;
    private BottomNavigationView bottomNav;
    private boolean ignoreNextNavCallback = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LanguageManager.applySavedLanguage(this);
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean isDark = prefs.getBoolean(KEY_DARK_MODE, false);
        AppCompatDelegate.setDefaultNightMode(
                isDark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.top_app_bar);
        bottomNav = findViewById(R.id.bottom_navigation);

        bottomNav.setOnItemSelectedListener(item -> {
            if (ignoreNextNavCallback) {
                ignoreNextNavCallback = false;
                return true;
            }
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                switchFragment(new HomeFragment(), getString(R.string.app_name));
                return true;
            } else if (id == R.id.nav_browse) {
                switchFragment(new BrowseFragment(), getString(R.string.title_browse));
                return true;
            } else if (id == R.id.nav_favorites) {
                switchFragment(new FavoritesFragment(), getString(R.string.title_favorites));
                return true;
            } else if (id == R.id.nav_quiz) {
                switchFragment(new QuizFragment(), getString(R.string.title_quiz));
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            if (!handleCategoryIntent(getIntent())) {
                bottomNav.setSelectedItemId(R.id.nav_home);
            }
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleCategoryIntent(intent);
    }

    private boolean handleCategoryIntent(@Nullable Intent intent) {
        if (intent == null) {
            return false;
        }
        String category = intent.getStringExtra(EXTRA_CATEGORY);
        if (category != null && !category.isEmpty()) {
            intent.removeExtra(EXTRA_CATEGORY);
            openBrowse(category, null);
            return true;
        }
        return false;
    }

    /**
     * Switches to the Browse tab and optionally passes a category or search query.
     */
    public void openBrowse(@Nullable String category, @Nullable String query) {
        BrowseFragment fragment = BrowseFragment.newInstance(category, query);
        ignoreNextNavCallback = true;
        bottomNav.setSelectedItemId(R.id.nav_browse);
        switchFragment(fragment, getString(R.string.title_browse));
    }

    /**
     * Switches to any bottom navigation tab by menu item ID.
     */
    public void openTab(int menuItemId) {
        bottomNav.setSelectedItemId(menuItemId);
    }

    private void switchFragment(@NonNull Fragment fragment, @NonNull String title) {
        toolbar.setTitle(title);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
