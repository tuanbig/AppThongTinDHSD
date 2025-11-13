package com.library.bookapp.data;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface UploadService {

    @Multipart
    @POST("api/upload")
    Call<PathResponse> upload(@Part MultipartBody.Part file);

}
