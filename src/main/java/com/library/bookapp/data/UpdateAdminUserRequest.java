package com.library.bookapp.data;

public class UpdateAdminUserRequest {

    private int id;

    private int isAdmin;

    public UpdateAdminUserRequest(int id, int isAdmin) {
        this.id = id;
        this.isAdmin = isAdmin;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIsAdmin(int isAdmin) {
        this.isAdmin = isAdmin;
    }

    public int getId() {
        return id;
    }

    public int getIsAdmin() {
        return isAdmin;
    }
}
