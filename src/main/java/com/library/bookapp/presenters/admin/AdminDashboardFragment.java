package com.library.bookapp.presenters.admin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.library.bookapp.databinding.FragmentAdminDashboardBinding;
import com.library.bookapp.presenters.core.BaseFragment;

public class AdminDashboardFragment extends BaseFragment<FragmentAdminDashboardBinding> {

    @Override
    protected FragmentAdminDashboardBinding findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container) {
        return FragmentAdminDashboardBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().openMenu.setOnClickListener(v -> {
            ((AdminActivity) requireActivity()).openMenu();
        });
    }
}
