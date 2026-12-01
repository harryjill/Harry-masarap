package com.harrymasarap.app;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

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

    private void showDashboard() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);

        container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(22, 35, 22, 30);

        scroll.addView(container);

        TextView title = new TextView(this);
        title.setText("HarryMasarap");
        title.setTextSize(30);
        title.setTextColor(CYAN);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        container.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("CYBER TOOLS DASHBOARD");
        subtitle.setTextSize(12);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 30);
        container.addView(subtitle);

        addSection("MAIN MODULES");

        addCard(
                "ACCOUNT MANAGER",
                "Manage your saved account profiles",
                AccountManagerActivity.class
        );

        addCard(
                "GROUP FINDER",
                "Organize your group directory",
                GroupFinderActivity.class
        );

        addCard(
                "POST SCHEDULER",
                "Create and manage post drafts",
                PostSchedulerActivity.class
        );

        addSection("SYSTEM");

        addCard(
                "ACTIVITY LOGS",
                "View application activity",
                ActivityLogsActivity.class
        );

        addCard(
                "SETTINGS",
                "Application preferences",
                SettingsActivity.class
        );

        TextView footer = new TextView(this);
        footer.setText("HARRYMASARAP • VERSION 1.0");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(10);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 30, 0, 10);
        container.addView(footer);

        setContentView(scroll);
    }

    private void addSection(String text) {

        TextView section = new TextView(this);
        section.setText(text);
        section.setTextColor(PURPLE);
        section.setTextSize(13);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(5, 15, 5, 12);

        container.addView(section);
    }

    private void addCard(
            String title,
            String description,
            Class<?> activity
    ) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(20, 20, 20, 20);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(22);
        background.setStroke(2, PURPLE);

        card.setBackground(background);
        card.setElevation(5);

        TextView heading = new TextView(this);
        heading.setText("◆  " + title);
        heading.setTextColor(CYAN);
        heading.setTextSize(17);
        heading.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextColor(Color.LTGRAY);
        detail.setTextSize(12);
        detail.setPadding(28, 8, 0, 0);

        card.addView(heading);
        card.addView(detail);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 8, 0, 12);

        container.addView(card, params);

        card.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, activity);
            startActivity(intent);
        });
    }
}
