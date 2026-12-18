package com.example.news.ui;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.news.R;
import com.example.news.data.CreatePostManager;
import com.example.news.model.Post;
import com.example.news.utils.ImagePickerHelper;

public class CreatePostActivity extends AppCompatActivity implements ImagePickerHelper.OnImagePickedListener {

    private EditText etTitle, etLocation, etContent;
    private Spinner spCategory;
    private ImageView ivPreview;
    private Uri selectedImageUri;
    private int editPostId = -1;

    private CreatePostManager postManager;
    private ImagePickerHelper imagePickerHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);

        postManager = new CreatePostManager(this);
        imagePickerHelper = new ImagePickerHelper(this, this);

        TextView tvFormHeader = findViewById(R.id.tvFormHeader);
        TextView btnSave = findViewById(R.id.btnSavePost);
        etTitle = findViewById(R.id.etTitle);
        spCategory = findViewById(R.id.spCategory);
        etLocation = findViewById(R.id.etLocation);
        etContent = findViewById(R.id.etContent);
        ivPreview = findViewById(R.id.ivPreview);

        String[] categories = {"Giao thông", "Cảnh báo", "Đời sống"};
        spCategory.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));

        editPostId = getIntent().getIntExtra("edit_post_id", -1);
        Post oldPost = postManager.layBaiVietDeSua(editPostId);
        if (oldPost != null) {
            tvFormHeader.setText("Sửa bài viết");
            btnSave.setText("Cập nhật");
            etTitle.setText(oldPost.title);
            etLocation.setText(oldPost.location);
            etContent.setText(oldPost.content);
            for (int i = 0; i < categories.length; i++) {
                if (categories[i].equals(oldPost.category)) {
                    spCategory.setSelection(i);
                    break;
                }
            }
            if (oldPost.imageUri != null && !oldPost.imageUri.isEmpty()) {
                daChonAnh(Uri.parse(oldPost.imageUri));
            }
        }

        findViewById(R.id.btnGallery).setOnClickListener(v -> imagePickerHelper.moThuVienAnh());
        findViewById(R.id.btnCamera).setOnClickListener(v -> imagePickerHelper.moMayAnh());
        btnSave.setOnClickListener(v -> xuLyLuuBai());
    }

    @Override
    public void daChonAnh(Uri uri) {
        selectedImageUri = uri;
        ivPreview.setVisibility(View.VISIBLE);
        ivPreview.setImageURI(uri);
    }

    @Override
    public void biLoi(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void xuLyLuuBai() {
        String title = etTitle.getText().toString().trim();
        String loc = etLocation.getText().toString().trim();
        String content = etContent.getText().toString().trim();
        String category = spCategory.getSelectedItem().toString();

        boolean success = postManager.luuBaiViet(editPostId, title, category, loc, content, selectedImageUri);
        if (success) {
            finish();
        } else {
            Toast.makeText(this, "Nhập đủ tiêu đề, khu vực và nội dung", Toast.LENGTH_SHORT).show();
        }
    }
}