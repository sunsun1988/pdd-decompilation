package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends ShapeDrawable {
    private final Paint b;
    private final Paint c;
    private final String d;
    private final int e;
    private final RectShape f;
    private final int g;
    private final int h;
    private final int i;
    private final float j;
    private final int k;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements b, c, d {

        /* renamed from: a  reason: collision with root package name */
        public String f7032a;
        public int b;
        public int c;
        public int d;
        public int e;
        public Typeface f;
        public RectShape g;
        public int h;
        public int i;
        public boolean j;
        public boolean k;
        public float l;

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.d
        public b r() {
            this.g = new RectShape();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.b
        public f s(String str, int i) {
            this.b = i;
            this.f7032a = str;
            return new f(this);
        }

        private a() {
            this.f7032a = com.pushsdk.a.d;
            this.b = -7829368;
            this.h = -1;
            this.c = 0;
            this.d = -1;
            this.e = -1;
            this.g = new RectShape();
            this.f = Typeface.create("sans-serif-light", 0);
            this.i = -1;
            this.j = false;
            this.k = false;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.c
        public c m(int i) {
            this.h = i;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.c
        public c n(Typeface typeface) {
            this.f = typeface;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.c
        public c o(int i) {
            this.i = i;
            return this;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.d
        public c p() {
            return this;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.f.c
        public d q() {
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        f s(String str, int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface c {
        c m(int i);

        c n(Typeface typeface);

        c o(int i);

        d q();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface d {
        c p();

        b r();
    }

    private f(a aVar) {
        super(aVar.g);
        String str;
        this.f = aVar.g;
        this.g = aVar.e;
        this.h = aVar.d;
        this.j = aVar.l;
        if (aVar.k) {
            str = aVar.f7032a.toUpperCase();
        } else {
            str = aVar.f7032a;
        }
        this.d = str;
        int i = aVar.b;
        this.e = i;
        this.i = aVar.i;
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(aVar.h);
        paint.setAntiAlias(true);
        paint.setFakeBoldText(aVar.j);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(aVar.f);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStrokeWidth(aVar.c);
        int i2 = aVar.c;
        this.k = i2;
        Paint paint2 = new Paint();
        this.c = paint2;
        paint2.setColor(l(i));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(i2);
        getPaint().setColor(i);
    }

    public static d a() {
        return new a();
    }

    private void m(Canvas canvas) {
        RectF rectF = new RectF(getBounds());
        int i = this.k;
        rectF.inset(i / 2, i / 2);
        RectShape rectShape = this.f;
        if (rectShape instanceof OvalShape) {
            canvas.drawOval(rectF, this.c);
        } else if (rectShape instanceof RoundRectShape) {
            float f = this.j;
            canvas.drawRoundRect(rectF, f, f, this.c);
        } else {
            canvas.drawRect(rectF, this.c);
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    private int l(int i) {
        return Color.rgb((int) (Color.red(i) * 0.9f), (int) (Color.green(i) * 0.9f), (int) (Color.blue(i) * 0.9f));
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        if (this.k > 0) {
            m(canvas);
        }
        int save = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int i = this.h;
        if (i < 0) {
            i = bounds.width();
        }
        int i2 = this.g;
        if (i2 < 0) {
            i2 = bounds.height();
        }
        int i3 = this.i;
        if (i3 < 0) {
            i3 = Math.min(i, i2) / 2;
        }
        this.b.setTextSize(i3);
        canvas.drawText(this.d, i / 2, (i2 / 2) - ((this.b.descent() + this.b.ascent()) / 2.0f), this.b);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.g;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.h;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }
}
