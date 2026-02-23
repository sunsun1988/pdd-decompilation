package com.xunmeng.pinduoduo.favbase.n;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import android.text.style.ImageSpan;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends ImageSpan {
    protected final int e;
    protected final int f;
    protected int g;
    protected int h;
    public boolean i;
    public float j;

    protected boolean k(Drawable drawable) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        if ((drawable instanceof LevelListDrawable) && (drawable.getCurrent() instanceof BitmapDrawable)) {
            bitmapDrawable = (BitmapDrawable) drawable.getCurrent();
        } else if (drawable instanceof BitmapDrawable) {
            bitmapDrawable = (BitmapDrawable) drawable;
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null || bitmap.isRecycled()) {
            return false;
        }
        return true;
    }

    public f(Context context, int i, int i2, int i3, int i4, int i5) {
        super(context, i);
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        if (drawable == null || !k(drawable)) {
            return;
        }
        canvas.save();
        canvas.translate(f + this.g, (((i5 - i3) - drawable.getBounds().bottom) / 2) + i3);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        int i;
        Drawable drawable = super.getDrawable();
        int i2 = this.e;
        if (i2 > 0 && (i = this.f) > 0) {
            drawable.setBounds(0, 0, i2, i);
        } else if (this.i) {
            Rect bounds = drawable.getBounds();
            drawable.setBounds(0, 0, (int) (bounds.width() * this.j), (int) (bounds.height() * this.j));
        }
        return drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            i3 = this.g;
            i4 = this.h;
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
            i3 = bounds.right + this.g;
            i4 = this.h;
        }
        return i3 + i4;
    }
}
