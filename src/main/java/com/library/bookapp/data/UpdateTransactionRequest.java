package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class UpdateTransactionRequest {

    @SerializedName("transaction_group_id")
    private String groupId;

    public UpdateTransactionRequest(String groupId) {
        this.groupId = groupId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }
}
