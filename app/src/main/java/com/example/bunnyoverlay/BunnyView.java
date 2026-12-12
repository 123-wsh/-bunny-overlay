package com.example.bunnyoverlay;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class BunnyView extends View {

    private Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public BunnyView(Context context) {
        super(context);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float cx = getWidth() / 2f;

        // 耳朵
        paint.setColor(Color.WHITE);
        canvas.drawOval(cx - 65, 15, cx - 25, 125, paint);
        canvas.drawOval(cx + 25, 15, cx + 65, 125, paint);

        // 头部
        canvas.drawCircle(cx, 120, 75, paint);

        // 眼睛
        paint.setColor(Color.BLACK);
        canvas.drawCircle(cx - 28, 110, 7, paint);
        canvas.drawCircle(cx + 28, 110, 7, paint);

        // 鼻子
        paint.setColor(Color.rgb(255, 150, 170));
        canvas.drawCircle(cx, 135, 9, paint);

        // 身体
        paint.setColor(Color.WHITE);
        canvas.drawOval(cx - 65, 185, cx + 65, 285, paint);

        // 黄色围巾
        paint.setColor(Color.YELLOW);
        canvas.drawRect(cx - 48, 178, cx + 48, 195, paint);

        // 浅蓝色围兜
        paint.setColor(Color.rgb(130, 210, 245));
        canvas.drawOval(cx - 35, 205, cx + 35, 260, paint);
    }
}
