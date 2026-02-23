package com.xunmeng.pinduoduo.rich.span.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.xunmeng.pinduoduo.rich.span.l;
import com.xunmeng.pinduoduo.rich.span.q;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends q implements l {
    private int g;
    private int h;

    @Override // com.xunmeng.pinduoduo.rich.span.q, com.xunmeng.pinduoduo.rich.span.f, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        int size = getSize(paint, charSequence, i, i2, paint.getFontMetricsInt());
        if (this.b) {
            i6 = this.g;
        } else {
            i6 = 0;
        }
        paint.setColor(i6);
        float ascent = paint.ascent();
        float descent = paint.descent();
        paint.setAntiAlias(true);
        float f2 = i4;
        canvas.drawRoundRect(new RectF(f, ascent + f2, size + f, f2 + descent), 0.0f, 0.0f, paint);
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    public void c(int i) {
        this.g = i;
    }

    public void d(int i) {
        this.h = i;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.q, com.xunmeng.pinduoduo.rich.span.l
    public void e(boolean z) {
        super.e(z);
    }

    public c(Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public int f() {
        return this.h;
    }
}
