package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.suvia.proverbs.R;
import com.suvia.proverbs.activities.ProverbDetailActivity;
import com.suvia.proverbs.adapters.ProverbAdapter;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.models.Proverb;

import java.util.List;

/**
 * Loads proverbs from SQLite, supports instant bilingual search + category filtering,
 * shows result counts, and displays a clear message when no results are found.
 */
public class BrowseFragment extends Fragment {

    private static final String ARG_CATEGORY = "arg_category";
    private static final String ARG_QUERY = "arg_query";

    private SuviaDbHelper dbHelper;
    private ProverbAdapter adapter;
    private RecyclerView recyclerView;
    private TextView emptyView;
    private LinearLayout filterBar;
    private TextView filterLabel;
    private EditText searchInput;
    private ImageButton clearSearchButton;
    private ChipGroup categoryChipGroup;

    private String activeCategory = "All";
    private String activeQuery = "";

    public static BrowseFragment newInstance(@Nullable String category, @Nullable String query) {
        BrowseFragment fragment = new BrowseFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATEGORY, category);
        args.putString(ARG_QUERY, query);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_browse, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = new SuviaDbHelper(requireContext());
        recyclerView = view.findViewById(R.id.rv_proverbs);
        emptyView = view.findViewById(R.id.tv_browse_empty);
        filterBar = view.findViewById(R.id.layout_filter_bar);
        filterLabel = view.findViewById(R.id.tv_browse_filter);
        searchInput = view.findViewById(R.id.et_browse_search);
        clearSearchButton = view.findViewById(R.id.btn_clear_search);
        categoryChipGroup = view.findViewById(R.id.chip_group_browse_categories);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new ProverbAdapter(
                proverb -> {
                    Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                    intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, proverb.getId());
                    startActivity(intent);
                },
                proverb -> {
                    boolean newState = !proverb.isFavorite();
                    proverb.setFavorite(newState);
                    dbHelper.updateFavorite(proverb.getId(), newState);
                    adapter.notifyDataSetChanged();
                }
        );
        recyclerView.setAdapter(adapter);

        readInitialArguments();
        populateCategoryChips();

        clearSearchButton.setOnClickListener(v -> searchInput.setText(""));

        view.findViewById(R.id.btn_clear_filter).setOnClickListener(v -> {
            activeCategory = "All";
            activeQuery = "";
            searchInput.setText("");
            selectCategoryChip("All");
            loadProverbsFromSqlite();
        });

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                activeQuery = s.toString().trim();
                clearSearchButton.setVisibility(activeQuery.isEmpty() ? View.GONE : View.VISIBLE);
                loadProverbsFromSqlite();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        if (!activeQuery.isEmpty()) {
            searchInput.setText(activeQuery);
            searchInput.setSelection(activeQuery.length());
        } else {
            loadProverbsFromSqlite();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (dbHelper != null) {
            loadProverbsFromSqlite();
        }
    }

    private void readInitialArguments() {
        Bundle args = getArguments();
        if (args == null) {
            return;
        }
        String category = args.getString(ARG_CATEGORY);
        String query = args.getString(ARG_QUERY);
        if (category != null && !category.trim().isEmpty()) {
            activeCategory = category.trim();
        }
        if (query != null && !query.trim().isEmpty()) {
            activeQuery = query.trim();
        }
    }

    private void populateCategoryChips() {
        categoryChipGroup.removeAllViews();
        List<Category> categories = dbHelper.getAllCategories();

        for (Category category : categories) {
            Chip chip = new Chip(requireContext());
            chip.setText(category.getName());
            chip.setCheckable(true);
            chip.setChecked(category.getName().equalsIgnoreCase(activeCategory));
            chip.setOnClickListener(v -> {
                activeCategory = category.getName();
                loadProverbsFromSqlite();
            });
            categoryChipGroup.addView(chip);
        }
    }

    private void selectCategoryChip(String targetCategory) {
        for (int i = 0; i < categoryChipGroup.getChildCount(); i++) {
            View child = categoryChipGroup.getChildAt(i);
            if (child instanceof Chip) {
                Chip chip = (Chip) child;
                chip.setChecked(chip.getText().toString().equalsIgnoreCase(targetCategory));
            }
        }
    }

    private void loadProverbsFromSqlite() {
        List<Proverb> proverbs = dbHelper.getFilteredProverbs(activeCategory, activeQuery);
        adapter.setProverbs(proverbs);

        boolean hasCategory = !activeCategory.equalsIgnoreCase("All");
        boolean hasQuery = !activeQuery.isEmpty();

        if (hasCategory || hasQuery) {
            filterLabel.setText(getString(R.string.search_results_count, proverbs.size()));
            filterBar.setVisibility(View.VISIBLE);
        } else {
            filterBar.setVisibility(View.GONE);
        }

        boolean isEmpty = proverbs.isEmpty();
        recyclerView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        emptyView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        if (isEmpty) {
            emptyView.setText(hasQuery
                    ? getString(R.string.search_no_results, activeQuery)
                    : getString(R.string.browse_empty_message));
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
