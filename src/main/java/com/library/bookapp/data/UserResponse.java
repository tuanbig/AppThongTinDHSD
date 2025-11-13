package com.library.bookapp.data;

public class UserResponse extends BaseResponse {

    private User data;

    public UserResponse(String message, boolean status, User data) {
        super(message, status);
        this.data = data;
    }

    public UserResponse(User data) {
        this.data = data;
    }

    public UserResponse() {
    }

    public User getData() {
        return data;
    }

    public void setData(User data) {
        this.data = data;
    }
}
