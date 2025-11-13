package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CreateTransactionRequest {

    @SerializedName("transaction_group_id")
    private String groupId;

    @SerializedName("user_id")
    private int userId;

    @SerializedName("book_ids")
    private List<Integer> bookIds;

    @SerializedName("borrow_date")
    private String borrowDate;

    @SerializedName("return_date")
    private String returnDate;

    public CreateTransactionRequest(String groupId, int userId, List<Integer> bookIds, String borrowDate, String returnDate) {
        this.groupId = groupId;
        this.userId = userId;
        this.bookIds = bookIds;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<Integer> getBookIds() {
        return bookIds;
    }

    public void setBookIds(List<Integer> bookIds) {
        this.bookIds = bookIds;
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

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }
}
