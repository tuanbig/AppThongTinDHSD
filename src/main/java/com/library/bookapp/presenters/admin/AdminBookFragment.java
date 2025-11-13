package com.library.bookapp.presenters.admin;

import static androidx.core.util.TypedValueCompat.dpToPx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.bookapp.adapter.AdminBookAdapter;
import com.library.bookapp.data.Book;
import com.library.bookapp.data.ListBookResponse;
import com.library.bookapp.databinding.FragmentAdminBookBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminBookFragment extends BaseFragment<FragmentAdminBookBinding> implements AdminBookAdapter.OnBookClick {

    private AdminBookAdapter adapter;
    private final ArrayList<Book> books = new ArrayList<>();

    @Override
    public FragmentAdminBookBinding findLayoutInflater(@NonNull LayoutInflater inflater, ViewGroup container) {
        return FragmentAdminBookBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().openMenu.setOnClickListener(v -> ((AdminActivity) requireActivity()).openMenu());

        getBinding().btnAdd.setOnClickListener(v -> ((AdminActivity) requireActivity()).openCreateBook());

        adapter = new AdminBookAdapter(books, this);

        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerView.setAdapter(adapter);
        getBinding().recyclerView.setClipToPadding(false);
        getBinding().recyclerView.setPadding(0, 0, 0, (int) dpToPx(100F, requireContext().getResources().getDisplayMetrics()));

        getAll();
    }

    public void reloadData() {
        getAll();
    }

    private void getAll() {
        RetrofitHelpers.bookService.getAll().enqueue(new Callback<ListBookResponse>() {
            @Override
            public void onResponse(Call<ListBookResponse> call, Response<ListBookResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    adapter.setDataSource(response.body().getData() != null ? response.body().getData() : new ArrayList<>());
                }
            }

            @Override
            public void onFailure(Call<ListBookResponse> call, Throwable t) {
                // Handle failure
            }
        });
    }

    @Override
    public void onClickItem(Book book) {
        ((AdminActivity) requireActivity()).openEditBook(book);
    }
}
