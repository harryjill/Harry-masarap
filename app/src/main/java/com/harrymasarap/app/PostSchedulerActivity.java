package com.harrymasarap.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class PostSchedulerActivity extends Activity {

    private LinearLayout draftList;
    private EditText postTitle;
    private EditText postContent;

    private final ArrayList<String> drafts = new ArrayList<>();

    private final int BG = Color.rgb(13, 12, 22);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int CYAN = Color.rgb(0, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 20);
        root.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("POST SCHEDULER");
        title.setTextColor(CYAN);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("CREATE AND REVIEW POST DRAFTS");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(11);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        root.addView(subtitle);

        postTitle = new EditText(this);
        postTitle.setHint("Post title");
        postTitle.setHintTextColor(Color.GRAY);
        postTitle.setTextColor(Color.WHITE);
        root.addView(postTitle);

        postContent = new EditText(this);
        postContent.setHint("Write your post here...");
        postContent.setHintTextColor(Color.GRAY);
        postContent.setTextColor(Color.WHITE);
        postContent.setGravity(Gravity.TOP);
        postContent.setMinLines(4);
        root.addView(postContent);

        Button saveButton = new Button(this);
        saveButton.setText("+ SAVE DRAFT");
        saveButton.setAllCaps(false);
        saveButton.setTextColor(Color.WHITE);
        saveButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(PURPLE)
        );
        root.addView(saveButton);

        TextView listTitle = new TextView(this);
        listTitle.setText("SAVED DRAFTS");
        listTitle.setTextColor(CYAN);
        listTitle.setTextSize(16);
        listTitle.setPadding(0, 25, 0, 12);
        root.addView(listTitle);

        ScrollView scroll = new ScrollView(this);

        draftList = new LinearLayout(this);
        draftList.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(draftList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1
        ));

        saveButton.setOnClickListener(v -> {
            String heading = postTitle.getText().toString().trim();
            String content = postContent.getText().toString().trim();

            if (content.isEmpty()) {
                Toast.makeText(this,
                        "Write your post first",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (heading.isEmpty()) {
                heading = "Untitled Draft";
            }

            String draft = heading + "\n" + content;

            drafts.add(draft);
            addDraftCard(draft);

            postTitle.setText("");
            postContent.setText("");

            Toast.makeText(this,
                    "Draft saved",
                    Toast.LENGTH_SHORT).show();
        });

        setContentView(root);
    }

    private void addDraftCard(String draft) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackgroundColor(Color.rgb(35, 28, 55));

        TextView details = new TextView(this);
        details.setText(draft);
        details.setTextColor(Color.WHITE);
        details.setTextSize(14);

        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);
        draftList.addView(card, params);
    }
}
