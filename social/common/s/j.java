package com.xunmeng.pinduoduo.social.common.s;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private float f22100a;

    private TextPaint b(Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.f22100a);
        return textPaint;
    }

    public j(float f) {
        this.f22100a = f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        CharSequence c = com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2);
        TextPaint b = b(paint);
        Paint.FontMetricsInt fontMetricsInt = b.getFontMetricsInt();
        canvas.drawText(c.toString(), f, i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)), b);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) com.xunmeng.pinduoduo.aop_defensor.h.b(b(paint), com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2).toString());
    }
}
