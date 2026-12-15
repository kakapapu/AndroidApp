package com.example.news.data;

import android.content.Context;
import android.text.TextUtils;

import com.example.news.data.dao.UserDao;

public class AuthManager {

    private final UserDao userDao;
    private final Prefs prefs;

    public AuthManager(Context context) {
        this.userDao = new UserDao(context);
        this.prefs = new Prefs(context);
    }

    public boolean daDangNhap() {
        return prefs.daDangNhapChua();
    }

    public String xuLyDangKy(String name, String email, String password) {
        if (TextUtils.isEmpty(name)) return "Nhập họ và tên";
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) return "Nhập đủ email và mật khẩu";

        if (userDao.dangKyTaiKhoan(name, email, password)) {
            prefs.dangNhap(name, email);
            return null;
        } else {
            return "Email đã tồn tại";
        }
    }

    public String xuLyDangNhap(String email, String password) {
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) return "Nhập đủ email và mật khẩu";

        String userName = userDao.kiemTraDangNhap(email, password);
        if (userName != null) {
            prefs.dangNhap(userName, email);
            return null;
        } else {
            return "Sai email hoặc mật khẩu";
        }
    }
}