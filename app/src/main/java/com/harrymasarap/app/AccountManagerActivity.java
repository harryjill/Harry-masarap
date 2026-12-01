package com.harrymasarap.app;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

import org.json.JSONArray;

import java.util.ArrayList;

public class AccountManagerActivity extends Activity {

    private LinearLayout accountList;
    private EditText accountName;
    private ArrayList<String> accounts = new ArrayList<>();
    private SharedPreferences preferences;

    private final int BG = Color.rgb(13, 12, 22);
    private final int CARD = Color.rgb(35, 28, 55);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("HarryMasarapProfiles", MODE_PRIVATE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 20);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("ACCOUNT MANAGER");
        title.setTextColor(CYAN);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("SAVE AND ORGANIZE LOCAL PROFILES");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 10, 0, 25);
        root.addView(subtitle);

        accountName = new EditText(this);
        accountName.setHint("Enter profile name");
        accountName.setHintTextColor(Color.GRAY);
        accountName.setTextColor(Color.WHITE);
        accountName.setSingleLine(true);
        root.addView(accountName);

        Button addButton = new Button(this);
        addButton.setText("+ ADD PROFILE");
        addButton.setAllCaps(false);
        addButton.setTextColor(Color.WHITE);
        addButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(PURPLE)
        );
        root.addView(addButton);

        TextView listTitle = new TextView(this);
        listTitle.setText("SAVED PROFILES");
        listTitle.setTextColor(CYAN);
        listTitle.setTextSize(16);
        listTitle.setTypeface(null, Typeface.BOLD);
        listTitle.setPadding(0, 25, 0, 15);
        root.addView(listTitle);

        ScrollView scroll = new ScrollView(this);

        accountList = new LinearLayout(this);
        accountList.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(accountList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1
        ));

        loadProfiles();

        addButton.setOnClickListener(v -> {
            String name = accountName.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter a profile name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (accounts.contains(name)) {
                Toast.makeText(this, "Profile already exists", Toast.LENGTH_SHORT).show();
                return;
            }

            accounts.add(name);
            saveProfiles();
            addProfileCard(name);

            AppLogger.add(this, "Added profile: " + name);

            accountName.setText("");

            Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show();
        });

        setContentView(root);
    }

    private void loadProfiles() {
        String saved = preferences.getString("profiles", "[]");

        try {
            JSONArray array = new JSONArray(saved);

            for (int i = 0; i < array.length(); i++) {
                String name = array.getString(i);
                accounts.add(name);
                addProfileCard(name);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Unable to load profiles", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveProfiles() {
        JSONArray array = new JSONArray();

        for (String name : accounts) {
            array.put(name);
        }

        preferences.edit()
                .putString("profiles", array.toString())
                .apply();
    }

    private void addProfileCard(String name) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 15, 16, 15);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(18);
        background.setStroke(2, PURPLE);
        card.setBackground(background);

        TextView account = new TextView(this);
        account.setText("●  " + name);
        account.setTextColor(Color.WHITE);
        account.setTextSize(17);
        account.setTypeface(null, Typeface.BOLD);

        TextView status = new TextView(this);
        status.setText("LOCAL PROFILE • NOT CONNECTED");
        status.setTextColor(CYAN);
        status.setTextSize(10);
        status.setPadding(0, 7, 0, 8);

        Button deleteButton = new Button(this);
        deleteButton.setText("REMOVE PROFILE");
        deleteButton.setAllCaps(false);

        card.addView(account);
        card.addView(status);
        card.addView(deleteButton);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);
        accountList.addView(card, params);

        deleteButton.setOnClickListener(v -> {
            accounts.remove(name);
            saveProfiles();
            accountList.removeView(card);

            AppLogger.add(this, "Removed profile: " + name);

            Toast.makeText(this, "Profile removed", Toast.LENGTH_SHORT).show();
        });
    }
}
