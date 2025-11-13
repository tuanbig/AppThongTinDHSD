package com.library.bookapp.data;

import android.net.Uri;

public class BookImage {
    private Uri uri;

    private String path;

    public BookImage(Uri uri) {
        this.uri = uri;
    }

    public BookImage() {
    }

    public BookImage(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Uri getUri() {
        return uri;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }
}
