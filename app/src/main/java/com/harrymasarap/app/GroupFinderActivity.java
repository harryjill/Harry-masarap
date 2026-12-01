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

public class GroupFinderActivity extends Activity {

    private LinearLayout groupList;
    private EditText groupName;
    private EditText groupLink;

    private final ArrayList<String> groups = new ArrayList<>();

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
        title.setText("GROUP FINDER");
        title.setTextColor(CYAN);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("GROUP DIRECTORY");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        root.addView(subtitle);

        groupName = new EditText(this);
        groupName.setHint("Enter group name");
        groupName.setHintTextColor(Color.GRAY);
        groupName.setTextColor(Color.WHITE);
        root.addView(groupName);

        groupLink = new EditText(this);
        groupLink.setHint("Enter group URL (optional)");
        groupLink.setHintTextColor(Color.GRAY);
        groupLink.setTextColor(Color.WHITE);
        groupLink.setSingleLine(true);
        root.addView(groupLink);

        Button addButton = new Button(this);
        addButton.setText("+ ADD GROUP");
        addButton.setAllCaps(false);
        addButton.setTextColor(Color.WHITE);
        addButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(PURPLE)
        );
        root.addView(addButton);

        TextView listTitle = new TextView(this);
        listTitle.setText("SAVED GROUPS");
        listTitle.setTextColor(CYAN);
        listTitle.setTextSize(16);
        listTitle.setPadding(0, 25, 0, 12);
        root.addView(listTitle);

        ScrollView scroll = new ScrollView(this);

        groupList = new LinearLayout(this);
        groupList.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(groupList);

        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1
        ));

        addButton.setOnClickListener(v -> {
            String name = groupName.getText().toString().trim();
            String link = groupLink.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this,
                        "Enter a group name",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String entry = name + "\n" +
                    (link.isEmpty() ? "No link added" : link);

            groups.add(entry);
            addGroupCard(entry);

            groupName.setText("");
            groupLink.setText("");
        });

        setContentView(root);
    }

    private void addGroupCard(String entry) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackgroundColor(Color.rgb(35, 28, 55));

        TextView details = new TextView(this);
        details.setText("●  " + entry);
        details.setTextColor(Color.WHITE);
        details.setTextSize(14);

        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 12);
        groupList.addView(card, params);
    }
}
