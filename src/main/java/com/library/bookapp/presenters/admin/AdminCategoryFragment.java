package com.library.bookapp.presenters.admin;


import static androidx.core.util.TypedValueCompat.dpToPx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.button.MaterialButton;
import com.library.bookapp.R;
import com.library.bookapp.adapter.AdminCategoryAdapter;
import com.library.bookapp.data.Category;
import com.library.bookapp.databinding.FragmentAdminCategoryBinding;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.ArrayList;
import java.util.List;

public class AdminCategoryFragment extends BaseFragment<FragmentAdminCategoryBinding> {

    private AdminCategoryAdapter adapter;
    private List<Category> categories = new ArrayList<>();

    @Override
    protected FragmentAdminCategoryBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentAdminCategoryBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().openMenu.setOnClickListener(v -> ((AdminActivity) requireActivity()).openMenu());
        getBinding().btnAdd.setOnClickListener(v -> showAddCategoryDialog());

        adapter = new AdminCategoryAdapter(categories, this::showEditCategoryDialog);

        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerView.setAdapter(adapter);
        getBinding().recyclerView.setClipToPadding(false);
        getBinding().recyclerView.setPadding(0, 0, 0, (int) dpToPx(100F, requireContext().getResources().getDisplayMetrics()));

        getAlls();
    }

    private void showAddCategoryDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        View dialogView = inflater.inflate(R.layout.dialog_add_category, null);
        builder.setView(dialogView);

        EditText editTextCategory = dialogView.findViewById(R.id.editTextCategory);
        MaterialButton btnCancel = dialogView.findViewById(R.id.btnCancel);
        MaterialButton btnAdd = dialogView.findViewById(R.id.btnAdd);

        AlertDialog dialog = builder.create();

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        btnAdd.setOnClickListener(v -> {
            String categoryName = editTextCategory.getText().toString().trim();
            if (!categoryName.isEmpty()) {
//                RetrofitHelpers.categoryService.add(
//                        "Bearer " + SharedPrefManager.getString("token"),
//                        new CategoryRequest(categoryName)
//                ).enqueue(new Callback<BaseResponse>() {
//                    @Override
//                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
//                        if (response.isSuccessful() && response.body() != null && response.body().getSuccess()) {
//                            dialog.dismiss();
//                            Toast.makeText(requireContext(), "Thêm thể loại thành công", Toast.LENGTH_SHORT).show();
//                            getAlls();
//                        }
//                    }
//
//                    @Override
//                    public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable t) {
//                        dialog.dismiss();
//                        Toast.makeText(requireContext(), "Thêm thể loại thất bại", Toast.LENGTH_SHORT).show();
//                    }
//                });
            } else {
                editTextCategory.setError("Vui lòng nhập tên thể loại");
            }
        });
        dialog.show();
    }

    private void showEditCategoryDialog(Category category) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        LayoutInflater inflater = LayoutInflater.from(requireContext());
        View dialogView = inflater.inflate(R.layout.dialog_edit_category, null);
        builder.setView(dialogView);

        EditText editTextCategory = dialogView.findViewById(R.id.editTextCategory);
        editTextCategory.setText(category.getName());
        MaterialButton btnCancel = dialogView.findViewById(R.id.btnCancel);
        MaterialButton btnEdit = dialogView.findViewById(R.id.btnEdit);

        btnCancel.setText(category.getFlag() == 1 ? "Vô hiệu hoá" : "Kích hoạt");

        AlertDialog dialog = builder.create();

        btnEdit.setOnClickListener(v -> {
            String categoryName = editTextCategory.getText().toString().trim();
            if (!categoryName.isEmpty()) {
//                RetrofitHelpers.categoryService.update(
//                        "Bearer " + SharedPrefManager.getString("token"),
//                        new CategoryUpRequest(category.getId(), categoryName, category.getFlag())
//                ).enqueue(new Callback<BaseResponse>() {
//                    @Override
//                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
//                        if (response.isSuccessful() && response.body() != null && response.body().getSuccess()) {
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
                editTextCategory.setError("Vui lòng nhập tên thể loại");
            }
        });

        btnCancel.setOnClickListener(v -> {
            int newFlag = (category.getFlag() == 1) ? 0 : 1;
            String message = (newFlag == 0) ? "Vô hiệu hoá" : "Kích hoạt";

//            RetrofitHelpers.categoryService.update(
//                    "Bearer " + SharedPrefManager.getString("token"),
//                    new CategoryUpRequest(category.getId(), category.getName(), newFlag)
//            ).enqueue(new Callback<BaseResponse>() {
//                @Override
//                public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
//                    if (response.isSuccessful() && response.body() != null && response.body().getSuccess()) {
//                        dialog.dismiss();
//                        Toast.makeText(requireContext(), message + " thành công", Toast.LENGTH_SHORT).show();
//                        getAlls();
//                    }
//                }
//
//                @Override
//                public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable t) {
//                    dialog.dismiss();
//                    Toast.makeText(requireContext(), message + " thất bại", Toast.LENGTH_SHORT).show();
//                }
//            });
        });

        dialog.show();
    }

    private void getAlls() {
//        RetrofitHelpers.categoryService.getAll().enqueue(new Callback<CategoryResponse>() {
//            @Override
//            public void onResponse(@NonNull Call<CategoryResponse> call, @NonNull Response<CategoryResponse> response) {
//                if (response.isSuccessful() && response.body() != null && response.body().getSuccess()) {
//                    adapter.setDataSource(response.body().getData() != null ? response.body().getData() : new ArrayList<>());
//                }
//            }
//
//            @Override
//            public void onFailure(@NonNull Call<CategoryResponse> call, @NonNull Throwable t) {
//                // Xử lý lỗi nếu cần
//            }
//        });
    }
}
