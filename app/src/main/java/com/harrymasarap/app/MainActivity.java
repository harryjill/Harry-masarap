package com.harrymasarap.app;

import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showDashboard();
    }

    private void showDashboard() {
        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(24, 30, 24, 24);
        mainLayout.setBackgroundColor(Color.rgb(21, 19, 28));

        TextView title = new TextView(this);
        title.setText("HarryMasarap");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 10);
        mainLayout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("TOOLS DASHBOARD");
        subtitle.setTextSize(13);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 0, 0, 30);
        mainLayout.addView(subtitle);

        addButton("Account Manager", "Manage account profiles.");
        addButton("Group Finder", "Find and organize groups manually.");
        addButton("Post Scheduler", "Prepare posts for manual approval.");
        addButton("Activity Logs", "View app activity.");

        setContentView(mainLayout);
    }

    private void addButton(String label, String message) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 10, 0, 10);
        mainLayout.addView(button, params);

        button.setOnClickListener(v ->
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        );
    }
}
