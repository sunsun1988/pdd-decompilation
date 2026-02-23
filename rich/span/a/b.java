package com.xunmeng.pinduoduo.rich.span.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.rich.span.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.rich.span.e implements l {
    public static com.android.efix.a n;
    private boolean q;
    private int r;
    private int s;

    @Override // com.xunmeng.pinduoduo.rich.span.e, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6 = 0;
        if (com.android.efix.d.c(new Object[]{canvas, charSequence, new Integer(i), new Integer(i2), new Float(f), new Integer(i3), new Integer(i4), new Integer(i5), paint}, this, n, false, 11041).f1422a) {
            return;
        }
        int size = getSize(paint, charSequence, i, i2, paint.getFontMetricsInt());
        if (this.q) {
            i6 = this.r;
        }
        paint.setColor(i6);
        float ascent = paint.ascent();
        float descent = paint.descent();
        paint.setAntiAlias(true);
        float f2 = i4;
        canvas.drawRoundRect(new RectF(f, ascent + f2, size + f, f2 + descent), 0.0f, 0.0f, paint);
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    public b(TextView textView, j jVar) {
        super(textView, jVar);
        o(jVar.j);
        p(jVar.k);
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public void e(boolean z) {
        this.q = z;
    }

    public void o(int i) {
        this.r = i;
    }

    public void p(int i) {
        this.s = i;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public int f() {
        return this.s;
    }
}
