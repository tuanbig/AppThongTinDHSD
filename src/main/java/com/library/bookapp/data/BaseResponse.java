package com.library.bookapp.data;

public class BaseResponse {

    private String message;

    private boolean status;

    public BaseResponse(String message, boolean status) {
        this.message = message;
        this.status = status;
    }

    public BaseResponse() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return status;
    }

    public void setSuccess(boolean success) {
        this.status = success;
    }
}
