package com.library.bookapp.presenters.news;

import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.library.bookapp.R;
import com.library.bookapp.adapter.NewsAdapter;
import com.library.bookapp.data.ListPostResponse;
import com.library.bookapp.data.News;
import com.library.bookapp.databinding.FragmentNewsBinding;
import com.library.bookapp.helper.DataTemplate;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseFragment;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NewsFragment extends BaseFragment<FragmentNewsBinding> implements NewsAdapter.OnTapItemNews {

    private List<News> news;

    @Override
    protected FragmentNewsBinding findLayoutInflater(@NonNull LayoutInflater inflater, ViewGroup container) {
        return FragmentNewsBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ArrayList<News> result = new ArrayList<>();

        NewsAdapter adapter = new NewsAdapter(result, this);
        RetrofitHelpers.postService.getAll().enqueue(new Callback<ListPostResponse>() {
            @Override
            public void onResponse(@NonNull Call<ListPostResponse> call, @NonNull Response<ListPostResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().getData() != null) {
                    news = response.body().getData();
                    ArrayList<News> filter = new ArrayList<>();
                    news.forEach(itemNew -> {
                        if (itemNew.getType() == 0) {
                            filter.add(itemNew);
                        }
                    });
                    adapter.updateSource(filter);
                }
            }

            @Override
            public void onFailure(@NonNull Call<ListPostResponse> call, @NonNull Throwable throwable) {

            }
        });

        getBinding().recyclerView.setHasFixedSize(true);
        getBinding().recyclerView.setAdapter(adapter);
        getBinding().recyclerView.setClipToPadding(false);
        getBinding().recyclerView.setPadding(0, 0, 0, dpToPx(requireContext().getResources().getDisplayMetrics()));

        getBinding().tvNews.setOnClickListener(v -> {
            getBinding().tvNews.setBackgroundResource(R.drawable.bg_category_selected);
            getBinding().tvNews.setTextColor(ContextCompat.getColor(requireContext(), R.color.white));

            getBinding().tvAdmission.setBackgroundResource(R.drawable.bg_category_default);
            getBinding().tvAdmission.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_default));

            getBinding().tvEvents.setBackgroundResource(R.drawable.bg_category_default);
            getBinding().tvEvents.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_default));

            ArrayList<News> filter = new ArrayList<>();
            news.forEach(itemNew -> {
                if (itemNew.getType() == 0) {
                    filter.add(itemNew);
                }
            });
            adapter.updateSource(filter);
        });

        getBinding().tvAdmission.setOnClickListener(v -> {
            getBinding().tvAdmission.setBackgroundResource(R.drawable.bg_category_selected);
            getBinding().tvAdmission.setTextColor(ContextCompat.getColor(requireContext(), R.color.white));

            getBinding().tvNews.setBackgroundResource(R.drawable.bg_category_default);
            getBinding().tvNews.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_default));

            getBinding().tvEvents.setBackgroundResource(R.drawable.bg_category_default);
            getBinding().tvEvents.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_default));

            ArrayList<News> filter = new ArrayList<>();
            news.forEach(itemNew -> {
                if (itemNew.getType() == 1) {
                    filter.add(itemNew);
                }
            });
            adapter.updateSource(filter);
        });
        getBinding().tvEvents.setOnClickListener(v -> {
            getBinding().tvEvents.setBackgroundResource(R.drawable.bg_category_selected);
            getBinding().tvEvents.setTextColor(ContextCompat.getColor(requireContext(), R.color.white));

            getBinding().tvNews.setBackgroundResource(R.drawable.bg_category_default);
            getBinding().tvNews.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_default));

            getBinding().tvAdmission.setBackgroundResource(R.drawable.bg_category_default);
            getBinding().tvAdmission.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_default));

            ArrayList<News> filter = new ArrayList<>();
            news.forEach(itemNew -> {
                if (itemNew.getType() == 2) {
                    filter.add(itemNew);
                }
            });
            adapter.updateSource(filter);
        });
    }

    private int dpToPx(DisplayMetrics displayMetrics) {
        return (int) ((float) 30.0 * (displayMetrics.densityDpi / 160f));
    }

    @Override
    public void onTapItemNews(News news) {
        Intent intent = new Intent(requireActivity(), NewDetailActivity.class);
        intent.putExtra("news", news);
        startActivity(intent);
    }
}
