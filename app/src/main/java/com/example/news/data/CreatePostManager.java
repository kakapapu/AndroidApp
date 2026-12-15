package com.example.news.data;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

import com.example.news.data.dao.PostDao;
import com.example.news.model.Post;

public class CreatePostManager {

    private final PostDao postDao;
    private final Prefs prefs;

    public CreatePostManager(Context context) {
        this.postDao = new PostDao(context);
        this.prefs = new Prefs(context);
    }

    public Post layBaiVietDeSua(int editPostId) {
        if (editPostId == -1) return null;
        return postDao.layBaiVietTheoId(editPostId, prefs.layEmail());
    }

    public boolean luuBaiViet(int editPostId, String title, String category, String location, String content, Uri imageUri) {
        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(location) || TextUtils.isEmpty(content)) {
            return false;
        }

        String uriStr = imageUri != null ? imageUri.toString() : "";
        if (editPostId == -1) {
            postDao.themBaiViet(prefs.layTen(), title, category, location, content, uriStr);
        } else {
            postDao.suaBaiViet(editPostId, title, category, location, content, uriStr);
        }
        return true;
    }
}