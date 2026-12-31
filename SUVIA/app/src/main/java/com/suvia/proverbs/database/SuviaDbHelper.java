package com.suvia.proverbs.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.suvia.proverbs.models.Proverb;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles SQLite database creation, seeding, and simple CRUD operations for SUVIA proverbs.
 */
public class SuviaDbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "suvia_proverbs.db";
    public static final int DATABASE_VERSION = 2;

    public static final String TABLE_PROVERBS = "proverbs";
    public static final String COL_ID = "id";
    public static final String COL_TAMIL = "tamil_text";
    public static final String COL_TRANSLITERATION = "transliteration";
    public static final String COL_ENGLISH = "english_text";
    public static final String COL_MEANING = "meaning";
    public static final String COL_EXAMPLE = "example_usage";
    public static final String COL_CATEGORY = "category";
    public static final String COL_FAVORITE = "is_favorite";

    public SuviaDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableSql = "CREATE TABLE " + TABLE_PROVERBS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TAMIL + " TEXT NOT NULL, "
                + COL_TRANSLITERATION + " TEXT NOT NULL, "
                + COL_ENGLISH + " TEXT NOT NULL, "
                + COL_MEANING + " TEXT NOT NULL, "
                + COL_EXAMPLE + " TEXT DEFAULT '', "
                + COL_CATEGORY + " TEXT NOT NULL, "
                + COL_FAVORITE + " INTEGER NOT NULL DEFAULT 0"
                + ")";
        db.execSQL(createTableSql);
        seedStarterProverbs(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROVERBS);
        onCreate(db);
    }

    private void seedStarterProverbs(SQLiteDatabase db) {
        db.beginTransaction();
        try {
            for (Proverb proverb : ProverbSeedData.getStarterProverbs()) {
                db.insert(TABLE_PROVERBS, null, toContentValues(proverb));
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    public long insertProverb(Proverb proverb) {
        SQLiteDatabase db = getWritableDatabase();
        return db.insert(TABLE_PROVERBS, null, toContentValues(proverb));
    }

    public List<Proverb> getAllProverbs() {
        return queryProverbs(null, null);
    }

    @Nullable
    public Proverb getProverbById(int id) {
        List<Proverb> result = queryProverbs(COL_ID + " = ?", new String[]{String.valueOf(id)});
        return result.isEmpty() ? null : result.get(0);
    }

    public List<Proverb> getProverbsByCategory(String category) {
        if (category == null || category.trim().isEmpty() || category.equalsIgnoreCase("All")) {
            return getAllProverbs();
        }
        return queryProverbs(COL_CATEGORY + " = ?", new String[]{category});
    }

    public List<Proverb> getFavoriteProverbs() {
        return queryProverbs(COL_FAVORITE + " = ?", new String[]{"1"});
    }

    public List<Proverb> searchProverbs(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllProverbs();
        }
        String pattern = "%" + query.trim() + "%";
        String selection = COL_TAMIL + " LIKE ? OR "
                + COL_TRANSLITERATION + " LIKE ? OR "
                + COL_ENGLISH + " LIKE ? OR "
                + COL_MEANING + " LIKE ? OR "
                + COL_CATEGORY + " LIKE ?";
        String[] args = new String[]{pattern, pattern, pattern, pattern, pattern};
        return queryProverbs(selection, args);
    }

    public int updateFavorite(int id, boolean isFavorite) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FAVORITE, isFavorite ? 1 : 0);
        return db.update(TABLE_PROVERBS, values, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }

    private List<Proverb> queryProverbs(String selection, String[] selectionArgs) {
        List<Proverb> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_PROVERBS, null, selection, selectionArgs, null, null, COL_ID + " ASC");
        try {
            while (cursor.moveToNext()) {
                list.add(readProverb(cursor));
            }
        } finally {
            cursor.close();
        }
        return list;
    }

    private ContentValues toContentValues(Proverb proverb) {
        ContentValues values = new ContentValues();
        values.put(COL_TAMIL, proverb.getTamilText());
        values.put(COL_TRANSLITERATION, proverb.getTransliteration());
        values.put(COL_ENGLISH, proverb.getEnglishText());
        values.put(COL_MEANING, proverb.getMeaning());
        values.put(COL_EXAMPLE, proverb.getExampleUsage());
        values.put(COL_CATEGORY, proverb.getCategory());
        values.put(COL_FAVORITE, proverb.isFavorite() ? 1 : 0);
        return values;
    }

    private Proverb readProverb(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
        String tamil = cursor.getString(cursor.getColumnIndexOrThrow(COL_TAMIL));
        String translit = cursor.getString(cursor.getColumnIndexOrThrow(COL_TRANSLITERATION));
        String english = cursor.getString(cursor.getColumnIndexOrThrow(COL_ENGLISH));
        String meaning = cursor.getString(cursor.getColumnIndexOrThrow(COL_MEANING));
        String example = cursor.getString(cursor.getColumnIndexOrThrow(COL_EXAMPLE));
        String category = cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY));
        boolean fav = cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1;
        return new Proverb(id, tamil, translit, english, meaning, example, category, fav);
    }
}
