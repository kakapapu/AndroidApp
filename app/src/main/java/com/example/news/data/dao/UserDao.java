package com.example.news.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.news.data.DbHelper;

public class UserDao {

    private final DbHelper dbHelper;

    public UserDao(Context context) {
        this.dbHelper = DbHelper.getInstance(context);
    }

    public boolean registerUser(String name, String email, String password) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email);
        cv.put("password", password);
        return db.insert("users", null, cv) != -1;
    }

    public String checkLogin(String email, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT name FROM users WHERE email=? AND password=?",
                new String[]{email, password});
        if (c.moveToFirst()) {
            String name = c.getString(0);
            c.close();
            return name;
        }
        c.close();
        return null;
    }

    public boolean updateUserProfile(String currentEmail, String oldName, String newName, String newPassword) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", newName);
        if (newPassword != null && !newPassword.trim().isEmpty()) {
            cv.put("password", newPassword.trim());
        }
        int rows = db.update("users", cv, "email=?", new String[]{currentEmail});
        if (rows > 0) {
            if (!oldName.equals(newName)) {
                ContentValues cvPosts = new ContentValues();
                cvPosts.put("author", newName);
                db.update("posts", cvPosts, "author=?", new String[]{oldName});

                ContentValues cvComments = new ContentValues();
                cvComments.put("author", newName);
                db.update("comments", cvComments, "author=?", new String[]{oldName});
            }
            return true;
        }
        return false;
    }
}