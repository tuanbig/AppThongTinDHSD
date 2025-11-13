package com.library.bookapp.presenters.auth;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;

import com.library.bookapp.databinding.ActivityAuthBinding;
import com.library.bookapp.presenters.core.BaseActivity;

public class AuthActivity extends BaseActivity<ActivityAuthBinding> implements AuthFragmentCallback {

    private final LoginFragment loginFragment = new LoginFragment();
    private final RegisterFragment registerFragment = new RegisterFragment();

    @Override
    protected ActivityAuthBinding findLayoutInflater() {
        return ActivityAuthBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loginFragment.setAuthFragmentCallback(this);
        registerFragment.setAuthFragmentCallback(this);
    }

    @Override
    protected void onSetupView() {
        super.onSetupView();

        String type = getIntent().getStringExtra("type");
        if ("login".equals(type)) {
            navigateLogin();
        } else {
            navigateRegister();
        }
    }

    @Override
    public void navigateRegister() {
        getSupportFragmentManager().beginTransaction()
                .replace(getBinding().container.getId(), registerFragment)
                .commitAllowingStateLoss();
    }

    @Override
    public void navigateLogin() {
        getSupportFragmentManager().beginTransaction()
                .replace(getBinding().container.getId(), loginFragment)
                .commitAllowingStateLoss();
    }

    @Override
    public void showLoading() {
        getBinding().loadingView.setVisibility(View.VISIBLE);
    }

    @Override
    public void hideLoading() {
        getBinding().loadingView.setVisibility(View.GONE);
    }
}
