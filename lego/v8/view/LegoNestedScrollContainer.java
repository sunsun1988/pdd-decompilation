package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v4.view.n;
import android.support.v4.view.p;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.widget.nested.OverFlingWebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoNestedScrollContainer extends YogaLayoutV8 implements n, com.xunmeng.pinduoduo.widget.nested.b.b {
    private static final Interpolator aj = new Interpolator() { // from class: com.xunmeng.pinduoduo.lego.v8.view.LegoNestedScrollContainer.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private final int I;
    private p J;
    private boolean K;
    private boolean L;

    /* renamed from: a  reason: collision with root package name */
    protected int f16958a;
    private List<com.xunmeng.pinduoduo.widget.nested.a.c> ak;
    protected int b;
    protected int c;
    protected int d;
    protected int f;
    protected int g;
    protected int h;
    protected boolean i;
    protected VelocityTracker j;
    protected OverScroller k;
    protected OverScroller l;
    protected boolean m;
    protected int n;
    protected int o;
    protected int p;
    protected boolean q;
    protected boolean r;
    protected View s;
    protected boolean t;
    protected boolean u;
    protected float w;

    private void am() {
        ViewPager viewPager;
        com.facebook.yoga.i af;
        this.n = 0;
        int i = 0;
        while (true) {
            if (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (childAt instanceof ViewPager) {
                    viewPager = (ViewPager) childAt;
                    break;
                }
                i++;
            } else {
                viewPager = null;
                break;
            }
        }
        if (viewPager != null && (af = af(viewPager)) != null) {
            int X = (int) af.X();
            int measuredHeight = getMeasuredHeight();
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount - 1; i3++) {
                com.facebook.yoga.i af2 = af(getChildAt(i3));
                if (af2 != null) {
                    i2 += (int) af2.X();
                }
            }
            int i4 = i2 - (measuredHeight - X);
            this.n = i4;
            F(i4, i2);
        }
    }

    protected void B() {
        this.i = false;
        A();
    }

    protected boolean C(int i) {
        if (i == 0) {
            return false;
        }
        if (!getNestedChild().c()) {
            return true;
        }
        if (getScrollY() < 0 || getScrollY() >= this.n) {
            return i < 0 && getScrollY() == this.n && H();
        }
        return true;
    }

    protected com.xunmeng.pinduoduo.widget.nested.a.b getNestedChild() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ViewPager) {
                PagerAdapter adapter = ((ViewPager) childAt).getAdapter();
                if (adapter instanceof com.xunmeng.pinduoduo.lego.v8.view.viewPager.a) {
                    View findViewById = ((com.xunmeng.pinduoduo.lego.v8.view.viewPager.a) adapter).e().findViewById(R.id.pdd_res_0x7f090d07);
                    if ((findViewById instanceof com.xunmeng.pinduoduo.widget.nested.a.b) && findViewById != this.s) {
                        setNestedChildView(findViewById);
                    }
                }
            }
        }
        View view = this.s;
        if (view instanceof com.xunmeng.pinduoduo.widget.nested.a.b) {
            return (com.xunmeng.pinduoduo.widget.nested.a.b) view;
        }
        return new com.xunmeng.pinduoduo.widget.nested.a.a(view);
    }

    public void A() {
        VelocityTracker velocityTracker = this.j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.j = null;
    }

    protected boolean D() {
        if (this.d + this.h < this.n) {
            return true;
        }
        return false;
    }

    protected boolean E() {
        int i = this.p;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        int i3 = this.h;
        if (i2 + i3 <= this.o || i2 + i3 >= i) {
            return false;
        }
        return true;
    }

    public void F(int i, int i2) {
        this.o = i;
        this.p = i2;
    }

    public void G(com.xunmeng.pinduoduo.widget.nested.a.c cVar) {
        this.ak.add(cVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view;
        View view2;
        View view3;
        if (!this.t) {
            return super.dispatchTouchEvent(motionEvent);
        }
        z(motionEvent);
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.K = false;
                        B();
                    }
                } else {
                    int x = (int) (motionEvent.getX() + 0.5f);
                    if (this.L) {
                        View view4 = this.s;
                        if ((view4 instanceof OverFlingWebView) && ((OverFlingWebView) view4).ad()) {
                            motionEvent.setLocation(x, this.g);
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    }
                    if (!this.i && this.K) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int y = (int) (motionEvent.getY() + 0.5f);
                    int i = this.f - x;
                    int i2 = this.g - y;
                    if (!this.i && Math.abs(i2) > this.f16958a && Math.abs(i2) > Math.abs(i)) {
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        if (this.r) {
                            View view5 = this.s;
                            if (view5 != null && view5.getParent() != null) {
                                this.s.getParent().requestDisallowInterceptTouchEvent(true);
                            }
                        } else if ((D() || ((C(i2) && !(this.s instanceof android.support.v4.view.k)) || E())) && (view3 = this.s) != null && !view3.canScrollVertically(-1)) {
                            al(motionEvent);
                        }
                        this.i = true;
                        i2 = i2 > 0 ? i2 - this.f16958a : i2 + this.f16958a;
                    }
                    if (this.i) {
                        this.f = x;
                        this.g = y;
                        if (D()) {
                            if (!this.r) {
                                scrollBy(0, i2);
                            }
                        } else if (C(i2) && !(this.s instanceof android.support.v4.view.k)) {
                            scrollBy(0, i2);
                        } else if (E() && (view2 = this.s) != null && !view2.canScrollVertically(-1)) {
                            scrollBy(0, i2);
                            this.q = true;
                        }
                    }
                }
            } else {
                this.K = false;
                VelocityTracker velocityTracker = this.j;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1000, this.b);
                    int xVelocity = (int) this.j.getXVelocity();
                    int i3 = -((int) this.j.getYVelocity());
                    if (this.i && Math.abs(i3) > this.c && Math.abs(i3) > Math.abs(xVelocity)) {
                        if (getScrollY() >= this.n && (view = this.s) != null) {
                            int[] iArr = new int[2];
                            view.getLocationOnScreen(iArr);
                            z = getNestedChild().d((int) (motionEvent.getRawY() - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)));
                        }
                        if (z) {
                            com.xunmeng.pinduoduo.widget.nested.c.a.d("OnTouch up, tigger child fling!velocity:" + i3);
                            getNestedChild().e(i3, true);
                        } else {
                            com.xunmeng.pinduoduo.widget.nested.c.a.d("OnTouch up, trigger parent fling!velocity:" + i3);
                            x(i3);
                        }
                    }
                    B();
                }
            }
        } else {
            this.f = (int) (motionEvent.getX() + 0.5f);
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.g = y2;
            this.d = y2;
            this.h = getScrollY();
            this.i = false;
            this.q = false;
            y();
        }
        VelocityTracker velocityTracker2 = this.j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (E() && this.q) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.J.f517a;
    }

    protected OverScroller getScroller() {
        if (this.m) {
            return this.l;
        }
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        com.xunmeng.pinduoduo.widget.nested.c.a.d("LegoNestedContainer onNestedPreScroll target " + view.getClass().getSimpleName() + " dy " + i2 + " consumed " + C(i2) + " getScrollY " + getScrollY() + " header " + this.n);
        if (C(i2)) {
            iArr[1] = i2;
            scrollBy(0, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.J.b(view, view2, i);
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
        this.J.d(view);
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        if (this.t) {
            if (i2 > 0 || i2 >= 0 || getScrollY() != 0) {
                super.scrollBy(i, i2);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (this.t) {
            if (i2 < 0) {
                i2 = 0;
            }
            int i3 = this.n;
            if (i2 > i3) {
                i2 = i3;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setNestedChildView(View view) {
        this.s = view;
        getNestedChild().getOverFlingRegistry().a(this);
        this.m = view instanceof RecyclerView;
    }

    protected void x(int i) {
        boolean z;
        if (this.t) {
            if (i > 0 || i >= 0 || getScrollY() != 0) {
                if (i < 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.u = z;
                this.w = 0.0f;
                getScroller().fling(0, getScrollY(), 0, i, 0, 0, 0, this.n);
                u.k(this);
            }
        }
    }

    public void z(MotionEvent motionEvent) {
        if (this.j == null) {
            this.j = VelocityTracker.obtain();
        }
    }

    public LegoNestedScrollContainer(Context context) {
        super(context);
        this.ak = new ArrayList();
        this.f16958a = 0;
        this.t = true;
        this.K = false;
        this.L = true;
        this.I = ScreenUtil.dip2px(40.0f);
        this.J = new p(this);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f16958a = viewConfiguration.getScaledTouchSlop();
        this.b = viewConfiguration.getScaledMaximumFlingVelocity();
        this.c = viewConfiguration.getScaledMinimumFlingVelocity();
        this.k = new OverScroller(context);
        this.l = new OverScroller(context, aj);
        this.L = AbTest.instance().isFlowControl("ab_fix_horizontal_scroll_4840", true);
    }

    private void al(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.dispatchTouchEvent(obtain);
    }

    protected boolean H() {
        return getNestedChild().z_();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        com.facebook.yoga.i af = af(view);
        if (af != null) {
            af.t(0.0f);
        }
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
            float f = this.w;
            if (f == 0.0f || f / currVelocity < 20.0f) {
                this.w = currVelocity;
            }
            if (currY == finalY) {
                if (!this.u && this.w > this.c && !getNestedChild().A_()) {
                    com.xunmeng.pinduoduo.widget.nested.c.a.d("Parent fling up not finish yet,Trigger child fling up!velocity:" + this.w);
                    getNestedChild().e((int) this.w, false);
                }
                getScroller().abortAnimation();
                this.w = 0.0f;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.b.b
    public void e(View view, int i) {
        if (Math.abs(i) > this.c) {
            x(i);
        }
        com.xunmeng.pinduoduo.widget.nested.c.a.d("Child fling down not finish yet,trigger parent fling down!velocity:" + i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8, com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        am();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedPreFling(View view, float f, float f2) {
        if (getScroller().isFinished() && getScrollY() >= this.n) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ak);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.widget.nested.a.c cVar = (com.xunmeng.pinduoduo.widget.nested.a.c) V.next();
            if (cVar != null) {
                cVar.onScrollChanged(i, i2, i3, i4);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.K = z;
    }

    public void y() {
        if (!getScroller().isFinished()) {
            getScroller().abortAnimation();
        }
        getNestedChild().f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.t;
    }

    public void setHeaderHeight(int i) {
        this.n = i;
    }

    public void setIsHeaderInstanceOfNestedScrollingChild(boolean z) {
        this.r = z;
    }

    public int getHeaderHeight() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }
}
