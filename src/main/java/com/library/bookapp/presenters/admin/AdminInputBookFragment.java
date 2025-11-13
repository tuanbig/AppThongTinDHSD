package com.library.bookapp.presenters.admin;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.bookapp.adapter.BookImageAdapter;
import com.library.bookapp.data.BaseResponse;
import com.library.bookapp.data.Book;
import com.library.bookapp.data.BookImage;
import com.library.bookapp.data.CreateBookRequest;
import com.library.bookapp.data.PathResponse;
import com.library.bookapp.data.UpdateBookRequest;
import com.library.bookapp.databinding.FragmentAdminCreateBookBinding;
import com.library.bookapp.helper.FileUploadHelper;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminInputBookFragment extends BaseFragment<FragmentAdminCreateBookBinding> {

    private Book book;

    public AdminInputBookFragment(Book book) {
        this.book = book;
    }

    private final ArrayList<BookImage> bookImages = new ArrayList<>();
    private BookImageAdapter bookImageAdapter;

    @Override
    protected FragmentAdminCreateBookBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentAdminCreateBookBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bookImages.add(new BookImage()); // phần tử đầu

        bookImageAdapter = new BookImageAdapter(bookImages, () -> ((AdminActivity) requireActivity()).openPickImage());

        getBinding().cardBack.setOnClickListener(v -> {
            ((AdminActivity) requireActivity()).refreshFragment();
            requireActivity().getOnBackPressedDispatcher().onBackPressed();
        });

        getBinding().recyclerViewImages.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        getBinding().recyclerViewImages.setAdapter(bookImageAdapter);

        getBinding().btnCreate.setOnClickListener(v -> {
            if (bookImages.size() <= 1) {
                showToast("Vui lòng chọn hình ảnh");
                return;
            }

            String name = getBinding().edtName.getText().toString().trim();
            if (name.isEmpty()) {
                getBinding().edtName.requestFocus();
                getBinding().edtName.setSelection(name.length());
                showToast("Vui lòng nhập tên sách");
                return;
            }

            String publisher = getBinding().edtPublic.getText().toString().trim();
            if (publisher.isEmpty()) {
                getBinding().edtPublic.requestFocus();
                getBinding().edtPublic.setSelection(publisher.length());
                showToast("Vui lòng nhập tên nhà xuất bản");
                return;
            }

            String publicDate = getBinding().edtPublicDate.getText().toString().trim();
            if (publicDate.isEmpty()) {
                getBinding().edtPublicDate.requestFocus();
                getBinding().edtPublicDate.setSelection(publicDate.length());
                showToast("Vui lòng nhập năm xuất bản");
                return;
            }

            String editionNumber = getBinding().edtEditionNumber.getText().toString().trim();
            if (editionNumber.isEmpty()) {
                getBinding().edtEditionNumber.requestFocus();
                getBinding().edtEditionNumber.setSelection(0);
                showToast("Vui lòng nhập thông tin tái bản");
                return;
            }

            String pageNumber = getBinding().edtPageNumber.getText().toString().trim();
            if (pageNumber.isEmpty()) {
                getBinding().edtPageNumber.requestFocus();
                getBinding().edtPageNumber.setSelection(pageNumber.length());
                showToast("Vui lòng nhập số trang");
                return;
            }

            String category = getBinding().edtCategory.getText().toString().trim();
            if (category.isEmpty()) {
                getBinding().edtCategory.requestFocus();
                getBinding().edtCategory.setSelection(category.length());
                showToast("Vui lòng nhập thể loại");
                return;
            }

            String author = getBinding().edtAuthor.getText().toString().trim();
            if (author.isEmpty()) {
                getBinding().edtAuthor.requestFocus();
                getBinding().edtAuthor.setSelection(category.length());
                showToast("Vui lòng nhập tác giả");
                return;
            }
            boolean soft = getBinding().rbSoft.isChecked();
            boolean hard = getBinding().rbHard.isChecked();

            if (!soft && !hard) {
                showToast("Vui lòng chọn bản cứng hoặc bản mềm");
                return;
            }

            String description = getBinding().edtDescription.getText().toString().trim();
            if (description.isEmpty()) {
                getBinding().edtDescription.requestFocus();
                getBinding().edtDescription.setSelection(description.length());
                showToast("Vui lòng nhập mô tả ngắn cho sách");
                return;
            }

            getBinding().loadingView.setVisibility(View.VISIBLE);

            RetrofitHelpers.uploadService.upload(FileUploadHelper.prepareFilePart(requireContext(), bookImages.get(1).getUri())).enqueue(new Callback<PathResponse>() {
                @Override
                public void onResponse(Call<PathResponse> call, Response<PathResponse> response) {
                    CreateBookRequest request = new CreateBookRequest(
                            name,
                            description,
                            author,
                            publisher,
                            Integer.parseInt(publicDate),
                            Integer.parseInt(editionNumber),
                            response.body().getFilePath(),
                            Integer.parseInt(pageNumber),
                            category,
                            soft ? "softcover" : "hardcover"
                    );
                    RetrofitHelpers.bookService.createBook(request)
                            .enqueue(new Callback<BaseResponse>() {
                                @Override
                                public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
                                    getBinding().loadingView.setVisibility(View.GONE);
                                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                                        showToast("Thêm sách thành công");
                                        ((AdminActivity) requireActivity()).refreshFragment();
                                        ((AdminActivity) requireActivity()).adminBookFragment.reloadData();
                                        requireActivity().getOnBackPressedDispatcher().onBackPressed();
                                    } else {
                                        showToast("Thêm sách thất bại! Vui lòng thử lại");
                                    }
                                }

                                @Override
                                public void onFailure(@NonNull Call<BaseResponse> call, Throwable t) {
                                    getBinding().loadingView.setVisibility(View.GONE);
                                    showToast("Thêm sách thất bại! Vui lòng thử lại");
                                }
                            });
                }

                @Override
                public void onFailure(Call<PathResponse> call, Throwable t) {
                    getBinding().loadingView.setVisibility(View.GONE);
                    showToast("Thêm sách thất bại! Vui lòng thử lại");
                }
            });
        });

        getBinding().btnDelete.setOnClickListener(v -> {
            RetrofitHelpers.bookService.deleteBook(book.getId()).enqueue(new Callback<BaseResponse>() {
                @Override
                public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
                    Toast.makeText(requireContext(), "Xoá thành công!", Toast.LENGTH_SHORT).show();
                    ((AdminActivity) requireActivity()).refreshFragment();
                    ((AdminActivity) requireActivity()).adminBookFragment.reloadData();
                    requireActivity().getOnBackPressedDispatcher().onBackPressed();
                }

                @Override
                public void onFailure(@NonNull Call<BaseResponse> call, @NonNull Throwable throwable) {
                    Toast.makeText(requireContext(), "Đã có lỗi xảy ra!", Toast.LENGTH_SHORT).show();
                }
            });
        });

        getBinding().btnUpdate.setOnClickListener(v -> {
            if (bookImages.size() <= 1) {
                showToast("Vui lòng chọn hình ảnh");
                return;
            }

            String name = getBinding().edtName.getText().toString().trim();
            if (name.isEmpty()) {
                getBinding().edtName.requestFocus();
                getBinding().edtName.setSelection(name.length());
                showToast("Vui lòng nhập tên sách");
                return;
            }

            String publisher = getBinding().edtPublic.getText().toString().trim();
            if (publisher.isEmpty()) {
                getBinding().edtPublic.requestFocus();
                getBinding().edtPublic.setSelection(publisher.length());
                showToast("Vui lòng nhập tên nhà xuất bản");
                return;
            }

            String publicDate = getBinding().edtPublicDate.getText().toString().trim();
            if (publicDate.isEmpty()) {
                getBinding().edtPublicDate.requestFocus();
                getBinding().edtPublicDate.setSelection(publicDate.length());
                showToast("Vui lòng nhập năm xuất bản");
                return;
            }

            String editionNumber = getBinding().edtEditionNumber.getText().toString().trim();
            if (editionNumber.isEmpty()) {
                getBinding().edtEditionNumber.requestFocus();
                getBinding().edtEditionNumber.setSelection(0);
                showToast("Vui lòng nhập thông tin tái bản");
                return;
            }

            String pageNumber = getBinding().edtPageNumber.getText().toString().trim();
            if (pageNumber.isEmpty()) {
                getBinding().edtPageNumber.requestFocus();
                getBinding().edtPageNumber.setSelection(pageNumber.length());
                showToast("Vui lòng nhập số trang");
                return;
            }

            String category = getBinding().edtCategory.getText().toString().trim();
            if (category.isEmpty()) {
                getBinding().edtCategory.requestFocus();
                getBinding().edtCategory.setSelection(category.length());
                showToast("Vui lòng nhập thể loại");
                return;
            }

            String author = getBinding().edtAuthor.getText().toString().trim();
            if (author.isEmpty()) {
                getBinding().edtAuthor.requestFocus();
                getBinding().edtAuthor.setSelection(category.length());
                showToast("Vui lòng nhập tác giả");
                return;
            }
            boolean soft = getBinding().rbSoft.isChecked();
            boolean hard = getBinding().rbHard.isChecked();

            if (!soft && !hard) {
                showToast("Vui lòng chọn bản cứng hoặc bản mềm");
                return;
            }

            String description = getBinding().edtDescription.getText().toString().trim();
            if (description.isEmpty()) {
                getBinding().edtDescription.requestFocus();
                getBinding().edtDescription.setSelection(description.length());
                showToast("Vui lòng nhập mô tả ngắn cho sách");
                return;
            }

            getBinding().loadingView.setVisibility(View.VISIBLE);

            UpdateBookRequest request = new UpdateBookRequest(
                    book.getId(),
                    name,
                    description,
                    author,
                    publisher,
                    Integer.parseInt(publicDate),
                    Integer.parseInt(editionNumber),
                    book.getThumbnail(),
                    Integer.parseInt(pageNumber),
                    category,
                    soft ? "softcover" : "hardcover"
            );
            if (bookImages.get(1).getUri() != null) {
                RetrofitHelpers.uploadService.upload(FileUploadHelper.prepareFilePart(requireContext(), bookImages.get(1).getUri())).enqueue(new Callback<PathResponse>() {
                    @Override
                    public void onResponse(Call<PathResponse> call, Response<PathResponse> response) {
                        request.setThumbnail(response.body().getFilePath());
                        updateBook(request);
                    }

                    @Override
                    public void onFailure(Call<PathResponse> call, Throwable t) {
                        getBinding().loadingView.setVisibility(View.GONE);
                        showToast("Sửa thông tin sách thất bại! Vui lòng thử lại");
                    }
                });
            } else {
                updateBook(request);
            }
        });

        if (book != null) {
            // edit mode
            getBinding().tvHeader.setText("Sửa thông tin sách");
            getBinding().edtName.setText(book.getTitle());
            getBinding().edtCategory.setText(book.getCategory());
            getBinding().edtAuthor.setText(book.getAuthor());
            if (book.getFormat().equals("hardcover")) {
                getBinding().rbHard.setChecked(true);
            } else {
                getBinding().rbSoft.setChecked(true);
            }
            getBinding().edtPublic.setText(book.getPublisher());
            getBinding().edtPublicDate.setText(String.valueOf(book.getPublicationYear()));
            getBinding().edtEditionNumber.setText(String.valueOf(book.getEditionNumber()));
            getBinding().edtPageNumber.setText(String.valueOf(book.getPages()));
            getBinding().edtDescription.setText(book.getDescription());

            bookImages.add(new BookImage(book.getThumbnail()));

            getBinding().btnCreate.setVisibility(View.GONE);
            getBinding().btnUpdate.setVisibility(View.VISIBLE);
            getBinding().btnDelete.setVisibility(View.VISIBLE);
        }
    }

    private void updateBook(UpdateBookRequest request) {
        RetrofitHelpers.bookService.updateBook(request)
                .enqueue(new Callback<BaseResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<BaseResponse> call, @NonNull Response<BaseResponse> response) {
                        getBinding().loadingView.setVisibility(View.GONE);
                        if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                            showToast("Sửa thông tin thành công");
                            ((AdminActivity) requireActivity()).refreshFragment();
                            ((AdminActivity) requireActivity()).adminBookFragment.reloadData();
                            requireActivity().getOnBackPressedDispatcher().onBackPressed();
                        } else {
                            showToast("Sửa thông tin sách thất bại! Vui lòng thử lại");
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<BaseResponse> call, Throwable t) {
                        getBinding().loadingView.setVisibility(View.GONE);
                        showToast("Sửa thông tin thất bại! Vui lòng thử lại");
                    }
                });
    }

    public void addImage(Uri uri) {
        if (uri != null) {
            bookImages.clear();

            bookImages.add(new BookImage()); // phần tử đầu
            bookImages.add(new BookImage(uri));

            bookImageAdapter.setDataSource(bookImages);
        }
    }

    private void showToast(String msg) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();
    }
}