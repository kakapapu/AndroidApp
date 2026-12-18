package com.example.news.model;

public class Post {
    public int id;
    public String author, title, category, location, content, imageUri;
    public int commentCount;
    public int likeCount;
    public boolean isLiked;

    public Post(int id, String author, String title, String category,
                String location, String content, String imageUri, int commentCount,
                int likeCount, boolean isLiked) {
        this.id = id;
        this.author = author;
        this.title = title;
        this.category = category;
        this.location = location;
        this.content = content;
        this.imageUri = imageUri;
        this.commentCount = commentCount;
        this.likeCount = likeCount;
        this.isLiked = isLiked;
    }
}