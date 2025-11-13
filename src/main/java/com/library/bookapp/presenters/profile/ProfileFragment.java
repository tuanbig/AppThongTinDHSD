package com.library.bookapp.presenters.profile;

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
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.PathResponse;
import com.library.bookapp.data.RegisterRequest;
import com.library.bookapp.data.UpdateUserRequest;
import com.library.bookapp.data.User;
import com.library.bookapp.databinding.FragmentProfileBinding;
import com.library.bookapp.helper.FileUploadHelper;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.core.BaseFragment;
import com.library.bookapp.presenters.splash.SplashActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileFragment extends BaseFragment<FragmentProfileBinding> {

    private Uri uri;
    private final ActivityResultLauncher<Intent> resultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
            try {
                uri = result.getData().getData();
                Bitmap imageBitmap = MediaStore.Images.Media.getBitmap(requireContext().getContentResolver(), result.getData().getData());
                int height = 500 * imageBitmap.getHeight() / imageBitmap.getWidth();
                imageBitmap = Bitmap.createScaledBitmap(imageBitmap, 500, height, false);
                getBinding().ivAvatar.setImageBitmap(imageBitmap);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    });

    @Override
    protected FragmentProfileBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentProfileBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        User user = SessionManager.getCurrentUser();
        if (user != null) {
            Glide.with(requireContext())
                    .load(RetrofitHelpers.BASE_URL + user.getAvatar())
                    .into(getBinding().ivAvatar);

            getBinding().edtEmail.setText(user.getEmail());
            getBinding().edtFullName.setText(user.getDisplayName());
        }

        getBinding().cardAvatar.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            resultLauncher.launch(intent);
        });

        getBinding().btnLogout.setOnClickListener(v -> {
            SessionManager.setCurrentUser(null);
            Intent intent = new Intent(requireActivity(), SplashActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            requireActivity().finish();
        });

        getBinding().btnUpdate.setOnClickListener(v -> {
            String displayName = getBinding().edtFullName.getText().toString().trim();
            if (TextUtils.isEmpty(displayName)) {
                getBinding().edtFullName.setError("Tên hiển thị không được để trống");
                return;
            }
            if (SessionManager.getCurrentUser() == null) {
                return;
            }
            if (uri != null) {
                RetrofitHelpers.uploadService.upload(FileUploadHelper.prepareFilePart(requireContext(), uri)).enqueue(new Callback<PathResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<PathResponse> call, @NonNull Response<PathResponse> response) {
                        if (response.isSuccessful() && response.body() != null && !TextUtils.isEmpty(response.body().getFilePath())) {
                            String path = response.body().getFilePath();
                            RetrofitHelpers.authService.updateUser(new UpdateUserRequest(SessionManager.getCurrentUser().getId(),
                                    displayName,
                                    path
                            )).enqueue(new Callback<BaseResponse>() {
                                @Override
                                public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
                                    Toast.makeText(requireContext(), "Cập nhật thaành công!", Toast.LENGTH_SHORT).show();
                                    SessionManager.getCurrentUser().setDisplayName(displayName);
                                    SessionManager.getCurrentUser().setAvatar(path);
                                }

                                @Override
                                public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable throwable) {
                                    Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else {
                            Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<PathResponse> call, @NonNull Throwable throwable) {
                        Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                RetrofitHelpers.authService.updateUser(new UpdateUserRequest(SessionManager.getCurrentUser().getId(),
                        displayName,
                        SessionManager.getCurrentUser().getAvatar()
                )).enqueue(new Callback<BaseResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
                        Toast.makeText(requireContext(), "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                        SessionManager.getCurrentUser().setDisplayName(displayName);
                    }

                    @Override
                    public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable throwable) {
                        Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}
