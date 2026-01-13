
package com.example.modul6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.VH> {

    public interface OnToggleListener {
        void onToggle();
    }

    private final List<TodoItem> items;
    private final OnToggleListener listener;

    public TodoAdapter(List<TodoItem> items, OnToggleListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_todo, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        TodoItem it = items.get(position);
        holder.cbDone.setChecked(it.done);
        holder.tvTitle.setText(it.title);
        holder.tvNote.setText(it.note == null || it.note.trim().isEmpty() ? "-" : it.note);

        holder.cbDone.setOnCheckedChangeListener(null);
        holder.cbDone.setChecked(it.done);
        holder.cbDone.setOnCheckedChangeListener((btn, checked) -> {
            it.done = checked;
            if (listener != null) listener.onToggle();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        CheckBox cbDone;
        TextView tvTitle, tvNote;
        VH(@NonNull View itemView) {
            super(itemView);
            cbDone = itemView.findViewById(R.id.cbDone);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvNote = itemView.findViewById(R.id.tvNote);
        }
    }
}
