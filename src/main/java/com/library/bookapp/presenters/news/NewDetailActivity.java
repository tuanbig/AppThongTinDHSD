package com.library.bookapp.presenters.news;

import com.bumptech.glide.Glide;
import com.library.bookapp.data.News;
import com.library.bookapp.databinding.ActivityNewDetailBinding;
import com.library.bookapp.helper.RetrofitHelpers;
import com.library.bookapp.presenters.core.BaseActivity;

public class NewDetailActivity extends BaseActivity<ActivityNewDetailBinding> {
    @Override
    protected ActivityNewDetailBinding findLayoutInflater() {
        return ActivityNewDetailBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void onStart() {
        super.onStart();

        getBinding().ivBack.setOnClickListener(v -> {
            getOnBackPressedDispatcher().onBackPressed();
        });
        News news;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            news = getIntent().getSerializableExtra("news", News.class);
        } else {
            news = (News) getIntent().getSerializableExtra("news");
        }

        if (news == null) {
            getOnBackPressedDispatcher().onBackPressed();
            return;
        }

        Glide.with(this).load(RetrofitHelpers.BASE_URL + news.getThumbnail()).into(getBinding().ivThumbnail);
        getBinding().tvAuthor.setText("Tác giả: " + news.getAuthor());
        getBinding().tvTitle.setText(news.getTitle());
        getBinding().tvTime.setText("Thời gian: " + news.getTimeCreate());
        getBinding().tvDescription.setText(news.getDescription());
    }
}
