package com.suvia.proverbs.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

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
 * Displays a searchable, readable list of Tamil and English proverbs loaded from SQLite.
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

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new ProverbAdapter(proverb -> {
            Intent intent = new Intent(requireContext(), ProverbDetailActivity.class);
            intent.putExtra(ProverbDetailActivity.EXTRA_PROVERB_ID, proverb.getId());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        view.findViewById(R.id.btn_clear_filter).setOnClickListener(v -> {
            searchInput.setText("");
            filterBar.setVisibility(View.GONE);
            updateList(dbHelper.getAllProverbs());
        });

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String text = s.toString().trim();
                if (text.isEmpty()) {
                    filterBar.setVisibility(View.GONE);
                    updateList(dbHelper.getAllProverbs());
                } else {
                    filterLabel.setText(getString(R.string.browse_filter_search, text));
                    filterBar.setVisibility(View.VISIBLE);
                    updateList(dbHelper.searchProverbs(text));
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        applyInitialArguments();
    }

    private void applyInitialArguments() {
        Bundle args = getArguments();
        if (args == null) {
            updateList(dbHelper.getAllProverbs());
            return;
        }

        String category = args.getString(ARG_CATEGORY);
        String query = args.getString(ARG_QUERY);

        if (category != null && !category.isEmpty() && !category.equalsIgnoreCase("All")) {
            filterLabel.setText(getString(R.string.browse_filter_category, category));
            filterBar.setVisibility(View.VISIBLE);
            updateList(dbHelper.getProverbsByCategory(category));
        } else if (query != null && !query.isEmpty()) {
            searchInput.setText(query);
        } else {
            updateList(dbHelper.getAllProverbs());
        }
    }

    private void updateList(List<Proverb> proverbs) {
        adapter.setProverbs(proverbs);
        boolean isEmpty = proverbs.isEmpty();
        recyclerView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        emptyView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
