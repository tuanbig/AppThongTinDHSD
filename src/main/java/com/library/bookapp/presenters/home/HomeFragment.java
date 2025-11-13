package com.library.bookapp.presenters.home;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.bookapp.adapter.BookAdapter;
import com.library.bookapp.adapter.StoreBookAdapter;
import com.library.bookapp.data.Book;
import com.library.bookapp.data.ListBookResponse;
import com.library.bookapp.databinding.FragmentHomeBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.cart.CartActivity;
import com.library.bookapp.presenters.core.BaseFragment;
import com.library.bookapp.presenters.detail.DetailActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends BaseFragment<FragmentHomeBinding> {

    private BookAdapter newBookAdapter;
    private BookAdapter trendingBookAdapter;
    private StoreBookAdapter storeBookAdapter;

    @Override
    protected FragmentHomeBinding findLayoutInflater(LayoutInflater inflater, ViewGroup container) {
        return FragmentHomeBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        newBookAdapter = new BookAdapter(new ArrayList<>(), book -> {
            startActivity(new Intent(requireActivity(), DetailActivity.class).putExtra("book", book));
        });

        trendingBookAdapter = new BookAdapter(new ArrayList<>(), book -> {
            startActivity(new Intent(requireActivity(), DetailActivity.class).putExtra("book", book));
        });

        storeBookAdapter = new StoreBookAdapter(new ArrayList<>(), book -> {
            Intent intent = new Intent(requireActivity(), DetailActivity.class);
            intent.putExtra("book", book);
            startActivity(intent);
        }, false);

        getBinding().ivCart.setOnClickListener(v -> {
            if (!SessionManager.getCarts().isEmpty()) {
                startActivity(new Intent(requireActivity(), CartActivity.class));
            }
        });

        setupRecyclerViews();
        getAll();
    }

    private void setupRecyclerViews() {
        getBinding().recyclerViewNew.setHasFixedSize(true);
        getBinding().recyclerViewNew.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        getBinding().recyclerViewNew.setAdapter(newBookAdapter);
        getBinding().recyclerViewNew.setClipToPadding(false);
        getBinding().recyclerViewNew.setPadding(10, 0, 0, 0);

        getBinding().recyclerViewTrending.setHasFixedSize(true);
        getBinding().recyclerViewTrending.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        getBinding().recyclerViewTrending.setAdapter(trendingBookAdapter);
        getBinding().recyclerViewTrending.setClipToPadding(false);
        getBinding().recyclerViewTrending.setPadding(10, 0, 0, 0);

        getBinding().recyclerViewStore.setHasFixedSize(true);
        getBinding().recyclerViewStore.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerViewStore.setAdapter(storeBookAdapter);
    }

    private void getAll() {
        RetrofitHelpers.bookService.getAll().enqueue(new Callback<ListBookResponse>() {
            @Override
            public void onResponse(@NonNull Call<ListBookResponse> call, @NonNull Response<ListBookResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    List<Book> result = response.body().getData() != null ? response.body().getData() : Collections.emptyList();
                    if (result.size() > 3) {
                        newBookAdapter.setDataSource(result.subList(0, 2));
                        trendingBookAdapter.setDataSource(result.subList(1, 3));
                        storeBookAdapter.setDataSource(result);
                    } else {
                        newBookAdapter.setDataSource(result);
                        trendingBookAdapter.setDataSource(result);
                        storeBookAdapter.setDataSource(result);
                    }
                }
            }

            @Override
            public void onFailure(Call<ListBookResponse> call, Throwable t) {
                // Handle failure
            }
        });
    }

    public void checkCarts() {
        try {
            getBinding().viewCartExistBook.setVisibility(SessionManager.getCarts().isEmpty() ? View.GONE : View.VISIBLE);
        } catch (Exception ex) {
            Log.e("Loi", Objects.requireNonNull(ex.getMessage()));
        }
    }
}
