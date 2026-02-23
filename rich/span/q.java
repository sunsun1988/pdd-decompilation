package com.xunmeng.pinduoduo.rich.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends f {
    protected boolean b;
    private final Drawable c;
    private final Drawable d;

    public void e(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gp\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.b), Boolean.valueOf(z));
        if (this.b != z) {
            this.b = z;
        }
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        if (this.b) {
            return this.d;
        }
        return this.c;
    }

    public q(Drawable drawable, Drawable drawable2) {
        super(drawable);
        this.c = drawable;
        this.d = drawable2;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.f, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }
}
