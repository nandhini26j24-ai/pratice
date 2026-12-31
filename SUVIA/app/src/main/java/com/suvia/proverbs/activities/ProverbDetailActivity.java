package com.suvia.proverbs.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.utils.LanguageManager;

/**
 * Displays full details for one proverb: Tamil text, transliteration,
 * English equivalent, meaning, example usage, favorite toggle, and share action.
 */
public class ProverbDetailActivity extends AppCompatActivity {

    public static final String EXTRA_PROVERB_ID = "extra_proverb_id";

    private SuviaDbHelper dbHelper;
    private Proverb proverb;
    private MaterialButton favoriteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LanguageManager.applySavedLanguage(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proverb_detail);

        MaterialToolbar toolbar = findViewById(R.id.detail_toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new SuviaDbHelper(this);
        int proverbId = getIntent().getIntExtra(EXTRA_PROVERB_ID, -1);
        proverb = dbHelper.getProverbById(proverbId);

        if (proverb == null) {
            Toast.makeText(this, R.string.msg_proverb_not_found, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView categoryView = findViewById(R.id.tv_detail_category);
        TextView tamilView = findViewById(R.id.tv_detail_tamil);
        TextView translitView = findViewById(R.id.tv_detail_transliteration);
        TextView englishView = findViewById(R.id.tv_detail_english);
        TextView tamilMeaningView = findViewById(R.id.tv_detail_tamil_meaning);
        TextView meaningView = findViewById(R.id.tv_detail_meaning);
        TextView exampleView = findViewById(R.id.tv_detail_example);
        favoriteButton = findViewById(R.id.btn_detail_favorite);
        MaterialButton shareButton = findViewById(R.id.btn_detail_share);

        categoryView.setText(proverb.getCategory());
        tamilView.setText(proverb.getTamilText());
        translitView.setText(proverb.getTransliteration());
        englishView.setText(proverb.getEnglishText());
        tamilMeaningView.setText(proverb.getTamilMeaning());
        meaningView.setText(proverb.getMeaning());
        exampleView.setText(proverb.getExampleUsage());

        updateFavoriteButton();

        favoriteButton.setOnClickListener(v -> {
            boolean newState = !proverb.isFavorite();
            proverb.setFavorite(newState);
            dbHelper.updateFavorite(proverb.getId(), newState);
            updateFavoriteButton();
        });

        shareButton.setOnClickListener(v -> shareProverb());
    }

    private void updateFavoriteButton() {
        favoriteButton.setText(
                proverb.isFavorite() ? R.string.action_remove_favorite : R.string.action_add_favorite
        );
    }

    private void shareProverb() {
        String shareText = proverb.getTamilText() + "\n"
                + proverb.getTransliteration() + "\n\n"
                + proverb.getEnglishText() + "\n\n"
                + "Meaning: " + proverb.getMeaning() + "\n"
                + "Example: " + proverb.getExampleUsage() + "\n\n"
                + "— Shared from SUVIA";
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(shareIntent, getString(R.string.action_share)));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
