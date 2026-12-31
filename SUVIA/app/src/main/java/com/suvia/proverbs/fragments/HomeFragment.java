package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.suvia.proverbs.R;
import com.suvia.proverbs.activities.CategoriesActivity;
import com.suvia.proverbs.activities.MainActivity;
import com.suvia.proverbs.activities.ProverbDetailActivity;
import com.suvia.proverbs.activities.SettingsActivity;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.utils.DailyProverbManager;

/**
 * Home screen showing the Proverb of the Day (kept constant per calendar day),
 * search bar, category chips, and quick-action cards connected to their screens.
 */
public class HomeFragment extends Fragment {

    private SuviaDbHelper dbHelper;
    private Proverb dailyProverb;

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
        dbHelper = new SuviaDbHelper(requireContext());

        // Bind Proverb of the Day from SQLite / DailyProverbManager
        dailyProverb = DailyProverbManager.getDailyProverb(requireContext(), dbHelper);
        if (dailyProverb != null) {
            TextView tamilView = view.findViewById(R.id.tv_daily_tamil);
            TextView translitView = view.findViewById(R.id.tv_daily_transliteration);
            TextView englishView = view.findViewById(R.id.tv_daily_english);

            tamilView.setText(dailyProverb.getTamilText());
            translitView.setText(dailyProverb.getTransliteration());
            englishView.setText(dailyProverb.getEnglishText());

            view.findViewById(R.id.card_daily_proverb).setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, dailyProverb.getId());
                startActivity(intent);
            });
        }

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

        // Category chips navigate to Browse screen using canonical SQLite category keys
        // (so filtering works accurately in both English and Tamil UI modes).
        String[] canonicalCategories = {
                "All", "Wisdom", "Hard Work", "Patience", "Friendship", "Family", "Education"
        };
        ChipGroup chipGroup = view.findViewById(R.id.chip_group_categories);
        for (int i = 0; i < chipGroup.getChildCount(); i++) {
            View child = chipGroup.getChildAt(i);
            if (child instanceof Chip) {
                final String categoryKey = (i < canonicalCategories.length)
                        ? canonicalCategories[i]
                        : "All";
                child.setOnClickListener(v -> mainActivity.openBrowse(categoryKey, null));
            }
        }

        // Daily proverb action buttons
        view.findViewById(R.id.btn_home_browse).setOnClickListener(v ->
                mainActivity.openTab(R.id.nav_browse));

        view.findViewById(R.id.btn_home_quiz).setOnClickListener(v ->
                mainActivity.openTab(R.id.nav_quiz));

        // Random proverb button picks a proverb from SQLite and opens its details screen
        view.findViewById(R.id.btn_random_proverb).setOnClickListener(v -> {
            Proverb randomProverb = dbHelper.getRandomProverb();
            if (randomProverb != null) {
                Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, randomProverb.getId());
                startActivity(intent);
            }
        });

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

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
