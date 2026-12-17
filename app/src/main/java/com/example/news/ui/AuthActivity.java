package com.example.news.ui;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.news.R;
import com.example.news.data.AuthManager;

public class AuthActivity extends AppCompatActivity {

    private boolean isRegister = false;
    private EditText etName, etEmail, etPassword;
    private TextView tabLogin, tabRegister, btnSubmit;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        authManager = new AuthManager(this);

        if (authManager.daDangNhap()) {
            chuyenSangFeed();
            return;
        }

        setContentView(R.layout.activity_auth);

        tabLogin = findViewById(R.id.tabLogin);
        tabRegister = findViewById(R.id.tabRegister);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSubmit = findViewById(R.id.btnSubmitAuth);

        tabLogin.setOnClickListener(v -> doiCheDo(false));
        tabRegister.setOnClickListener(v -> doiCheDo(true));
        btnSubmit.setOnClickListener(v -> xuLyNutBam());
    }

    private void doiCheDo(boolean register) {
        isRegister = register;
        etName.setVisibility(register ? View.VISIBLE : View.GONE);
        btnSubmit.setText(register ? "Đăng ký" : "Đăng nhập");

        tabLogin.setBackgroundResource(register ? 0 : R.drawable.bg_box);
        tabLogin.setTextColor(register ? 0xFF71717A : 0xFF18181B);
        tabLogin.setTypeface(null, register ? Typeface.NORMAL : Typeface.BOLD);

        tabRegister.setBackgroundResource(register ? R.drawable.bg_box : 0);
        tabRegister.setTextColor(register ? 0xFF18181B : 0xFF71717A);
        tabRegister.setTypeface(null, register ? Typeface.BOLD : Typeface.NORMAL);
    }

    private void xuLyNutBam() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        String error = isRegister ?
                authManager.xuLyDangKy(name, email, pass) :
                authManager.xuLyDangNhap(email, pass);

        if (error == null) {
            chuyenSangFeed();
        } else {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
        }
    }

    private void chuyenSangFeed() {
        startActivity(new Intent(this, MainFeedActivity.class));
        finish();
    }
}