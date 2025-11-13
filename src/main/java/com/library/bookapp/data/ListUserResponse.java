package com.library.bookapp.data;

import java.util.List;

public class ListUserResponse extends BaseResponse {

    private List<User> data;

    public ListUserResponse(String message, boolean status, List<User> data) {
        super(message, status);
        this.data = data;
    }

    public ListUserResponse(List<User> data) {
        this.data = data;
    }

    public List<User> getData() {
        return data;
    }

    public void setData(List<User> data) {
        this.data = data;
    }
}
