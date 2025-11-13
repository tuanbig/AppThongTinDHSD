package com.library.bookapp.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.library.bookapp.R;
import com.library.bookapp.data.User;

import java.util.List;

public class AdminUserAdapter extends RecyclerView.Adapter<AdminUserAdapter.AdminUserViewHolder> {

    private List<User> users;
    private final OnTapItemUser listener;

    public AdminUserAdapter(List<User> users, OnTapItemUser listener) {
        this.users = users;
        this.listener = listener;
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setUsers(List<User> users) {
        this.users = users;
        notifyDataSetChanged();
    }

    public interface OnTapItemUser {
        void onTapItemUser(User user);
    }

    @NonNull
    @Override
    public AdminUserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
        return new AdminUserViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminUserViewHolder holder, int position) {
        User user = users.get(position);
        holder.bind(user);
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public static class AdminUserViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvName;
        private final TextView tvRole;
        private final TextView tvEmail;
        private final OnTapItemUser listener;

        public AdminUserViewHolder(View itemView, OnTapItemUser listener) {
            super(itemView);
            this.listener = listener;

            tvName = itemView.findViewById(R.id.tvName);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvEmail = itemView.findViewById(R.id.tvEmail);
        }

        public void bind(User user) {
            tvName.setText(user.getDisplayName());
            tvEmail.setText("Email: " + user.getEmail());
            tvRole.setText("Vai trò: " + (user.getIsAdmin() == 1 ? "Admin" : "User"));
            itemView.setOnClickListener(v -> listener.onTapItemUser(user));
        }
    }
}
