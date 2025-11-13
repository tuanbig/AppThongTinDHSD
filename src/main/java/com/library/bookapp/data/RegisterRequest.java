package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class RegisterRequest {

    private String email;

    private String password;

    @SerializedName("display_name")
    private String displayName;

    private String avatar;

    public RegisterRequest(String email, String password, String displayName) {
        this.email = email;
        this.password = password;
        this.displayName = displayName;
    }

    public RegisterRequest(String email, String password, String displayName, String avatar) {
        this.email = email;
        this.password = password;
        this.displayName = displayName;
        this.avatar = avatar;
    }

    public RegisterRequest() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
