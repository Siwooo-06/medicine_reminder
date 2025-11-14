package com.example.medicine_reminder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity implements ReminderAdapter.OnDeleteListener {
    private RecyclerView recyclerView;
    private ReminderAdapter adapter;
    private TextView emptyText;
    private List<Medicine> reminders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        emptyText = findViewById(R.id.emptyText);
        FloatingActionButton fab = findViewById(R.id.fab);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fab.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddMedicineActivity.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAndShow();
    }

    private void loadAndShow() {
        // Load from SharedPreferences
        reminders = StorageHelper.loadReminders(this);

        // Use AVLTree to order by time:
        AVLTree tree = new AVLTree();
        for (Medicine m : reminders) tree.insert(m);
        List<Medicine> sorted = tree.toList();

        adapter = new ReminderAdapter(sorted, this);
        recyclerView.setAdapter(adapter);

        emptyText.setVisibility(sorted.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDelete(int position) {
        // delete from storage
        List<Medicine> current = StorageHelper.loadReminders(this);
        // we must remove the corresponding item -- adapter has sorted list,
        // so find matching item by equality of fields (simple approach)
        Medicine toRemove = adapter.getItem(position);
        for (int i = 0; i < current.size(); i++) {
            Medicine m = current.get(i);
            if (m.name.equals(toRemove.name) && m.time.equals(toRemove.time)
                    && m.dosage.equals(toRemove.dosage) && m.days.equals(toRemove.days)) {
                current.remove(i);
                break;
            }
        }
        StorageHelper.saveReminders(this, current);
        loadAndShow();
    }
}
