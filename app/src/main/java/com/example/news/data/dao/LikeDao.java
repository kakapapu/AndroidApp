package com.example.news.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.news.data.DbHelper;

public class LikeDao {

    private final DbHelper dbHelper;

    public LikeDao(Context context) {
        this.dbHelper = DbHelper.getInstance(context);
    }

    public boolean daThichChua(String userEmail, int postId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id FROM likes WHERE user_email=? AND post_id=?",
                new String[]{userEmail, String.valueOf(postId)});
        boolean exists = c.moveToFirst();
        c.close();
        return exists;
    }

    public void thichHoacBoThich(String userEmail, int postId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        if (daThichChua(userEmail, postId)) {
            db.delete("likes", "user_email=? AND post_id=?",
                    new String[]{userEmail, String.valueOf(postId)});
        } else {
            ContentValues cv = new ContentValues();
            cv.put("user_email", userEmail);
            cv.put("post_id", postId);
            db.insertWithOnConflict("likes", null, cv, SQLiteDatabase.CONFLICT_IGNORE);
        }
    }
}