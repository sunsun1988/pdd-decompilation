package com.xunmeng.pinduoduo.rich.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.LineBackgroundSpan;
import android.text.style.LineHeightSpan;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n implements LineBackgroundSpan, LineHeightSpan {
    private int j;
    private RectF k = new RectF();
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private float u;
    private int v;

    public n c(int i) {
        this.v = ScreenUtil.dip2px(i);
        return this;
    }

    public n d(int i) {
        this.n = ScreenUtil.dip2px(i);
        return this;
    }

    public n f(int i) {
        this.p = ScreenUtil.dip2px(i);
        return this;
    }

    public n g(int i) {
        this.q = ScreenUtil.dip2px(i);
        return this;
    }

    public n h(int i) {
        this.r = ScreenUtil.dip2px(i);
        return this;
    }

    public n i(int i) {
        this.s = ScreenUtil.dip2px(i);
        return this;
    }

    public n(int i, int i2, int i3) {
        this.j = i;
        this.l = i2;
        this.m = i3;
    }

    public n b(float f) {
        this.u = ScreenUtil.dip2px(f);
        return this;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5;
        int i6;
        if (!com.xunmeng.pinduoduo.rich.d.b.b() || (i5 = fontMetricsInt.descent - fontMetricsInt.ascent) >= (i6 = this.n)) {
            return;
        }
        int i7 = (i6 - i5) / 2;
        fontMetricsInt.descent += i7;
        fontMetricsInt.ascent -= i7;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        int color = paint.getColor();
        float strokeWidth = paint.getStrokeWidth();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        float f = i3;
        int min = Math.min(this.o + i, i2);
        float f2 = f + (((i4 + fontMetricsInt.ascent) + (((fontMetricsInt.descent - fontMetricsInt.ascent) - this.n) / 2.0f)) - f);
        int min2 = Math.min((int) (this.n + f2), i5);
        float f3 = this.u;
        if (f3 > 0.0f) {
            this.k.set(i + this.p + (f3 / 2.0f), f2 + (f3 / 2.0f), (min - this.q) - (f3 / 2.0f), min2 - (f3 / 2.0f));
            paint.setColor(this.t);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.u);
            paint.setAntiAlias(true);
            RectF rectF = this.k;
            int i9 = this.v;
            canvas.drawRoundRect(rectF, i9, i9, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeWidth(strokeWidth);
        } else {
            this.k.set(i + this.p, f2, min - this.q, min2);
            paint.setColor(this.j);
            RectF rectF2 = this.k;
            int i10 = this.v;
            canvas.drawRoundRect(rectF2, i10, i10, paint);
        }
        paint.setColor(color);
    }

    public n a(int i) {
        this.t = i;
        return this;
    }

    public n e(int i) {
        this.o = i;
        return this;
    }
}
