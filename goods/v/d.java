package com.xunmeng.pinduoduo.goods.v;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends ReplacementSpan {
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private View.OnTouchListener k;

    private View.OnTouchListener l() {
        if (this.k == null) {
            this.k = new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.goods.v.d.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1 || action == 3) {
                            d.this.c(false);
                        }
                    } else {
                        d.this.c(true);
                    }
                    return false;
                }
            };
        }
        return this.k;
    }

    public void a(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    public void b(View view) {
        if (view != null) {
            view.setOnTouchListener(l());
        }
    }

    public void c(boolean z) {
        if (z) {
            this.h = this.j;
        } else {
            this.h = this.i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        paint.setStrokeWidth(this.f);
        paint.setColor(this.h);
        int i6 = ((i5 - i3) - this.g) / 2;
        int i7 = i3 + i6;
        int i8 = i5 - i6;
        int i9 = this.d;
        canvas.drawLine(f + i9, i7, f + i9, i8, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return this.d + this.e + this.f;
    }

    public d(int i, int i2, int i3, int i4, int i5) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i5;
        this.j = i5;
    }

    public d(int i, int i2, int i3, int i4, int i5, int i6) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i5;
        this.j = i6;
    }
}
