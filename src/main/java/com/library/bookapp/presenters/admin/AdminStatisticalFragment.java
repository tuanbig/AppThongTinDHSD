package com.library.bookapp.presenters.admin;

import static androidx.core.util.TypedValueCompat.dpToPx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.bookapp.adapter.TransactionAdapter;
import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.ListTransactionResponse;
import com.library.bookapp.data.UpdateTransactionRequest;
import com.library.bookapp.databinding.FragmentAdminStatisticalBinding;
import com.library.bookapp.databinding.FragmentStatisticalBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.Collections;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminStatisticalFragment extends BaseFragment<FragmentAdminStatisticalBinding> {

    @Override
    protected FragmentAdminStatisticalBinding findLayoutInflater(LayoutInflater inflater, ViewGroup container) {
        return FragmentAdminStatisticalBinding.inflate(inflater, container, false);
    }

    private TransactionAdapter transactionAdapter;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().openMenu.setOnClickListener(v -> ((AdminActivity) requireActivity()).openMenu());
        transactionAdapter = new TransactionAdapter(Collections.emptyList(), transaction -> {
        }, true);
        getBinding().recyclerViewStore.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerViewStore.setAdapter(transactionAdapter);
        getAllTransaction();
        getBinding().recyclerViewStore.setClipToPadding(false);
        getBinding().recyclerViewStore.setPadding(0, 0, 0, (int) dpToPx(150F, requireContext().getResources().getDisplayMetrics()));
    }

    private void getAllTransaction() {
        RetrofitHelpers.bookService.getTransactions()
                .enqueue(new Callback<ListTransactionResponse>() {
                    @Override
                    public void onResponse(Call<ListTransactionResponse> call, Response<ListTransactionResponse> response) {
                        if (response.isSuccessful() && response.body() != null && !response.body().getData().isEmpty()) {
                            getBinding().recyclerViewStore.setVisibility(View.VISIBLE);
                            getBinding().tvEmpty.setVisibility(View.GONE);
                            transactionAdapter.updateData(response.body().getData());
                        } else {
                            getBinding().tvEmpty.setVisibility(View.VISIBLE);
                            getBinding().recyclerViewStore.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onFailure(Call<ListTransactionResponse> call, Throwable t) {
                        getBinding().tvEmpty.setVisibility(View.VISIBLE);
                        getBinding().recyclerViewStore.setVisibility(View.GONE);
                    }
                });
    }
}
