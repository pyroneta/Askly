package com.example.askly_prototype;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

public class TriangleView extends View {
    public String owner = "";
    public String target = "";
    public int ownerColor = Color.RED;
    public int targetColor = Color.RED;
    public int idPregunta;
    public int totalJugadores = 3; // Puedes establecer esto desde MainActivity dinámicamente

    private Paint trianglePaint;
    private Path trianglePath;
    private List<Pin> currentClickPoints;
    private List<Pin> showableClickPoints;
    public List<Pin> clickPoints;
    private Paint imagePaint;
    private Bitmap pinBitmap;
    private int pinWidth = 80;
    private int pinHeight = 80;

    public interface OnTapListener {
        void onTap();
    }

    public OnTapListener onTapListener;

    public TriangleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        int mainColor = ContextCompat.getColor(getContext(), R.color.main2);
        trianglePaint = new Paint();
        trianglePaint.setColor(mainColor);
        trianglePaint.setStyle(Paint.Style.FILL_AND_STROKE);
        trianglePaint.setStrokeWidth(4);

        trianglePath = new Path();
        clickPoints = new ArrayList<>();
        currentClickPoints = new ArrayList<>();

        pinBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.pin);
        pinBitmap = Bitmap.createScaledBitmap(pinBitmap, pinWidth, pinHeight, true);

        imagePaint = new Paint();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();

        trianglePath.reset();
        trianglePath.moveTo(width / 2, 0);
        trianglePath.lineTo(0, height);
        trianglePath.lineTo(width, height);
        trianglePath.close();
        canvas.drawPath(trianglePath, trianglePaint);

        Paint pointPaint = new Paint();
        pointPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        pointPaint.setStrokeWidth(10);

        for (Pin point : currentClickPoints) {
            ColorFilter filter = new LightingColorFilter(point.getTargetColor(), point.getTargetColor());
            pointPaint.setColor(point.getOwnerColor());
            imagePaint.setColorFilter(filter);

            float left = point.getPoint().x - (pinWidth / 2f);
            float top = point.getPoint().y - pinHeight;

            canvas.drawBitmap(pinBitmap, left, top, imagePaint);
            canvas.drawCircle(point.getPoint().x, point.getPoint().y - 50, 10, pointPaint);
        }

    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();

        if (event.getAction() == MotionEvent.ACTION_DOWN && isInsideTriangle(x, y)) {
            if (currentClickPoints.size() >= totalJugadores) {
                clickPoints.addAll(currentClickPoints);
                currentClickPoints.clear();
            }

            currentClickPoints.add(new Pin(owner, new PointF(x, y), target, idPregunta, targetColor, ownerColor));

            if (onTapListener != null) {
                onTapListener.onTap();
            }

            invalidate();
        }

        return true;
    }

    private boolean isInsideTriangle(float x, float y) {
        float width = getWidth();
        float height = getHeight();

        PointF p0 = new PointF(width / 2, 0);
        PointF p1 = new PointF(0, height);
        PointF p2 = new PointF(width, height);

        return isPointInTriangle(new PointF(x, y), p0, p1, p2);
    }

    private boolean isPointInTriangle(PointF p, PointF a, PointF b, PointF c) {
        float as_x = p.x - a.x;
        float as_y = p.y - a.y;

        boolean s_ab = (b.x - a.x) * as_y - (b.y - a.y) * as_x > 0;

        if ((c.x - a.x) * as_y - (c.y - a.y) * as_x > 0 == s_ab) return false;
        return (c.x - b.x) * (p.y - b.y) - (c.y - b.y) * (p.x - b.x) > 0 == s_ab;
    }

    public List<Pin> getCurrentClickPoints() {
        return currentClickPoints;
    }

    public void setOnTapListener(OnTapListener listener) {
        this.onTapListener = listener;
    }

    public void setTotalJugadores(int cantidad) {
        this.totalJugadores = cantidad;
    }
}
