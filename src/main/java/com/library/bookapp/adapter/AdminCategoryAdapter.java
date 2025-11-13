package com.library.bookapp.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.library.bookapp.data.Category;
import com.library.bookapp.databinding.ItemCategoryBinding;

import java.util.List;

public class AdminCategoryAdapter extends RecyclerView.Adapter<AdminCategoryAdapter.AdminCategoryViewHolder> {

    private List<Category> categories;
    private final OnCategoryClick onCategoryClick;

    public interface OnCategoryClick {
        void onClickItem(Category category);
    }

    public AdminCategoryAdapter(List<Category> categories, OnCategoryClick onCategoryClick) {
        this.categories = categories;
        this.onCategoryClick = onCategoryClick;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setDataSource(List<Category> categories) {
        this.categories = categories;
        notifyDataSetChanged();
    }

    public static class AdminCategoryViewHolder extends RecyclerView.ViewHolder {
        private final ItemCategoryBinding binding;

        public AdminCategoryViewHolder(ItemCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Category category, OnCategoryClick onCategoryClick) {
            binding.tvCategory.setText(category.getName());

            binding.getRoot().setAlpha(category.getFlag() == 1 ? 1F : 0.4F);

            binding.getRoot().setOnClickListener(v -> onCategoryClick.onClickItem(category));
        }
    }

    @NonNull
    @Override
    public AdminCategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryBinding binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new AdminCategoryViewHolder(binding);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    @Override
    public void onBindViewHolder(@NonNull AdminCategoryViewHolder holder, int position) {
        holder.bind(categories.get(position), onCategoryClick);
    }
}
