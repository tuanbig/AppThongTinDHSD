package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class UpdateUserRequest {

    private int id;

    @SerializedName("display_name")
    private String displayName;

    private String avatar;

    public UpdateUserRequest(int id, String displayName, String avatar) {
        this.id = id;
        this.displayName = displayName;
        this.avatar = avatar;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
}
