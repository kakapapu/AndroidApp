package com.example.news.model;

public class Comment {
    public int id;
    public int postId;
    public String author;
    public String commentText;

    public Comment(int id, int postId, String author, String commentText) {
        this.id = id;
        this.postId = postId;
        this.author = author;
        this.commentText = commentText;
    }
}