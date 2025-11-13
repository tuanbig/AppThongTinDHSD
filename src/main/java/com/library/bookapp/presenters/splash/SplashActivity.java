package com.library.bookapp.presenters.splash;

import android.annotation.SuppressLint;
import android.content.Intent;

import com.library.bookapp.databinding.ActivitySplashBinding;
import com.library.bookapp.presenters.auth.AuthActivity;
import com.library.bookapp.presenters.core.BaseActivity;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends BaseActivity<ActivitySplashBinding> {

    @Override
    protected ActivitySplashBinding findLayoutInflater() {
        return ActivitySplashBinding.inflate(getLayoutInflater());
    }

    @Override
    protected boolean isPaddingTop() {
        return false;
    }

    @Override
    protected void onSetupView() {
        super.onSetupView();

        getBinding().btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(this, AuthActivity.class);
            intent.putExtra("type", "register");
            startActivity(intent);
        });

        getBinding().btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(this, AuthActivity.class);
            intent.putExtra("type", "login");
            startActivity(intent);
        });
    }
}
