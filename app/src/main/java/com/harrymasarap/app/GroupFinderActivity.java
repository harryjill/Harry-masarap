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
import org.json.JSONObject;

import java.util.ArrayList;

public class GroupFinderActivity extends Activity {

    private LinearLayout groupList;
    private EditText groupName, groupUrl;
    private ArrayList<JSONObject> groups = new ArrayList<>();
    private SharedPreferences preferences;

    private final int BG = Color.rgb(13, 12, 22);
    private final int CARD = Color.rgb(35, 28, 55);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("HarryMasarapGroups", MODE_PRIVATE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 25, 22, 20);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("GROUP FINDER");
        title.setTextColor(CYAN);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("SAVE AND ORGANIZE GROUP LINKS");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 20);
        root.addView(subtitle);

        groupName = new EditText(this);
        groupName.setHint("Group name");
        groupName.setHintTextColor(Color.GRAY);
        groupName.setTextColor(Color.WHITE);
        groupName.setSingleLine(true);
        root.addView(groupName);

        groupUrl = new EditText(this);
        groupUrl.setHint("Group URL (optional)");
        groupUrl.setHintTextColor(Color.GRAY);
        groupUrl.setTextColor(Color.WHITE);
        groupUrl.setSingleLine(true);
        root.addView(groupUrl);

        Button addButton = new Button(this);
        addButton.setText("+ SAVE GROUP");
        addButton.setAllCaps(false);
        addButton.setTextColor(Color.WHITE);
        addButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(PURPLE)
        );
        root.addView(addButton);

        TextView savedTitle = new TextView(this);
        savedTitle.setText("SAVED GROUPS");
        savedTitle.setTextColor(CYAN);
        savedTitle.setTextSize(16);
        savedTitle.setTypeface(null, Typeface.BOLD);
        savedTitle.setPadding(0, 20, 0, 12);
        root.addView(savedTitle);

        ScrollView scroll = new ScrollView(this);

        groupList = new LinearLayout(this);
        groupList.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(groupList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1
        ));

        loadGroups();

        addButton.setOnClickListener(v -> {
            String name = groupName.getText().toString().trim();
            String url = groupUrl.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter a group name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!url.isEmpty() &&
                    !url.startsWith("https://") &&
                    !url.startsWith("http://")) {
                Toast.makeText(this, "Enter a valid URL", Toast.LENGTH_SHORT).show();
                return;
            }

            JSONObject group = new JSONObject();

            try {
                group.put("name", name);
                group.put("url", url);
            } catch (Exception e) {
                return;
            }

            groups.add(group);
            saveGroups();
            addGroupCard(group);

            AppLogger.add(this, "Saved group: " + name);

            groupName.setText("");
            groupUrl.setText("");

            Toast.makeText(this, "Group saved", Toast.LENGTH_SHORT).show();
        });

        setContentView(root);
    }

    private void loadGroups() {
        String saved = preferences.getString("groups", "[]");

        try {
            JSONArray array = new JSONArray(saved);

            for (int i = 0; i < array.length(); i++) {
                JSONObject group = array.getJSONObject(i);
                groups.add(group);
                addGroupCard(group);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Unable to load groups", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveGroups() {
        JSONArray array = new JSONArray();

        for (JSONObject group : groups) {
            array.put(group);
        }

        preferences.edit()
                .putString("groups", array.toString())
                .apply();
    }

    private void addGroupCard(JSONObject group) {

        String name = group.optString("name");
        String url = group.optString("url");

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 15, 16, 15);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(18);
        background.setStroke(2, PURPLE);
        card.setBackground(background);

        TextView heading = new TextView(this);
        heading.setText("◆ " + name);
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);

        TextView link = new TextView(this);
        link.setText(url.isEmpty() ? "No URL added" : url);
        link.setTextColor(CYAN);
        link.setTextSize(12);
        link.setPadding(0, 8, 0, 8);

        Button remove = new Button(this);
        remove.setText("REMOVE GROUP");
        remove.setAllCaps(false);

        card.addView(heading);
        card.addView(link);
        card.addView(remove);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);
        groupList.addView(card, params);

        remove.setOnClickListener(v -> {
            groups.remove(group);
            saveGroups();
            groupList.removeView(card);

            AppLogger.add(this, "Removed group: " + name);

            Toast.makeText(this, "Group removed", Toast.LENGTH_SHORT).show();
        });
    }
}
