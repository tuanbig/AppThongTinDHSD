package com.library.bookapp.presenters.cart;

import android.app.DatePickerDialog;
import android.icu.util.Calendar;
import android.view.View;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.bookapp.adapter.StoreBookAdapter;
import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.Book;
import com.library.bookapp.data.CreateTransactionRequest;
import com.library.bookapp.databinding.ActivityCartBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.core.BaseActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CartActivity extends BaseActivity<ActivityCartBinding> {
    @Override
    protected ActivityCartBinding findLayoutInflater() {
        return ActivityCartBinding.inflate(getLayoutInflater());
    }

    private final StoreBookAdapter cartBookAdapter = new StoreBookAdapter(SessionManager.getCarts(), new StoreBookAdapter.OnBookClick() {
        @Override
        public void onClickItem(Book book) {
            SessionManager.getCarts().remove(book);
            cartBookAdapter.setDataSource(SessionManager.getCarts());
        }
    }, true);

    @Override
    protected void onSetupView() {
        super.onSetupView();

        getBinding().cardBack.setOnClickListener(v -> onBackPressed());

        getBinding().recyclerView.setHasFixedSize(true);
        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(this));
        getBinding().recyclerView.setAdapter(cartBookAdapter);

        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = currentDate.format(formatter);

        getBinding().edtStartDate.setText(formattedDate);
        getBinding().edtEndDate.setOnClickListener(v -> showDatePickerDialog());

        getBinding().tvSubmit.setOnClickListener(v -> {
            if (SessionManager.getCarts().isEmpty()) {
                Toast.makeText(this, "Giỏ hàng trống", Toast.LENGTH_SHORT).show();
                return;
            }

            String transactionId = UUID.randomUUID().toString();
            String startDate = getBinding().edtStartDate.getText().toString();
            if (startDate.contains("_")) {
                Toast.makeText(this, "Vui lòng chọn ngày mượn", Toast.LENGTH_SHORT).show();
                return;
            }
            String endDate = getBinding().edtEndDate.getText().toString();
            if (endDate.contains("_")) {
                Toast.makeText(this, "Vui lòng chọn ngày trả", Toast.LENGTH_SHORT).show();
                return;
            }

            SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");

            List<Integer> bookIds = SessionManager.getCarts().stream().map(Book::getId).collect(Collectors.toList());
            String startDateC = "";
            try {
                startDateC = outputFormat.format(inputFormat.parse(startDate));
            } catch (ParseException e) {
                startDateC = "";
            }
            String endDateC = "";
            try {
                endDateC = outputFormat.format(inputFormat.parse(endDate));
            } catch (ParseException e) {
                endDateC = "";
            }
            CreateTransactionRequest request = new CreateTransactionRequest(
                    transactionId,
                    SessionManager.getCurrentUser().getId(),
                    bookIds,
                    startDateC,
                    endDateC
            );

            getBinding().loadingView.setVisibility(View.VISIBLE);
            RetrofitHelpers.bookService.createTransaction(request).enqueue(new Callback<BaseResponse>() {
                @Override
                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                    getBinding().loadingView.setVisibility(View.GONE);
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        Toast.makeText(CartActivity.this, "Yêu cầu mượn sách thành công", Toast.LENGTH_SHORT).show();
                        SessionManager.getCarts().clear();
                        finish();
                    } else {
                        Toast.makeText(CartActivity.this, "Lỗi", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<BaseResponse> call, Throwable t) {
                    getBinding().loadingView.setVisibility(View.GONE);
                    Toast.makeText(CartActivity.this, "Lỗi", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String formattedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear);
                    getBinding().edtEndDate.setText(formattedDate);
                },
                year, month, day
        );
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
        datePickerDialog.show();
    }
}
