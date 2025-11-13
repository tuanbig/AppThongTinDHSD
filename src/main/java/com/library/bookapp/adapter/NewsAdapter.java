package com.library.bookapp.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.News;
import com.library.bookapp.databinding.ItemNewsBinding;
import com.library.bookapp.helper.RetrofitHelpers;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {

    private List<News> news;
    private final OnTapItemNews onTapItemNews;

    public NewsAdapter(List<News> news, OnTapItemNews onTapItemNews) {
        this.news = news;
        this.onTapItemNews = onTapItemNews;
    }

    public interface OnTapItemNews {
        void onTapItemNews(News news);
    }

    @SuppressLint("NotifyDataSetChanged")
    public void updateSource(List<News> news) {
        this.news = news;
        notifyDataSetChanged();
    }

    public static class NewsViewHolder extends RecyclerView.ViewHolder {
        private final ItemNewsBinding binding;
        private final OnTapItemNews onTapItemNews;

        public NewsViewHolder(ItemNewsBinding binding, OnTapItemNews onTapItemNews) {
            super(binding.getRoot());
            this.binding = binding;
            this.onTapItemNews = onTapItemNews;
        }

        public void bind(News news) {
            binding.tvTitle.setText(news.getTitle());
            binding.tvTime.setText(news.getTimeCreate());
            binding.tvDescription.setText(news.getDescription());

            binding.getRoot().setOnClickListener(v -> {
                if (onTapItemNews != null) {
                    onTapItemNews.onTapItemNews(news);
                }
            });

            Glide.with(binding.getRoot().getContext())
                    .load(RetrofitHelpers.BASE_URL.concat(news.getThumbnail()))
                    .into(binding.ivThumbnail);
        }
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemNewsBinding binding = ItemNewsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new NewsViewHolder(binding, onTapItemNews);
    }

    @Override
    public int getItemCount() {
        return news.size();
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        holder.bind(news.get(position));
    }
}
