package com.library.bookapp.presenters.auth;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.PathResponse;
import com.library.bookapp.data.RegisterRequest;
import com.library.bookapp.databinding.FragmentRegisterBinding;
import com.library.bookapp.helper.FileUploadHelper;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseFragment;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterFragment extends BaseFragment<FragmentRegisterBinding> {

    private Uri uri;
    private AuthFragmentCallback authFragmentCallback;

    public void setAuthFragmentCallback(AuthFragmentCallback callback) {
        this.authFragmentCallback = callback;
    }

    @Override
    protected FragmentRegisterBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentRegisterBinding.inflate(inflater, container, false);
    }

    private final ActivityResultLauncher<Intent> resultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
            try {
                uri = result.getData().getData();
                Bitmap imageBitmap = MediaStore.Images.Media.getBitmap(requireContext().getContentResolver(), result.getData().getData());
                int height = 300 * imageBitmap.getHeight() / imageBitmap.getWidth();
                imageBitmap = Bitmap.createScaledBitmap(imageBitmap, 300, height, false);
                getBinding().ivAvatar.setImageBitmap(imageBitmap);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    });

    @SuppressLint("IntentReset")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().cardBack.setOnClickListener(v -> {
            if (authFragmentCallback != null) {
                authFragmentCallback.navigateLogin();
            }
        });

        getBinding().cardAvatar.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            resultLauncher.launch(intent);
        });

        getBinding().btnSignUp.setOnClickListener(v -> {
            String email = getBinding().edtEmail.getText().toString();
            String password = getBinding().edtPassword.getText().toString();
            String fullName = getBinding().edtFullName.getText().toString();

            if (email.isEmpty()) {
                getBinding().edtEmail.setError("Vui lòng nhập thông tin email");
                return;
            }
            if (password.isEmpty()) {
                getBinding().edtPassword.setError("Vui lòng nhập mật khẩu");
                return;
            }
            if (fullName.isEmpty()) {
                getBinding().edtFullName.setError("Vui lòng nhập tên hiển thị");
                return;
            }

            if (authFragmentCallback != null) {
                authFragmentCallback.showLoading();
            }

            if (uri != null) {
                RetrofitHelpers.uploadService.upload(FileUploadHelper.prepareFilePart(requireContext(), uri)).enqueue(new Callback<PathResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<PathResponse> call, @NonNull Response<PathResponse> response) {
                        if (response.isSuccessful() && response.body() != null && !TextUtils.isEmpty(response.body().getFilePath())) {
                            RetrofitHelpers.authService.register(new RegisterRequest(email, password, fullName, response.body().getFilePath())).enqueue(new Callback<BaseResponse>() {
                                @Override
                                public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response1) {
                                    if (authFragmentCallback != null) {
                                        authFragmentCallback.hideLoading();
                                    }
                                    if (response1.isSuccessful() && response1.body() != null && response1.body().isSuccess()) {
                                        Toast.makeText(requireContext(), "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                                        if (authFragmentCallback != null) {
                                            authFragmentCallback.navigateLogin();
                                        }
                                    } else {
                                        getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                                    }
                                }

                                @Override
                                public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable throwable) {
                                    getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                                    if (authFragmentCallback != null) {
                                        authFragmentCallback.hideLoading();
                                    }
                                }
                            });
                        } else {
                            getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                            if (authFragmentCallback != null) {
                                authFragmentCallback.hideLoading();
                            }
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<PathResponse> call, @NonNull Throwable throwable) {
                        getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                        if (authFragmentCallback != null) {
                            authFragmentCallback.hideLoading();
                        }
                    }
                });
            } else {
                RetrofitHelpers.authService.register(new RegisterRequest(email, password, fullName)).enqueue(new Callback<BaseResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
                        if (authFragmentCallback != null) {
                            authFragmentCallback.hideLoading();
                        }
                        if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                            Toast.makeText(requireContext(), "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                            if (authFragmentCallback != null) {
                                authFragmentCallback.navigateLogin();
                            }
                        } else {
                            getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable throwable) {
                        getBinding().edtPassword.setError("Đã có lỗi xảy ra!");
                        if (authFragmentCallback != null) {
                            authFragmentCallback.hideLoading();
                        }
                    }
                });
            }
        });
    }
}