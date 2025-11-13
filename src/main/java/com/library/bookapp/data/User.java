package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class User {

    private int id;
    private String email;
    @SerializedName("display_name")
    private String displayName;
    private String avatar;
    @SerializedName("is_admin")
    private int isAdmin;

    public User(int id, String email, String displayName, String avatar, int isAdmin) {
        this.id = id;
        this.email = email;
        this.displayName = displayName;
        this.avatar = avatar;
        this.isAdmin = isAdmin;
    }

    public User() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public int getIsAdmin() {
        return isAdmin;
    }

    public void setIsAdmin(int isAdmin) {
        this.isAdmin = isAdmin;
    }
}
