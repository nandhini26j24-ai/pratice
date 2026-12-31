package com.suvia.proverbs.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.suvia.proverbs.models.Category;
import com.suvia.proverbs.models.Proverb;
import com.suvia.proverbs.models.QuizResult;

import java.util.ArrayList;
import java.util.List;

/**
 * SQLiteOpenHelper for SUVIA storing:
 * 1. categories
 * 2. proverbs
 * 3. favourites
 * 4. quiz_results
 */
public class SuviaDbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "suvia_proverbs.db";
    public static final int DATABASE_VERSION = 4;

    // Categories table
    public static final String TABLE_CATEGORIES = "categories";
    public static final String COL_CAT_ID = "id";
    public static final String COL_CAT_NAME = "name";
    public static final String COL_CAT_TAMIL = "tamil_name";
    public static final String COL_CAT_SUBTITLE = "subtitle";

    // Proverbs table
    public static final String TABLE_PROVERBS = "proverbs";
    public static final String COL_ID = "id";
    public static final String COL_TAMIL = "tamil_text";
    public static final String COL_TRANSLITERATION = "transliteration";
    public static final String COL_ENGLISH = "english_text";
    public static final String COL_TAMIL_MEANING = "tamil_meaning";
    public static final String COL_MEANING = "meaning";
    public static final String COL_EXAMPLE = "example_usage";
    public static final String COL_CATEGORY = "category";
    public static final String COL_FAVORITE = "is_favorite";

    // Favourites table
    public static final String TABLE_FAVOURITES = "favourites";
    public static final String COL_FAV_ID = "id";
    public static final String COL_FAV_PROVERB_ID = "proverb_id";
    public static final String COL_FAV_SAVED_AT = "saved_at";

    // Quiz results table
    public static final String TABLE_QUIZ_RESULTS = "quiz_results";
    public static final String COL_QUIZ_ID = "id";
    public static final String COL_QUIZ_SCORE = "score";
    public static final String COL_QUIZ_TOTAL = "total_questions";
    public static final String COL_QUIZ_COMPLETED_AT = "completed_at";

    public SuviaDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_CATEGORIES + " ("
                + COL_CAT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_CAT_NAME + " TEXT NOT NULL UNIQUE, "
                + COL_CAT_TAMIL + " TEXT NOT NULL, "
                + COL_CAT_SUBTITLE + " TEXT DEFAULT ''"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_PROVERBS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TAMIL + " TEXT NOT NULL, "
                + COL_TRANSLITERATION + " TEXT NOT NULL, "
                + COL_ENGLISH + " TEXT NOT NULL, "
                + COL_TAMIL_MEANING + " TEXT DEFAULT '', "
                + COL_MEANING + " TEXT NOT NULL, "
                + COL_EXAMPLE + " TEXT DEFAULT '', "
                + COL_CATEGORY + " TEXT NOT NULL, "
                + COL_FAVORITE + " INTEGER NOT NULL DEFAULT 0"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_FAVOURITES + " ("
                + COL_FAV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_FAV_PROVERB_ID + " INTEGER NOT NULL UNIQUE, "
                + COL_FAV_SAVED_AT + " INTEGER NOT NULL, "
                + "FOREIGN KEY(" + COL_FAV_PROVERB_ID + ") REFERENCES "
                + TABLE_PROVERBS + "(" + COL_ID + ") ON DELETE CASCADE"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_QUIZ_RESULTS + " ("
                + COL_QUIZ_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_QUIZ_SCORE + " INTEGER NOT NULL, "
                + COL_QUIZ_TOTAL + " INTEGER NOT NULL, "
                + COL_QUIZ_COMPLETED_AT + " INTEGER NOT NULL"
                + ")");

        db.execSQL("CREATE INDEX idx_proverbs_category ON " + TABLE_PROVERBS + "(" + COL_CATEGORY + ")");

        seedCategories(db);
        seedStarterProverbs(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVOURITES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUIZ_RESULTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROVERBS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        onCreate(db);
    }

    private void seedCategories(SQLiteDatabase db) {
        db.beginTransaction();
        try {
            insertCategoryInternal(db, new Category("All", "அனைத்தும்", "Explore all proverbs"));
            insertCategoryInternal(db, new Category("Wisdom", "அறிவு", "Life lessons & insight"));
            insertCategoryInternal(db, new Category("Hard Work", "உழைப்பு", "Effort & perseverance"));
            insertCategoryInternal(db, new Category("Patience", "பொறுமை", "Calmness & timing"));
            insertCategoryInternal(db, new Category("Friendship", "நட்பு", "Trust & companionship"));
            insertCategoryInternal(db, new Category("Family", "குடும்பம்", "Love & unity"));
            insertCategoryInternal(db, new Category("Education", "கல்வி", "Learning & growth"));
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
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

    // ---------- Categories ----------

    private long insertCategoryInternal(SQLiteDatabase db, Category category) {
        ContentValues values = new ContentValues();
        values.put(COL_CAT_NAME, category.getName());
        values.put(COL_CAT_TAMIL, category.getTamilName());
        values.put(COL_CAT_SUBTITLE, category.getSubtitle());
        return db.insertWithOnConflict(TABLE_CATEGORIES, null, values, SQLiteDatabase.CONFLICT_IGNORE);
    }

    public long insertCategory(Category category) {
        return insertCategoryInternal(getWritableDatabase(), category);
    }

    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_CATEGORIES, null, null, null, null, null, COL_CAT_ID + " ASC");
        try {
            while (cursor.moveToNext()) {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_CAT_NAME));
                String tamil = cursor.getString(cursor.getColumnIndexOrThrow(COL_CAT_TAMIL));
                String subtitle = cursor.getString(cursor.getColumnIndexOrThrow(COL_CAT_SUBTITLE));
                list.add(new Category(name, tamil, subtitle));
            }
        } finally {
            cursor.close();
        }
        return list;
    }

    // ---------- Proverbs ----------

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

    @Nullable
    public Proverb getRandomProverb() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_PROVERBS + " ORDER BY RANDOM() LIMIT 1",
                null
        );
        try {
            if (cursor.moveToFirst()) {
                return readProverb(cursor);
            }
        } finally {
            cursor.close();
        }
        return null;
    }

    public List<Proverb> getProverbsByCategory(String category) {
        if (category == null || category.trim().isEmpty() || category.equalsIgnoreCase("All")) {
            return getAllProverbs();
        }
        return queryProverbs(COL_CATEGORY + " = ?", new String[]{category});
    }

    public List<Proverb> searchProverbs(String query) {
        return getFilteredProverbs("All", query);
    }

    /**
     * Loads proverbs from SQLite filtered by optional category and search query.
     */
    public List<Proverb> getFilteredProverbs(@Nullable String category, @Nullable String query) {
        boolean hasCategory = category != null
                && !category.trim().isEmpty()
                && !category.equalsIgnoreCase("All");
        boolean hasQuery = query != null && !query.trim().isEmpty();

        if (!hasCategory && !hasQuery) {
            return getAllProverbs();
        }
        if (hasCategory && !hasQuery) {
            return getProverbsByCategory(category.trim());
        }

        String pattern = "%" + query.trim() + "%";
        String searchClause = "(" + COL_TAMIL + " LIKE ? OR "
                + COL_TRANSLITERATION + " LIKE ? OR "
                + COL_ENGLISH + " LIKE ? OR "
                + COL_TAMIL_MEANING + " LIKE ? OR "
                + COL_MEANING + " LIKE ? OR "
                + COL_CATEGORY + " LIKE ?)";

        if (!hasCategory) {
            return queryProverbs(searchClause, new String[]{pattern, pattern, pattern, pattern, pattern, pattern});
        }

        String selection = COL_CATEGORY + " = ? AND " + searchClause;
        String[] args = new String[]{category.trim(), pattern, pattern, pattern, pattern, pattern, pattern};
        return queryProverbs(selection, args);
    }

    // ---------- Favourites ----------

    public void addFavorite(int proverbId) {
        updateFavorite(proverbId, true);
    }

    public void removeFavorite(int proverbId) {
        updateFavorite(proverbId, false);
    }

    public int updateFavorite(int proverbId, boolean isFavorite) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues flagValues = new ContentValues();
        flagValues.put(COL_FAVORITE, isFavorite ? 1 : 0);

        int rows;
        db.beginTransaction();
        try {
            rows = db.update(TABLE_PROVERBS, flagValues, COL_ID + " = ?", new String[]{String.valueOf(proverbId)});
            if (isFavorite) {
                ContentValues favValues = new ContentValues();
                favValues.put(COL_FAV_PROVERB_ID, proverbId);
                favValues.put(COL_FAV_SAVED_AT, System.currentTimeMillis());
                db.insertWithOnConflict(TABLE_FAVOURITES, null, favValues, SQLiteDatabase.CONFLICT_REPLACE);
            } else {
                db.delete(TABLE_FAVOURITES, COL_FAV_PROVERB_ID + " = ?", new String[]{String.valueOf(proverbId)});
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        return rows;
    }

    public List<Proverb> getFavoriteProverbs() {
        List<Proverb> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String sql = "SELECT p.* FROM " + TABLE_PROVERBS + " p "
                + "INNER JOIN " + TABLE_FAVOURITES + " f ON p." + COL_ID + " = f." + COL_FAV_PROVERB_ID + " "
                + "ORDER BY f." + COL_FAV_SAVED_AT + " DESC";
        Cursor cursor = db.rawQuery(sql, null);
        try {
            while (cursor.moveToNext()) {
                list.add(readProverb(cursor));
            }
        } finally {
            cursor.close();
        }
        return list;
    }

    // ---------- Quiz Results ----------

    public long insertQuizResult(int score, int totalQuestions) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_QUIZ_SCORE, score);
        values.put(COL_QUIZ_TOTAL, totalQuestions);
        values.put(COL_QUIZ_COMPLETED_AT, System.currentTimeMillis());
        return db.insert(TABLE_QUIZ_RESULTS, null, values);
    }

    public List<QuizResult> getAllQuizResults() {
        List<QuizResult> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_QUIZ_RESULTS,
                null,
                null,
                null,
                null,
                null,
                COL_QUIZ_COMPLETED_AT + " DESC"
        );
        try {
            while (cursor.moveToNext()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_ID));
                int score = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_SCORE));
                int total = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_TOTAL));
                long completedAt = cursor.getLong(cursor.getColumnIndexOrThrow(COL_QUIZ_COMPLETED_AT));
                list.add(new QuizResult(id, score, total, completedAt));
            }
        } finally {
            cursor.close();
        }
        return list;
    }

    @Nullable
    public QuizResult getBestQuizResult() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_QUIZ_RESULTS,
                null,
                null,
                null,
                null,
                null,
                COL_QUIZ_SCORE + " DESC, " + COL_QUIZ_COMPLETED_AT + " DESC",
                "1"
        );
        try {
            if (cursor.moveToFirst()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_ID));
                int score = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_SCORE));
                int total = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_TOTAL));
                long completedAt = cursor.getLong(cursor.getColumnIndexOrThrow(COL_QUIZ_COMPLETED_AT));
                return new QuizResult(id, score, total, completedAt);
            }
        } finally {
            cursor.close();
        }
        return null;
    }

    public int clearQuizResults() {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_QUIZ_RESULTS, null, null);
    }

    // ---------- Internal Helpers ----------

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
        values.put(COL_TAMIL_MEANING, proverb.getTamilMeaning());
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
        String tamilMeaning = cursor.getString(cursor.getColumnIndexOrThrow(COL_TAMIL_MEANING));
        String meaning = cursor.getString(cursor.getColumnIndexOrThrow(COL_MEANING));
        String example = cursor.getString(cursor.getColumnIndexOrThrow(COL_EXAMPLE));
        String category = cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY));
        boolean fav = cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE)) == 1;
        return new Proverb(id, tamil, translit, english, tamilMeaning, meaning, example, category, fav);
    }
}
