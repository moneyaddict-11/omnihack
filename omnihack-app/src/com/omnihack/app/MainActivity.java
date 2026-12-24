package com.omnihack.app;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 80, 40, 40);

        TextView title = new TextView(this);
        title.setText("THE OMNIHACK");
        title.setTextSize(28);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("Tap the button. From now on, the exploit runs forever — even after you close it.");
        layout.addView(info);

        final Button startBtn = new Button(this);
        startBtn.setText("ENABLE HIDDEN MODE");
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
            }
        });
        layout.addView(startBtn);

        setContentView(layout);
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences("omnihack", MODE_PRIVATE);
        String enabled = prefs.getString("accessibility_enabled", "false");
        if ("true".equals(enabled)) {
            startService(new Intent(this, OmniService.class));
            finish();
        }
    }
}