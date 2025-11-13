package com.library.bookapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.Book;
import com.library.bookapp.databinding.ItemBookStoreBinding;
import com.library.bookapp.helper.RetrofitHelpers;

import java.util.List;
import java.util.Random;

public class StoreBookAdapter extends RecyclerView.Adapter<StoreBookAdapter.BookViewHolder> {

    private List<Book> books;
    private final OnBookClick onBookClick;
    private boolean isShowDelete;

    public interface OnBookClick {
        void onClickItem(Book book);
    }

    public StoreBookAdapter(List<Book> books, OnBookClick onBookClick, boolean isShowDelete) {
        this.books = books;
        this.onBookClick = onBookClick;
        this.isShowDelete = isShowDelete;
    }

    public void setDataSource(List<Book> books) {
        this.books = books;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBookStoreBinding binding = ItemBookStoreBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new BookViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        holder.bind(books.get(position));
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    public class BookViewHolder extends RecyclerView.ViewHolder {
        private final ItemBookStoreBinding binding;

        public BookViewHolder(ItemBookStoreBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Book book) {
            binding.ivDelete.setVisibility(isShowDelete ? View.VISIBLE : View.GONE);
            Glide.with(binding.getRoot().getContext())
                    .load(RetrofitHelpers.BASE_URL + book.getThumbnail())
                    .into(binding.ivAvatar);

            binding.tvName.setText(book.getTitle());
            binding.tvAuthor.setText(book.getAuthor() != null ? book.getAuthor() : "");
            int random = new Random().nextInt(5) + 1;
            binding.tvRating.setText(random + "/5");

            binding.getRoot().setOnClickListener(v -> {
                if (!isShowDelete) {
                    onBookClick.onClickItem(book);
                }
            });

            binding.ivDelete.setOnClickListener(v -> onBookClick.onClickItem(book));
        }
    }
}
