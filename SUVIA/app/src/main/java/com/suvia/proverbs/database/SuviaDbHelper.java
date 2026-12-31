package com.suvia.proverbs.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.suvia.proverbs.models.Proverb;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles SQLite database creation and basic CRUD operations for SUVIA proverbs.
 */
public class SuviaDbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "suvia_proverbs.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_PROVERBS = "proverbs";
    public static final String COL_ID = "id";
    public static final String COL_TAMIL = "tamil_text";
    public static final String COL_TRANSLITERATION = "transliteration";
    public static final String COL_ENGLISH = "english_text";
    public static final String COL_MEANING = "meaning";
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
                + COL_CATEGORY + " TEXT NOT NULL, "
                + COL_FAVORITE + " INTEGER NOT NULL DEFAULT 0"
                + ")";
        db.execSQL(createTableSql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROVERBS);
        onCreate(db);
    }

    public long insertProverb(Proverb proverb) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_TAMIL, proverb.getTamilText());
        values.put(COL_TRANSLITERATION, proverb.getTransliteration());
        values.put(COL_ENGLISH, proverb.getEnglishText());
        values.put(COL_MEANING, proverb.getMeaning());
        values.put(COL_CATEGORY, proverb.getCategory());
        values.put(COL_FAVORITE, proverb.isFavorite() ? 1 : 0);
        return db.insert(TABLE_PROVERBS, null, values);
    }

    public List<Proverb> getAllProverbs() {
        List<Proverb> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_PROVERBS, null, null, null, null, null, COL_ID + " ASC");
        try {
            while (cursor.moveToNext()) {
                list.add(readProverb(cursor));
            }
        } finally {
            cursor.close();
        }
        return list;
    }

    public int updateFavorite(int id, boolean isFavorite) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FAVORITE, isFavorite ? 1 : 0);
        return db.update(TABLE_PROVERBS, values, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }

    private Proverb readProverb(Cursor cursor) {
        int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
        String tamil = cursor.getString(cursor.getColumnIndexOrThrow(COL_TAMIL));
        String translit = cursor.getString(cursor.getColumnIndexOrThrow(COL_TRANSLITERATION));
        String english = cursor.getString(cursor.getColumnIndexOrThrow(COL_ENGLISH));
        String meaning = cursor.getString(cursor.getColumnIndexOrThrow(COL_MEANING));
        String category = cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY));
        boolean fav = cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1;
        return new Proverb(id, tamil, translit, english, meaning, category, fav);
    }
}
