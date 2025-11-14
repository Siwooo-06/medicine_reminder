package com.example.medicine_reminder;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class AddMedicineActivity extends AppCompatActivity {

    private EditText medName, medDosage, medTime, medDays;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicine);

        medName = findViewById(R.id.medName);
        medDosage = findViewById(R.id.medDosage);
        medTime = findViewById(R.id.medTime);
        medDays = findViewById(R.id.medDays);
        Button saveBtn = findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(v -> saveReminder());
    }

    private void saveReminder() {
        String name = medName.getText().toString().trim();
        String dosage = medDosage.getText().toString().trim();
        String time = medTime.getText().toString().trim();
        String days = medDays.getText().toString().trim();

        if (name.isEmpty() || dosage.isEmpty() || time.isEmpty() || days.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // create object
        Medicine medicine = new Medicine(name, dosage, time, days);

        // load old data
        List<Medicine> list = StorageHelper.loadReminders(this);

        // add new medicine
        list.add(medicine);

        // save it back
        StorageHelper.saveReminders(this, list);

        Toast.makeText(this, "Reminder saved!", Toast.LENGTH_SHORT).show();
        finish(); // go back to MainActivity
    }
}
