package com.xunmeng.pinduoduo.rich.emoji;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends ImageSpan {

    /* renamed from: a  reason: collision with root package name */
    protected int f19952a;
    protected int b;
    protected Paint.FontMetrics c;
    private WeakReference<Drawable> f;

    public void d(int i, int i2) {
        this.f19952a = i;
        this.b = i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Drawable e() {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.f;
        if (weakReference != null) {
            drawable = weakReference.get();
        } else {
            drawable = null;
        }
        if (drawable == null) {
            Drawable drawable2 = getDrawable();
            this.f = new WeakReference<>(drawable2);
            return drawable2;
        }
        return drawable;
    }

    public n(Drawable drawable, Paint.FontMetrics fontMetrics) {
        super(drawable);
        this.f19952a = 0;
        this.b = 0;
        this.c = fontMetrics;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable e = e();
        if (this.c == null) {
            this.c = paint.getFontMetrics();
        }
        float f2 = i4;
        float f3 = ((((this.c.ascent + f2) + this.c.descent) + f2) / 2.0f) - (e.getBounds().bottom / 2.0f);
        float f4 = f3 - ((f3 - (((((this.c.bottom + f2) + this.c.top) + f2) / 2.0f) - (e.getBounds().bottom / 2.0f))) / 2.0f);
        canvas.save();
        canvas.translate(f + this.f19952a, f4);
        e.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return e().getBounds().right + this.f19952a + this.b;
    }
}
