package com.xunmeng.pinduoduo.goods.v;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private float f16225a;

    private TextPaint b(Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(this.f16225a);
        return textPaint;
    }

    public a(float f) {
        this.f16225a = f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        CharSequence c = i.c(charSequence, i, i2);
        TextPaint b = b(paint);
        Paint.FontMetricsInt fontMetricsInt = b.getFontMetricsInt();
        double d = fontMetricsInt.descent + i4 + i4 + fontMetricsInt.ascent;
        Double.isNaN(d);
        double d2 = i5 + i3;
        Double.isNaN(d2);
        String charSequence2 = c.toString();
        double d3 = i4;
        Double.isNaN(d3);
        canvas.drawText(charSequence2, f, (float) (d3 - ((d / 2.0d) - (d2 / 2.0d))), b);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) h.b(b(paint), i.c(charSequence, i, i2).toString());
    }
}
