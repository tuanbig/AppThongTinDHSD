package com.library.bookapp.presenters.admin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.button.MaterialButton;
import com.library.bookapp.R;
import com.library.bookapp.adapter.AdminAuthorAdapter;
import com.library.bookapp.data.Author;
import com.library.bookapp.databinding.FragmentAdminAuthorBinding;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.ArrayList;
import java.util.List;

public class AdminAuthorFragment extends BaseFragment<FragmentAdminAuthorBinding> {
    private AdminAuthorAdapter adapter;
    private final List<Author> authors = new ArrayList<>();

    @Override
    protected FragmentAdminAuthorBinding findLayoutInflater(@NonNull LayoutInflater inflater, ViewGroup container) {
        return FragmentAdminAuthorBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().openMenu.setOnClickListener(v -> ((AdminActivity) requireActivity()).openMenu());

        getBinding().btnAdd.setOnClickListener(v -> showAddDialog());

        adapter = new AdminAuthorAdapter(authors, this::showEditDialog);

        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerView.setAdapter(adapter);

        getAlls();
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_author, null);
        builder.setView(dialogView);

        EditText editTextCategory = dialogView.findViewById(R.id.editTextCategory);
        MaterialButton btnCancel = dialogView.findViewById(R.id.btnCancel);
        MaterialButton btnAdd = dialogView.findViewById(R.id.btnAdd);

        AlertDialog dialog = builder.create();

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        btnAdd.setOnClickListener(v -> {
            String authorName = editTextCategory.getText().toString().trim();
            if (!authorName.isEmpty()) {
//                RetrofitHelpers.authorService.add(
//                        "Bearer " + SharedPrefManager.getString("token"),
//                        new AuthorRequest(authorName)
//                ).enqueue(new Callback<BaseResponse>() {
//                    @Override
//                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
//                        if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
//                            dialog.dismiss();
//                            Toast.makeText(requireContext(), "Thêm tác giả thành công", Toast.LENGTH_SHORT).show();
//                            getAlls();
//                        }
//                    }
//
//                    @Override
//                    public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable t) {
//                        dialog.dismiss();
//                        Toast.makeText(requireContext(), "Thêm tác giả thất bại", Toast.LENGTH_SHORT).show();
//                    }
//                });
            } else {
                editTextCategory.setError("Vui lòng nhập tên tác giả");
            }
        });

        dialog.show();
    }

    private void showEditDialog(Author author) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_edit_author, null);
        builder.setView(dialogView);

        EditText editTextCategory = dialogView.findViewById(R.id.editTextCategory);
        editTextCategory.setText(author.getName());

        MaterialButton btnCancel = dialogView.findViewById(R.id.btnCancel);
        MaterialButton btnEdit = dialogView.findViewById(R.id.btnEdit);

        btnCancel.setText(author.getFlag() == 1 ? "Vô hiệu hoá" : "Kích hoạt");

        AlertDialog dialog = builder.create();

        btnEdit.setOnClickListener(v -> {
            String authorName = editTextCategory.getText().toString().trim();
            if (!authorName.isEmpty()) {
//                RetrofitHelpers.authorService.update(
//                        "Bearer " + SharedPrefManager.getString("token"),
//                        new AuthorUpRequest(author.getId(), authorName, author.getFlag())
//                ).enqueue(new Callback<BaseResponse>() {
//                    @Override
//                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
//                        if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
//                            dialog.dismiss();
//                            Toast.makeText(requireContext(), "Sửa thông tin thành công", Toast.LENGTH_SHORT).show();
//                            getAlls();
//                        }
//                    }
//
//                    @Override
//                    public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable t) {
//                        dialog.dismiss();
//                        Toast.makeText(requireContext(), "Sửa thông tin thất bại", Toast.LENGTH_SHORT).show();
//                    }
//                });
            } else {
                editTextCategory.setError("Vui lòng nhập tên tác giả");
            }
        });

        btnCancel.setOnClickListener(v -> {
            int newFlag = author.getFlag() == 1 ? 0 : 1;
            String action = newFlag == 1 ? "Kích hoạt" : "Vô hiệu hoá";

//            RetrofitHelpers.authorService.update(
//                    "Bearer " + SharedPrefManager.getString("token"),
//                    new AuthorUpRequest(author.getId(), author.getName(), newFlag)
//            ).enqueue(new Callback<BaseResponse>() {
//                @Override
//                public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
//                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
//                        dialog.dismiss();
//                        Toast.makeText(requireContext(), action + " thành công", Toast.LENGTH_SHORT).show();
//                        getAlls();
//                    }
//                }
//
//                @Override
//                public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable t) {
//                    dialog.dismiss();
//                    Toast.makeText(requireContext(), action + " thất bại", Toast.LENGTH_SHORT).show();
//                }
//            });
        });

        dialog.show();
    }

    private void getAlls() {
//        RetrofitHelpers.authorService.getAll().enqueue(new Callback<AuthorResponse>() {
//            @Override
//            public void onResponse(@NonNull Call<AuthorResponse> call, @NonNull Response<AuthorResponse> response) {
//                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
//                    adapter.setDataSource(response.body().getData());
//                }
//            }
//
//            @Override
//            public void onFailure(@NonNull Call<AuthorResponse> call, @NonNull Throwable t) {
//                // Handle failure case
//            }
//        });
    }
}
