package com.example.bunnyoverlay;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

public class BunnyService extends Service {

    private WindowManager windowManager;
    private View bunnyView;
    private WindowManager.LayoutParams params;

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);

        params = new WindowManager.LayoutParams(
            220,
            260,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 100;
        params.y = 300;

        bunnyView = new BunnyView(this);

        bunnyView.setOnTouchListener(new View.OnTouchListener() {
            private int startX;
            private int startY;
            private float touchX;
            private float touchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = params.x;
                        startY = params.y;
                        touchX = event.getRawX();
                        touchY = event.getRawY();
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        params.x = startX + (int)(event.getRawX() - touchX);
                        params.y = startY + (int)(event.getRawY() - touchY);
                        windowManager.updateViewLayout(bunnyView, params);
                        return true;

                    case MotionEvent.ACTION_UP:
                        if (Math.abs(event.getRawX() - touchX) < 10 &&
                            Math.abs(event.getRawY() - touchY) < 10) {
                            Toast.makeText(BunnyService.this,
                                "你好呀！陪我玩一会儿吧！",
                                Toast.LENGTH_SHORT).show();
                        }
                        return true;
                }
                return true;
            }
        });

        windowManager.addView(bunnyView, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (bunnyView != null) {
            windowManager.removeView(bunnyView);
            bunnyView = null;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
