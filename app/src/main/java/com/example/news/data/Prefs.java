package com.example.news.data;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {
    private final SharedPreferences sp;

    public Prefs(Context ctx) {
        sp = ctx.getSharedPreferences("news_prefs", Context.MODE_PRIVATE);
    }

    public void dangNhap(String name, String email) {
        sp.edit().putString("name", name).putString("email", email).apply();
    }

    public void capNhatTen(String name) {
        sp.edit().putString("name", name).apply();
    }

    public void dangXuat() {
        sp.edit().clear().apply();
    }

    public boolean daDangNhapChua() {
        return sp.contains("email");
    }

    public String layTen() {
        return sp.getString("name", "Người dùng");
    }

    public String layEmail() {
        return sp.getString("email", "");
    }
}