package com.library.bookapp.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.BookImage;
import com.library.bookapp.databinding.ItemBookAddImageBinding;
import com.library.bookapp.databinding.ItemBookImageBinding;
import com.library.bookapp.helper.RetrofitHelpers;

import java.util.List;

public class BookImageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<BookImage> bookImages;
    private final OnAddImageClickListener onAddImageClick;

    public interface OnAddImageClickListener {
        void onAddImageClick();
    }

    public BookImageAdapter(List<BookImage> bookImages, OnAddImageClickListener onAddImageClick) {
        this.bookImages = bookImages;
        this.onAddImageClick = onAddImageClick;
    }

    public void setDataSource(List<BookImage> bookImages) {
        this.bookImages = bookImages;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return (position == 0) ? 2 : 1;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        if (viewType == 1) {
            return new BookImageViewHolder(ItemBookImageBinding.inflate(inflater, parent, false));
        } else {
            return new AddBookImageViewHolder(ItemBookAddImageBinding.inflate(inflater, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof BookImageViewHolder) {
            ((BookImageViewHolder) holder).bind(bookImages.get(position));
        } else if (holder instanceof AddBookImageViewHolder) {
            ((AddBookImageViewHolder) holder).bind();
        }
    }

    @Override
    public int getItemCount() {
        return bookImages.size();
    }

    static class BookImageViewHolder extends RecyclerView.ViewHolder {
        private final ItemBookImageBinding binding;

        public BookImageViewHolder(ItemBookImageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(BookImage bookImage) {
            if (bookImage.getUri() != null) {
                binding.image.setImageURI(bookImage.getUri());
            }
            if (!TextUtils.isEmpty(bookImage.getPath())) {
                Glide.with(binding.getRoot().getContext())
                        .load(RetrofitHelpers.BASE_URL + bookImage.getPath())
                        .into(binding.image);
            }
        }
    }

    class AddBookImageViewHolder extends RecyclerView.ViewHolder {
        private final ItemBookAddImageBinding binding;

        public AddBookImageViewHolder(ItemBookAddImageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind() {
            binding.image.setOnClickListener(view -> onAddImageClick.onAddImageClick());
        }
    }
}

