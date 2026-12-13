package com.example.news.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.news.data.DbHelper;
import com.example.news.model.Comment;

import java.util.ArrayList;
import java.util.List;

public class CommentDao {

    private final DbHelper dbHelper;

    public CommentDao(Context context) {
        this.dbHelper = DbHelper.getInstance(context);
    }

    public long addComment(int postId, String author, String text) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("post_id", postId);
        cv.put("author", author);
        cv.put("comment_text", text);
        return db.insert("comments", null, cv);
    }

    public int updateComment(int commentId, String text) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("comment_text", text);
        return db.update("comments", cv, "id=?", new String[]{String.valueOf(commentId)});
    }

    public void deleteComment(int commentId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("comments", "id=?", new String[]{String.valueOf(commentId)});
    }

    public List<Comment> getCommentsList(int postId) {
        List<Comment> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, post_id, author, comment_text FROM comments WHERE post_id=? ORDER BY id ASC",
                new String[]{String.valueOf(postId)});
        while (c.moveToNext()) {
            list.add(new Comment(c.getInt(0), c.getInt(1), c.getString(2), c.getString(3)));
        }
        c.close();
        return list;
    }

    public int countCommentsByAuthor(String authorName) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM comments WHERE author = ?", new String[]{authorName});
        int total = 0;
        if (c.moveToFirst()) total = c.getInt(0);
        c.close();
        return total;
    }
}