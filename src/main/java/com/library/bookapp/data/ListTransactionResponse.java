package com.library.bookapp.data;

import java.util.List;

public class ListTransactionResponse extends BaseResponse {

    private List<Transaction> data;

    public ListTransactionResponse(String message, boolean status, List<Transaction> data) {
        super(message, status);
        this.data = data;
    }

    public ListTransactionResponse(List<Transaction> data) {
        this.data = data;
    }

    public List<Transaction> getData() {
        return data;
    }

    public void setData(List<Transaction> data) {
        this.data = data;
    }
}
