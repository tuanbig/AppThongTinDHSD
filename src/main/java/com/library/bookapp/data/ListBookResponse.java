package com.library.bookapp.data;

import java.util.List;

public class ListBookResponse extends BaseResponse {
    private List<Book> data;

    public ListBookResponse(String message, boolean status, List<Book> data) {
        super(message, status);
        this.data = data;
    }

    public ListBookResponse(List<Book> data) {
        this.data = data;
    }

    public List<Book> getData() {
        return data;
    }

    public void setData(List<Book> data) {
        this.data = data;
    }
}
