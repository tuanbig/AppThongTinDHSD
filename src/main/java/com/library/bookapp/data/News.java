package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class News implements Serializable {
    private int id;
    private String title;
    private String description;

    @SerializedName("create_at")
    private String timeCreate;

    @SerializedName("author_name")
    private String author;

    private int type;

    private String thumbnail;

    public News(int id, String title, String description, String timeCreate, String author, int type, String thumbnail) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.timeCreate = timeCreate;
        this.author = author;
        this.type = type;
        this.thumbnail = thumbnail;
    }

    public News() {
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTimeCreate() {
        return timeCreate;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTimeCreate(String timeCreate) {
        this.timeCreate = timeCreate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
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
}
