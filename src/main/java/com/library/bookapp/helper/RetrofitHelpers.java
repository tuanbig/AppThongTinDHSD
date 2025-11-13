package com.library.bookapp.helper;

import com.library.bookapp.data.AuthService;
import com.library.bookapp.data.BookService;
import com.library.bookapp.data.PostService;
import com.library.bookapp.data.UploadService;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitHelpers {

    public static final String BASE_URL = "http://10.0.2.2:8000/";

    private static final Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    public static final AuthService authService = retrofit.create(AuthService.class);
    public static final UploadService uploadService = retrofit.create(UploadService.class);
    public static final PostService postService = retrofit.create(PostService.class);
    public static final BookService bookService = retrofit.create(BookService.class);

//    public static final CategoryService categoryService = retrofit.create(CategoryService.class);
//    public static final AuthorService authorService = retrofit.create(AuthorService.class);
//    public static final BookService bookService = retrofit.create(BookService.class);
//    public static final TransactionService transactionService = retrofit.create(TransactionService.class);
}
