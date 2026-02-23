package com.xunmeng.pinduoduo.rich.emoji;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends n {
    @Override // com.xunmeng.pinduoduo.rich.emoji.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = e().getBounds();
        if (fontMetricsInt != null) {
            if (this.c == null) {
                this.c = paint.getFontMetrics();
            }
            int i3 = (bounds.bottom - bounds.top) / 2;
            int i4 = ((int) (this.c.bottom - this.c.top)) / 4;
            int i5 = i3 - i4;
            int i6 = -(i3 + i4);
            fontMetricsInt.ascent = i6;
            fontMetricsInt.top = i6;
            fontMetricsInt.bottom = i5;
            fontMetricsInt.descent = i5;
        }
        return bounds.right + this.f19952a + this.b;
    }

    public q(Drawable drawable, Paint.FontMetrics fontMetrics) {
        super(drawable, fontMetrics);
    }
}
