package com.harrymasarap.app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

import org.json.JSONArray;
import org.json.JSONObject;

public class ActivityLogsActivity extends Activity {

    private LinearLayout logList;

    private final int BG = Color.rgb(13, 12, 22);
    private final int CARD = Color.rgb(35, 28, 55);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLogs();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (logList != null) {
            refreshLogs();
        }
    }

    private void showLogs() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 25, 22, 20);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("ACTIVITY LOGS");
        title.setTextColor(CYAN);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("REAL APPLICATION ACTIVITY");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 20);
        root.addView(subtitle);

        Button refreshButton = new Button(this);
        refreshButton.setText("REFRESH LOGS");
        refreshButton.setAllCaps(false);
        root.addView(refreshButton);

        Button clearButton = new Button(this);
        clearButton.setText("CLEAR ALL LOGS");
        clearButton.setAllCaps(false);
        root.addView(clearButton);

        ScrollView scroll = new ScrollView(this);

        logList = new LinearLayout(this);
        logList.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(logList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1
        ));

        refreshButton.setOnClickListener(v -> refreshLogs());

        clearButton.setOnClickListener(v -> {
            new android.app.AlertDialog.Builder(this)
                    .setTitle("Clear activity logs?")
                    .setMessage("This will permanently clear the saved logs.")
                    .setNegativeButton("CANCEL", null)
                    .setPositiveButton("CLEAR", (dialog, which) -> {
                        AppLogger.clear(this);
                        refreshLogs();
                        Toast.makeText(this,
                                "Logs cleared",
                                Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });

        setContentView(root);
        refreshLogs();
    }

    private void refreshLogs() {

        logList.removeAllViews();

        JSONArray logs = AppLogger.getLogs(this);

        if (logs.length() == 0) {
            TextView empty = new TextView(this);
            empty.setText("NO ACTIVITY RECORDED YET");
            empty.setTextColor(Color.GRAY);
            empty.setTextSize(14);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(10, 40, 10, 40);
            logList.addView(empty);
            return;
        }

        for (int i = 0; i < logs.length(); i++) {

            JSONObject item = logs.optJSONObject(i);

            if (item == null) continue;

            String message = item.optString("message");
            String time = item.optString("time");

            addLogCard(message, time);
        }
    }

    private void addLogCard(String message, String time) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 15, 16, 15);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(18);
        background.setStroke(2, PURPLE);
        card.setBackground(background);

        TextView activity = new TextView(this);
        activity.setText("●  " + message);
        activity.setTextColor(Color.WHITE);
        activity.setTextSize(14);
        activity.setTypeface(null, Typeface.BOLD);

        TextView date = new TextView(this);
        date.setText(time);
        date.setTextColor(CYAN);
        date.setTextSize(11);
        date.setPadding(0, 8, 0, 0);

        card.addView(activity);
        card.addView(date);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);

        logList.addView(card, params);
    }
}
