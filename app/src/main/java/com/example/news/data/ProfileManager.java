package com.example.news.data;

import android.content.Context;
import android.text.TextUtils;

import com.example.news.data.dao.CommentDao;
import com.example.news.data.dao.LikeDao;
import com.example.news.data.dao.PostDao;
import com.example.news.data.dao.UserDao;
import com.example.news.model.Post;

import java.util.List;

public class ProfileManager {

    private final UserDao userDao;
    private final PostDao postDao;
    private final LikeDao likeDao;
    private final CommentDao commentDao;
    private final Prefs prefs;

    public ProfileManager(Context context) {
        this.userDao = new UserDao(context);
        this.postDao = new PostDao(context);
        this.likeDao = new LikeDao(context);
        this.commentDao = new CommentDao(context);
        this.prefs = new Prefs(context);
    }

    public String layTen() {
        return prefs.layTen();
    }

    public String layEmail() {
        return prefs.layEmail();
    }

    public boolean capNhatThongTin(String newName, String newPassword) {
        if (TextUtils.isEmpty(newName)) return false;
        String oldName = prefs.layTen();
        boolean ok = userDao.capNhatTaiKhoan(prefs.layEmail(), oldName, newName, newPassword);
        if (ok) {
            prefs.capNhatTen(newName);
        }
        return ok;
    }

    public List<Post> layBaiVietCuaToi() {
        return postDao.layBaiVietTheoTacGia(prefs.layTen(), prefs.layEmail());
    }

    public int laySoLuongBinhLuan() {
        return commentDao.demBinhLuanTheoTacGia(prefs.layTen());
    }

    public void bamThich(int postId) {
        likeDao.thichHoacBoThich(prefs.layEmail(), postId);
    }
}