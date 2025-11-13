package com.library.bookapp.presenters.core;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewbinding.ViewBinding;

import com.library.bookapp.R;

public abstract class BaseActivity<V extends ViewBinding> extends AppCompatActivity {

    private V binding;

    protected V getBinding() {
        if (binding == null) {
            throw new NullPointerException("Binding is not initialized");
        }
        return binding;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = findLayoutInflater();
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        View rootView = findViewById(R.id.main);
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                int top = isPaddingTop() ? systemBars.top : 0;
                v.setPadding(systemBars.left, top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        onSetupView();
    }

    protected boolean isPaddingTop() {
        return true;
    }

    protected void onSetupView() {
    }

    protected abstract V findLayoutInflater();

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
