package com.harrymasarap.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

public class SettingsActivity extends Activity {

    private final int BG = Color.rgb(13, 12, 22);
    private final int CARD = Color.rgb(35, 28, 55);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);

    private LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showSettings();
    }

    private void showSettings() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 25);

        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("SYSTEM SETTINGS");
        title.setTextColor(CYAN);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("HARRYMASARAP CONTROL CENTER");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        root.addView(subtitle);

        addSection("APPLICATION");

        addInfoCard("APP NAME", "HarryMasarap");
        addInfoCard("VERSION", "1.0");
        addInfoCard("PLATFORM", "Android");
        addInfoCard("DESIGN", "Cyber Neon Purple");

        addSection("LOCAL STORAGE");

        addActionCard(
                "CLEAR ACTIVITY LOGS",
                "Delete saved application activity",
                this::confirmClearLogs
        );

        addActionCard(
                "STORAGE INFORMATION",
                "View local app storage information",
                this::showStorageInfo
        );

        addSection("ABOUT");

        addInfoCard("DEVELOPER", "HarryMasarap");
        addInfoCard("APP TYPE", "Personal Tools Dashboard");

        TextView footer = new TextView(this);
        footer.setText("HARRYMASARAP\n© 2026 ALL RIGHTS RESERVED");
        footer.setTextColor(CYAN);
        footer.setTextSize(11);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 35, 0, 15);
        root.addView(footer);

        setContentView(scroll);
    }

    private void addSection(String name) {

        TextView section = new TextView(this);
        section.setText(name);
        section.setTextColor(PURPLE);
        section.setTextSize(14);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(5, 20, 5, 12);

        root.addView(section);
    }

    private void addInfoCard(String heading, String value) {

        LinearLayout card = createCard();

        TextView title = new TextView(this);
        title.setText(heading);
        title.setTextColor(CYAN);
        title.setTextSize(11);
        title.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(value);
        detail.setTextColor(Color.WHITE);
        detail.setTextSize(16);
        detail.setPadding(0, 6, 0, 0);

        card.addView(title);
        card.addView(detail);

        addCardToRoot(card);
    }

    private void addActionCard(
            String heading,
            String description,
            Runnable action
    ) {

        LinearLayout card = createCard();

        TextView title = new TextView(this);
        title.setText("◆  " + heading);
        title.setTextColor(CYAN);
        title.setTextSize(15);
        title.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextColor(Color.LTGRAY);
        detail.setTextSize(12);
        detail.setPadding(0, 7, 0, 0);

        card.addView(title);
        card.addView(detail);

        card.setOnClickListener(v -> action.run());

        addCardToRoot(card);
    }

    private LinearLayout createCard() {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(18);
        background.setStroke(2, PURPLE);

        card.setBackground(background);

        return card;
    }

    private void addCardToRoot(LinearLayout card) {

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);

        root.addView(card, params);
    }

    private void confirmClearLogs() {

        new AlertDialog.Builder(this)
                .setTitle("CLEAR ACTIVITY LOGS")
                .setMessage("Are you sure you want to delete all saved activity logs?")
                .setNegativeButton("CANCEL", null)
                .setPositiveButton("CLEAR", (dialog, which) -> {
                    AppLogger.clear(this);

                    Toast.makeText(
                            this,
                            "Activity logs cleared",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .show();
    }

    private void showStorageInfo() {

        int profiles = getSharedPreferences(
                "HarryMasarapProfiles", MODE_PRIVATE
        ).getString("profiles", "[]").length();

        int groups = getSharedPreferences(
                "HarryMasarapGroups", MODE_PRIVATE
        ).getString("groups", "[]").length();

        int drafts = getSharedPreferences(
                "HarryMasarapDrafts", MODE_PRIVATE
        ).getString("drafts", "[]").length();

        String message =
                "Profiles data: " + profiles + " characters\n\n" +
                "Groups data: " + groups + " characters\n\n" +
                "Drafts data: " + drafts + " characters";

        new AlertDialog.Builder(this)
                .setTitle("LOCAL STORAGE")
                .setMessage(message)
                .setPositiveButton("CLOSE", null)
                .show();
    }
}
