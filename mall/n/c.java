package com.xunmeng.pinduoduo.mall.n;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends ImageSpan {
    protected final int c;
    protected final int d;
    protected int e;
    protected int f;
    protected boolean g;
    protected float h;

    public c(Context context, int i, int i2, int i3, int i4, int i5) {
        super(context, i);
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        if ((drawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled())) {
            return;
        }
        canvas.save();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        canvas.translate(f + this.e, (i4 + ((fontMetrics.descent + fontMetrics.ascent) / 2.0f)) - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        int i;
        Drawable drawable = super.getDrawable();
        int i2 = this.c;
        if (i2 > 0 && (i = this.d) > 0) {
            drawable.setBounds(0, 0, i2, i);
        } else if (this.g) {
            Rect bounds = drawable.getBounds();
            drawable.setBounds(0, 0, (int) (bounds.width() * this.h), (int) (bounds.height() * this.h));
        }
        return drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            i3 = this.e;
            i4 = this.f;
        } else {
            Rect bounds = drawable.getBounds();
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i5 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                int i6 = (bounds.bottom - bounds.top) / 2;
                int i7 = i5 / 4;
                int i8 = i6 - i7;
                int i9 = -(i6 + i7);
                fontMetricsInt.ascent = i9;
                fontMetricsInt.top = i9;
                fontMetricsInt.bottom = i8;
                fontMetricsInt.descent = i8;
            }
            i3 = bounds.right + this.e;
            i4 = this.f;
        }
        return i3 + i4;
    }
}
