package com.suvia.proverbs.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.suvia.proverbs.R;
import com.suvia.proverbs.adapters.CategoryAdapter;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.utils.LanguageManager;

import java.util.List;

/**
 * Displays proverb categories loaded from SQLite in a simple 2-column grid.
 * Selecting a category opens the matching proverb list in MainActivity (Browse tab).
 */
public class CategoriesActivity extends AppCompatActivity {

    private SuviaDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LanguageManager.applySavedLanguage(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        MaterialToolbar toolbar = findViewById(R.id.categories_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new SuviaDbHelper(this);
        RecyclerView recyclerView = findViewById(R.id.rv_categories);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Category> categories = dbHelper.getAllCategories();
        CategoryAdapter adapter = new CategoryAdapter(categories, category -> {
            Intent intent = new Intent(CategoriesActivity.this, MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_CATEGORY, category.getName());
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
