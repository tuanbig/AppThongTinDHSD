package com.library.bookapp.presenters;

import android.content.Intent;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;

import com.library.bookapp.R;
import com.library.bookapp.databinding.ActivityMainBinding;
import com.library.bookapp.presenters.core.BaseActivity;
import com.library.bookapp.presenters.home.HomeFragment;
import com.library.bookapp.presenters.news.NewsFragment;
import com.library.bookapp.presenters.profile.ProfileFragment;
import com.library.bookapp.presenters.statistical.StatisticalFragment;

public class MainActivity extends BaseActivity<ActivityMainBinding> {

    private final NewsFragment newsFragment = new NewsFragment();
    private final HomeFragment homeFragment = new HomeFragment();
//    private final ProfileFragment profileFragment = new ProfileFragment();

    private final ActivityResultLauncher<Intent> resultLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
//                if (SharedPrefManager.getString("token").isEmpty()) {
//                    showNews();
//                } else {
//                    showProfile();
//                }
            });

    @Override
    protected ActivityMainBinding findLayoutInflater() {
        return ActivityMainBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void onSetupView() {
        super.onSetupView();
        getBinding().layoutProfile.setOnClickListener(v -> {
            showProfile();
        });

        getBinding().layoutNews.setOnClickListener(v -> showNews());
        getBinding().layoutHome.setOnClickListener(v -> showHome());
        getBinding().layoutStatistical.setOnClickListener(v -> showStatistical());

        showNews();
    }

    @Override
    protected boolean isPaddingTop() {
        return false;
    }

    @Override
    protected void onResume() {
        super.onResume();
        homeFragment.checkCarts();
    }

    private void showNews() {
        getSupportFragmentManager().beginTransaction()
                .replace(getBinding().container.getId(), newsFragment)
                .commitAllowingStateLoss();

        resetColor();
        getBinding().ivNews.setColorFilter(ContextCompat.getColor(this, R.color.menu_active));
        getBinding().tvNews.setTextColor(ContextCompat.getColor(this, R.color.menu_active));
    }

    private void showHome() {
        getSupportFragmentManager().beginTransaction()
                .replace(getBinding().container.getId(), homeFragment)
                .commitAllowingStateLoss();

        resetColor();
        getBinding().ivHome.setColorFilter(ContextCompat.getColor(this, R.color.menu_active));
        getBinding().tvHome.setTextColor(ContextCompat.getColor(this, R.color.menu_active));
    }

    private void showStatistical() {
        getSupportFragmentManager().beginTransaction()
                .replace(getBinding().container.getId(), new StatisticalFragment())
                .commitAllowingStateLoss();

        resetColor();
        getBinding().ivStatistical.setColorFilter(ContextCompat.getColor(this, R.color.menu_active));
        getBinding().tvStatistical.setTextColor(ContextCompat.getColor(this, R.color.menu_active));
    }

    private void showProfile() {
        getSupportFragmentManager().beginTransaction()
                .replace(getBinding().container.getId(), new ProfileFragment())
                .commitAllowingStateLoss();

        resetColor();
        getBinding().ivProfile.setColorFilter(ContextCompat.getColor(this, R.color.menu_active));
        getBinding().tvProfile.setTextColor(ContextCompat.getColor(this, R.color.menu_active));
    }

    private void resetColor() {
        getBinding().ivNews.setColorFilter(ContextCompat.getColor(this, R.color.menu_default));
        getBinding().ivHome.setColorFilter(ContextCompat.getColor(this, R.color.menu_default));
        getBinding().ivProfile.setColorFilter(ContextCompat.getColor(this, R.color.menu_default));
        getBinding().ivStatistical.setColorFilter(ContextCompat.getColor(this, R.color.menu_default));

        getBinding().tvNews.setTextColor(ContextCompat.getColor(this, R.color.menu_default));
        getBinding().tvHome.setTextColor(ContextCompat.getColor(this, R.color.menu_default));
        getBinding().tvProfile.setTextColor(ContextCompat.getColor(this, R.color.menu_default));
        getBinding().tvStatistical.setTextColor(ContextCompat.getColor(this, R.color.menu_default));
    }
}
