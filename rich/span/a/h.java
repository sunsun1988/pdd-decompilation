package com.xunmeng.pinduoduo.rich.span.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.xunmeng.pinduoduo.rich.span.l;
import com.xunmeng.pinduoduo.widget.o;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends o implements l {
    private boolean d;
    private int g;
    private int h;

    @Override // com.xunmeng.pinduoduo.widget.o, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        int size = getSize(paint, charSequence, i, i2, paint.getFontMetricsInt());
        if (this.d) {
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

    public h(int i) {
        super(i);
    }

    public void a(int i) {
        this.g = i;
    }

    public void b(int i) {
        this.h = i;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public void e(boolean z) {
        this.d = z;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public int f() {
        return this.h;
    }
}
