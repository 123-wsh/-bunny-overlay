package com.example.bunnyoverlay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 80, 40, 40);

        Button permission = new Button(this);
        permission.setText("开启悬浮窗权限");

        permission.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });

        Button start = new Button(this);
        start.setText("召唤小白兔");

        start.setOnClickListener(v -> {
            if (Settings.canDrawOverlays(this)) {
                startService(new Intent(this, BunnyService.class));
                Toast.makeText(this, "小白兔已召唤",
                    Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "请先开启悬浮窗权限",
                    Toast.LENGTH_SHORT).show();
            }
        });

        layout.addView(permission);
        layout.addView(start);
        setContentView(layout);
    }
}
