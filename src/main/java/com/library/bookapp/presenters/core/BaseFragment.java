package com.library.bookapp.presenters.core;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;

public abstract class BaseFragment<V extends ViewBinding> extends Fragment {

    private V binding;

    protected V getBinding() {
        if (binding == null) {
            throw new NullPointerException("Binding is not initialized");
        }
        return binding;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = findLayoutInflater(inflater, container);
        return binding.getRoot();
    }

    protected abstract V findLayoutInflater(@NonNull LayoutInflater inflater, @Nullable ViewGroup container);

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
