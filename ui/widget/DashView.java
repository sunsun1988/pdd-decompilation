package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DashView extends View {
    private final int dashOrientation;
    private final float dashWidth;
    private int heightSize;
    private final float lineHeight;
    private final float lineWidth;
    private final Paint mPaint;
    private int widthSize;

    public DashView(Context context) {
        this(context, null);
    }

    public DashView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.mPaint = paint;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.av);
        this.dashWidth = obtainStyledAttributes.getDimension(2, 100.0f);
        float dimension = obtainStyledAttributes.getDimension(0, 10.0f);
        this.lineHeight = dimension;
        this.lineWidth = obtainStyledAttributes.getDimension(4, 100.0f);
        int color = obtainStyledAttributes.getColor(3, 10395294);
        this.dashOrientation = obtainStyledAttributes.getInteger(1, 0);
        paint.setColor(color);
        paint.setStrokeWidth(dimension);
        obtainStyledAttributes.recycle();
    }

    public void drawHorizontalLine(Canvas canvas) {
        canvas.save();
        float[] fArr = {0.0f, 0.0f, this.lineWidth, 0.0f};
        canvas.translate(0.0f, this.lineHeight / 2.0f);
        float f = 0.0f;
        while (f <= this.widthSize) {
            canvas.drawLines(fArr, this.mPaint);
            canvas.translate(this.lineWidth + this.dashWidth, 0.0f);
            f += this.lineWidth + this.dashWidth;
        }
        canvas.restore();
    }

    public void drawVerticalLine(Canvas canvas) {
        canvas.save();
        float[] fArr = {0.0f, 0.0f, 0.0f, this.lineWidth};
        canvas.translate(this.lineHeight / 2.0f, 0.0f);
        float f = 0.0f;
        while (f <= this.heightSize) {
            canvas.drawLines(fArr, this.mPaint);
            canvas.translate(0.0f, this.lineWidth + this.dashWidth);
            f += this.lineWidth + this.dashWidth;
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.dashOrientation == 1) {
            drawVerticalLine(canvas);
        } else {
            drawHorizontalLine(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.widthSize = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int size = View.MeasureSpec.getSize((i2 - getPaddingTop()) - getPaddingBottom());
        this.heightSize = size;
        if (this.dashOrientation == 0) {
            setMeasuredDimension(this.widthSize, (int) this.lineHeight);
        } else {
            setMeasuredDimension((int) this.lineHeight, size);
        }
    }
}
