package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class CreatePostRequest {
    private int id;
    private String title;
    private String description;
    private int type;
    private String thumbnail;
    @SerializedName("author_name")
    private String authorName;
    @SerializedName("create_at")
    private String createAt;

    public CreatePostRequest(String title, String description, int type, String thumbnail, String authorName, String createAt) {
        this.title = title;
        this.description = description;
        this.type = type;
        this.thumbnail = thumbnail;
        this.authorName = authorName;
        this.createAt = createAt;
    }

    public CreatePostRequest(int id, String title, String description, int type, String thumbnail, String authorName, String createAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.thumbnail = thumbnail;
        this.authorName = authorName;
        this.createAt = createAt;
    }

    public CreatePostRequest(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }
}
