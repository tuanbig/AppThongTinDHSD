package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class PathResponse extends BaseResponse {

    @SerializedName("file_path")
    private String filePath;

    public PathResponse(String filePath, String message, boolean success) {
        super(message, success);
        this.filePath = filePath;
    }

    public PathResponse() {
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
