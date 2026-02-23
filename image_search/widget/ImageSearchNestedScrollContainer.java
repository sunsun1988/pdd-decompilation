package com.xunmeng.pinduoduo.image_search.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.view.n;
import android.support.v4.view.p;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchNestedScrollContainer extends LinearLayout implements n, com.xunmeng.pinduoduo.widget.nested.b.b {
    private static final Interpolator L = d.f16613a;
    private float A;
    private Rect B;
    private boolean C;
    private Rect D;
    private int E;
    private int F;
    private boolean G;
    private boolean H;
    private boolean I;
    private com.xunmeng.pinduoduo.app_search_common.d.b J;
    private a K;
    private final int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private VelocityTracker q;
    private OverScroller r;
    private OverScroller s;
    private boolean t;
    private int u;
    private boolean v;
    private p w;
    private View x;
    private boolean y;
    private boolean z;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void v(boolean z, boolean z2, boolean z3);
    }

    public ImageSearchNestedScrollContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void P() {
        this.p = false;
        Q();
    }

    private boolean S(int i) {
        if (i == 0) {
            return false;
        }
        if (!getNestedChild().c()) {
            return true;
        }
        if (getScrollY() < 0 || getScrollY() >= this.u) {
            return i < 0 && getScrollY() >= this.u && (R() || U());
        }
        return true;
    }

    private boolean M() {
        if (this.l + this.o >= this.u) {
            return N();
        }
        return true;
    }

    private boolean N() {
        if (this.G) {
            if (this.l + this.o <= this.u + this.F && !O()) {
                return true;
            }
            return false;
        } else if (this.l + this.o <= this.u + this.F) {
            return true;
        } else {
            return false;
        }
    }

    private boolean O() {
        return this.B.contains(this.E, (this.u + this.F) - (this.l + this.o));
    }

    private void Q() {
        VelocityTracker velocityTracker = this.q;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.q = null;
    }

    private boolean T(int i) {
        if (!this.C && i < 0 && getScrollY() <= this.u) {
            return true;
        }
        return false;
    }

    private boolean U() {
        int i = (this.l + this.o) - (this.u + this.F);
        if (i <= 0 || i >= this.h) {
            return false;
        }
        return true;
    }

    private void W(boolean z, int i, boolean z2) {
        int i2;
        a aVar = this.K;
        if (aVar != null && this.y && i <= (i2 = this.u)) {
            int i3 = this.o;
            if (i > i3 && i > i2 / 4) {
                aVar.v(z, true, z2);
                this.I = false;
            } else if (i < i3 && i < i2 / 3) {
                aVar.v(z, false, z2);
                this.I = true;
            } else if (i != i3) {
                aVar.v(z, !this.I, z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ float g(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }

    private com.xunmeng.pinduoduo.widget.nested.a.b getNestedChild() {
        View view = this.x;
        if (view instanceof com.xunmeng.pinduoduo.widget.nested.a.b) {
            return (com.xunmeng.pinduoduo.widget.nested.a.b) view;
        }
        return new com.xunmeng.pinduoduo.widget.nested.a.a(view);
    }

    private OverScroller getScroller() {
        if (this.t) {
            return this.s;
        }
        return this.r;
    }

    public boolean b() {
        if (this.x != null) {
            return true;
        }
        return false;
    }

    public void d() {
        if (this.q == null) {
            this.q = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        if (r0 != 3) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0171  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.widget.ImageSearchNestedScrollContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.b.b
    public void e(View view, int i) {
        if (i > this.k) {
            V(i);
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.w.f517a;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (((view != this.x && view.getParent() != this.x) || R() || i2 > 0) && S(i2)) {
            iArr[1] = i2;
            scrollBy(0, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.w.b(view, view2, i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onStopNestedScroll(View view) {
        this.w.d(view);
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        if (!this.y || T(i2)) {
            return;
        }
        if (i2 < 0 && getScrollY() == 0) {
            return;
        }
        super.scrollBy(i, i2);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (!this.y) {
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.u;
        if (i2 > i3) {
            i2 = i3;
        }
        super.scrollTo(i, i2);
    }

    public void setHeaderHeight(int i) {
        this.u = i - this.F;
    }

    public void setNestedChildView(View view) {
        this.x = view;
        getNestedChild().getOverFlingRegistry().a(this);
        this.t = view instanceof RecyclerView;
        c();
        this.t = true;
    }

    public ImageSearchNestedScrollContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = false;
        this.G = true;
        this.H = false;
        this.I = false;
        setOrientation(1);
        this.w = new p(this);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledTouchSlop();
        this.j = viewConfiguration.getScaledMaximumFlingVelocity();
        this.k = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r = new OverScroller(context);
        this.s = new OverScroller(context, L);
        this.B = new Rect();
        this.D = new Rect();
        this.h = getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f080102);
    }

    private boolean R() {
        return getNestedChild().z_();
    }

    private void V(int i) {
        double a2 = com.xunmeng.pinduoduo.image_search.h.b.a(i);
        boolean z = true;
        if (a2 >= this.u) {
            if (!this.y) {
                return;
            }
            if (i < 0 && (getScrollY() == 0 || !this.C)) {
                return;
            }
            if (i >= 0) {
                z = false;
            }
            this.z = z;
            this.A = 0.0f;
            getScroller().fling(0, getScrollY(), 0, i, 0, 0, 0, this.u);
            u.k(this);
            return;
        }
        if (a2 <= 0.0d) {
            z = false;
        }
        int scrollY = getScrollY();
        double signum = Math.signum(i);
        Double.isNaN(signum);
        W(z, scrollY + ((int) (a2 * signum)), false);
    }

    public void c() {
        if (!getScroller().isFinished()) {
            getScroller().abortAnimation();
        }
        getNestedChild().f();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (getScroller().computeScrollOffset()) {
            u.k(this);
            int currY = getScroller().getCurrY();
            int finalY = getScroller().getFinalY();
            scrollTo(0, currY);
            float currVelocity = getScroller().getCurrVelocity();
            if (currVelocity == 0.0f) {
                return;
            }
            float f = this.A;
            if (f == 0.0f || f / currVelocity < 20.0f) {
                this.A = currVelocity;
            }
            if (currY == finalY) {
                getScroller().abortAnimation();
                if (!this.z && this.A > this.k && !getNestedChild().A_()) {
                    getNestedChild().e((int) this.A, false);
                }
                this.A = 0.0f;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedPreFling(View view, float f, float f2) {
        if (getScroller().isFinished() && (getScrollY() >= this.u || !R())) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        com.xunmeng.pinduoduo.app_search_common.d.b bVar = this.J;
        if (bVar != null) {
            bVar.a(i, i2, i3, i4);
        }
    }

    public ImageSearchNestedScrollContainer a(int i) {
        this.F = i;
        return this;
    }

    public void f(boolean z) {
        this.I = z;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.y;
    }

    public void setCanSlideDown(boolean z) {
        this.C = z;
    }

    public void setEnableScroll(boolean z) {
        this.y = z;
    }

    public void setExtraAreaValid(boolean z) {
        this.G = z;
    }

    public void setIsHeaderInstanceOfNestedScrollingChild(boolean z) {
        this.v = z;
    }

    public void setOnContainerScrollVerticallyListener(a aVar) {
        this.K = aVar;
    }

    public void setOnScrollChangedListener(com.xunmeng.pinduoduo.app_search_common.d.b bVar) {
        this.J = bVar;
    }

    public void setTipShown(boolean z) {
        this.H = z;
    }

    public int getHeaderHeight() {
        return this.u;
    }

    public int getInitScrollY() {
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }
}
