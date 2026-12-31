package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.suvia.proverbs.R;
import com.suvia.proverbs.activities.CategoriesActivity;
import com.suvia.proverbs.activities.MainActivity;
import com.suvia.proverbs.activities.SettingsActivity;

/**
 * Home screen showing the daily proverb, search bar, category chips,
 * and quick-action cards connected to their corresponding screens.
 */
public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MainActivity mainActivity = (MainActivity) requireActivity();

        // Search input submits to Browse screen with query
        EditText searchInput = view.findViewById(R.id.et_home_search);
        searchInput.setOnEditorActionListener((textView, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String query = searchInput.getText().toString().trim();
                mainActivity.openBrowse(null, query.isEmpty() ? null : query);
                return true;
            }
            return false;
        });

        // Category chips navigate to Browse screen filtered by selected category
        ChipGroup chipGroup = view.findViewById(R.id.chip_group_categories);
        for (int i = 0; i < chipGroup.getChildCount(); i++) {
            View child = chipGroup.getChildAt(i);
            if (child instanceof Chip) {
                Chip chip = (Chip) child;
                chip.setOnClickListener(v -> {
                    String selectedCategory = chip.getText().toString();
                    mainActivity.openBrowse(selectedCategory, null);
                });
            }
        }

        // Daily proverb action buttons
        view.findViewById(R.id.btn_home_browse).setOnClickListener(v ->
                mainActivity.openTab(R.id.nav_browse));

        view.findViewById(R.id.btn_home_quiz).setOnClickListener(v ->
                mainActivity.openTab(R.id.nav_quiz));

        // 2x2 Explore cards
        view.findViewById(R.id.card_action_categories).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), CategoriesActivity.class)));

        view.findViewById(R.id.card_action_favorites).setOnClickListener(v ->
                mainActivity.openTab(R.id.nav_favorites));

        view.findViewById(R.id.card_action_quiz).setOnClickListener(v ->
                mainActivity.openTab(R.id.nav_quiz));

        // Settings icon and card open SettingsActivity
        View.OnClickListener openSettings = v ->
                startActivity(new Intent(requireContext(), SettingsActivity.class));

        view.findViewById(R.id.card_action_settings).setOnClickListener(openSettings);
        view.findViewById(R.id.btn_home_settings_icon).setOnClickListener(openSettings);
    }
}
