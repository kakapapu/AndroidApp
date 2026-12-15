package com.example.news.data;

import android.content.Context;

import com.example.news.data.dao.CommentDao;
import com.example.news.data.dao.LikeDao;
import com.example.news.data.dao.PostDao;
import com.example.news.data.dao.SaveDao;
import com.example.news.model.Comment;
import com.example.news.model.Post;

import java.util.List;

public class PostDetailManager {

    private final PostDao postDao;
    private final LikeDao likeDao;
    private final SaveDao saveDao;
    private final CommentDao commentDao;
    private final Prefs prefs;

    public PostDetailManager(Context context) {
        this.postDao = new PostDao(context);
        this.likeDao = new LikeDao(context);
        this.saveDao = new SaveDao(context);
        this.commentDao = new CommentDao(context);
        this.prefs = new Prefs(context);
    }

    public Post taiChiTietBaiViet(int postId) {
        return postDao.layBaiVietTheoId(postId, prefs.layEmail());
    }

    public List<Comment> taiDanhSachBinhLuan(int postId) {
        return commentDao.layDanhSachBinhLuan(postId);
    }

    public void bamThich(int postId) {
        likeDao.thichHoacBoThich(prefs.layEmail(), postId);
    }

    public void bamLuu(int postId) {
        saveDao.luuHoacBoLuu(prefs.layEmail(), postId);
    }

    public boolean daLuu(int postId) {
        return saveDao.daLuuChua(prefs.layEmail(), postId);
    }

    public boolean guiBinhLuan(int postId, String commentText) {
        if (commentText == null || commentText.trim().isEmpty()) return false;
        commentDao.themBinhLuan(postId, prefs.layTen(), commentText.trim());
        return true;
    }

    public void suaBinhLuan(int commentId, String text) {
        commentDao.suaBinhLuan(commentId, text);
    }

    public void xoaBinhLuan(int commentId) {
        commentDao.xoaBinhLuan(commentId);
    }

    public void xoaBaiViet(int postId) {
        postDao.xoaBaiViet(postId);
    }

    public String layTenNguoiDungHienTai() {
        return prefs.layTen();
    }
}