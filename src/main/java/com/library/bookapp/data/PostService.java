package com.library.bookapp.data;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface PostService {

    @GET("api/all-post")
    Call<ListPostResponse> getAll();

    @POST("api/create-post")
    Call<BaseResponse> createPost(@Body CreatePostRequest request);

    @POST("api/update-post")
    Call<BaseResponse> updatePost(@Body CreatePostRequest request);

    @DELETE("api/delete-post")
    Call<BaseResponse> deletePost(@Query("id") int id);
}
