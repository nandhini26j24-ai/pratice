package com.suvia.proverbs.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.suvia.proverbs.R;
import com.suvia.proverbs.adapters.CategoryAdapter;
import com.suvia.proverbs.models.Category;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays proverb categories in a simple 2-column grid.
 * Selecting a category opens the matching proverb list in MainActivity (Browse tab).
 */
public class CategoriesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        MaterialToolbar toolbar = findViewById(R.id.categories_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.rv_categories);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<Category> categories = createCategories();
        CategoryAdapter adapter = new CategoryAdapter(categories, category -> {
            Intent intent = new Intent(CategoriesActivity.this, MainActivity.class);
            intent.putExtra(MainActivity.EXTRA_CATEGORY, category.getName());
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
        recyclerView.setAdapter(adapter);
    }

    private List<Category> createCategories() {
        List<Category> list = new ArrayList<>();
        list.add(new Category("All", "அனைத்தும்", "Explore all proverbs"));
        list.add(new Category("Wisdom", "அறிவு", "Life lessons & insight"));
        list.add(new Category("Hard Work", "உழைப்பு", "Effort & perseverance"));
        list.add(new Category("Patience", "பொறுமை", "Calmness & timing"));
        list.add(new Category("Friendship", "நட்பு", "Trust & companionship"));
        list.add(new Category("Family", "குடும்பம்", "Love & unity"));
        list.add(new Category("Education", "கல்வி", "Learning & growth"));
        return list;
    }
}
