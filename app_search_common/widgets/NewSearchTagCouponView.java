package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Message;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.android.efix.d;
import com.android.efix.e;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_search_common.g.g;
import com.xunmeng.pinduoduo.app_search_common.g.m;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewSearchTagCouponView extends View {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7846a;
    private static final int n = ScreenUtil.dip2px(20.0f);
    private int A;
    private final int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private float I;
    private final float J;
    private String o;
    private long p;
    private String q;
    private final TextPaint r;
    private RectF s;
    private Path t;
    private Bitmap u;
    private final PddHandler v;
    private a w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    private void K(boolean z) {
        String str;
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7846a, false, 4100).f1422a) {
            return;
        }
        if (z) {
            str = "https://promotion.pddpic.com/promo/pic_search/smaller/lightning_bg.png.slim.png";
        } else {
            str = "https://promotion.pddpic.com/promo/pic_search/lightning_bg.png.slim.png";
        }
        GlideUtils.with(getContext()).diskCacheStrategy(DiskCacheStrategy.RESULT).load(str).decodeDesiredSize(this.F, this.G).fitCenter().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7848a;

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                Bitmap c;
                e c2 = d.c(new Object[]{obj, obj2, target, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f7848a, false, 4082);
                if (c2.f1422a) {
                    return ((Boolean) c2.b).booleanValue();
                }
                if ((obj instanceof com.bumptech.glide.load.resource.a.b) && (c = ((com.bumptech.glide.load.resource.a.b) obj).c()) != null) {
                    NewSearchTagCouponView.this.u = c.copy(c.getConfig(), true);
                    if (NewSearchTagCouponView.this.G != NewSearchTagCouponView.this.u.getHeight()) {
                        NewSearchTagCouponView newSearchTagCouponView = NewSearchTagCouponView.this;
                        newSearchTagCouponView.H = newSearchTagCouponView.u.getHeight();
                        NewSearchTagCouponView.this.M();
                    }
                    NewSearchTagCouponView.this.invalidate();
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                return false;
            }
        }).preload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (d.c(new Object[0], this, f7846a, false, 4101).f1422a) {
            return;
        }
        long c = p.c(TimeStamp.getRealLocalTime());
        long j = this.p;
        if (j != -1 && c < j) {
            this.q = m.f(j - c);
        } else {
            this.q = m.f(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        int i;
        int i2;
        int i3 = 0;
        if (!d.c(new Object[0], this, f7846a, false, 4104).f1422a && this.s != null && (i = this.H) > 0 && (i2 = this.A) > i) {
            if (i > 0 && i2 > i) {
                i3 = i2 - i;
            }
            int min = Math.min(i3, 1);
            this.s.top = (g.d - min) + (this.B / 2.0f);
            this.s.bottom = (this.A - (this.B / 2.0f)) - min;
        }
    }

    private void N(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7846a, false, 4108).f1422a) {
            return;
        }
        this.v.removeMessages(1);
        if (z) {
            this.v.sendEmptyMessageDelayed("NewSearchTagCouponView#updateTime", 1, 16L);
        }
    }

    private void O(Canvas canvas) {
        if (d.c(new Object[]{canvas}, this, f7846a, false, 4111).f1422a) {
            return;
        }
        this.r.setStyle(Paint.Style.FILL);
        RectF rectF = this.s;
        if (rectF != null) {
            canvas.drawRect(rectF.left, this.s.top, this.I - g.e, this.s.bottom, this.r);
        }
        Path path = this.t;
        if (path != null) {
            canvas.drawPath(path, this.r);
        }
    }

    private void P(Canvas canvas, Paint.Style style, float f) {
        if (d.c(new Object[]{canvas, style, new Float(f)}, this, f7846a, false, 4112).f1422a) {
            return;
        }
        this.r.setStyle(style);
        this.r.setColor(-2085340);
        this.r.setStrokeWidth(f);
        RectF rectF = this.s;
        if (rectF != null) {
            canvas.drawRoundRect(rectF, g.d, g.d, this.r);
        }
    }

    private void Q(Canvas canvas, String str, Paint.Align align, float f, int i) {
        if (!d.c(new Object[]{canvas, str, align, new Float(f), new Integer(i)}, this, f7846a, false, 4113).f1422a && str != null && this.s != null) {
            this.r.setStyle(Paint.Style.FILL);
            this.r.setColor(i);
            this.r.setTextAlign(align);
            canvas.drawText(str, f, this.s.centerY() + this.J, this.r);
        }
    }

    public void b(boolean z) {
        int i;
        int i2;
        int i3;
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7846a, false, 4103).f1422a) {
            return;
        }
        this.z = z;
        if (z) {
            i = n;
        } else {
            i = g.P;
        }
        this.A = i;
        if (z) {
            i2 = g.K;
        } else {
            i2 = g.M;
        }
        if (z) {
            i3 = g.o;
        } else {
            i3 = g.P;
        }
        if (i2 != this.F) {
            this.F = i2;
        }
        if (i3 != this.G) {
            this.G = i3;
        }
        K(z);
    }

    public void c(int i, String str, long j, a aVar) {
        boolean z;
        int i2;
        int i3;
        if (d.c(new Object[]{new Integer(i), str, new Long(j), aVar}, this, f7846a, false, 4105).f1422a) {
            return;
        }
        if (str != null && !str.isEmpty()) {
            this.D = i;
            this.o = str;
            this.p = j;
            this.w = aVar;
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            float measureText = this.r.measureText(str);
            L();
            float measureText2 = this.r.measureText(this.q);
            this.C = g.f;
            int i4 = g.b;
            float f = this.F + i4 + measureText + g.b + g.H + g.b + measureText2 + this.C;
            if (f <= paddingLeft && this.p <= p.c(TimeStamp.getRealLocalTime()) + 86400000) {
                z = true;
            } else {
                z = false;
            }
            this.y = z;
            int i5 = this.H;
            if (i5 > 0 && (i3 = this.A) > i5) {
                i2 = i3 - i5;
            } else {
                i2 = 0;
            }
            int min = Math.min(i2, 1);
            float f2 = (g.d - min) + (this.B / 2.0f);
            if (this.y) {
                int paddingLeft2 = getPaddingLeft() + this.F + i4;
                int i6 = this.C;
                float f3 = (paddingLeft2 - i6) - (this.B / 2.0f);
                this.I = i6 + f3 + measureText + g.b + g.e;
                this.E = Math.min((int) Math.ceil(f), paddingLeft);
                int i7 = this.B;
                this.s = new RectF(f3, f2, (getPaddingLeft() + this.E) - (i7 / 2.0f), (this.A - (i7 / 2.0f)) - min);
                Path path = new Path();
                this.t = path;
                path.moveTo((this.I - g.e) - 1.0f, f2);
                this.t.lineTo(this.I + g.e, f2);
                this.t.lineTo((this.I - g.e) - 1.0f, this.s.bottom);
                this.t.close();
            } else {
                this.C = g.g;
                int paddingLeft3 = getPaddingLeft();
                int i8 = this.F;
                int i9 = this.C;
                this.E = Math.min((int) Math.ceil(i8 + i4 + measureText + i9), paddingLeft);
                int i10 = this.B;
                this.s = new RectF(((paddingLeft3 + i8) + i4) - i9, f2, (getPaddingLeft() + this.E) - (i10 / 2.0f), (this.A - (i10 / 2.0f)) - min);
            }
            N(true);
            setVisibility(0);
            invalidate();
            return;
        }
        setVisibility(8);
    }

    public void d() {
        if (d.c(new Object[0], this, f7846a, false, 4114).f1422a) {
            return;
        }
        this.v.removeMessages(1);
        setVisibility(8);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        if (d.c(new Object[0], this, f7846a, false, 4106).f1422a) {
            return;
        }
        super.onAttachedToWindow();
        N(true);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (d.c(new Object[0], this, f7846a, false, 4107).f1422a) {
            return;
        }
        super.onDetachedFromWindow();
        N(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        if (d.c(new Object[]{canvas}, this, f7846a, false, 4110).f1422a) {
            return;
        }
        super.onDraw(canvas);
        if (this.y) {
            P(canvas, Paint.Style.STROKE, this.B);
            O(canvas);
            if (this.s != null) {
                Q(canvas, this.o, Paint.Align.RIGHT, (this.I - g.e) - g.b, -1);
                Q(canvas, this.q, Paint.Align.LEFT, this.I + g.e + g.b, -2085340);
            }
        } else {
            P(canvas, Paint.Style.FILL_AND_STROKE, this.B);
            if (this.s != null) {
                Q(canvas, this.o, Paint.Align.LEFT, this.s.left + this.C, -1);
            }
        }
        Bitmap bitmap = this.u;
        if (bitmap != null && !bitmap.isRecycled() && this.s != null) {
            Bitmap bitmap2 = this.u;
            float paddingLeft = getPaddingLeft();
            if (this.z) {
                f = g.d;
            } else {
                f = 0.0f;
            }
            canvas.drawBitmap(bitmap2, paddingLeft, f, this.r);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        if (d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f7846a, false, 4109).f1422a) {
            return;
        }
        super.onMeasure(i, i2);
        if (this.x) {
            i3 = this.D;
        } else {
            i3 = this.E;
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
    }

    public void setUseMaxWidth(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7846a, false, 4102).f1422a) {
            return;
        }
        this.x = z;
        invalidate();
    }

    public NewSearchTagCouponView(Context context) {
        super(context);
        this.p = -1L;
        setBackgroundColor(-1);
        this.B = ScreenUtil.dip2px(0.5f);
        this.A = n;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        textPaint.setTextSize(g.K);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.MONOSPACE);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        this.J = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
        this.v = HandlerBuilder.generateMain(ThreadBiz.PddUI).handlerOverride(new PddHandler.HandlerOverride() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7847a;

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride
            public void handleMessageOverride(PddHandler.HandlerOverride.IHandler iHandler, Message message) {
                if (d.c(new Object[]{iHandler, message}, this, f7847a, false, 4081).f1422a) {
                    return;
                }
                super.handleMessageOverride(iHandler, message);
                if (message.what == 1) {
                    if (p.c(TimeStamp.getRealLocalTime()) < NewSearchTagCouponView.this.p) {
                        NewSearchTagCouponView.this.L();
                        NewSearchTagCouponView.this.invalidate();
                        NewSearchTagCouponView.this.v.sendEmptyMessageDelayed("NewSearchTagCouponView#updateTime", 1, 16L);
                    } else if (NewSearchTagCouponView.this.w != null) {
                        NewSearchTagCouponView.this.setVisibility(8);
                        NewSearchTagCouponView.this.w.a();
                    }
                }
            }
        }).build();
    }

    public NewSearchTagCouponView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = -1L;
        setBackgroundColor(-1);
        this.B = ScreenUtil.dip2px(0.5f);
        this.A = n;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        textPaint.setTextSize(g.K);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.MONOSPACE);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        this.J = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
        this.v = HandlerBuilder.generateMain(ThreadBiz.PddUI).handlerOverride(new PddHandler.HandlerOverride() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7847a;

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride
            public void handleMessageOverride(PddHandler.HandlerOverride.IHandler iHandler, Message message) {
                if (d.c(new Object[]{iHandler, message}, this, f7847a, false, 4081).f1422a) {
                    return;
                }
                super.handleMessageOverride(iHandler, message);
                if (message.what == 1) {
                    if (p.c(TimeStamp.getRealLocalTime()) < NewSearchTagCouponView.this.p) {
                        NewSearchTagCouponView.this.L();
                        NewSearchTagCouponView.this.invalidate();
                        NewSearchTagCouponView.this.v.sendEmptyMessageDelayed("NewSearchTagCouponView#updateTime", 1, 16L);
                    } else if (NewSearchTagCouponView.this.w != null) {
                        NewSearchTagCouponView.this.setVisibility(8);
                        NewSearchTagCouponView.this.w.a();
                    }
                }
            }
        }).build();
    }

    public NewSearchTagCouponView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = -1L;
        setBackgroundColor(-1);
        this.B = ScreenUtil.dip2px(0.5f);
        this.A = n;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        textPaint.setTextSize(g.K);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.MONOSPACE);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        this.J = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
        this.v = HandlerBuilder.generateMain(ThreadBiz.PddUI).handlerOverride(new PddHandler.HandlerOverride() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7847a;

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride
            public void handleMessageOverride(PddHandler.HandlerOverride.IHandler iHandler, Message message) {
                if (d.c(new Object[]{iHandler, message}, this, f7847a, false, 4081).f1422a) {
                    return;
                }
                super.handleMessageOverride(iHandler, message);
                if (message.what == 1) {
                    if (p.c(TimeStamp.getRealLocalTime()) < NewSearchTagCouponView.this.p) {
                        NewSearchTagCouponView.this.L();
                        NewSearchTagCouponView.this.invalidate();
                        NewSearchTagCouponView.this.v.sendEmptyMessageDelayed("NewSearchTagCouponView#updateTime", 1, 16L);
                    } else if (NewSearchTagCouponView.this.w != null) {
                        NewSearchTagCouponView.this.setVisibility(8);
                        NewSearchTagCouponView.this.w.a();
                    }
                }
            }
        }).build();
    }
}
