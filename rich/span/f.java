package com.xunmeng.pinduoduo.rich.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends ImageSpan {
    private int b;
    private int c;

    public void a(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public f(Drawable drawable) {
        super(drawable);
        this.b = 0;
        this.c = 0;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = i4;
        float f3 = ((((fontMetrics.ascent + f2) + fontMetrics.descent) + f2) / 2.0f) - (drawable.getBounds().bottom / 2.0f);
        float f4 = f3 - ((f3 - (((((fontMetrics.bottom + f2) + fontMetrics.top) + f2) / 2.0f) - (drawable.getBounds().bottom / 2.0f))) / 2.0f);
        canvas.save();
        canvas.translate(f + this.b, f4);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.top - fontMetrics.ascent;
        float f2 = fontMetrics.bottom - fontMetrics.descent;
        int height = bounds.height();
        float f3 = fontMetrics.descent - ((fontMetrics.descent - fontMetrics.ascent) / 2.0f);
        float f4 = height / 2.0f;
        float f5 = f3 - f4;
        float f6 = f3 + f4;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = (int) f5;
            fontMetricsInt.top = (int) (f5 + f);
            fontMetricsInt.descent = (int) f6;
            fontMetricsInt.bottom = (int) (f6 + f2);
        }
        return bounds.right + this.b + this.c;
    }
}
