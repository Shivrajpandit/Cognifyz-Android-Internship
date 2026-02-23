package com.example.basicdatabaseusage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Step 1 — Database helper class.
 * Manages SQLite database creation and version management.
 * Table: user_preferences
 * Columns: id, username, theme, font_size, notifications_on, created_at
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    // ── Database metadata ──
    private static final String DB_NAME    = "cognifyz_prefs.db";
    private static final int    DB_VERSION = 1;

    // ── Table & Column names ──
    public static final String TABLE_PREFS      = "user_preferences";
    public static final String COL_ID           = "id";
    public static final String COL_USERNAME     = "username";
    public static final String COL_THEME        = "theme";
    public static final String COL_FONT_SIZE    = "font_size";
    public static final String COL_NOTIFS       = "notifications_on";
    public static final String COL_CREATED_AT   = "created_at";

    // ── CREATE TABLE statement ──
    private static final String SQL_CREATE_TABLE =
            "CREATE TABLE " + TABLE_PREFS + " ("
            + COL_ID         + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COL_USERNAME   + " TEXT NOT NULL, "
            + COL_THEME      + " TEXT NOT NULL DEFAULT 'Dark', "
            + COL_FONT_SIZE  + " TEXT NOT NULL DEFAULT 'Medium', "
            + COL_NOTIFS     + " INTEGER NOT NULL DEFAULT 1, "
            + COL_CREATED_AT + " TEXT NOT NULL"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Step 1 — Define table structure on first creation
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop and recreate on version bump (simple strategy for development)
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PREFS);
        onCreate(db);
    }

    // ════════════════════════════════════════════════
    //  Step 2 — CRUD operations
    // ════════════════════════════════════════════════

    /**
     * INSERT a new user preference record.
     * @return the row id of the newly inserted row, or -1 on error.
     */
    public long insertPreference(UserPreference pref) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = toContentValues(pref);
        long id = db.insert(TABLE_PREFS, null, values);
        db.close();
        return id;
    }

    /**
     * UPDATE an existing preference record by id.
     * @return number of rows affected.
     */
    public int updatePreference(UserPreference pref) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = toContentValues(pref);
        int rows = db.update(TABLE_PREFS, values,
                COL_ID + "=?", new String[]{String.valueOf(pref.getId())});
        db.close();
        return rows;
    }

    /**
     * DELETE a preference record by id.
     */
    public void deletePreference(long id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_PREFS, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    /**
     * DELETE all records from the table.
     */
    public void deleteAll() {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_PREFS, null, null);
        db.close();
    }

    /**
     * READ all preference records, most-recent first.
     */
    public List<UserPreference> getAllPreferences() {
        List<UserPreference> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_PREFS, null, null, null, null, null,
                COL_ID + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                list.add(fromCursor(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return list;
    }

    /**
     * READ the total count of records in the table.
     */
    public int getCount() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PREFS, null);
        int count = 0;
        if (cursor != null) {
            cursor.moveToFirst();
            count = cursor.getInt(0);
            cursor.close();
        }
        db.close();
        return count;
    }

    // ── Helpers ──

    private ContentValues toContentValues(UserPreference p) {
        ContentValues cv = new ContentValues();
        cv.put(COL_USERNAME,  p.getUsername());
        cv.put(COL_THEME,     p.getTheme());
        cv.put(COL_FONT_SIZE, p.getFontSize());
        cv.put(COL_NOTIFS,    p.isNotificationsOn() ? 1 : 0);
        cv.put(COL_CREATED_AT, p.getCreatedAt());
        return cv;
    }

    private UserPreference fromCursor(Cursor c) {
        return new UserPreference(
                c.getLong  (c.getColumnIndexOrThrow(COL_ID)),
                c.getString(c.getColumnIndexOrThrow(COL_USERNAME)),
                c.getString(c.getColumnIndexOrThrow(COL_THEME)),
                c.getString(c.getColumnIndexOrThrow(COL_FONT_SIZE)),
                c.getInt   (c.getColumnIndexOrThrow(COL_NOTIFS)) == 1,
                c.getString(c.getColumnIndexOrThrow(COL_CREATED_AT))
        );
    }
}
