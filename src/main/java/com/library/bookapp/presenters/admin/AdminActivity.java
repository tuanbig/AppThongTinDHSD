package com.library.bookapp.presenters.admin;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.provider.MediaStore;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.FragmentManager;

import com.library.bookapp.data.Book;
import com.library.bookapp.databinding.ActivityAdminBinding;
import com.library.bookapp.presenters.core.BaseActivity;
import com.library.bookapp.presenters.splash.SplashActivity;

public class AdminActivity extends BaseActivity<ActivityAdminBinding> {

    private AdminInputBookFragment adminInputBookFragment;
    public AdminBookFragment adminBookFragment;

    private final ActivityResultLauncher<Intent> resultLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent data = result.getData();
                    if (adminInputBookFragment != null) {
                        adminInputBookFragment.addImage(data != null ? data.getData() : null);
                    }
                }
            });

    @Override
    protected ActivityAdminBinding findLayoutInflater() {
        return ActivityAdminBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void onSetupView() {
        super.onSetupView();

        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(getBinding().contentFrame.getId(), new AdminNewsFragment())
                .commitAllowingStateLoss();
        hideMenu();

        getBinding().layoutNews.setOnClickListener(v -> {
            fragmentManager.beginTransaction()
                    .replace(getBinding().contentFrame.getId(), new AdminNewsFragment())
                    .commitAllowingStateLoss();
            hideMenu();
        });
        getBinding().layoutUser.setOnClickListener(v -> {
            fragmentManager.beginTransaction()
                    .replace(getBinding().contentFrame.getId(), new AdminUserFragment())
                    .commitAllowingStateLoss();
            hideMenu();
        });
        getBinding().layoutLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, SplashActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        });

        getBinding().layoutBook.setOnClickListener(v -> {
            adminBookFragment = new AdminBookFragment();
            fragmentManager.beginTransaction()
                    .replace(getBinding().contentFrame.getId(), adminBookFragment)
                    .commitAllowingStateLoss();
            hideMenu();
        });
//
        getBinding().layoutTransaction.setOnClickListener(v -> {
            fragmentManager.beginTransaction()
                    .replace(getBinding().contentFrame.getId(), new AdminStatisticalFragment())
                    .commitAllowingStateLoss();
            hideMenu();
        });
//
//        getBinding().layoutUser.setOnClickListener(v -> {
//            fragmentManager.beginTransaction()
//                    .replace(getBinding().contentFrame.getId(), new AdminUserFragment())
//                    .commitAllowingStateLoss();
//            hideMenu();
//        });
    }

    public void openMenu() {
        getBinding().main.open();
    }

    public void openCreateBook() {
        adminInputBookFragment = new AdminInputBookFragment(null);
        getSupportFragmentManager().beginTransaction()
                .add(getBinding().contentFrame.getId(), adminInputBookFragment)
                .addToBackStack("AdminInputBook")
                .commitAllowingStateLoss();
    }

    public void openEditBook(Book book) {
        adminInputBookFragment = new AdminInputBookFragment(book);
        getSupportFragmentManager().beginTransaction()
                .add(getBinding().contentFrame.getId(), adminInputBookFragment)
                .addToBackStack("AdminInputBook")
                .commitAllowingStateLoss();
    }

    @SuppressLint("IntentReset")
    public void openPickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        resultLauncher.launch(intent);
    }

    public void refreshFragment() {
        adminInputBookFragment = null;
    }

    private void hideMenu() {
        getBinding().main.close();
    }
}
