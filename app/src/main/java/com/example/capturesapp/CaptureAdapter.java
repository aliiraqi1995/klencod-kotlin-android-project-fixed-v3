package com.example.capturesapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class CaptureAdapter extends RecyclerView.Adapter<CaptureAdapter.ViewHolder> {

    public interface OnItemActionListener {
        void onView(CaptureItem item, int position);
        void onDelete(int position);
    }

    private final List<CaptureItem> data;
    private final OnItemActionListener listener;

    public CaptureAdapter(List<CaptureItem> data, OnItemActionListener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_capture, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CaptureItem item = data.get(position);
        holder.tvTitle.setText(item.title);
        holder.tvSubtitle.setText(item.details);
        holder.btnView.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onView(data.get(pos), pos);
            }
        });
        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION && listener != null) {
                listener.onDelete(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvTitle;
        final TextView tvSubtitle;
        final MaterialButton btnView;
        final MaterialButton btnDelete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvItemTitle);
            tvSubtitle = itemView.findViewById(R.id.tvItemSubtitle);
            btnView = itemView.findViewById(R.id.btnItemView);
            btnDelete = itemView.findViewById(R.id.btnItemDelete);
        }
    }
}
