package com.harrymasarap.app;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AppLogger {

    private static final String PREFS = "HarryMasarapActivityLogs";
    private static final String KEY = "logs";

    public static void add(Context context, String message) {

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        JSONArray logs;

        try {
            logs = new JSONArray(
                    preferences.getString(KEY, "[]")
            );
        } catch (Exception e) {
            logs = new JSONArray();
        }

        String time = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        JSONObject entry = new JSONObject();

        try {
            entry.put("message", message);
            entry.put("time", time);

            JSONArray updated = new JSONArray();
            updated.put(entry);

            for (int i = 0; i < logs.length() && i < 199; i++) {
                updated.put(logs.getJSONObject(i));
            }

            preferences.edit()
                    .putString(KEY, updated.toString())
                    .apply();

        } catch (Exception ignored) {
        }
    }

    public static JSONArray getLogs(Context context) {

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        try {
            return new JSONArray(
                    preferences.getString(KEY, "[]")
            );
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public static void clear(Context context) {

        SharedPreferences preferences =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        preferences.edit()
                .remove(KEY)
                .apply();
    }
}
