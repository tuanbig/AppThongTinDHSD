package com.library.bookapp.data;

import java.io.Serializable;

public class Author implements Serializable {
    private int id;
    private String name;
    private int flag;
    private long createAt;

    public Author(int id, String name) {
        this.id = id;
        this.name = name;
        this.flag = 1;
        this.createAt = System.currentTimeMillis();
    }

    public Author(int id, String name, int flag, long createAt) {
        this.id = id;
        this.name = name;
        this.flag = flag;
        this.createAt = createAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public long getCreateAt() {
        return createAt;
    }

    public void setCreateAt(long createAt) {
        this.createAt = createAt;
    }
}