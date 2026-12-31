package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.suvia.proverbs.R;
import com.suvia.proverbs.activities.ProverbDetailActivity;
import com.suvia.proverbs.adapters.ProverbAdapter;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.Proverb;

import java.util.List;

/**
 * Displays all favourite proverbs saved in SQLite and allows removing them with one tap.
 */
public class FavoritesFragment extends Fragment {

    private SuviaDbHelper dbHelper;
    private ProverbAdapter adapter;
    private RecyclerView recyclerView;
    private LinearLayout emptyState;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = new SuviaDbHelper(requireContext());
        recyclerView = view.findViewById(R.id.rv_favorites);
        emptyState = view.findViewById(R.id.layout_favorites_empty);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new ProverbAdapter(
                proverb -> {
                    Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
                    intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, proverb.getId());
                    startActivity(intent);
                },
                proverb -> {
                    dbHelper.removeFavorite(proverb.getId());
                    loadFavorites();
                }
        );
        recyclerView.setAdapter(adapter);
        loadFavorites();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (dbHelper != null) {
            loadFavorites();
        }
    }

    private void loadFavorites() {
        List<Proverb> favorites = dbHelper.getFavoriteProverbs();
        adapter.setProverbs(favorites);

        boolean isEmpty = favorites.isEmpty();
        recyclerView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        emptyState.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
