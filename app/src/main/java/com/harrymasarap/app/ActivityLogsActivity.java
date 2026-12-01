package com.harrymasarap.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class ActivityLogsActivity extends Activity {

    private final int BG = Color.rgb(13, 12, 22);
    private final int CYAN = Color.rgb(0, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 20);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("ACTIVITY LOGS");
        title.setTextColor(CYAN);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("SYSTEM ACTIVITY MONITOR");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        root.addView(subtitle);

        ScrollView scroll = new ScrollView(this);

        LinearLayout logList = new LinearLayout(this);
        logList.setOrientation(LinearLayout.VERTICAL);

        addLog(logList, "SYSTEM STARTED", "HarryMasarap dashboard initialized.");
        addLog(logList, "ACCOUNT MANAGER", "Account profile module ready.");
        addLog(logList, "GROUP FINDER", "Group directory module ready.");
        addLog(logList, "POST SCHEDULER", "Draft manager module ready.");
        addLog(logList, "ACTIVITY MONITOR", "Activity log screen opened.");

        scroll.addView(logList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1
        ));

        setContentView(root);
    }

    private void addLog(LinearLayout parent, String heading, String message) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackgroundColor(Color.rgb(35, 28, 55));

        TextView title = new TextView(this);
        title.setText("● " + heading);
        title.setTextColor(CYAN);
        title.setTextSize(15);
        title.setTypeface(null, Typeface.BOLD);

        TextView details = new TextView(this);
        details.setText(message);
        details.setTextColor(Color.WHITE);
        details.setTextSize(13);
        details.setPadding(0, 8, 0, 0);

        card.addView(title);
        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);
        parent.addView(card, params);
    }
}
