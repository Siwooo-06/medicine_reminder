package com.example.medicine_reminder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.VH> {
    public interface OnDeleteListener {
        void onDelete(int position);
    }

    private List<Medicine> items;
    private OnDeleteListener listener;

    public ReminderAdapter(List<Medicine> items, OnDeleteListener listener) {
        this.items = items;
        this.listener = listener;
    }

    public Medicine getItem(int pos) {
        return items.get(pos);
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reminder, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Medicine m = items.get(position);
        holder.name.setText(m.name);
        holder.dosage.setText(m.dosage);
        holder.time.setText(m.time);
        holder.days.setText(m.days);
        holder.deleteBtn.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(position);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView name, dosage, time, days;
        Button deleteBtn;

        public VH(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.rName);
            dosage = itemView.findViewById(R.id.rDosage);
            time = itemView.findViewById(R.id.rTime);
            days = itemView.findViewById(R.id.rDays);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }
    }
}
