package com.xunmeng.pinduoduo.mall.n;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private int f17805a;
    private int b;
    private int c;
    private float d;
    private int e;
    private int f;
    private int g;
    private int h;

    public d(int i, int i2, int i3, float f, int i4, int i5, int i6, int i7) {
        this.f17805a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int color = paint.getColor();
        float textSize = paint.getTextSize();
        paint.setColor(this.f17805a);
        paint.setTextSize(this.d);
        int i6 = this.f;
        RectF rectF = new RectF(f + i6, i3 + this.g, f + i6 + paint.measureText(charSequence, i, i2) + (this.e * 2), i5 - this.g);
        int i7 = this.c;
        canvas.drawRoundRect(rectF, i7, i7, paint);
        paint.setColor(this.b);
        canvas.drawText(charSequence, i, i2, f + this.e + this.f, i4 - this.h, paint);
        paint.setTextSize(textSize);
        paint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float textSize = paint.getTextSize();
        paint.setTextSize(this.d);
        paint.setTextSize(textSize);
        return (int) (paint.measureText(charSequence, i, i2) + ((this.f + this.e) * 2));
    }
}
