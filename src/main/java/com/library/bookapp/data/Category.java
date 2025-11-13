package com.library.bookapp.data;

import java.io.Serializable;

public class Category implements Serializable {
    private int id;
    private String name;
    private boolean isSelected;
    private int flag;
    private long createAt;

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
        this.isSelected = false;
        this.flag = 1;
        this.createAt = System.currentTimeMillis();
    }

    public Category(int id, String name, boolean isSelected, int flag, long createAt) {
        this.id = id;
        this.name = name;
        this.isSelected = isSelected;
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

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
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
