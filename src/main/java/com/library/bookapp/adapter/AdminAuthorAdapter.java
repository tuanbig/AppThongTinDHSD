package com.library.bookapp.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.library.bookapp.data.Author;
import com.library.bookapp.databinding.ItemCategoryBinding;

import java.util.List;

public class AdminAuthorAdapter extends RecyclerView.Adapter<AdminAuthorAdapter.AdminCategoryViewHolder> {
    private List<Author> categories;
    private final OnAuthorClick onAuthorClick;

    public interface OnAuthorClick {
        void onClickItem(Author author);
    }

    public AdminAuthorAdapter(List<Author> categories, OnAuthorClick onAuthorClick) {
        this.categories = categories;
        this.onAuthorClick = onAuthorClick;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setDataSource(List<Author> categories) {
        this.categories = categories;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AdminCategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryBinding binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new AdminCategoryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminCategoryViewHolder holder, int position) {
        holder.bind(categories.get(position));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    public class AdminCategoryViewHolder extends RecyclerView.ViewHolder {
        private final ItemCategoryBinding binding;

        public AdminCategoryViewHolder(ItemCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Author author) {
            binding.tvCategory.setText(author.getName());

            binding.getRoot().setAlpha(author.getFlag() == 1 ? 1F : 0.4F);

            binding.getRoot().setOnClickListener(v -> onAuthorClick.onClickItem(author));
        }
    }
}
