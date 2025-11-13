package com.library.bookapp.presenters.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.library.bookapp.R;
import com.library.bookapp.adapter.AdminUserAdapter;
import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.ListUserResponse;
import com.library.bookapp.data.UpdateAdminUserRequest;
import com.library.bookapp.data.UpdateUserRequest;
import com.library.bookapp.data.User;
import com.library.bookapp.databinding.FragmentAdminUserBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.change_password.ChangePasswordActivity;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.Collections;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminUserFragment extends BaseFragment<FragmentAdminUserBinding> {

    private AdminUserAdapter adapter;

    @Override
    protected FragmentAdminUserBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentAdminUserBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new AdminUserAdapter(Collections.emptyList(), this::showUserDialog);
        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerView.setAdapter(adapter);
        getAlls();

        getBinding().openMenu.setOnClickListener(v -> ((AdminActivity) requireActivity()).openMenu());
    }

    private void getAlls() {
        RetrofitHelpers.authService.getAlls().enqueue(new Callback<ListUserResponse>() {
            @Override
            public void onResponse(Call<ListUserResponse> call, Response<ListUserResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getData() != null) {
                    adapter.setUsers(response.body().getData());
                }
            }

            @Override
            public void onFailure(Call<ListUserResponse> call, Throwable throwable) {

            }
        });
    }

    private void showUserDialog(User user) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_edit_user, null);
        builder.setView(dialogView);

        TextView tvDisplayName = dialogView.findViewById(R.id.tvDisplayName);
        TextView tvEmail = dialogView.findViewById(R.id.tvEmail);

        ImageView ivThumbnail = dialogView.findViewById(R.id.ivThumbnail);

        RadioButton rbAdmin = dialogView.findViewById(R.id.rbAdmin);
        RadioButton rbUser = dialogView.findViewById(R.id.rbUser);

        MaterialButton btnDelete = dialogView.findViewById(R.id.btnDelete);
        MaterialButton btnChangePassword = dialogView.findViewById(R.id.btnChangePassword);
        MaterialButton btnUpdate = dialogView.findViewById(R.id.btnUpdate);

        tvDisplayName.setText(user.getDisplayName());
        tvEmail.setText(user.getEmail());
        if (user.getIsAdmin() == 1) {
            rbAdmin.setChecked(true);
        } else if (user.getIsAdmin() == 0) {
            rbUser.setChecked(true);
        }

        if (user.getAvatar() != null) {
            Glide.with(requireContext())
                    .load(RetrofitHelpers.BASE_URL.concat(user.getAvatar()))
                    .error(R.drawable.school)
                    .into(ivThumbnail);
        } else {
            Glide.with(requireContext())
                    .load(R.drawable.school)
                    .into(ivThumbnail);
        }

        AlertDialog dialog = builder.create();

        btnDelete.setOnClickListener(v -> {
            RetrofitHelpers.authService.deleteUser(user.getId()).enqueue(new Callback<BaseResponse>() {
                @Override
                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                    Toast.makeText(requireContext(), "Xoá thành công!", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    getAlls();
                }

                @Override
                public void onFailure(Call<BaseResponse> call, Throwable throwable) {
                    Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                }
            });
        });
        btnUpdate.setOnClickListener(v -> {
            int isAdmin = 0;
            if (rbAdmin.isChecked()) {
                isAdmin = 1;
            }
            RetrofitHelpers.authService.updateRoleUser(new UpdateAdminUserRequest(user.getId(), isAdmin)).enqueue(new Callback<BaseResponse>() {
                @Override
                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                    Toast.makeText(requireContext(), "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    getAlls();
                }

                @Override
                public void onFailure(Call<BaseResponse> call, Throwable throwable) {
                    Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                }
            });
        });
        btnChangePassword.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), ChangePasswordActivity.class);
            intent.putExtra("user_id", user.getId());
            startActivity(intent);
        });

        dialog.show();
    }
}
