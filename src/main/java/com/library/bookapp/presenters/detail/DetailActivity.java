package com.library.bookapp.presenters.detail;

import android.content.Intent;
import android.os.Build;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.Book;
import com.library.bookapp.databinding.ActivityBookDetailBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.helper.SessionManager;
import com.library.bookapp.presenters.auth.AuthActivity;
import com.library.bookapp.presenters.core.BaseActivity;

public class DetailActivity extends BaseActivity<ActivityBookDetailBinding> {

    private Book book;

    @Override
    protected ActivityBookDetailBinding findLayoutInflater() {
        return ActivityBookDetailBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void onSetupView() {
        super.onSetupView();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            book = (Book) getIntent().getSerializableExtra("book", Book.class);
        } else {
            book = (Book) getIntent().getSerializableExtra("book");
        }

        if (book == null) {
            finish();
            return;
        }

        getBinding().cardBack.setOnClickListener(v -> finish());

        Glide.with(getBinding().getRoot().getContext())
                .load(RetrofitHelpers.BASE_URL + book.getThumbnail())
                .into(getBinding().ivImage);

        getBinding().tvTitle.setText(book.getTitle());
        getBinding().tvAuthor.setText("Tác giả: " + (book.getAuthor() != null ? book.getAuthor() : ""));
        getBinding().tvPublish.setText("Nhà Xuất bản " + book.getPublisher());
        getBinding().tvCategory.setText("Thể loại: " + (book.getCategory() != null ? book.getCategory() : ""));

        getBinding().tvBookId.setText(String.valueOf(book.getId()));
        getBinding().tvBookAuthor.setText(book.getAuthor() != null ? book.getAuthor() : "");
        getBinding().tvBookPublish.setText(book.getPublisher());
        getBinding().tvBookPublishYear.setText(String.valueOf(book.getPublicationYear()));

        getBinding().tvBookWeight.setText(String.valueOf(book.getEditionNumber()));
        getBinding().tvBookPageNumber.setText(String.valueOf(book.getPages()));
        getBinding().tvBookType.setText("hard".equals(book.getFormat()) ? "Bản cứng" : "Bản mềm");
        getBinding().ivDescription.setText(book.getDescription());

        boolean isExists = false;
        for (Book b : SessionManager.getCarts()) {
            if (b.getId() == book.getId()) {
                isExists = true;
                break;
            }
        }
        if (isExists) {
            getBinding().tvAddToCart.setText("Đã thêm vào giỏ");
        } else {
            getBinding().tvAddToCart.setText("Thêm vào giỏ");
        }

        getBinding().tvAddToCart.setOnClickListener(v -> {
            if (SessionManager.getCurrentUser() == null) {
                new AlertDialog.Builder(this)
                        .setTitle("Thông báo")
                        .setMessage("Bạn cần đăng nhập để thực hiện thao tác này.")
                        .setPositiveButton("Đăng nhập", (dialog, which) -> {
                            dialog.dismiss();
                            startActivity(new Intent(this, AuthActivity.class));
                        })
                        .show();
                return;
            }

            boolean isE = false;
            for (Book b : SessionManager.getCarts()) {
                if (b.getId() == book.getId()) {
                    isE = true;
                    break;
                }
            }
            if (isE) {
                SessionManager.removeBook(book);
                Toast.makeText(this, "Đã xoá khỏi giỏ", Toast.LENGTH_SHORT).show();
                getBinding().tvAddToCart.setText("Thêm vào giỏ");
            } else {
                SessionManager.addCart(book);
                Toast.makeText(this, "Đã thêm vào giỏ", Toast.LENGTH_SHORT).show();
                getBinding().tvAddToCart.setText("Đã thêm vào giỏ");
            }
            });
        }
    }
