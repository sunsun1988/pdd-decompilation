package com.xunmeng.pinduoduo.rich.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public int f19968a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public CharSequence i;
    public int j;
    public int k;
    public boolean l;
    private RectF n = new RectF();
    private final Paint o = new Paint();
    private final Paint p = new Paint();
    private int q;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private int A;
        private boolean B;
        private int C;
        private int D;
        private int E;
        private int q;
        private int r;
        private int s;
        private int t;
        private int u;
        private int v;
        private int w;
        private float x;
        private CharSequence y;
        private int z;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [com.xunmeng.pinduoduo.rich.span.i] */
        public i a() {
            com.xunmeng.pinduoduo.rich.span.a.f fVar;
            if (this.C == 0 && this.D == 0) {
                fVar = new i();
            } else {
                com.xunmeng.pinduoduo.rich.span.a.f fVar2 = new com.xunmeng.pinduoduo.rich.span.a.f();
                fVar2.o(this.C);
                fVar2.n(this.D);
                fVar2.p(this.E);
                fVar = fVar2;
            }
            fVar.f19968a = this.q;
            fVar.b = this.r;
            fVar.c = this.s;
            fVar.d = this.t;
            fVar.e = this.u;
            fVar.f = this.v;
            fVar.g = this.w;
            fVar.h = this.x;
            fVar.i = this.y;
            fVar.j = this.z;
            fVar.k = this.A;
            fVar.l = this.B;
            return fVar;
        }

        public a b(int i) {
            this.q = i;
            return this;
        }

        public a c(int i) {
            this.r = i;
            return this;
        }

        public a d(int i) {
            this.s = i;
            return this;
        }

        public a e(int i) {
            this.t = i;
            return this;
        }

        public a f(int i) {
            this.u = i;
            return this;
        }

        public a g(int i) {
            this.v = i;
            return this;
        }

        public a h(int i) {
            this.w = i;
            return this;
        }

        public a i(float f) {
            this.x = f;
            return this;
        }

        public a j(CharSequence charSequence) {
            this.y = charSequence;
            return this;
        }

        public a k(int i) {
            this.z = i;
            return this;
        }

        public a l(int i) {
            this.A = i;
            return this;
        }

        public a m(boolean z) {
            this.B = z;
            return this;
        }

        public a n(int i) {
            this.C = i;
            return this;
        }

        public a o(int i) {
            this.D = i;
            return this;
        }

        public a p(int i) {
            this.E = i;
            return this;
        }
    }

    public static a m() {
        return new a();
    }

    private void r() {
        Typeface typeface;
        Paint paint = this.o;
        if (paint != null) {
            paint.setColor(this.f19968a);
            this.o.setStyle(Paint.Style.FILL);
            this.o.setAntiAlias(true);
        }
        Paint paint2 = this.p;
        if (paint2 != null) {
            paint2.setColor(this.k);
            this.p.setTextSize(this.j);
            Paint paint3 = this.p;
            if (this.l) {
                typeface = Typeface.DEFAULT_BOLD;
            } else {
                typeface = Typeface.DEFAULT;
            }
            paint3.setTypeface(typeface);
            this.p.setAntiAlias(true);
        }
    }

    private float s(Paint paint) {
        if (paint != null && !TextUtils.isEmpty(this.i)) {
            float textSize = paint.getTextSize();
            paint.setTextSize(this.j);
            CharSequence charSequence = this.i;
            float measureText = paint.measureText(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence));
            paint.setTextSize(textSize);
            return measureText;
        }
        return 0.0f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        r();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        Paint.FontMetricsInt fontMetricsInt2 = this.p.getFontMetricsInt();
        float f2 = ((fontMetricsInt2.descent + fontMetricsInt2.ascent) / 2.0f) - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2.0f);
        Paint.FontMetrics fontMetrics = this.p.getFontMetrics();
        float f3 = i4;
        canvas.save();
        RectF rectF = new RectF(f, ((fontMetrics.top + f3) - this.c) - f2, this.q + f, ((fontMetrics.bottom + f3) + this.d) - f2);
        this.n = rectF;
        int i6 = this.b;
        canvas.drawRoundRect(rectF, i6, i6, this.o);
        if (this.h > 0.0f) {
            this.o.setColor(this.g);
            this.o.setStyle(Paint.Style.STROKE);
            this.o.setStrokeWidth(this.h);
            this.o.setAntiAlias(true);
            RectF rectF2 = this.n;
            int i7 = this.b;
            canvas.drawRoundRect(rectF2, i7, i7, this.o);
            this.o.setStyle(Paint.Style.FILL);
            this.o.setStrokeWidth(0.0f);
        }
        canvas.restore();
        float s = s(this.p);
        if (!TextUtils.isEmpty(this.i) && s > 0.0f) {
            canvas.save();
            canvas.drawText(this.i.toString(), f + this.e, (f3 - f2) - 1.5f, this.p);
            canvas.restore();
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        float textSize = paint.getTextSize();
        paint.setTextSize(this.j);
        Paint.FontMetricsInt fontMetricsInt3 = paint.getFontMetricsInt();
        float f = fontMetricsInt3.top - fontMetricsInt3.ascent;
        float f2 = fontMetricsInt3.bottom - fontMetricsInt3.descent;
        float f3 = ((fontMetricsInt3.descent + fontMetricsInt3.ascent) / 2.0f) - ((fontMetricsInt2.descent + fontMetricsInt2.ascent) / 2.0f);
        float f4 = fontMetricsInt3.descent - fontMetricsInt3.ascent;
        float f5 = (fontMetricsInt3.descent - f3) - (f4 / 2.0f);
        float max = Math.max(Math.max(0.0f, f4), (((fontMetricsInt3.bottom - fontMetricsInt3.top) + fontMetricsInt3.leading) + this.c) + this.d) / 2.0f;
        float f6 = f5 - max;
        float f7 = f5 + max;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = Math.round(f6);
            fontMetricsInt.top = Math.round(f6 + f);
            fontMetricsInt.descent = Math.round(f7);
            fontMetricsInt.bottom = Math.round(f7 + f2);
        }
        paint.setTextSize(textSize);
        int round = Math.round(this.e + s(this.p) + this.f);
        this.q = round;
        return round;
    }
}
