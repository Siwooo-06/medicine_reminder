package com.example.medicine_reminder;
import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StorageHelper {
    private static final String PREFS = "med_prefs";
    private static final String KEY_REMINDERS = "reminders";

    public static void saveReminders(Context ctx, List<Medicine> list) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        SharedPreferences.Editor e = prefs.edit();
        String json = new Gson().toJson(list);
        e.putString(KEY_REMINDERS, json);
        e.apply();
    }

    public static List<Medicine> loadReminders(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_REMINDERS, null);
        if (json == null) return new ArrayList<>();
        Type t = new TypeToken<List<Medicine>>(){}.getType();
        List<Medicine> list = new Gson().fromJson(json, t);
        return list != null ? list : new ArrayList<>();
    }
}
