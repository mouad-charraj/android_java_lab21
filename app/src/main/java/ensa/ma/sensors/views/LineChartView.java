package ensa.ma.sensors.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

public class LineChartView extends View {

    private final List<Float> values_mouad = new ArrayList<>();
    private final int maxPoints_mouad = 50;

    private final Paint axisPaint_mouad = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint linePaint_mouad = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint gridPaint_mouad = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint_mouad = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint areaPaint_mouad = new Paint(Paint.ANTI_ALIAS_FLAG);

    public LineChartView(Context context) {
        super(context);

        axisPaint_mouad.setColor(Color.DKGRAY);
        axisPaint_mouad.setStrokeWidth(4);

        linePaint_mouad.setColor(Color.parseColor("#FF5722")); // Orange Mouad
        linePaint_mouad.setStrokeWidth(6);
        linePaint_mouad.setStyle(Paint.Style.STROKE);
        linePaint_mouad.setStrokeJoin(Paint.Join.ROUND);
        linePaint_mouad.setStrokeCap(Paint.Cap.ROUND);

        gridPaint_mouad.setColor(Color.LTGRAY);
        gridPaint_mouad.setStrokeWidth(2);
        gridPaint_mouad.setAlpha(80);

        textPaint_mouad.setColor(Color.BLACK);
        textPaint_mouad.setTextSize(35);
        
        areaPaint_mouad.setStyle(Paint.Style.FILL);
    }

    public void addValue(float value_mouad) {
        // Protection contre les valeurs aberrantes (comme le -1.0E30 de la capture)
        if (Math.abs(value_mouad) > 1000000) return;
        
        if (values_mouad.size() >= maxPoints_mouad) {
            values_mouad.remove(0);
        }
        values_mouad.add(value_mouad);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas_mouad) {
        super.onDraw(canvas_mouad);

        int w = getWidth();
        int h = getHeight();
        int padding = 60;

        // Dessiner la grille de fond
        for (int i = 0; i < 5; i++) {
            float y = padding + i * (h - 2 * padding) / 4f;
            canvas_mouad.drawLine(padding, y, w - padding, y, gridPaint_mouad);
        }

        // Axes
        canvas_mouad.drawLine(padding, h - padding, w - padding, h - padding, axisPaint_mouad);
        canvas_mouad.drawLine(padding, padding, padding, h - padding, axisPaint_mouad);

        if (values_mouad.size() < 2) {
            canvas_mouad.drawText("Initialisation des données (Mouad)...", w/4f, h/2f, textPaint_mouad);
            return;
        }

        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        for (float v : values_mouad) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        if (max == min) max = min + 1;

        Path path = new Path();
        Path areaPath = new Path();

        float stepX = (w - 2f * padding) / (maxPoints_mouad - 1);
        float scaleY = (h - 2f * padding) / (max - min);

        for (int i = 0; i < values_mouad.size(); i++) {
            float x = padding + i * stepX;
            float y = h - padding - (values_mouad.get(i) - min) * scaleY;

            if (i == 0) {
                path.moveTo(x, y);
                areaPath.moveTo(x, h - padding);
                areaPath.lineTo(x, y);
            } else {
                path.lineTo(x, y);
                areaPath.lineTo(x, y);
            }
            
            if (i == values_mouad.size() - 1) {
                areaPath.lineTo(x, h - padding);
                areaPath.close();
            }
        }

        // Effet de dégradé sous la courbe
        areaPaint_mouad.setShader(new LinearGradient(0, padding, 0, h - padding, 
                Color.argb(100, 255, 87, 34), Color.TRANSPARENT, Shader.TileMode.CLAMP));
        
        canvas_mouad.drawPath(areaPath, areaPaint_mouad);
        canvas_mouad.drawPath(path, linePaint_mouad);

        // Infos
        canvas_mouad.drawText("Min: " + String.format("%.2f", min) + " | Max: " + String.format("%.2f", max), padding + 10, padding - 10, textPaint_mouad);
        canvas_mouad.drawText("ZERO-XR7 / MOUAD", w - 300, h - 10, textPaint_mouad);
    }
}
