package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class InputBookImageRequest implements Serializable {

    @SerializedName("book_id")
    private int bookId;

    private String path;

    public InputBookImageRequest(int bookId, String path) {
        this.bookId = bookId;
        this.path = path;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}

