package com.example.news.data;

import android.content.Context;

import com.example.news.data.dao.LikeDao;
import com.example.news.data.dao.PostDao;
import com.example.news.model.Post;

import java.util.List;

public class FeedManager {

    private final PostDao postDao;
    private final LikeDao likeDao;
    private final Prefs prefs;

    public FeedManager(Context context) {
        this.postDao = new PostDao(context);
        this.likeDao = new LikeDao(context);
        this.prefs = new Prefs(context);
    }

    public List<Post> taiDanhSachBaiViet(String currentCat, String keyword, String sortBy) {
        boolean onlySaved = "Đã lưu".equals(currentCat);
        return postDao.timKiemVaLocBaiViet(currentCat, keyword, onlySaved, prefs.layEmail(), sortBy);
    }

    public void bamThichBai(int postId) {
        likeDao.thichHoacBoThich(prefs.layEmail(), postId);
    }

    public void dangXuat() {
        prefs.dangXuat();
    }

    public String layEmailNguoiDung() {
        return prefs.layEmail();
    }
}