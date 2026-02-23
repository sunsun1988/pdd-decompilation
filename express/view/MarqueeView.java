package com.xunmeng.pinduoduo.express.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MarqueeView extends TextView {
    private static int b = ScreenUtil.dip2px(24.0f);
    private final float c;
    private float d;
    private boolean e;
    private Context f;
    private Paint g;
    private String h;
    private String i;
    private float j;
    private int k;
    private float l;
    private float m;
    private float n;
    private int o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a() {
        this.e = true;
        invalidate();
    }

    public void setTextSpeed(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.d = f;
        invalidate();
    }

    private void p(Context context) {
        this.f = context;
        if (TextUtils.isEmpty(this.h)) {
            this.h = com.pushsdk.a.d;
        }
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        this.g.setTextSize(25.0f);
    }

    private String q() {
        float f;
        Paint paint = this.g;
        if (paint != null) {
            f = h.b(paint, " ");
        } else {
            f = 0.0f;
        }
        if (f > 0.0f) {
            double d = b;
            Double.isNaN(d);
            double d2 = f;
            Double.isNaN(d2);
            int i = (int) ((d * 1.0d) / d2);
            if (i > 0 && i < 50) {
                return new String(new char[i]).replace((char) 0, ' ');
            }
        }
        return " ";
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        Paint paint = this.g;
        if (paint != null) {
            this.n = h.b(paint, this.h) + ScreenUtil.dip2px(24.0f);
        }
        this.l = getPaddingLeft();
        this.m = getPaddingTop() + Math.abs(this.g.ascent());
        this.o = r(i);
        setMeasuredDimension(this.o, s(i2));
    }

    public void setScroll(boolean z) {
        this.e = z;
        invalidate();
    }

    public void setText(String str) {
        this.h = str;
        if (TextUtils.isEmpty(str)) {
            this.h = com.pushsdk.a.d;
        }
        this.i = this.h + q() + this.h;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.k = i;
        Paint paint = this.g;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    public void setTextSingle(String str) {
        this.h = str;
        if (TextUtils.isEmpty(str)) {
            this.h = com.pushsdk.a.d;
        }
        this.i = this.h;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        this.j = f;
        Paint paint = this.g;
        if (paint != null) {
            if (f <= 0.0f) {
                f = 25.0f;
            }
            paint.setTextSize(f);
        }
        requestLayout();
        invalidate();
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 25.0f;
        this.d = 3.0f;
        this.e = true;
        p(context);
    }

    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 25.0f;
        this.d = 3.0f;
        this.e = true;
        p(context);
    }

    private int r(int i) {
        int i2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            Paint paint = this.g;
            if (paint != null) {
                i2 = ((int) h.b(paint, this.h)) + getPaddingLeft() + getPaddingRight();
            } else {
                i2 = 0;
            }
            if (mode == Integer.MIN_VALUE) {
                return Math.min(i2, size);
            }
            return i2;
        }
        return size;
    }

    private int s(int i) {
        int i2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            Paint paint = this.g;
            if (paint != null) {
                i2 = ((int) paint.getTextSize()) + getPaddingTop() + getPaddingBottom();
            } else {
                i2 = 0;
            }
            if (mode == Integer.MIN_VALUE) {
                return Math.min(i2, size);
            }
            return i2;
        }
        return size;
    }

    public TextPaint getTextPaint() {
        return getPaint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Paint.FontMetricsInt fontMetricsInt;
        super.onDraw(canvas);
        Paint paint = this.g;
        if (paint != null) {
            fontMetricsInt = paint.getFontMetricsInt();
        } else {
            fontMetricsInt = null;
        }
        if (fontMetricsInt != null) {
            canvas.drawText(this.i, this.l, (((getMeasuredHeight() - fontMetricsInt.bottom) + fontMetricsInt.top) / 2) - fontMetricsInt.top, this.g);
        }
        if (!this.e) {
            return;
        }
        float f = this.l - this.d;
        this.l = f;
        if (Math.abs(f) > this.n && this.l < 0.0f) {
            this.e = false;
            ThreadPool.getInstance().postDelayTaskWithView(this, ThreadBiz.Search, "MarqueeView#invalidate", new Runnable(this) { // from class: com.xunmeng.pinduoduo.express.view.b

                /* renamed from: a  reason: collision with root package name */
                private final MarqueeView f14820a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14820a.a();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14820a = this;
                }
            }, 2000L);
            this.l = 0.0f;
        }
        invalidate();
    }

    public float getTextSpeed() {
        return this.d;
    }
}
