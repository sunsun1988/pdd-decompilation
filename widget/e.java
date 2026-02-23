package com.xunmeng.pinduoduo.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private int f26209a;
    private int b;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        canvas.drawText(charSequence, i, i2, f + this.f26209a, i4 + this.b, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3 = this.f26209a;
        if (i3 < 0) {
            i3 = -i3;
        }
        if (charSequence != null && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2))) {
            return (int) (i3 + paint.measureText(charSequence, i, i2));
        }
        return i3;
    }

    public e(int i, int i2) {
        this.f26209a = i;
        this.b = i2;
    }
}
