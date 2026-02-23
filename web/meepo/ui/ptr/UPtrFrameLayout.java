package com.xunmeng.pinduoduo.web.meepo.ui.ptr;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class UPtrFrameLayout extends ViewGroup {
    private static int s = 1;
    private View A;
    private g B;
    private com.xunmeng.pinduoduo.web.meepo.ui.ptr.b C;
    private b D;
    private int E;
    private int F;
    private boolean G;
    private int H;
    private boolean I;
    private MotionEvent J;
    private h K;
    private int L;
    private long M;
    private com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a N;
    private boolean O;
    private boolean P;
    private Runnable Q;
    private e R;

    /* renamed from: a  reason: collision with root package name */
    protected final String f26049a;
    protected View b;
    private byte r;
    private int t;
    private int u;
    private int v;
    private int w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f26052a = false;
        private int f;
        private Scroller g;
        private int h;
        private int i;

        private void k() {
            this.f26052a = false;
            this.f = 0;
            UPtrFrameLayout.this.removeCallbacks(this);
        }

        public b() {
            this.g = new Scroller(UPtrFrameLayout.this.getContext());
        }

        public void d() {
            if (this.f26052a) {
                if (!this.g.isFinished()) {
                    this.g.forceFinished(true);
                }
                UPtrFrameLayout.this.e();
                k();
            }
        }

        public void e(int i, int i2) {
            if (UPtrFrameLayout.this.N.J(i)) {
                return;
            }
            int s = UPtrFrameLayout.this.N.s();
            this.h = s;
            this.i = i;
            int i3 = i - s;
            UPtrFrameLayout.this.removeCallbacks(this);
            this.f = 0;
            if (!this.g.isFinished()) {
                this.g.forceFinished(true);
            }
            this.g.startScroll(0, 0, 0, i3, i2);
            UPtrFrameLayout.this.post(this);
            this.f26052a = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (this.g.computeScrollOffset() && !this.g.isFinished()) {
                z = false;
            } else {
                z = true;
            }
            int currY = this.g.getCurrY();
            int i = currY - this.f;
            if (!z) {
                this.f = currY;
                UPtrFrameLayout.this.aa(i);
                UPtrFrameLayout.this.post(this);
                return;
            }
            j();
        }

        private void j() {
            k();
            UPtrFrameLayout.this.f();
        }

        public void c() {
            k();
            if (!this.g.isFinished()) {
                this.g.forceFinished(true);
            }
        }
    }

    public UPtrFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ak() {
        this.r = (byte) 4;
        if (this.D.f26052a && i()) {
            return;
        }
        al(false);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (U()) {
            com.xunmeng.pinduoduo.web.meepo.ui.ptr.b.a.a(this.f26049a, "onMeasure frame: width: %s, height: %s, padding: %s %s %s %s", Integer.valueOf(getMeasuredHeight()), Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getPaddingLeft()), Integer.valueOf(getPaddingRight()), Integer.valueOf(getPaddingTop()), Integer.valueOf(getPaddingBottom()));
        }
        View view = this.A;
        if (view != null) {
            measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A.getLayoutParams();
            int measuredHeight = this.A.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            this.F = measuredHeight;
            this.N.v(measuredHeight);
        }
        View view2 = this.b;
        if (view2 != null) {
            S(view2, i, i2);
            if (U()) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
                com.xunmeng.pinduoduo.web.meepo.ui.ptr.b.a.a(this.f26049a, "onMeasure content, width: %s, height: %s, margin: %s %s %s %s", Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getMeasuredHeight()), Integer.valueOf(marginLayoutParams2.leftMargin), Integer.valueOf(marginLayoutParams2.topMargin), Integer.valueOf(marginLayoutParams2.rightMargin), Integer.valueOf(marginLayoutParams2.bottomMargin));
                com.xunmeng.pinduoduo.web.meepo.ui.ptr.b.a.a(this.f26049a, "onMeasure, currentPos: %s, lastPos: %s, top: %s", Integer.valueOf(this.N.s()), Integer.valueOf(this.N.r()), Integer.valueOf(this.b.getTop()));
            }
        }
    }

    private void T() {
        int s2 = this.N.s();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        View view = this.A;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i = marginLayoutParams.leftMargin + paddingLeft;
            int i2 = -(((this.F - paddingTop) - marginLayoutParams.topMargin) - s2);
            int measuredWidth = this.A.getMeasuredWidth() + i;
            int measuredHeight = this.A.getMeasuredHeight() + i2;
            this.A.layout(i, i2, measuredWidth, measuredHeight);
            if (U()) {
                com.xunmeng.pinduoduo.web.meepo.ui.ptr.b.a.a(this.f26049a, "onLayout header: %s %s %s %s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight));
            }
        }
        if (this.b != null) {
            if (k()) {
                s2 = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
            int i3 = paddingLeft + marginLayoutParams2.leftMargin;
            int i4 = paddingTop + marginLayoutParams2.topMargin + s2;
            int measuredWidth2 = this.b.getMeasuredWidth() + i3;
            int measuredHeight2 = this.b.getMeasuredHeight() + i4;
            if (U()) {
                com.xunmeng.pinduoduo.web.meepo.ui.ptr.b.a.a(this.f26049a, "onLayout content: %s %s %s %s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(measuredWidth2), Integer.valueOf(measuredHeight2));
            }
            this.b.layout(i3, i4, measuredWidth2, measuredHeight2);
        }
    }

    private boolean V(boolean z, boolean z2, float f) {
        com.xunmeng.pinduoduo.web.meepo.ui.ptr.b bVar = this.C;
        if (bVar != null && (bVar instanceof com.xunmeng.pinduoduo.web.meepo.ui.ptr.a)) {
            boolean m = ((com.xunmeng.pinduoduo.web.meepo.ui.ptr.a) bVar).m(this, this.b);
            boolean n = ((com.xunmeng.pinduoduo.web.meepo.ui.ptr.a) this.C).n(this, this.b);
            boolean y = this.N.y();
            boolean z3 = this.N.z();
            if (((z && y) || z2) && m) {
                W(f);
                return true;
            } else if (((z2 && z3) || z) && n) {
                W(f);
                return true;
            }
        }
        return false;
    }

    private void W(float f) {
        int s2 = this.N.s() + ((int) f);
        this.N.t(s2);
        this.b.offsetTopAndBottom(s2 - this.N.r());
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aa(float f) {
        if (!this.z && f < 0.0f && this.N.E()) {
            return;
        }
        int s2 = this.N.s() + ((int) f);
        if (!this.z && this.N.K(s2)) {
            s2 = 0;
        }
        this.N.t(s2);
        ab(s2 - this.N.r());
    }

    private void ab(int i) {
        if (i == 0) {
            return;
        }
        boolean d = this.N.d();
        if (d && !this.O && this.N.D()) {
            this.O = true;
            ao();
        }
        if ((this.N.A() && this.r == 1) || (this.N.h() && this.r == 4 && j())) {
            this.r = (byte) 2;
            this.B.d(this);
        }
        if (this.N.B()) {
            aj();
            if (d && this.O) {
                this.O = false;
                ap();
            }
        }
        if (this.r == 2) {
            if (d && !i() && this.y && this.N.F()) {
                ah();
            }
            if (an() && this.N.G()) {
                ah();
            }
        }
        this.A.offsetTopAndBottom(i);
        if (!k()) {
            this.b.offsetTopAndBottom(i);
        }
        invalidate();
        if (this.B.a()) {
            this.B.g(this, d, this.r, this.N);
        }
        d(d, this.r, this.N);
    }

    private void ad() {
        if (!this.N.d()) {
            this.D.e(0, this.w);
        }
    }

    private boolean ah() {
        if (this.r != 2) {
            return false;
        }
        if ((this.N.H() && i()) || this.N.C()) {
            this.r = (byte) 3;
            ai();
        }
        return false;
    }

    private boolean aj() {
        byte b2 = this.r;
        if ((b2 == 4 || b2 == 2) && this.N.E()) {
            if (this.B.a()) {
                this.B.c(this);
            }
            this.r = (byte) 1;
            am();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void al(boolean z) {
        h hVar;
        if (this.N.y() && !z && (hVar = this.K) != null) {
            hVar.b();
            return;
        }
        if (this.B.a()) {
            this.B.f(this);
        }
        this.N.g();
        af();
        aj();
    }

    private void am() {
        this.H &= -4;
    }

    private boolean an() {
        if ((this.H & 3) == 2) {
            return true;
        }
        return false;
    }

    private void ao() {
        MotionEvent motionEvent = this.J;
        if (motionEvent == null) {
            return;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        c(obtain);
    }

    private void ap() {
        int i;
        MotionEvent motionEvent = this.J;
        int min = Math.min(motionEvent.getPointerCount(), 3);
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[min];
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[min];
        int i2 = 0;
        while (i2 < min) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            motionEvent.getPointerProperties(i2, pointerProperties);
            pointerPropertiesArr[i2] = pointerProperties;
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            motionEvent.getPointerCoords(i2, pointerCoords);
            pointerCoordsArr[i2] = pointerCoords;
            if (i2 == 1) {
                i = 261;
            } else if (i2 == 2) {
                i = 517;
            } else {
                i = 0;
            }
            int i3 = i2 + 1;
            c(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i, i3, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags()));
            i2 = i3;
            pointerCoordsArr = pointerCoordsArr;
            pointerPropertiesArr = pointerPropertiesArr;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null && (layoutParams instanceof a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002b, code lost:
        if (r0 != 3) goto L19;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.web.meepo.ui.ptr.UPtrFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    protected void e() {
        if (this.N.y() && i()) {
            ac(true);
        }
    }

    protected void f() {
        if (this.N.y() && i()) {
            ac(true);
        }
    }

    public boolean g() {
        if (this.r == 3) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public float getDurationToClose() {
        return this.v;
    }

    public long getDurationToCloseHeader() {
        return this.w;
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        return this.N.I();
    }

    public int getOffsetToRefresh() {
        return this.N.l();
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.N.k();
    }

    public float getResistance() {
        return this.N.e();
    }

    public final void h() {
        h hVar = this.K;
        if (hVar != null) {
            hVar.d();
        }
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() - this.M));
        if (currentTimeMillis <= 0) {
            ak();
        } else {
            postDelayed(this.Q, currentTimeMillis);
        }
    }

    public boolean i() {
        if ((this.H & 3) > 0) {
            return true;
        }
        return false;
    }

    public boolean j() {
        if ((this.H & 4) > 0) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if ((this.H & 8) > 0) {
            return true;
        }
        return false;
    }

    public void m(f fVar) {
        g.b(this.B, fVar);
    }

    public void setEnableBounce(boolean z) {
        int i;
        if (z && g()) {
            ak();
        }
        View view = this.A;
        if (view != null) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            l.T(view, i);
        }
        this.z = z;
    }

    public void setEnabledNextPtrAtOnce(boolean z) {
        if (z) {
            this.H |= 4;
        } else {
            this.H &= -5;
        }
    }

    public void setHeaderView(View view) {
        View view2 = this.A;
        if (view2 != null && view != null && view2 != view) {
            removeView(view2);
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new a(-1, -2));
        }
        this.A = view;
        addView(view);
    }

    public void setOffsetToKeepHeaderWhileLoading(int i) {
        this.N.c = i;
    }

    public void setOffsetToRefresh(int i) {
        this.N.m(i);
    }

    public void setPinContent(boolean z) {
        if (z) {
            this.H |= 8;
        } else {
            this.H &= -9;
        }
    }

    public void setPtrIndicator(com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a aVar) {
        com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a aVar2 = this.N;
        if (aVar2 != null && aVar2 != aVar) {
            aVar.x(aVar2);
        }
        this.N = aVar;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        this.N.j(f);
    }

    public void setRefreshCompleteHook(h hVar) {
        this.K = hVar;
        hVar.f26054a = new Runnable() { // from class: com.xunmeng.pinduoduo.web.meepo.ui.ptr.UPtrFrameLayout.2
            @Override // java.lang.Runnable
            public void run() {
                UPtrFrameLayout.this.al(true);
            }
        };
    }

    public void setResistance(float f) {
        this.N.b = f;
    }

    public UPtrFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = (byte) 1;
        StringBuilder sb = new StringBuilder();
        sb.append("ptr-frame-");
        int i2 = s + 1;
        s = i2;
        sb.append(i2);
        this.f26049a = sb.toString();
        this.t = 0;
        this.u = 0;
        this.v = CommandConfig.VIDEO_DUMP;
        this.w = 1000;
        this.x = true;
        this.y = false;
        this.z = false;
        this.B = g.h();
        this.G = false;
        this.H = 0;
        this.I = false;
        this.L = 500;
        this.M = 0L;
        this.O = false;
        this.Q = new Runnable() { // from class: com.xunmeng.pinduoduo.web.meepo.ui.ptr.UPtrFrameLayout.1
            @Override // java.lang.Runnable
            public void run() {
                UPtrFrameLayout.this.ak();
            }
        };
        this.N = new com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dq, 0, 0);
        if (obtainStyledAttributes != null) {
            this.t = obtainStyledAttributes.getResourceId(3, this.t);
            this.u = obtainStyledAttributes.getResourceId(0, this.u);
            com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a aVar = this.N;
            aVar.b = obtainStyledAttributes.getFloat(7, aVar.e());
            this.v = obtainStyledAttributes.getInt(1, this.v);
            this.w = obtainStyledAttributes.getInt(2, this.w);
            this.N.j(obtainStyledAttributes.getFloat(6, this.N.k()));
            this.x = obtainStyledAttributes.getBoolean(4, this.x);
            this.y = obtainStyledAttributes.getBoolean(5, this.y);
            obtainStyledAttributes.recycle();
        }
        this.D = new b();
        this.E = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
    }

    private void S(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    private void ac(boolean z) {
        ah();
        byte b2 = this.r;
        if (b2 == 3) {
            if (this.x) {
                if (this.N.H() && !z) {
                    this.D.e(this.N.I(), this.v);
                    return;
                }
                return;
            }
            ae();
        } else if (b2 == 4) {
            al(false);
        } else {
            ag();
        }
    }

    private void ai() {
        this.M = System.currentTimeMillis();
        if (this.B.a()) {
            this.B.e(this);
        }
        com.xunmeng.pinduoduo.web.meepo.ui.ptr.b bVar = this.C;
        if (bVar != null) {
            bVar.o();
        }
    }

    public boolean c(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.D;
        if (bVar != null) {
            bVar.c();
        }
        Runnable runnable = this.Q;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        int childCount = getChildCount();
        if (childCount <= 2) {
            if (childCount == 2) {
                int i = this.t;
                if (i != 0 && this.A == null) {
                    this.A = findViewById(i);
                }
                int i2 = this.u;
                if (i2 != 0 && this.b == null) {
                    this.b = findViewById(i2);
                }
                if (this.b == null || this.A == null) {
                    View childAt = getChildAt(0);
                    View childAt2 = getChildAt(1);
                    if (childAt instanceof f) {
                        this.A = childAt;
                        this.b = childAt2;
                    } else if (childAt2 instanceof f) {
                        this.A = childAt2;
                        this.b = childAt;
                    } else {
                        View view = this.b;
                        if (view == null && this.A == null) {
                            this.A = childAt;
                            this.b = childAt2;
                        } else {
                            View view2 = this.A;
                            if (view2 == null) {
                                if (view == childAt) {
                                    childAt = childAt2;
                                }
                                this.A = childAt;
                            } else {
                                if (view2 == childAt) {
                                    childAt = childAt2;
                                }
                                this.b = childAt;
                            }
                        }
                    }
                }
            } else if (childCount == 1) {
                this.b = getChildAt(0);
            } else {
                TextView textView = new TextView(getContext());
                textView.setClickable(true);
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                l.O(textView, "The content view in UPtrFrameLayout is empty. Do you forget to specify its id in xml layout file?");
                this.b = textView;
                addView(textView);
            }
            View view3 = this.A;
            if (view3 != null) {
                view3.bringToFront();
            }
            super.onFinishInflate();
            return;
        }
        throw new IllegalStateException("UPtrFrameLayout can only contains 2 children");
    }

    protected void d(boolean z, byte b2, com.xunmeng.pinduoduo.web.meepo.ui.ptr.a.a aVar) {
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a extends ViewGroup.MarginLayoutParams {
        public a(int i, int i2) {
            super(i, i2);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    private boolean U() {
        return false;
    }

    private void ae() {
        ad();
    }

    private void af() {
        ad();
    }

    private void ag() {
        ad();
    }

    public View getContentView() {
        return this.b;
    }

    public int getHeaderHeight() {
        return this.F;
    }

    public View getHeaderView() {
        return this.A;
    }

    public e getUPtrHeaderView() {
        return this.R;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        T();
    }

    public void l(boolean z) {
        this.G = z;
    }

    public void setDurationToClose(int i) {
        this.v = i;
    }

    public void setDurationToCloseHeader(int i) {
        this.w = i;
    }

    @Deprecated
    public void setInterceptEventWhileWorking(boolean z) {
    }

    public void setKeepHeaderWhenRefresh(boolean z) {
        this.x = z;
    }

    public void setLoadingMinTime(int i) {
        this.L = i;
    }

    public void setPtrHandler(com.xunmeng.pinduoduo.web.meepo.ui.ptr.b bVar) {
        this.C = bVar;
    }

    public void setPullToRefresh(boolean z) {
        this.y = z;
    }

    public void setUPtrHeaderView(e eVar) {
        this.R = eVar;
    }
}
