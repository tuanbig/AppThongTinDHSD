package com.library.bookapp.presenters.auth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.library.bookapp.data.LoginRequest;
import com.library.bookapp.data.UserResponse;
import com.library.bookapp.databinding.FragmentLoginBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.MainActivity;
import com.library.bookapp.presenters.admin.AdminActivity;
import com.library.bookapp.presenters.core.BaseFragment;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginFragment extends BaseFragment<FragmentLoginBinding> {

    private AuthFragmentCallback authFragmentCallback;

    public void setAuthFragmentCallback(AuthFragmentCallback callback) {
        this.authFragmentCallback = callback;
    }

    @Override
    protected FragmentLoginBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentLoginBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().cardBack.setOnClickListener(v -> requireActivity().onBackPressed());
        getBinding().tvGoToRegister.setOnClickListener(v -> {
            if (authFragmentCallback != null) {
                authFragmentCallback.navigateRegister();
            }
        });

        getBinding().btnSignIn.setOnClickListener(v -> {
            String email = getBinding().edtEmail.getText().toString();
            String password = getBinding().edtPassword.getText().toString();

            if (email.isEmpty()) {
                getBinding().edtEmail.setError("Vui lòng nhập thông tin email");
                return;
            }
            if (password.isEmpty()) {
                getBinding().edtPassword.setError("Vui lòng nhập mật khẩu");
                return;
            }

            if (authFragmentCallback != null) {
                authFragmentCallback.showLoading();
            }
            hideKeyboard(getBinding().edtEmail);
            hideKeyboard(getBinding().edtPassword);

            RetrofitHelpers.authService.login(new LoginRequest(email, password)).enqueue(new Callback<UserResponse>() {
                @Override
                public void onResponse(@NonNull Call<UserResponse> call, @NonNull Response<UserResponse> response1) {
                    if (authFragmentCallback != null) {
                        authFragmentCallback.hideLoading();
                    }
                    if (response1.isSuccessful() && response1.body() != null && response1.body().isSuccess()) {
                        Toast.makeText(requireContext(), "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                        if (authFragmentCallback != null) {
                            Intent intent;
                            SessionManager.setCurrentUser(response1.body().getData());
                            if (response1.body() != null && response1.body().getData().getIsAdmin() == 1) {
                                intent = new Intent(requireActivity(), AdminActivity.class);
                            } else {
                                intent = new Intent(requireActivity(), MainActivity.class);
                            }
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);

                            requireActivity().finish();
                        }
                    } else {
                        getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                    }
                }

                @Override
                public void onFailure(@NonNull Call<UserResponse> call, @NonNull Throwable throwable) {
                    getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                    if (authFragmentCallback != null) {
                        authFragmentCallback.hideLoading();
                    }
                }
            });

//            new Handler(Looper.getMainLooper()).postDelayed(() -> {
//                if (authFragmentCallback != null) {
//                    authFragmentCallback.hideLoading();
//                }
//                if ("user@gmail.com".equals(email) && "123456".equals(password)) {
//                    Intent intent = new Intent(requireActivity(), MainActivity.class);
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                    startActivity(intent);
//                    requireActivity().finish();
//                } else {
//                    getBinding().edtPassword.setError("Email hoặc mật khẩu không đúng");
//                }
//            }, 2000L);
        });
    }

    public void hideKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
