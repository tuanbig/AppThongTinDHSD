package com.library.bookapp.presenters.change_password;

import android.widget.Toast;

import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.ChangePWRequest;
import com.library.bookapp.databinding.ActivityChangePasswordBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangePasswordActivity extends BaseActivity<ActivityChangePasswordBinding> {

    private int userId;

    @Override
    protected ActivityChangePasswordBinding findLayoutInflater() {
        return ActivityChangePasswordBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void onSetupView() {
        super.onSetupView();

        if (getIntent() == null) {
            finish();
            return;
        }
        userId = getIntent().getIntExtra("user_id", -1);
        if (userId == -1) {
            finish();
            return;
        }

        getBinding().cardBack.setOnClickListener(v -> {
            getOnBackPressedDispatcher().onBackPressed();
        });

        getBinding().btnChangePassword.setOnClickListener(v -> {
            String newPassword = getBinding().edtPassword.getText().toString();
            String confirmPassword = getBinding().edtConfirmPassword.getText().toString();

            if (newPassword.isEmpty()) {
                getBinding().edtPassword.setError("Vui lòng nhập mật khẩu mới");
                return;
            }
            if (confirmPassword.isEmpty()) {
                getBinding().edtConfirmPassword.setError("Vui lòng xác nhận mật khẩu mới");
                return;
            }
            if (!newPassword.equals(confirmPassword)) {
                getBinding().edtConfirmPassword.setError("Mật khẩu không khớp");
                return;
            }

            RetrofitHelpers.authService.changePassword(new ChangePWRequest(userId, newPassword)).enqueue(new Callback<BaseResponse>() {
                @Override
                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                    Toast.makeText(ChangePasswordActivity.this, "Thay đổi mật khẩu thành công!", Toast.LENGTH_SHORT).show();
                    finish();
                }

                @Override
                public void onFailure(Call<BaseResponse> call, Throwable throwable) {
                    Toast.makeText(ChangePasswordActivity.this, "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
