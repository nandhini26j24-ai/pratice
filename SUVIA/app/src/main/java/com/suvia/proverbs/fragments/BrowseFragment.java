package com.suvia.proverbs.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.suvia.proverbs.R;

/**
 * Browse screen accepting optional category or search query arguments from HomeFragment.
 */
public class BrowseFragment extends Fragment {

    private static final String ARG_CATEGORY = "arg_category";
    private static final String ARG_QUERY = "arg_query";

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

        Bundle args = getArguments();
        if (args == null) {
            return;
        }

        TextView filterLabel = view.findViewById(R.id.tv_browse_filter);
        String category = args.getString(ARG_CATEGORY);
        String query = args.getString(ARG_QUERY);

        if (category != null && !category.isEmpty()) {
            filterLabel.setText(getString(R.string.browse_filter_category, category));
            filterLabel.setVisibility(View.VISIBLE);
        } else if (query != null && !query.isEmpty()) {
            filterLabel.setText(getString(R.string.browse_filter_search, query));
            filterLabel.setVisibility(View.VISIBLE);
        }
    }
}
