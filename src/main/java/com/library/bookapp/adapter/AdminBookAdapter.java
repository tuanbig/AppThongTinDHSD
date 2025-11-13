package com.library.bookapp.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.Book;
import com.library.bookapp.databinding.ItemBookAdminBinding;
import com.library.bookapp.helper.RetrofitHelpers;

import java.util.List;

public class AdminBookAdapter extends RecyclerView.Adapter<AdminBookAdapter.AdminBookViewHolder> {

    private List<Book> books;
    private final OnBookClick onBookClick;

    public interface OnBookClick {
        void onClickItem(Book book);
    }

    public AdminBookAdapter(List<Book> books, OnBookClick onBookClick) {
        this.books = books;
        this.onBookClick = onBookClick;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setDataSource(List<Book> books) {
        this.books = books;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AdminBookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBookAdminBinding binding = ItemBookAdminBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new AdminBookViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminBookViewHolder holder, int position) {
        holder.bind(books.get(position));
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    public class AdminBookViewHolder extends RecyclerView.ViewHolder {
        private final ItemBookAdminBinding binding;

        public AdminBookViewHolder(ItemBookAdminBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Book book) {
            Glide.with(binding.getRoot().getContext())
                    .load(RetrofitHelpers.BASE_URL + book.getThumbnail())
                    .into(binding.ivAvatar);

            binding.tvName.setText(book.getTitle());
            binding.tvAuthor.setText(book.getAuthor() != null ? book.getAuthor() : "");
            binding.tvDescription.setText(book.getDescription());

            binding.getRoot().setOnClickListener(v -> onBookClick.onClickItem(book));
        }
    }
}
