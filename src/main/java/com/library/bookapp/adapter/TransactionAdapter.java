package com.library.bookapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.library.bookapp.data.Book;
import com.library.bookapp.data.Transaction;
import com.library.bookapp.databinding.ItemTransactionBinding;

import java.util.ArrayList;
import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {

    private List<Transaction> transactions;
    private final OnItemReturn onItemReturn;
    private final boolean isAdmin;

    public interface OnItemReturn {
        void onReturn(Transaction transaction);
    }

    public TransactionAdapter(List<Transaction> transactions,
                              OnItemReturn onItemReturn,
                              boolean isAdmin) {
        this.transactions = transactions;
        this.onItemReturn = onItemReturn;
        this.isAdmin = isAdmin;
    }

    public void updateData(List<Transaction> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTransactionBinding binding = ItemTransactionBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new TransactionViewHolder(binding, isAdmin);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        holder.bind(transactions.get(position));
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    public class TransactionViewHolder extends RecyclerView.ViewHolder {
        private final ItemTransactionBinding binding;

        private final boolean isAdmin;

        public TransactionViewHolder(ItemTransactionBinding binding, boolean isAdmin) {
            super(binding.getRoot());
            this.binding = binding;
            this.isAdmin = isAdmin;
        }

        public void bind(Transaction transaction) {
            binding.tvTransactionId.setText(transaction.getGroupId());
            binding.tvStartDate.setText(transaction.getBorrowDate());
            binding.tvEndDate.setText(transaction.getReturnDate());
            binding.tvDisplayName.setText(transaction.getDisplayName());

            if (transaction.getStatus().equals("borrowed")) {
                binding.tvStatus.setText("Đang mượn");
                binding.btnReturn.setVisibility(View.VISIBLE);
            } else {
                binding.tvStatus.setText("Đã trả sách");
                binding.btnReturn.setVisibility(View.GONE);
            }

            List<Book> books = new ArrayList<>();
            if (transaction.getBooks() != null) {
                books.addAll(transaction.getBooks());
            }

            binding.recyclerView.setHasFixedSize(true);
            binding.recyclerView.setLayoutManager(new LinearLayoutManager(binding.getRoot().getContext()));
            binding.recyclerView.setAdapter(new StoreBookAdapter(books, book -> {
                // Không làm gì khi click sách trong màn thống kê
            }, false));
            binding.btnReturn.setOnClickListener(v -> onItemReturn.onReturn(transaction));

            if (isAdmin) {
                binding.btnReturn.setVisibility(View.GONE);
            }
        }
    }
}
