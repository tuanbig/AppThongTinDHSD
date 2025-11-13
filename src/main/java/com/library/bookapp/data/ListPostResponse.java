package com.library.bookapp.data;

import java.util.List;

public class ListPostResponse extends BaseResponse {
    private List<News> data;

    public ListPostResponse(String message, boolean status, List<News> data) {
        super(message, status);
        this.data = data;
    }

    public ListPostResponse(List<News> data) {
        this.data = data;
    }

    public List<News> getData() {
        return data;
    }

    public void setData(List<News> data) {
        this.data = data;
    }
}
