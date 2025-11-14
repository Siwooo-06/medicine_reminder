package com.example.medicine_reminder;
import java.io.Serializable;

public class Medicine implements Serializable {
    public String name;
    public String dosage;
    public String time; // HH:mm
    public String days; // e.g. Mon,Tue

    public Medicine(String name, String dosage, String time, String days) {
        this.name = name;
        this.dosage = dosage;
        this.time = time;
        this.days = days;
    }

    @Override
    public String toString() {
        return name + " - " + dosage + " at " + time + " on " + days;
    }
}
