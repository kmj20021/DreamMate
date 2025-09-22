package com.example.banknotification;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Layout: vertical with TextView and Button
        TextView tv = new TextView(this);
        tv.setText("알림 접근 권한을 허용해 주세요!");
        tv.setTextSize(20);
        tv.setPadding(40, 100, 40, 20);

        Button btn = new Button(this);
        btn.setText("권한 설정 바로 가기");
        btn.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS);
            startActivity(intent);
        });

        // Use LinearLayout
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(40, 100, 40, 100);
        layout.addView(tv);
        layout.addView(btn);

        setContentView(layout);
    }
}