package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Transaction {

    @SerializedName("transaction_group_id")
    private String groupId;

    @SerializedName("borrow_date")
    private String borrowDate;

    @SerializedName("return_date")
    private String returnDate;

    @SerializedName("status")
    private String status;

    @SerializedName("display_name")
    private String displayName;

    @SerializedName("books")
    private List<Book> books;

    public Transaction(String groupId, String borrowDate, String returnDate, String status, String displayName, List<Book> books) {
        this.groupId = groupId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = status;
        this.displayName = displayName;
        this.books = books;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }
}
