package com.xunmeng.pinduoduo.wallet.common.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h extends ImageSpan {
    public boolean enableScale;
    protected final int imageHeightInPx;
    protected final int imageWidthInPx;
    protected int mMarginLeft;
    protected int mMarginRight;
    protected int mOffsetY;
    public float scale;
    private final Paint.FontMetricsInt textPaintFontMetrics;
    public boolean tryVerticalCenter;

    private boolean hasExtraLineSpace(int i, int i2, Paint paint) {
        paint.getFontMetricsInt(this.textPaintFontMetrics);
        if (i2 - i != this.textPaintFontMetrics.descent - this.textPaintFontMetrics.ascent) {
            return true;
        }
        return false;
    }

    public h(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        super(context, i);
        this.textPaintFontMetrics = new Paint.FontMetricsInt();
        this.imageWidthInPx = i2;
        this.imageHeightInPx = i3;
        this.mMarginLeft = i4;
        this.mMarginRight = i5;
        this.mOffsetY = i6;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        if ((drawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075IX", "0");
            return;
        }
        canvas.save();
        if (!this.tryVerticalCenter) {
            if (hasExtraLineSpace(i3, i5, paint)) {
                i6 = this.textPaintFontMetrics.bottom - this.textPaintFontMetrics.top;
            } else {
                i6 = i5 - i3;
            }
            canvas.translate(f + this.mMarginLeft, ((i6 - drawable.getBounds().bottom) / 2) + i3 + this.mOffsetY);
        } else {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            canvas.translate(f + this.mMarginLeft, (i4 + ((fontMetrics.descent + fontMetrics.ascent) / 2.0f)) - (drawable.getBounds().height() / 2.0f));
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        int i;
        Drawable drawable = super.getDrawable();
        int i2 = this.imageWidthInPx;
        if (i2 > 0 && (i = this.imageHeightInPx) > 0) {
            drawable.setBounds(0, 0, i2, i);
        } else if (this.enableScale) {
            Rect bounds = drawable.getBounds();
            drawable.setBounds(0, 0, (int) (bounds.width() * this.scale), (int) (bounds.height() * this.scale));
        }
        return drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            i3 = this.mMarginLeft;
            i4 = this.mMarginRight;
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
            i3 = bounds.right + this.mMarginLeft;
            i4 = this.mMarginRight;
        }
        return i3 + i4;
    }
}
