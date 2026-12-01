package com.harrymasarap.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Switch;
import android.widget.Toast;

public class SettingsActivity extends Activity {

    private final int BG = Color.rgb(13, 12, 22);
    private final int CYAN = Color.rgb(0, 220, 255);
    private final int PURPLE = Color.rgb(145, 75, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 30, 24, 24);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("SYSTEM SETTINGS");
        title.setTextColor(CYAN);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("HARRY MASARAP CONFIGURATION");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 10, 0, 30);
        root.addView(subtitle);

        addSetting(root, "Cyber Theme", "Neon interface enabled");
        addSetting(root, "Notifications", "Activity notifications");
        addSetting(root, "Privacy", "Local profile information only");

        TextView version = new TextView(this);
        version.setText("HARRY MASARAP\nVERSION 1.0\nCYBER TOOLS");
        version.setTextColor(CYAN);
        version.setTextSize(13);
        version.setGravity(Gravity.CENTER);
        version.setPadding(0, 50, 0, 0);
        root.addView(version);

        setContentView(root);
    }

    private void addSetting(LinearLayout root, String name, String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setBackgroundColor(Color.rgb(35, 28, 55));

        TextView heading = new TextView(this);
        heading.setText(name);
        heading.setTextColor(CYAN);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);

        TextView details = new TextView(this);
        details.setText(description);
        details.setTextColor(Color.WHITE);
        details.setTextSize(12);
        details.setPadding(0, 8, 0, 0);

        card.addView(heading);
        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 15);
        root.addView(card, params);
    }
}
