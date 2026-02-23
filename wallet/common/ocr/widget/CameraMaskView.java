package com.xunmeng.pinduoduo.wallet.common.ocr.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.View;
import com.bumptech.glide.request.a.e;
import com.bumptech.glide.request.target.h;
import com.pushsdk.a;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.ocr.b.b;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CameraMaskView extends View implements b {
    private Path A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final int F;
    private final int G;
    private int H;
    private Bitmap I;
    private Bitmap J;
    private Rect K;
    private ObjectAnimator L;
    private boolean M;
    private final int f;
    private final Context g;
    private final Paint h;
    private final Xfermode i;
    private final Xfermode j;
    private final Point k;
    private final RectF l;
    private final Rect m;
    private final RectF n;
    private final int o;
    private final int p;
    private int q;
    private final float r;
    private int s;
    private String t;
    private final int u;
    private final int v;
    private Path w;
    private Path x;
    private Path y;
    private Path z;

    public CameraMaskView(Context context, int i) {
        this(context, null, i);
    }

    private void Q() {
        this.M = true;
        ObjectAnimator objectAnimator = this.L;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.L = null;
        }
    }

    private void N() {
        int width = this.m.width();
        int i = this.B;
        int i2 = i - this.C;
        this.I = Bitmap.createBitmap(width, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.I);
        float f = width / 2;
        float f2 = i2;
        LinearGradient linearGradient = new LinearGradient(f, 0.0f, f, f2, this.D, this.E, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.FILL);
        float f3 = width;
        canvas.drawRect(0.0f, 0.0f, f3, f2, paint);
        int i3 = this.B;
        paint.setShader(new LinearGradient(f, i3, 0.0f, i3, this.F, this.G, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, f2, f, this.B, paint);
        int i4 = this.B;
        paint.setShader(new LinearGradient(f, i4, f3, i4, this.F, this.G, Shader.TileMode.CLAMP));
        canvas.drawRect(f, f2, f3, this.B, paint);
        this.H = this.m.top - this.C;
    }

    private void O() {
        if (this.f != 1) {
            return;
        }
        if (this.K == null) {
            this.K = new Rect();
        }
        int width = (this.m.width() * 110) / 328;
        int i = (width * ConversationInfo.CONVERSATION_SUB_TYPE_MALL) / 110;
        this.K.top = this.m.top + ((this.m.height() * 38) / 204);
        this.K.left = this.m.left + ((this.m.width() * 193) / 328);
        Rect rect = this.K;
        rect.right = rect.left + width;
        Rect rect2 = this.K;
        rect2.bottom = rect2.top + i;
        DynamicImageRegistry.buildGlide(this.g, DynamicImageRegistry.DynamicImage.OCR_SCAN_ID_ICON).asBitmap().fitCenter().into(new h<Bitmap>(width, i) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.widget.CameraMaskView.1
            @Override // com.bumptech.glide.request.target.Target
            /* renamed from: b */
            public void onResourceReady(Bitmap bitmap, e<? super Bitmap> eVar) {
                CameraMaskView.this.J = bitmap;
            }
        });
    }

    private void P() {
        if (this.M) {
            return;
        }
        if (this.L == null) {
            this.L = ObjectAnimator.ofInt(this, "sweepViewPos", this.m.top - this.B, this.m.bottom - this.B);
        }
        this.L.setRepeatCount(-1);
        this.L.setRepeatMode(1);
        this.L.setDuration(4000L);
        this.L.start();
    }

    protected void c(int i, int i2) {
        int max;
        if (this.k.x == i && this.k.y == i2) {
            return;
        }
        Logger.logI(a.d, "\u0005\u00075HH\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        this.k.x = i;
        this.k.y = i2;
        this.s = this.k.x / 2;
        int i3 = (int) (this.k.x * 0.8746667f);
        int i4 = (i3 * 204) / 328;
        int i5 = 50;
        if (i3 == 0) {
            max = 50;
        } else {
            max = Math.max(i3, 50);
        }
        if (i4 != 0) {
            i5 = Math.max(i4, 50);
        }
        int i6 = (this.k.x - max) / 2;
        int i7 = (this.k.y - i5) / 2;
        int i8 = max + i6;
        int i9 = i5 + i7;
        this.l.set(i6, i7, i8, i9);
        this.m.set(i6, i7, i8, i9);
        Path path = new Path();
        this.A = path;
        RectF rectF = this.l;
        int i10 = this.p;
        path.addRoundRect(rectF, i10, i10, Path.Direction.CW);
        d();
        N();
        O();
    }

    protected void d() {
        float f = this.l.left + this.r;
        float f2 = this.l.top + this.r;
        Path path = new Path();
        path.moveTo(f, this.q + f2);
        path.lineTo(f, this.p + f2);
        int i = this.p;
        path.arcTo(new RectF(f, f2, (i * 2) + f, (i * 2) + f2), 180.0f, 90.0f);
        path.lineTo(f + this.q, f2);
        this.w = path;
        float f3 = this.l.left + this.r;
        float f4 = this.l.bottom - this.r;
        Path path2 = new Path();
        path2.moveTo(this.q + f3, f4);
        path2.lineTo(this.p + f3, f4);
        int i2 = this.p;
        path2.arcTo(new RectF(f3, f4 - (i2 * 2), (i2 * 2) + f3, f4), 90.0f, 90.0f);
        path2.lineTo(f3, f4 - this.q);
        this.x = path2;
        float f5 = this.l.right - this.r;
        float f6 = this.l.top + this.r;
        Path path3 = new Path();
        path3.moveTo(f5 - this.q, f6);
        path3.lineTo(f5 - this.p, f6);
        int i3 = this.p;
        path3.arcTo(new RectF(f5 - (i3 * 2), f6, f5, (i3 * 2) + f6), -90.0f, 90.0f);
        path3.lineTo(f5, f6 + this.q);
        this.y = path3;
        float f7 = this.l.right - this.r;
        float f8 = this.l.bottom - this.r;
        Path path4 = new Path();
        path4.moveTo(f7 - this.q, f8);
        path4.lineTo(f7 - this.p, f8);
        int i4 = this.p;
        path4.arcTo(new RectF(f7 - (i4 * 2), f8 - (i4 * 2), f7, f8), 90.0f, -90.0f);
        path4.lineTo(f7, f8 - this.q);
        this.z = path4;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect;
        canvas.drawColor(Integer.MIN_VALUE);
        this.h.setColor(-1);
        this.h.setStyle(Paint.Style.FILL);
        this.h.setTextAlign(Paint.Align.CENTER);
        this.h.setTextSize(this.u);
        this.h.setXfermode(this.i);
        canvas.drawText(this.t, this.s, this.l.top - this.v, this.h);
        this.h.setStyle(Paint.Style.FILL);
        this.h.setXfermode(this.j);
        RectF rectF = this.l;
        int i = this.p;
        canvas.drawRoundRect(rectF, i, i, this.h);
        this.h.setXfermode(this.i);
        canvas.save();
        canvas.clipPath(this.A);
        canvas.drawBitmap(this.I, this.l.left, this.H, this.h);
        canvas.restore();
        Bitmap bitmap = this.J;
        if (bitmap != null && (rect = this.K) != null) {
            canvas.drawBitmap(bitmap, rect.left, this.K.top, this.h);
        }
        this.h.setColor(-1);
        this.h.setStyle(Paint.Style.STROKE);
        this.h.setStrokeWidth(this.o);
        canvas.drawPath(this.w, this.h);
        canvas.drawPath(this.x, this.h);
        canvas.drawPath(this.y, this.h);
        canvas.drawPath(this.z, this.h);
    }

    public void setSweepViewPos(int i) {
        this.H = i;
        invalidate();
    }

    public void setText(int i) {
        this.t = ImString.getStringForAop(this.g.getResources(), i);
    }

    public CameraMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.h = new Paint(1);
        this.k = new Point();
        this.l = new RectF();
        this.m = new Rect();
        this.n = new RectF();
        this.t = a.d;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.M = false;
        this.f = i;
        this.g = context;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801ac);
        this.o = dimensionPixelSize;
        this.p = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801b0);
        b();
        this.r = dimensionPixelSize / 2.0f;
        this.u = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801d3);
        this.v = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801ad);
        this.i = new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER);
        this.j = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.B = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801ae);
        this.C = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801af);
        this.D = getResources().getColor(R.color.pdd_res_0x7f0603c2);
        this.E = getResources().getColor(R.color.pdd_res_0x7f0603bf);
        this.F = getResources().getColor(R.color.pdd_res_0x7f0603c1);
        this.G = getResources().getColor(R.color.pdd_res_0x7f0603c0);
        if (AbTest.instance().isFlowControl("ab_wallet_ocr_camera_view_init_default_5970", false)) {
            c(ScreenUtil.getDisplayWidth(getContext()), ScreenUtil.getDisplayHeight(getContext()));
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.b
    public boolean a(Rect rect) {
        return getGlobalVisibleRect(rect);
    }

    protected void b() {
        this.q = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801ab);
        this.n.left = 0.0f;
        this.n.top = 0.0f;
        this.n.bottom = this.q;
        this.n.right = this.q;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = false;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0 && i2 != 0) {
            c(i, i2);
        }
        P();
    }

    public void setText(String str) {
        this.t = str;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.b
    public Rect getDetectArea() {
        return this.m;
    }
}
