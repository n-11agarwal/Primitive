package com.example.primitive;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class DrawingView extends View {

    private Paint fillPaint;
    private Paint strokePaint;
    private Paint textPaint;
    private RectF rect;

    public DrawingView(Context context) {
        super(context);
        init();
    }

    public DrawingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DrawingView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        fillPaint.setStyle(Paint.Style.FILL);

        strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setStrokeWidth(8f);
        strokePaint.setColor(Color.BLACK);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(44f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setFakeBoldText(true);

        rect = new RectF();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        
        // Horizontal spacing: Divide width into two columns with padding
        int column1 = width / 4;
        int column2 = 3 * width / 4;
        
        float shapeSize = 130f; // Slightly smaller to allow more gap
        float verticalSpacing = 400f; // Increased vertical gap
        float currentY = 180f; // Starting Y position (gap from the top/heading)

        // Row 1: Circle and Rectangle
        // 1. Circle
        fillPaint.setColor(Color.parseColor("#FF5252")); // Soft Red
        canvas.drawCircle(column1, currentY, shapeSize, fillPaint);
        canvas.drawCircle(column1, currentY, shapeSize, strokePaint);
        canvas.drawText("Circle", column1, currentY + shapeSize + 60, textPaint);

        // 2. Rectangle
        fillPaint.setColor(Color.parseColor("#448AFF")); // Soft Blue
        rect.set(column2 - shapeSize, currentY - shapeSize, column2 + shapeSize, currentY + shapeSize);
        canvas.drawRect(rect, fillPaint);
        canvas.drawRect(rect, strokePaint);
        canvas.drawText("Rectangle", column2, currentY + shapeSize + 60, textPaint);

        currentY += verticalSpacing;

        // Row 2: Square and Oval
        // 3. Square
        fillPaint.setColor(Color.parseColor("#4CAF50")); // Soft Green
        rect.set(column1 - shapeSize, currentY - shapeSize, column1 + shapeSize, currentY + shapeSize);
        canvas.drawRect(rect, fillPaint);
        canvas.drawRect(rect, strokePaint);
        canvas.drawText("Square", column1, currentY + shapeSize + 60, textPaint);

        // 4. Oval
        fillPaint.setColor(Color.parseColor("#FFEB3B")); // Soft Yellow
        rect.set(column2 - shapeSize, currentY - shapeSize / 1.5f, column2 + shapeSize, currentY + shapeSize / 1.5f);
        canvas.drawOval(rect, fillPaint);
        canvas.drawOval(rect, strokePaint);
        canvas.drawText("Oval", column2, currentY + shapeSize + 60, textPaint);

        currentY += verticalSpacing;

        // Row 3: Line and Arc
        // 5. Line
        strokePaint.setStrokeWidth(12f);
        strokePaint.setColor(Color.parseColor("#9C27B0")); // Purple
        canvas.drawLine(column1 - shapeSize, currentY, column1 + shapeSize, currentY, strokePaint);
        strokePaint.setStrokeWidth(8f); // Reset stroke width
        strokePaint.setColor(Color.BLACK);
        canvas.drawText("Line", column1, currentY + 80, textPaint);

        // 6. Arc
        fillPaint.setColor(Color.parseColor("#FF9800")); // Orange
        rect.set(column2 - shapeSize, currentY - shapeSize, column2 + shapeSize, currentY + shapeSize);
        canvas.drawArc(rect, 0, 270, true, fillPaint);
        canvas.drawArc(rect, 0, 270, true, strokePaint);
        canvas.drawText("Arc", column2, currentY + shapeSize + 60, textPaint);
    }
}
