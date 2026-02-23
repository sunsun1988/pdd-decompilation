package com.xunmeng.pinduoduo.lego.v8.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import com.xunmeng.pinduoduo.lego.v8.parser.z;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    int f16968a;
    int b;
    int c;
    int d;
    String e;
    int f;
    int g;
    int h;
    int i;
    int j;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f16969a;
        int b;
        int c;
        int d;
        String e;
        int f;
        int g;
        int h;
        int i;
        int j;

        public e u() {
            return new e(this);
        }

        public a k(int i) {
            this.f16969a = i;
            return this;
        }

        public a l(int i) {
            this.b = i;
            return this;
        }

        public a m(int i) {
            this.c = i;
            return this;
        }

        public a n(int i) {
            this.d = i;
            return this;
        }

        public a o(String str) {
            this.e = str;
            return this;
        }

        public a p(int i) {
            this.f = i;
            return this;
        }

        public a q(int i) {
            this.g = i;
            return this;
        }

        public a r(int i) {
            this.h = i;
            return this;
        }

        public a s(int i) {
            this.i = i;
            return this;
        }

        public a t(int i) {
            this.j = i;
            return this;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        canvas.save();
        int i6 = this.f;
        if (i6 != 0) {
            canvas.translate(0.0f, i6);
        }
        int color = paint.getColor();
        int i7 = this.d;
        if (i7 > 0) {
            paint.setTextSize(i7);
        }
        paint.setColor(this.f16968a);
        float f2 = i4;
        RectF rectF = new RectF(f, paint.ascent() + f2, ((int) paint.measureText(charSequence, i, i2)) + f + this.g + this.h, paint.descent() + f2);
        int i8 = this.b;
        canvas.drawRoundRect(rectF, i8, i8, paint);
        int i9 = this.c;
        if (i9 != 0) {
            paint.setColor(i9);
        } else {
            paint.setColor(color);
        }
        if (!TextUtils.isEmpty(this.e)) {
            if (this.e.contains("bold")) {
                paint.setFakeBoldText(true);
            }
            if (this.e.contains("italic")) {
                paint.setTextSkewX(-0.25f);
            }
            if (this.e.contains("strike")) {
                paint.setStrikeThruText(true);
            }
            if (this.e.contains("underline")) {
                paint.setUnderlineText(true);
            }
        }
        if ((this.i & 1) != 0) {
            paint.setUnderlineText(true);
        }
        if ((this.i & 2) != 0) {
            paint.setStrikeThruText(true);
        }
        if (z.a(this.j)) {
            paint.setFakeBoldText(true);
        }
        canvas.translate(this.g, 0.0f);
        canvas.drawText(charSequence, i, i2, f, f2, paint);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3 = this.d;
        if (i3 > 0) {
            paint.setTextSize(i3);
        }
        return ((int) paint.measureText(charSequence, i, i2)) + this.g + this.h;
    }

    private e(a aVar) {
        this.f16968a = aVar.f16969a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
    }
}
