package com.harrymasarap.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

import org.json.JSONArray;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final int BG = Color.rgb(13, 12, 22);
    private final int CARD = Color.rgb(30, 24, 45);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);
    private final int WHITE = Color.WHITE;

    private LinearLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showDashboard();
    }

    @Override
    protected void onResume() {
        super.onResume();
        showDashboard();
    }

    private void showDashboard() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);

        container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(22, 35, 22, 30);

        scroll.addView(container);

        addHeader();
        addSystemStatus();
        addStatistics();
        addSection("MAIN MODULES");

        addModule(
                "ACCOUNT MANAGER",
                "Manage saved account profiles",
                "01",
                AccountManagerActivity.class
        );

        addModule(
                "GROUP FINDER",
                "Organize your group directory",
                "02",
                GroupFinderActivity.class
        );

        addModule(
                "POST SCHEDULER",
                "Create and manage post drafts",
                "03",
                PostSchedulerActivity.class
        );

        addSection("SYSTEM TOOLS");

        addModule(
                "ACTIVITY LOGS",
                "Monitor application activities",
                "04",
                ActivityLogsActivity.class
        );

        addModule(
                "SETTINGS",
                "Application control center",
                "05",
                SettingsActivity.class
        );

        TextView footer = new TextView(this);
        footer.setText("HARRYMASARAP • CYBER TOOLS");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(10);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 30, 0, 10);

        container.addView(footer);

        setContentView(scroll);
    }

    private void addHeader() {

        TextView logo = new TextView(this);
        logo.setText("HARRYMASARAP");
        logo.setTextColor(CYAN);
        logo.setTextSize(27);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);

        container.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("ADVANCED TOOLS DASHBOARD");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);

        container.addView(subtitle);
    }

    private void addSystemStatus() {

        LinearLayout card = createCard();

        TextView heading = new TextView(this);
        heading.setText("● SYSTEM READY");
        heading.setTextColor(CYAN);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText("HarryMasarap application is running");
        detail.setTextColor(Color.LTGRAY);
        detail.setTextSize(12);
        detail.setPadding(0, 8, 0, 0);

        card.addView(heading);
        card.addView(detail);

        addCard(card);
    }

    private void addStatistics() {

        addSection("DASHBOARD OVERVIEW");

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);

        addStat(stats, "PROFILES", count("HarryMasarapProfiles", "profiles"));
        addStat(stats, "GROUPS", count("HarryMasarapGroups", "groups"));
        addStat(stats, "DRAFTS", count("HarryMasarapDrafts", "drafts"));

        container.addView(stats);
    }

    private void addStat(
            LinearLayout parent,
            String label,
            int number
    ) {

        LinearLayout card = createCard();

        TextView count = new TextView(this);
        count.setText(String.valueOf(number));
        count.setTextColor(CYAN);
        count.setTextSize(23);
        count.setTypeface(null, Typeface.BOLD);
        count.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText(label);
        title.setTextColor(Color.LTGRAY);
        title.setTextSize(9);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 5, 0, 0);

        card.addView(count);
        card.addView(title);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        0,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        1
                );

        params.setMargins(4, 4, 4, 4);

        parent.addView(card, params);
    }

    private int count(String preference, String key) {

        SharedPreferences prefs =
                getSharedPreferences(preference, MODE_PRIVATE);

        try {
            JSONArray array = new JSONArray(
                    prefs.getString(key, "[]")
            );

            return array.length();

        } catch (Exception e) {
            return 0;
        }
    }

    private void addSection(String title) {

        TextView section = new TextView(this);
        section.setText(title);
        section.setTextColor(PURPLE);
        section.setTextSize(13);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(5, 22, 5, 12);

        container.addView(section);
    }

    private void addModule(
            String title,
            String description,
            String number,
            Class<?> activity
    ) {

        LinearLayout card = createCard();

        TextView heading = new TextView(this);
        heading.setText("◆  " + title);
        heading.setTextColor(CYAN);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextColor(Color.LTGRAY);
        detail.setTextSize(12);
        detail.setPadding(27, 8, 0, 0);

        TextView moduleNumber = new TextView(this);
        moduleNumber.setText("MODULE " + number);
        moduleNumber.setTextColor(PURPLE);
        moduleNumber.setTextSize(10);
        moduleNumber.setPadding(27, 10, 0, 0);

        card.addView(heading);
        card.addView(detail);
        card.addView(moduleNumber);

        card.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, activity);
            startActivity(intent);
        });

        addCard(card);
    }

    private LinearLayout createCard() {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(17, 17, 17, 17);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(20);
        background.setStroke(2, PURPLE);

        card.setBackground(background);
        card.setElevation(5);

        return card;
    }

    private void addCard(LinearLayout card) {

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 7, 0, 12);

        container.addView(card, params);
    }
}
