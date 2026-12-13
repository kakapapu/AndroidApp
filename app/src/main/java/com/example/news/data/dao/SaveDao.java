package com.example.news.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.news.data.DbHelper;

public class SaveDao {

    private final DbHelper dbHelper;

    public SaveDao(Context context) {
        this.dbHelper = DbHelper.getInstance(context);
    }

    public boolean daLuuChua(String userEmail, int postId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id FROM saved_posts WHERE user_email=? AND post_id=?",
                new String[]{userEmail, String.valueOf(postId)});
        boolean exists = c.moveToFirst();
        c.close();
        return exists;
    }

    public void luuHoacBoLuu(String userEmail, int postId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        if (daLuuChua(userEmail, postId)) {
            db.delete("saved_posts", "user_email=? AND post_id=?",
                    new String[]{userEmail, String.valueOf(postId)});
        } else {
            ContentValues cv = new ContentValues();
            cv.put("user_email", userEmail);
            cv.put("post_id", postId);
            db.insertWithOnConflict("saved_posts", null, cv, SQLiteDatabase.CONFLICT_IGNORE);
        }
    }
}