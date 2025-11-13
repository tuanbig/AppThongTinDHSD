package com.library.bookapp.data;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface AuthService {
    @POST("api/login")
    Call<UserResponse> login(@Body LoginRequest loginRequest);

    @POST("api/register")
    Call<BaseResponse> register(@Body RegisterRequest request);

    @POST("api/change-password")
    Call<BaseResponse> changePassword(@Body ChangePWRequest request);

    @POST("api/update-role-user")
    Call<BaseResponse> updateRoleUser(@Body UpdateAdminUserRequest request);

    @POST("api/update-user")
    Call<BaseResponse> updateUser(@Body UpdateUserRequest request);

    @GET("api/all-user")
    Call<ListUserResponse> getAlls();

    @DELETE("api/delete-user")
    Call<BaseResponse> deleteUser(@Query("id") int id);
}
