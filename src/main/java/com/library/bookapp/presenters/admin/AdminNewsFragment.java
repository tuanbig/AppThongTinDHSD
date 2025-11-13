package com.library.bookapp.presenters.admin;

import static androidx.core.util.TypedValueCompat.dpToPx;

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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.library.bookapp.R;
import com.library.bookapp.adapter.NewsAdapter;
import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.CreatePostRequest;
import com.library.bookapp.data.ListPostResponse;
import com.library.bookapp.data.News;
import com.library.bookapp.data.PathResponse;
import com.library.bookapp.data.RegisterRequest;
import com.library.bookapp.databinding.FragmentAdminNewsBinding;
import com.library.bookapp.helper.FileUploadHelper;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.Collections;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminNewsFragment extends BaseFragment<FragmentAdminNewsBinding> {

    @Override
    protected FragmentAdminNewsBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentAdminNewsBinding.inflate(inflater, container, false);
    }

    private NewsAdapter newsAdapter;


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().openMenu.setOnClickListener(v -> ((AdminActivity) requireActivity()).openMenu());

        newsAdapter = new NewsAdapter(Collections.emptyList(), this::showEditDialog);
        getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().recyclerView.setAdapter(newsAdapter);
        getBinding().recyclerView.setClipToPadding(false);
        getBinding().recyclerView.setPadding(0, 0, 0, (int) dpToPx(100F, requireContext().getResources().getDisplayMetrics()));

        getBinding().btnAdd.setOnClickListener(v -> {
            showAddDialog();
        });

        getAlls();
    }

    private Uri uri;
    private ImageView ivThumbnail;
    private final ActivityResultLauncher<Intent> resultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
            try {
                uri = result.getData().getData();
                Bitmap imageBitmap = MediaStore.Images.Media.getBitmap(requireContext().getContentResolver(), result.getData().getData());
                int height = 500 * imageBitmap.getHeight() / imageBitmap.getWidth();
                imageBitmap = Bitmap.createScaledBitmap(imageBitmap, 500, height, false);
                if (ivThumbnail != null) {
                    ivThumbnail.setImageBitmap(imageBitmap);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    });

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_create_post, null);
        builder.setView(dialogView);

        EditText edtTitle = dialogView.findViewById(R.id.editTitle);
        EditText edtDescription = dialogView.findViewById(R.id.editDescription);

        ivThumbnail = dialogView.findViewById(R.id.ivThumbnail);
        ivThumbnail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            resultLauncher.launch(intent);
        });

        RadioButton rbNews = dialogView.findViewById(R.id.rbNews);
        RadioButton rbAdmission = dialogView.findViewById(R.id.rbAdmission);
        RadioButton rbEvents = dialogView.findViewById(R.id.rbEvents);

        MaterialButton btnCancel = dialogView.findViewById(R.id.btnCancel);
        MaterialButton btnAdd = dialogView.findViewById(R.id.btnAdd);

        AlertDialog dialog = builder.create();

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        btnAdd.setOnClickListener(v -> {
            int type = -1;
            if (rbNews.isChecked()) {
                type = 0;
            } else if (rbAdmission.isChecked()) {
                type = 1;
            } else if (rbEvents.isChecked()) {
                type = 2;
            }
            if (type == -1) {
                Toast.makeText(requireContext(), "Vui lòng chọn loại bài viết", Toast.LENGTH_SHORT).show();
                return;
            }
            if (edtTitle.getText().toString().isEmpty()) {
                edtTitle.setError("Vui lòng nhập tiêu đề");
                return;
            }
            if (edtDescription.getText().toString().isEmpty()) {
                edtDescription.setError("Vui lòng nhập nội dung");
                return;
            }
            int finalType = type;
            if (uri != null) {
                RetrofitHelpers.uploadService.upload(FileUploadHelper.prepareFilePart(requireContext(), uri)).enqueue(new Callback<PathResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<PathResponse> call, @NonNull Response<PathResponse> response) {
                        if (response.isSuccessful() && response.body() != null && !TextUtils.isEmpty(response.body().getFilePath())) {
                            RetrofitHelpers.postService.createPost(new CreatePostRequest(
                                    edtTitle.getText().toString().trim(),
                                    edtDescription.getText().toString().trim(),
                                    finalType,
                                    response.body().getFilePath(),
                                    "Quản trị viên",
                                    "04/04/2025"
                            )).enqueue(new Callback<BaseResponse>() {
                                @Override
                                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                                    dialog.dismiss();
                                    uri = null;
                                    getAlls();
                                }

                                @Override
                                public void onFailure(Call<BaseResponse> call, Throwable throwable) {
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
                RetrofitHelpers.postService.createPost(new CreatePostRequest(
                        edtTitle.getText().toString().trim(),
                        edtDescription.getText().toString().trim(),
                        finalType,
                        null,
                        "Quản trị viên",
                        "04/04/2025"
                )).enqueue(new Callback<BaseResponse>() {
                    @Override
                    public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                        dialog.dismiss();
                        uri = null;
                        getAlls();
                    }

                    @Override
                    public void onFailure(Call<BaseResponse> call, Throwable throwable) {
                        Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        dialog.show();
    }

    private void showEditDialog(News news) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_edit_post, null);
        builder.setView(dialogView);

        EditText edtTitle = dialogView.findViewById(R.id.editTitle);
        EditText edtDescription = dialogView.findViewById(R.id.editDescription);

        ivThumbnail = dialogView.findViewById(R.id.ivThumbnail);
        ivThumbnail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            resultLauncher.launch(intent);
        });

        RadioButton rbNews = dialogView.findViewById(R.id.rbNews);
        RadioButton rbAdmission = dialogView.findViewById(R.id.rbAdmission);
        RadioButton rbEvents = dialogView.findViewById(R.id.rbEvents);

        MaterialButton btnDelete = dialogView.findViewById(R.id.btnDelete);
        MaterialButton btnUpdate = dialogView.findViewById(R.id.btnUpdate);

        edtTitle.setText(news.getTitle());
        edtDescription.setText(news.getDescription());
        if (news.getType() == 0) {
            rbNews.setChecked(true);
        } else if (news.getType() == 1) {
            rbAdmission.setChecked(true);
        } else if (news.getType() == 2) {
            rbEvents.setChecked(true);
        }

        if (news.getThumbnail() != null) {
            Glide.with(requireContext())
                    .load(RetrofitHelpers.BASE_URL.concat(news.getThumbnail()))
                    .into(ivThumbnail);
        }

        AlertDialog dialog = builder.create();

        btnDelete.setOnClickListener(v -> {
            RetrofitHelpers.postService.deletePost(news.getId()).enqueue(new Callback<BaseResponse>() {
                @Override
                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                    Toast.makeText(requireContext(), "Xoá thành công!", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    uri = null;
                    getAlls();
                }

                @Override
                public void onFailure(Call<BaseResponse> call, Throwable throwable) {
                    Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                }
            });
        });
        btnUpdate.setOnClickListener(v -> {
            int type = -1;
            if (rbNews.isChecked()) {
                type = 0;
            } else if (rbAdmission.isChecked()) {
                type = 1;
            } else if (rbEvents.isChecked()) {
                type = 2;
            }
            if (type == -1) {
                Toast.makeText(requireContext(), "Vui lòng chọn loại bài viết", Toast.LENGTH_SHORT).show();
                return;
            }
            if (edtTitle.getText().toString().isEmpty()) {
                edtTitle.setError("Vui lòng nhập tiêu đề");
                return;
            }
            if (edtDescription.getText().toString().isEmpty()) {
                edtDescription.setError("Vui lòng nhập nội dung");
                return;
            }
            int finalType = type;
            if (uri != null) {
                RetrofitHelpers.uploadService.upload(FileUploadHelper.prepareFilePart(requireContext(), uri)).enqueue(new Callback<PathResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<PathResponse> call, @NonNull Response<PathResponse> response) {
                        if (response.isSuccessful() && response.body() != null && !TextUtils.isEmpty(response.body().getFilePath())) {
                            RetrofitHelpers.postService.updatePost(new CreatePostRequest(
                                    news.getId(),
                                    edtTitle.getText().toString().trim(),
                                    edtDescription.getText().toString().trim(),
                                    finalType,
                                    response.body().getFilePath(),
                                    "Quản trị viên",
                                    "04/04/2025"
                            )).enqueue(new Callback<BaseResponse>() {
                                @Override
                                public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                                    Toast.makeText(requireContext(), "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                                    dialog.dismiss();
                                    uri = null;
                                    getAlls();
                                }

                                @Override
                                public void onFailure(Call<BaseResponse> call, Throwable throwable) {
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
                RetrofitHelpers.postService.updatePost(new CreatePostRequest(
                        news.getId(),
                        edtTitle.getText().toString().trim(),
                        edtDescription.getText().toString().trim(),
                        finalType,
                        news.getThumbnail(),
                        "Quản trị viên",
                        "04/04/2025"
                )).enqueue(new Callback<BaseResponse>() {
                    @Override
                    public void onResponse(Call<BaseResponse> call, Response<BaseResponse> response) {
                        Toast.makeText(requireContext(), "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                        uri = null;
                        getAlls();
                    }

                    @Override
                    public void onFailure(Call<BaseResponse> call, Throwable throwable) {
                        Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        dialog.show();
    }

    private void getAlls() {
        RetrofitHelpers.postService.getAll().enqueue(new Callback<ListPostResponse>() {
            @Override
            public void onResponse(@NonNull Call<ListPostResponse> call, @NonNull Response<ListPostResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getData() != null) {
                    newsAdapter.updateSource(response.body().getData());
                }
            }

            @Override
            public void onFailure(@NonNull Call<ListPostResponse> call, @NonNull Throwable throwable) {

            }
        });
    }
}
