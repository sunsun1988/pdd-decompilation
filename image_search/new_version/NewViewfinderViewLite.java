package com.xunmeng.pinduoduo.image_search.new_version;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NewViewfinderViewLite extends View implements com.xunmeng.pinduoduo.image_search.i.b {
    private float A;
    private float B;
    private float C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private final Paint j;
    private final Paint k;
    private Xfermode l;
    private Bitmap m;
    private Canvas n;
    private Rect o;
    private at p;
    private at q;
    private boolean r;
    private boolean s;
    private boolean t;
    private com.xunmeng.pinduoduo.image_search.j.p u;
    private ab v;
    private ba w;
    private com.xunmeng.pinduoduo.image_search.i.a x;
    private ScaleGestureDetector y;
    private float z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* renamed from: a  reason: collision with root package name */
        float f16508a;

        a() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan();
            if (NewViewfinderViewLite.this.p != null && this.f16508a != 0.0f) {
                NewViewfinderViewLite.this.p.k(currentSpan / this.f16508a, NewViewfinderViewLite.this.o);
                return false;
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            this.f16508a = scaleGestureDetector.getCurrentSpan();
            if (NewViewfinderViewLite.this.p != null) {
                NewViewfinderViewLite.this.p.l();
                return true;
            }
            return true;
        }
    }

    public NewViewfinderViewLite(Context context) {
        this(context, null);
    }

    public NewViewfinderViewLite(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void L(Canvas canvas, int i) {
        RectF e;
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 8) {
                        this.r = false;
                    }
                }
                at atVar = this.p;
                if (atVar != null && (e = atVar.e()) != null) {
                    this.t = false;
                    int i2 = this.G;
                    int i3 = this.F;
                    if (i2 + i3 < 102) {
                        this.G = i2 + i3;
                        this.t = true;
                    }
                    int width = canvas.getWidth();
                    int height = canvas.getHeight();
                    this.j.setColor(0);
                    this.j.setAlpha(this.G);
                    canvas.drawRect(0.0f, 0.0f, width, height, this.j);
                    this.j.setXfermode(this.l);
                    this.j.setColor(0);
                    canvas.drawRect(e, this.j);
                    this.j.setXfermode(null);
                    if (this.t && this.G + this.F >= 102) {
                        P();
                    }
                } else {
                    return;
                }
            }
            boolean z2 = this.s;
            this.s = false;
            at atVar2 = this.p;
            if (atVar2 != null) {
                if (!atVar2.j(20L, canvas, z2) && !this.s) {
                    z = false;
                }
                this.s = z;
            }
            if (this.r && z2 && !this.s) {
                P();
            }
        } else {
            at atVar3 = this.q;
            if (atVar3 != null) {
                this.r = this.u.b(20L, atVar3, canvas, this.j);
            } else {
                this.r = this.u.c(20L, canvas, this.j);
            }
        }
        if (this.s || this.r || this.t) {
            a();
        }
    }

    private boolean M(float f, float f2, float f3, float f4, int i) {
        float f5 = i;
        if (Math.abs(f - f3) < f5 && Math.abs(f2 - f4) < f5) {
            return true;
        }
        return false;
    }

    private void N(int i) {
        if (i != 2) {
            if (i == 4) {
                this.G = 0;
            }
        } else {
            this.s = true;
        }
        a();
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void f() {
        this.H = 1;
        a();
    }

    private void I(Context context) {
        Display display;
        float d;
        this.o = new Rect(0, 0, ScreenUtil.getDisplayWidth(context), ScreenUtil.getDisplayHeight(context));
        this.u = new com.xunmeng.pinduoduo.image_search.j.p(context, 16777215);
        this.y = new ScaleGestureDetector(context, new a());
        if (Build.VERSION.SDK_INT >= 17) {
            display = getDisplay();
        } else {
            display = null;
        }
        if (display == null) {
            d = 50.0f;
        } else {
            d = com.xunmeng.pinduoduo.aop_defensor.d.d(display);
        }
        this.F = 102 / ((int) (d * 0.3f));
    }

    private void K(Rect rect) {
        at atVar = this.p;
        if (atVar != null) {
            atVar.d(rect);
        }
        a();
    }

    private void O() {
        this.G = 102;
        this.s = true;
        a();
    }

    private void P() {
        int i = this.H << 1;
        this.H = i;
        N(i);
        com.xunmeng.pinduoduo.image_search.i.a aVar = this.x;
        if (aVar != null) {
            aVar.a(this.H);
        }
    }

    private RectF Q(RectF rectF) {
        RectF rectF2 = new RectF();
        float width = this.o.width();
        float height = this.o.height();
        rectF2.set((rectF.left - this.o.left) / width, (rectF.top - this.o.top) / height, (rectF.right - this.o.left) / width, (rectF.bottom - this.o.top) / height);
        return rectF2;
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void b(ImageSearchBox imageSearchBox, boolean z) {
        com.xunmeng.pinduoduo.image_search.i.a aVar;
        at atVar = this.p;
        if (atVar == null) {
            this.p = new at(this, this.o, imageSearchBox.getId(), imageSearchBox.getBox().getFrame());
            P();
        } else if (atVar.g() != imageSearchBox.getId()) {
            this.p.c(this.o, imageSearchBox.getId(), imageSearchBox.getBox().getFrame(), z);
            if (!z) {
                O();
                if (imageSearchBox.isGoodsType() && (aVar = this.x) != null) {
                    aVar.b(this.p.g(), this.p.f(), false);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public boolean g(MotionEvent motionEvent, int i) {
        if (this.p == null) {
            return false;
        }
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY() + i;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2 || motionEvent.getPointerId(motionEvent.getActionIndex()) != this.E || this.D == 1) {
                return false;
            }
        } else {
            int h = this.p.h(x, y);
            if (h == 1) {
                return false;
            }
            this.D = h;
            this.E = motionEvent.getPointerId(motionEvent.getActionIndex());
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public RectF getFinalFrame() {
        at atVar = this.p;
        if (atVar != null) {
            return atVar.f();
        }
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ab abVar;
        int i;
        boolean z = false;
        if (this.p == null) {
            return false;
        }
        if (motionEvent.getPointerCount() > 1 && this.y.onTouchEvent(motionEvent)) {
            this.E = -1;
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 6) {
                        return false;
                    }
                    this.E = -1;
                    return false;
                } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) != this.E || (i = this.D) == 1) {
                    return false;
                } else {
                    this.p.i(i, x - this.B, y - this.C, this.o);
                    this.B = x;
                    this.C = y;
                }
            } else {
                int i2 = this.D;
                if (i2 == 1) {
                    return false;
                }
                if (i2 == 32 && M(x, y, this.z, this.A, 1)) {
                    z = true;
                }
                int i3 = this.D;
                this.D = 1;
                if (!z) {
                    com.xunmeng.pinduoduo.image_search.i.a aVar = this.x;
                    if (aVar != null) {
                        aVar.c(Q(this.p.e()), i3);
                    }
                    if (com.xunmeng.pinduoduo.image_search.h.k.t() && (abVar = this.v) != null) {
                        abVar.m();
                    }
                } else {
                    return z;
                }
            }
            return true;
        }
        int h = this.p.h(x, y);
        if (h != 1) {
            this.D = h;
            this.E = motionEvent.getPointerId(motionEvent.getActionIndex());
            z = true;
        }
        this.B = x;
        this.z = x;
        this.C = y;
        this.A = y;
        return z;
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void setCaptureFocusBox(ImageSearchBox imageSearchBox) {
        if (imageSearchBox != null) {
            this.q = new at(this, this.o, imageSearchBox.getId(), imageSearchBox.getBox().getFrame());
            Rect rect = new Rect();
            this.q.f().round(rect);
            this.u.a(rect);
        }
    }

    public NewViewfinderViewLite(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new Paint();
        this.k = new Paint();
        this.l = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.r = true;
        this.s = false;
        this.t = false;
        this.D = 1;
        this.H = 0;
        I(context);
    }

    private void J(Rect rect) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073JF\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
        Bitmap bitmap = this.m;
        if (bitmap == null || bitmap.isRecycled()) {
            this.m = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_4444);
        }
        this.n = new Canvas(this.m);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073K7\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), Integer.valueOf(this.m.getByteCount()));
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void a() {
        at atVar;
        if (com.xunmeng.pinduoduo.image_search.h.k.t() && (atVar = this.p) != null) {
            ab abVar = this.v;
            if (abVar != null) {
                abVar.l(atVar.e());
            }
            ba baVar = this.w;
            if (baVar != null) {
                baVar.y(this.p.e());
            }
        }
        invalidate();
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public boolean c(Bitmap bitmap) {
        return com.xunmeng.pinduoduo.image_search.i.c.c(this, bitmap);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void e(int i, int i2, int i3, int i4) {
        if (com.xunmeng.pinduoduo.image_search.h.d.p()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073J6", "0");
            int i5 = i4 - i2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Jw\u0005\u0007%d", "0", Integer.valueOf(i5));
            if (i5 > 8000) {
                i4 = i2 + 8000;
            }
        }
        this.o.set(i, i2, i3, i4);
        K(this.o);
        if (this.q == null) {
            this.u.a(this.o);
        }
        if (this.o.width() > 0 && this.o.height() > 0) {
            J(this.o);
        }
    }

    public Bitmap getSnapshotBitmap() {
        return com.xunmeng.pinduoduo.image_search.i.c.d(this);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.n != null) {
            this.m.eraseColor(0);
            L(this.n, this.H);
            canvas.drawBitmap(this.m, 0.0f, 0.0f, this.k);
            return;
        }
        L(canvas, this.H);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void d(com.xunmeng.pinduoduo.image_search.i.a aVar) {
        this.x = aVar;
    }

    public void setPauseRendering(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void setPreviewImageListController(ba baVar) {
        this.w = baVar;
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void setSnapshotFilePath(String str) {
        com.xunmeng.pinduoduo.image_search.i.c.e(this, str);
    }

    @Override // com.xunmeng.pinduoduo.image_search.i.b
    public void setViewUpdateListener(ab abVar) {
        this.v = abVar;
    }
}
