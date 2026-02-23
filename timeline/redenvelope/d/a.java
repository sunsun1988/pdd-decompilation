package com.xunmeng.pinduoduo.timeline.redenvelope.d;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends Drawable {
    private final C0914a b;
    private Path c;
    private Paint d;
    private Path e;
    private Paint f;
    private Paint g;
    private Path h;
    private RectF i;
    private final DrawFilter j;
    private final PorterDuffXfermode k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.redenvelope.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0914a {

        /* renamed from: a  reason: collision with root package name */
        public int f24473a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public boolean h;

        public void i(View view) {
            a aVar = new a(this);
            if (Build.VERSION.SDK_INT >= 16) {
                view.setBackground(aVar);
            } else {
                view.setBackgroundDrawable(aVar);
            }
            view.setLayerType(1, null);
        }

        private C0914a() {
            this.f24473a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = false;
            this.h = false;
        }

        public C0914a j(int i) {
            this.f24473a = i;
            return this;
        }

        public C0914a k(int i) {
            this.b = i;
            return this;
        }

        public C0914a l(int i) {
            this.c = i;
            return this;
        }

        public C0914a m(int i) {
            this.d = i;
            return this;
        }

        public C0914a n(boolean z) {
            this.g = z;
            return this;
        }

        public C0914a o(boolean z) {
            this.h = z;
            return this;
        }

        public C0914a p(int i) {
            this.e = i;
            return this;
        }

        public C0914a q(int i) {
            this.f = i;
            return this;
        }
    }

    public static C0914a a() {
        return new C0914a();
    }

    private void l(C0914a c0914a) {
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        this.d.setDither(true);
        this.d.setColor(c0914a.b);
        Paint paint2 = new Paint();
        this.f = paint2;
        paint2.setAntiAlias(true);
        this.f.setDither(true);
        this.f.setColor(c0914a.c);
        this.f.setStrokeWidth(c0914a.d);
        this.f.setStyle(Paint.Style.STROKE);
        if (c0914a.f > 0) {
            BlurMaskFilter blurMaskFilter = new BlurMaskFilter(c0914a.f / 2.0f, BlurMaskFilter.Blur.NORMAL);
            Paint paint3 = new Paint();
            this.g = paint3;
            paint3.setAntiAlias(true);
            this.g.setDither(true);
            this.g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
            this.g.setStyle(Paint.Style.STROKE);
            this.g.setMaskFilter(blurMaskFilter);
            this.g.setColor(c0914a.e);
            this.g.setStrokeWidth(c0914a.f);
        }
    }

    private void m() {
        Path path = this.c;
        if (path == null) {
            this.c = new Path();
        } else {
            path.reset();
        }
        Path path2 = this.e;
        if (path2 == null) {
            this.e = new Path();
        } else {
            path2.reset();
        }
        Path path3 = this.h;
        if (path3 == null) {
            this.h = new Path();
        } else {
            path3.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path;
        canvas.setDrawFilter(this.j);
        Path path2 = this.c;
        if (path2 != null) {
            canvas.drawPath(path2, this.d);
        }
        if (this.e != null) {
            if (this.b.g) {
                this.d.setXfermode(this.k);
                canvas.drawPath(this.e, this.d);
                this.d.setXfermode(null);
            } else {
                canvas.drawPath(this.e, this.d);
                if (this.b.d > 0) {
                    canvas.drawPath(this.e, this.f);
                }
            }
        }
        if (this.b.f > 0 && (path = this.h) != null) {
            canvas.drawPath(path, this.g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    private a(C0914a c0914a) {
        this.i = new RectF();
        this.j = new PaintFlagsDrawFilter(0, 3);
        this.k = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.b = c0914a;
        l(c0914a);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        float f;
        float f2;
        float f3;
        float f4;
        m();
        this.i.set(rect);
        if (this.b.g) {
            if (this.b.h) {
                this.i.top += this.b.f;
                f3 = this.i.top + (this.b.f24473a * 2);
                f4 = this.i.top;
            } else {
                this.i.bottom -= this.b.f;
                f3 = this.i.bottom - (this.b.f24473a * 2);
                f4 = this.i.bottom;
            }
            this.c.addRect(this.i, Path.Direction.CW);
            this.e.moveTo(this.i.left, f4);
            this.e.quadTo((this.i.left + this.i.right) / 2.0f, f3, this.i.right, f4);
            this.h.set(this.e);
        } else {
            double d = this.b.d;
            Double.isNaN(d);
            int ceil = (int) Math.ceil(d / 2.0d);
            if (this.b.h) {
                RectF rectF = this.i;
                rectF.top = rectF.top + ceil + this.b.f;
                f = this.i.top + this.b.f24473a;
                f2 = this.i.top - this.b.f24473a;
                this.c.addRect(this.i.left, f, this.i.right, this.i.bottom, Path.Direction.CW);
            } else {
                RectF rectF2 = this.i;
                rectF2.bottom = (rectF2.bottom - ceil) - this.b.f;
                f = this.i.bottom - this.b.f24473a;
                f2 = this.i.bottom + this.b.f24473a;
                this.c.addRect(this.i.left, this.i.top, this.i.right, f, Path.Direction.CW);
            }
            this.e.moveTo(this.i.left, f);
            this.e.quadTo((this.i.left + this.i.right) / 2.0f, f2, this.i.right, f);
            Path path = this.e;
            if (!this.b.h) {
                ceil = -ceil;
            }
            path.offset(0.0f, ceil, this.h);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }
}
