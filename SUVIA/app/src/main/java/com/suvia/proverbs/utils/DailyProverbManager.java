package com.suvia.proverbs.utils;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.Nullable;

import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.Proverb;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Selects one proverb per calendar day, persists it in SharedPreferences so it
 * stays the same all day, and rotates to a new proverb on the next day.
 */
public class DailyProverbManager {

    private static final String PREFS_NAME = "suvia_prefs";
    private static final String KEY_DAILY_DATE = "daily_proverb_date";
    private static final String KEY_DAILY_ID = "daily_proverb_id";
    private static final String KEY_DAILY_INDEX = "daily_proverb_index";

    @Nullable
    public static Proverb getDailyProverb(Context context, SuviaDbHelper dbHelper) {
        List<Proverb> allProverbs = dbHelper.getAllProverbs();
        if (allProverbs.isEmpty()) {
            return null;
        }

        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        String savedDate = prefs.getString(KEY_DAILY_DATE, "");
        int savedId = prefs.getInt(KEY_DAILY_ID, -1);

        if (today.equals(savedDate) && savedId != -1) {
            Proverb existing = dbHelper.getProverbById(savedId);
            if (existing != null) {
                return existing;
            }
        }

        int lastIndex = prefs.getInt(KEY_DAILY_INDEX, -1);
        int nextIndex = (lastIndex + 1) % allProverbs.size();
        Proverb todayProverb = allProverbs.get(nextIndex);

        prefs.edit()
                .putString(KEY_DAILY_DATE, today)
                .putInt(KEY_DAILY_ID, todayProverb.getId())
                .putInt(KEY_DAILY_INDEX, nextIndex)
                .apply();

        return todayProverb;
    }
}
