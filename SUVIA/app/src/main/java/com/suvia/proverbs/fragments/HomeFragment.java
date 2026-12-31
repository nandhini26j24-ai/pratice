package com.suvia.proverbs.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.suvia.proverbs.R;

/**
 * Home screen showing the daily proverb, search bar, category chips,
 * and quick-action cards for Categories, Favorites, Quiz, and Settings.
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

        BottomNavigationView bottomNav = requireActivity().findViewById(R.id.bottom_navigation);

        view.findViewById(R.id.btn_home_browse).setOnClickListener(v ->
                bottomNav.setSelectedItemId(R.id.nav_browse));

        view.findViewById(R.id.btn_home_quiz).setOnClickListener(v ->
                bottomNav.setSelectedItemId(R.id.nav_quiz));

        view.findViewById(R.id.card_action_categories).setOnClickListener(v ->
                bottomNav.setSelectedItemId(R.id.nav_browse));

        view.findViewById(R.id.card_action_favorites).setOnClickListener(v ->
                bottomNav.setSelectedItemId(R.id.nav_favorites));

        view.findViewById(R.id.card_action_quiz).setOnClickListener(v ->
                bottomNav.setSelectedItemId(R.id.nav_quiz));

        View.OnClickListener settingsClick = v -> Toast.makeText(
                requireContext(),
                R.string.msg_settings_coming_soon,
                Toast.LENGTH_SHORT
        ).show();

        view.findViewById(R.id.card_action_settings).setOnClickListener(settingsClick);
        view.findViewById(R.id.btn_home_settings_icon).setOnClickListener(settingsClick);
    }
}
