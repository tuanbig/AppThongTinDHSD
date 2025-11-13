package com.library.bookapp.presenters.statistical;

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
import com.library.bookapp.databinding.FragmentStatisticalBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.Collections;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StatisticalFragment extends BaseFragment<FragmentStatisticalBinding> {

    @Override
    protected FragmentStatisticalBinding findLayoutInflater(LayoutInflater inflater, ViewGroup container) {
        return FragmentStatisticalBinding.inflate(inflater, container, false);
    }

    private TransactionAdapter transactionAdapter;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        transactionAdapter = new TransactionAdapter(Collections.emptyList(), transaction -> {
            RetrofitHelpers.bookService.updateTransaction(new UpdateTransactionRequest(transaction.getGroupId()))
                    .enqueue(new Callback<BaseResponse>() {
                        @Override
                        public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                            if (response.isSuccessful() && response.body() != null) {
                                Toast.makeText(requireContext(), "Yêu cầu trả sách thành công", Toast.LENGTH_SHORT).show();
                                getAllTransaction(SessionManager.getCurrentUser().getId());
                            } else {
                                Toast.makeText(requireContext(), "Yêu cầu thất bại", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<BaseResponse> call, Throwable t) {
                            Toast.makeText(requireContext(), "Yêu cầu thất bại", Toast.LENGTH_SHORT).show();
                        }
                    });
        }, false);
        getBinding().recyclerViewStore.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerViewStore.setAdapter(transactionAdapter);
        getAllTransaction(SessionManager.getCurrentUser().getId());
        getBinding().recyclerViewStore.setClipToPadding(false);
        getBinding().recyclerViewStore.setPadding(0, 0, 0, (int) dpToPx(100F, requireContext().getResources().getDisplayMetrics()));
    }

    private void getAllTransaction(int userId) {
        RetrofitHelpers.bookService.getTransactionsByUser(userId)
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
