package com.library.bookapp.data;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface BookService {

    @GET("api/all-book")
    Call<ListBookResponse> getAll();

    @POST("api/create-book")
    Call<BaseResponse> createBook(@Body CreateBookRequest request);

    @POST("api/create-transaction")
    Call<BaseResponse> createTransaction(@Body CreateTransactionRequest request);

    @POST("api/update-book")
    Call<BaseResponse> updateBook(@Body UpdateBookRequest request);

    @DELETE("api/delete-book")
    Call<BaseResponse> deleteBook(@Query("id") int id);

    @GET("api/all-transaction")
    Call<ListTransactionResponse> getTransactions();

    @GET("api/transaction")
    Call<ListTransactionResponse> getTransactionsByUser(@Query("id") int id);

    @POST("api/update-transaction")
    Call<BaseResponse> updateTransaction(@Body UpdateTransactionRequest request);
}
