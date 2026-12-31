package com.suvia.proverbs;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.suvia.proverbs.ui.browse.BrowseFragment;
import com.suvia.proverbs.ui.favorites.FavoritesFragment;
import com.suvia.proverbs.ui.home.HomeFragment;
import com.suvia.proverbs.ui.quiz.QuizFragment;

public class MainActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.top_app_bar);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        bottomNav.setOnItemSelectedListener(item -> {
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
            bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }

    private void switchFragment(@NonNull Fragment fragment, @NonNull String title) {
        toolbar.setTitle(title);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
