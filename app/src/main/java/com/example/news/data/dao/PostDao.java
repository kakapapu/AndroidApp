package com.example.news.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.news.data.DbHelper;
import com.example.news.model.Post;

import java.util.ArrayList;
import java.util.List;

public class PostDao {

    private final DbHelper dbHelper;

    public PostDao(Context context) {
        this.dbHelper = DbHelper.getInstance(context);
    }

    public long themBaiViet(String author, String title, String category, String location, String content, String imageUri) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("author", author);
        cv.put("title", title);
        cv.put("category", category);
        cv.put("location", location);
        cv.put("content", content);
        cv.put("image_uri", imageUri == null ? "" : imageUri);
        return db.insert("posts", null, cv);
    }

    public int suaBaiViet(int id, String title, String category, String location, String content, String imageUri) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", title);
        cv.put("category", category);
        cv.put("location", location);
        cv.put("content", content);
        cv.put("image_uri", imageUri == null ? "" : imageUri);
        return db.update("posts", cv, "id=?", new String[]{String.valueOf(id)});
    }

    public void xoaBaiViet(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("saved_posts", "post_id=?", new String[]{String.valueOf(id)});
        db.delete("likes", "post_id=?", new String[]{String.valueOf(id)});
        db.delete("comments", "post_id=?", new String[]{String.valueOf(id)});
        db.delete("posts", "id=?", new String[]{String.valueOf(id)});
    }

    public List<Post> timKiemVaLocBaiViet(String category, String keyword, boolean onlySaved, String userEmail, String sortBy) {
        List<Post> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        StringBuilder sql = new StringBuilder(
                "SELECT p.id, p.author, p.title, p.category, p.location, p.content, p.image_uri, " +
                "(SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id) AS comment_count, " +
                "(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) AS like_count, " +
                "(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id AND l.user_email = ?) AS is_liked " +
                "FROM posts p ");
        List<String> args = new ArrayList<>();
        args.add(userEmail);

        if (onlySaved) {
            sql.append("INNER JOIN saved_posts s ON s.post_id = p.id AND s.user_email = ? ");
            args.add(userEmail);
        }

        sql.append("WHERE 1=1 ");
        if (category != null && !"Tất cả".equals(category) && !"Đã lưu".equals(category)) {
            sql.append("AND p.category = ? ");
            args.add(category);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (p.title LIKE ? OR p.location LIKE ? OR p.content LIKE ?) ");
            String kw = "%" + keyword.trim() + "%";
            args.add(kw);
            args.add(kw);
            args.add(kw);
        }

        if ("Nhiều bình luận nhất".equals(sortBy)) {
            sql.append("ORDER BY comment_count DESC, p.id DESC");
        } else if ("Nhiều lượt thích nhất".equals(sortBy)) {
            sql.append("ORDER BY like_count DESC, p.id DESC");
        } else {
            sql.append("ORDER BY p.id DESC");
        }

        Cursor c = db.rawQuery(sql.toString(), args.toArray(new String[0]));
        while (c.moveToNext()) {
            list.add(new Post(
                    c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5),
                    c.getString(6), c.getInt(7), c.getInt(8),
                    c.getInt(9) > 0
            ));
        }
        c.close();
        return list;
    }

    public Post layBaiVietTheoId(int id, String userEmail) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT p.id, p.author, p.title, p.category, p.location, p.content, p.image_uri, " +
                "(SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id) AS comment_count, " +
                "(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) AS like_count, " +
                "(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id AND l.user_email = ?) AS is_liked " +
                "FROM posts p WHERE p.id=?",
                new String[]{userEmail, String.valueOf(id)});
        if (c.moveToFirst()) {
            Post p = new Post(
                    c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5),
                    c.getString(6), c.getInt(7), c.getInt(8),
                    c.getInt(9) > 0
            );
            c.close();
            return p;
        }
        c.close();
        return null;
    }

    public List<Post> layBaiVietTheoTacGia(String authorName, String userEmail) {
        List<Post> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT p.id, p.author, p.title, p.category, p.location, p.content, p.image_uri, " +
                "(SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id) AS comment_count, " +
                "(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) AS like_count, " +
                "(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id AND l.user_email = ?) AS is_liked " +
                "FROM posts p WHERE p.author = ? ORDER BY p.id DESC",
                new String[]{userEmail, authorName});
        while (c.moveToNext()) {
            list.add(new Post(
                    c.getInt(0), c.getString(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5),
                    c.getString(6), c.getInt(7), c.getInt(8),
                    c.getInt(9) > 0
            ));
        }
        c.close();
        return list;
    }
}