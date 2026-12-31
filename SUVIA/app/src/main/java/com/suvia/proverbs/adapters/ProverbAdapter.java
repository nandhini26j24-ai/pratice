package com.suvia.proverbs.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.suvia.proverbs.R;
import com.suvia.proverbs.models.Proverb;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView adapter for displaying Tamil & English proverbs with an inline favourite toggle.
 */
public class ProverbAdapter extends RecyclerView.Adapter<ProverbAdapter.ProverbViewHolder> {

    public interface OnProverbClickListener {
        void onProverbClick(Proverb proverb);
    }

    public interface OnFavoriteToggleListener {
        void onFavoriteToggle(Proverb proverb);
    }

    private final List<Proverb> proverbs = new ArrayList<>();
    private final OnProverbClickListener clickListener;
    @Nullable
    private final OnFavoriteToggleListener favoriteListener;

    public ProverbAdapter(OnProverbClickListener clickListener) {
        this(clickListener, null);
    }

    public ProverbAdapter(OnProverbClickListener clickListener,
                          @Nullable OnFavoriteToggleListener favoriteListener) {
        this.clickListener = clickListener;
        this.favoriteListener = favoriteListener;
    }

    public void setProverbs(List<Proverb> newProverbs) {
        proverbs.clear();
        if (newProverbs != null) {
            proverbs.addAll(newProverbs);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProverbViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_proverb_card, parent, false);
        return new ProverbViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProverbViewHolder holder, int position) {
        Proverb proverb = proverbs.get(position);
        holder.tamilText.setText(proverb.getTamilText());
        holder.translitText.setText(proverb.getTransliteration());
        holder.englishText.setText(proverb.getEnglishText());
        holder.categoryText.setText(proverb.getCategory());

        holder.favoriteButton.setImageResource(
                proverb.isFavorite() ? R.drawable.ic_favorite : R.drawable.ic_favorite_border
        );
        holder.favoriteButton.setOnClickListener(v -> {
            if (favoriteListener != null) {
                favoriteListener.onFavoriteToggle(proverb);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onProverbClick(proverb);
            }
        });
    }

    @Override
    public int getItemCount() {
        return proverbs.size();
    }

    static class ProverbViewHolder extends RecyclerView.ViewHolder {
        final TextView tamilText;
        final TextView translitText;
        final TextView englishText;
        final TextView categoryText;
        final ImageButton favoriteButton;

        ProverbViewHolder(@NonNull View itemView) {
            super(itemView);
            tamilText = itemView.findViewById(R.id.tv_item_tamil);
            translitText = itemView.findViewById(R.id.tv_item_transliteration);
            englishText = itemView.findViewById(R.id.tv_item_english);
            categoryText = itemView.findViewById(R.id.tv_item_category);
            favoriteButton = itemView.findViewById(R.id.btn_item_favorite);
        }
    }
}
