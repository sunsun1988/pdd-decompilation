package com.xunmeng.pinduoduo.goods.v;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.xunmeng.pinduoduo.aop_defensor.i;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private final int f16227a;
    private final float b;

    private TextPaint c(Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.f16227a);
        return textPaint;
    }

    public f(int i, float f) {
        this.f16227a = i;
        this.b = f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        CharSequence c = i.c(charSequence, i, i2);
        TextPaint c2 = c(paint);
        canvas.drawText(c.toString(), f, (i4 - (c2.getFontMetricsInt().descent / 4.0f)) - this.b, c2);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) c(paint).measureText(i.c(charSequence, i, i2).toString());
    }
}
