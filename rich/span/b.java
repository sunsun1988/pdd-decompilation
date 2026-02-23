package com.xunmeng.pinduoduo.rich.span;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public TextView f19960a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public float j;
    public int k;
    public int l;
    public int m;
    public CharSequence n;
    public int o;
    public int p;
    public boolean q;
    public int r;
    private BitmapDrawable u;
    private final RectF v;
    private final Paint w;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private int A;
        private int B;
        private float C;
        private float D;
        private int E;
        private int F;
        private int G;
        private int H;
        private int I;
        private String J;
        private CharSequence K;
        private int L;
        private int M;
        private boolean N;
        private int O;
        private TextView P;
        private int v;
        private int w;
        private int x;
        private int y;
        private int z;

        public b a() {
            if (TextUtils.isEmpty(this.J)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074FT", "0");
                return null;
            }
            TextView textView = this.P;
            b bVar = new b(textView, this.J, this.E, this.F, new com.xunmeng.pinduoduo.glide.d(textView.getContext(), this.H, this.G, this.I));
            bVar.f19960a = this.P;
            bVar.b = this.v;
            bVar.c = this.w;
            bVar.d = this.x;
            bVar.e = this.y;
            bVar.f = this.z;
            bVar.g = this.A;
            bVar.h = this.B;
            bVar.i = this.C;
            bVar.j = this.D;
            bVar.k = this.E;
            bVar.l = this.F;
            bVar.m = Math.max(this.G - 1, 0);
            bVar.n = this.K;
            bVar.o = this.L;
            bVar.p = this.M;
            bVar.q = this.N;
            bVar.r = this.O;
            this.P = null;
            return bVar;
        }

        public a(TextView textView) {
            this.P = textView;
        }

        public a b(int i) {
            this.v = i;
            return this;
        }

        public a c(int i) {
            this.w = i;
            return this;
        }

        public a d(int i) {
            this.x = i;
            return this;
        }

        public a e(int i) {
            this.y = i;
            return this;
        }

        public a f(int i) {
            this.z = i;
            return this;
        }

        public a g(int i) {
            this.A = i;
            return this;
        }

        public a h(int i) {
            this.B = i;
            return this;
        }

        public a i(float f) {
            this.C = f;
            return this;
        }

        public a j(float f) {
            this.D = f;
            return this;
        }

        public a k(int i) {
            this.E = i;
            return this;
        }

        public a l(int i) {
            this.F = i;
            return this;
        }

        public a m(int i) {
            this.G = i;
            return this;
        }

        public a n(int i) {
            this.H = i;
            return this;
        }

        public a o(int i) {
            this.I = i;
            return this;
        }

        public a p(String str) {
            this.J = str;
            return this;
        }

        public a q(CharSequence charSequence) {
            this.K = charSequence;
            return this;
        }

        public a r(int i) {
            this.L = i;
            return this;
        }

        public a s(int i) {
            this.M = i;
            return this;
        }

        public a t(boolean z) {
            this.N = z;
            return this;
        }

        public a u(int i) {
            this.O = i;
            return this;
        }
    }

    public static a s(TextView textView) {
        return new a(textView);
    }

    private float x(Paint paint) {
        if (!TextUtils.isEmpty(this.n)) {
            float textSize = paint.getTextSize();
            paint.setTextSize(this.o);
            CharSequence charSequence = this.n;
            float measureText = paint.measureText(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence));
            paint.setTextSize(textSize);
            return measureText;
        }
        return 0.0f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        Typeface typeface;
        BitmapDrawable bitmapDrawable = this.u;
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        float textSize = paint.getTextSize();
        paint.setTextSize(this.o);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        float f3 = ((fontMetricsInt2.descent + fontMetricsInt2.ascent) / 2.0f) - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2.0f);
        float f4 = f + this.b;
        float f5 = (((((fontMetricsInt2.bottom + i4) + fontMetricsInt2.top) + i4) / 2.0f) - ((bitmapDrawable.getBounds().top + bitmapDrawable.getBounds().bottom) / 2.0f)) - f3;
        int i6 = fontMetricsInt2.descent;
        int i7 = fontMetricsInt2.ascent;
        float f6 = this.k + f4 + this.r;
        float f7 = i4 - f3;
        float x = x(paint);
        int i8 = this.f;
        float f8 = this.i;
        float f9 = f + i8 + (f8 / 2.0f);
        float f10 = (this.b + this.k) - i8;
        if (x > 0.0f) {
            f2 = this.r + x;
        } else {
            f2 = 0.0f;
        }
        float f11 = ((f10 + f2) - this.g) - f8;
        if (com.xunmeng.pinduoduo.rich.d.b.d()) {
            f11 += this.c;
        }
        float f12 = this.j;
        float f13 = this.i;
        float f14 = ((((((fontMetricsInt2.bottom + i4) + fontMetricsInt2.top) + i4) / 2.0f) - (f12 / 2.0f)) + (f13 / 2.0f)) - f3;
        float f15 = (f12 - (this.m * 2)) - f13;
        canvas.save();
        this.v.set(f9, f14, f9 + f11, f14 + f15);
        this.w.setColor(this.d);
        RectF rectF = this.v;
        int i9 = this.e;
        canvas.drawRoundRect(rectF, i9, i9, this.w);
        if (this.i > 0.0f) {
            this.w.setColor(this.h);
            this.w.setStyle(Paint.Style.STROKE);
            this.w.setStrokeWidth(this.i);
            this.w.setAntiAlias(true);
            RectF rectF2 = this.v;
            int i10 = this.e;
            canvas.drawRoundRect(rectF2, i10, i10, this.w);
            this.w.setStyle(Paint.Style.FILL);
            this.w.setStrokeWidth(0.0f);
        }
        PLog.logI("AvatarNameBackgroundSpan", "Draw background:  rect: " + this.v + " bgTransX: " + f9 + " bgTransY: " + f14 + " bgWidth: " + f11 + " bgHeight" + f15, "0");
        canvas.restore();
        canvas.save();
        canvas.translate(f4, f5);
        bitmapDrawable.draw(canvas);
        PLog.logI("AvatarNameBackgroundSpan", "Draw avatar:  rect: " + bitmapDrawable.getBounds() + " avatarTransX: " + f4 + " avatarTransY: " + f5, "0");
        canvas.restore();
        if (!TextUtils.isEmpty(this.n) && x > 0.0f) {
            canvas.save();
            paint.setColor(this.p);
            if (this.q) {
                typeface = Typeface.DEFAULT_BOLD;
            } else {
                typeface = Typeface.DEFAULT;
            }
            paint.setTypeface(typeface);
            CharSequence charSequence2 = this.n;
            canvas.drawText(charSequence2, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence2), f6, f7, paint);
            PLog.logI("AvatarNameBackgroundSpan", "Draw text:  text: " + ((Object) this.n) + " textWidth: " + x + " textAvatarGap: " + this.r + " textX: " + f6 + " textY: " + f7, "0");
            canvas.restore();
        }
        paint.setTextSize(textSize);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float x;
        Rect bounds = this.u.getBounds();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        float textSize = paint.getTextSize();
        paint.setTextSize(this.o);
        Paint.FontMetricsInt fontMetricsInt3 = paint.getFontMetricsInt();
        float f = fontMetricsInt3.top - fontMetricsInt3.ascent;
        float f2 = fontMetricsInt3.bottom - fontMetricsInt3.descent;
        int height = bounds.height();
        float f3 = ((fontMetricsInt3.descent + fontMetricsInt3.ascent) / 2.0f) - ((fontMetricsInt2.descent + fontMetricsInt2.ascent) / 2.0f);
        float f4 = fontMetricsInt3.descent - fontMetricsInt3.ascent;
        float f5 = (fontMetricsInt3.descent - f3) - (f4 / 2.0f);
        float max = Math.max(Math.max(height, f4), this.j) / 2.0f;
        float f6 = f5 - max;
        float f7 = f5 + max;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = Math.round(f6);
            fontMetricsInt.top = Math.round(f6 + f);
            fontMetricsInt.descent = Math.round(f7);
            fontMetricsInt.bottom = Math.round(f7 + f2);
        }
        if (TextUtils.isEmpty(this.n)) {
            x = this.k;
        } else {
            x = this.k + this.r + x(paint);
        }
        paint.setTextSize(textSize);
        return (int) (x + this.b + this.c);
    }

    public void t(Bitmap bitmap, View view) {
        BitmapDrawable bitmapDrawable = this.u;
        if (bitmapDrawable != null && bitmapDrawable.getBitmap() != null) {
            this.u.getBitmap().recycle();
        }
        this.u = new BitmapDrawable(view.getResources(), bitmap);
        PLog.logI("AvatarNameBackgroundSpan", "createDrawable width is " + this.u.getIntrinsicWidth() + ", height is " + this.u.getIntrinsicHeight(), "0");
        BitmapDrawable bitmapDrawable2 = this.u;
        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), this.u.getIntrinsicHeight());
    }

    private b(final TextView textView, String str, int i, int i2, Transformation<Bitmap> transformation) {
        this.v = new RectF();
        this.w = new Paint();
        PLog.logI("AvatarNameBackgroundSpan", "width is " + i + ", height is " + i2, "0");
        t(Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888), textView);
        GlideUtils.Builder with = GlideUtils.with(textView.getContext());
        with.asBitmap();
        if (transformation != null) {
            with.transform(transformation, new CenterCrop(textView.getContext()));
        } else {
            with.transform(new CenterCrop(textView.getContext()));
        }
        with.load(str).diskCacheStrategy(DiskCacheStrategy.SOURCE).override(i, i2).into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.rich.span.b.1
            @Override // com.bumptech.glide.request.target.Target
            /* renamed from: c */
            public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e eVar) {
                b.this.t(bitmap, textView);
                TextView textView2 = textView;
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, textView2.getText());
            }
        });
    }
}
