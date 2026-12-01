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

public class PostSchedulerActivity extends Activity {

    private EditText postInput;
    private LinearLayout draftList;
    private ArrayList<String> drafts = new ArrayList<>();
    private SharedPreferences preferences;

    private final int BG = Color.rgb(13, 12, 22);
    private final int CARD = Color.rgb(35, 28, 55);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("HarryMasarapDrafts", MODE_PRIVATE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 25, 22, 20);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("POST SCHEDULER");
        title.setTextColor(CYAN);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("CREATE AND SAVE POST DRAFTS");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 20);
        root.addView(subtitle);

        postInput = new EditText(this);
        postInput.setHint("Write your post here...");
        postInput.setHintTextColor(Color.GRAY);
        postInput.setTextColor(Color.WHITE);
        postInput.setGravity(Gravity.TOP);
        postInput.setMinLines(5);
        postInput.setPadding(15, 15, 15, 15);
        root.addView(postInput);

        Button saveButton = new Button(this);
        saveButton.setText("+ SAVE DRAFT");
        saveButton.setAllCaps(false);
        saveButton.setTextColor(Color.WHITE);
        saveButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(PURPLE)
        );
        root.addView(saveButton);

        TextView draftsTitle = new TextView(this);
        draftsTitle.setText("SAVED DRAFTS");
        draftsTitle.setTextColor(CYAN);
        draftsTitle.setTextSize(16);
        draftsTitle.setTypeface(null, Typeface.BOLD);
        draftsTitle.setPadding(0, 20, 0, 12);
        root.addView(draftsTitle);

        ScrollView scroll = new ScrollView(this);

        draftList = new LinearLayout(this);
        draftList.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(draftList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1
        ));

        loadDrafts();

        saveButton.setOnClickListener(v -> {
            String post = postInput.getText().toString().trim();

            if (post.isEmpty()) {
                Toast.makeText(this, "Write a post first", Toast.LENGTH_SHORT).show();
                return;
            }

            drafts.add(post);
            saveDrafts();
            addDraftCard(post);

            AppLogger.add(this, "Saved a post draft");

            postInput.setText("");

            Toast.makeText(this, "Draft saved", Toast.LENGTH_SHORT).show();
        });

        setContentView(root);
    }

    private void loadDrafts() {
        String saved = preferences.getString("drafts", "[]");

        try {
            JSONArray array = new JSONArray(saved);

            for (int i = 0; i < array.length(); i++) {
                String post = array.getString(i);
                drafts.add(post);
                addDraftCard(post);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Unable to load drafts", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveDrafts() {
        JSONArray array = new JSONArray();

        for (String draft : drafts) {
            array.put(draft);
        }

        preferences.edit()
                .putString("drafts", array.toString())
                .apply();
    }

    private void addDraftCard(String post) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 15, 16, 15);

        GradientDrawable background = new GradientDrawable();
        background.setColor(CARD);
        background.setCornerRadius(18);
        background.setStroke(2, PURPLE);
        card.setBackground(background);

        TextView content = new TextView(this);
        content.setText(post);
        content.setTextColor(Color.WHITE);
        content.setTextSize(14);

        TextView status = new TextView(this);
        status.setText("SAVED DRAFT • MANUAL APPROVAL");
        status.setTextColor(CYAN);
        status.setTextSize(10);
        status.setPadding(0, 10, 0, 5);

        Button editButton = new Button(this);
        editButton.setText("EDIT DRAFT");
        editButton.setAllCaps(false);

        Button removeButton = new Button(this);
        removeButton.setText("REMOVE DRAFT");
        removeButton.setAllCaps(false);

        card.addView(content);
        card.addView(status);
        card.addView(editButton);
        card.addView(removeButton);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);
        draftList.addView(card, params);

        editButton.setOnClickListener(v -> {
            postInput.setText(post);
            postInput.setSelection(postInput.length());

            drafts.remove(post);
            saveDrafts();
            draftList.removeView(card);

            AppLogger.add(this, "Edited a post draft");
        });

        removeButton.setOnClickListener(v -> {
            drafts.remove(post);
            saveDrafts();
            draftList.removeView(card);

            AppLogger.add(this, "Removed a post draft");

            Toast.makeText(this, "Draft removed", Toast.LENGTH_SHORT).show();
        });
    }
}
