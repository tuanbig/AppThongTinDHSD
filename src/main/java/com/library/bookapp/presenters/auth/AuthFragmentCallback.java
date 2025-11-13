package com.library.bookapp.presenters.auth;

public interface AuthFragmentCallback {
    void navigateRegister();

    void navigateLogin();

    void showLoading();

    void hideLoading();
}
