package com.xunmeng.pinduoduo.widget.nested;

import android.content.Context;
import android.os.Message;
import android.support.v4.view.j;
import android.support.v4.view.k;
import android.support.v4.view.m;
import android.support.v4.view.u;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class OverFlingWebView extends CustomWebView implements k, com.xunmeng.pinduoduo.widget.nested.a.b {
    private m aA;
    private com.xunmeng.pinduoduo.widget.nested.a.c aB;
    private b aC;
    private final int ak;
    private final int al;
    private final com.xunmeng.pinduoduo.widget.nested.b.a am;
    private boolean an;
    private boolean ao;
    private boolean ap;
    private c aq;
    private PddHandler ar;
    private int as;
    private int at;
    private int au;
    private final int[] av;
    private final int[] aw;
    private int ax;
    private boolean ay;
    private boolean az;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements PddHandler.b {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<OverFlingWebView> f26219a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            OverFlingWebView overFlingWebView = this.f26219a.get();
            if (overFlingWebView != null && overFlingWebView.an) {
                int contentHeight = (int) (overFlingWebView.getContentHeight() * overFlingWebView.getScale());
                if (contentHeight > 0 && overFlingWebView.as != contentHeight && overFlingWebView.aC != null) {
                    overFlingWebView.aC.a(contentHeight);
                }
                overFlingWebView.aL(1, 1000L);
                overFlingWebView.as = contentHeight;
            }
        }

        public a(OverFlingWebView overFlingWebView) {
            this.f26219a = new WeakReference<>(overFlingWebView);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public OverScroller f26220a;
        public float b;
        public boolean c;
        public boolean d;
        private boolean i;

        c() {
            this.f26220a = new OverScroller(OverFlingWebView.this.getContext());
        }

        void f() {
            OverFlingWebView.this.removeCallbacks(this);
            u.m(OverFlingWebView.this, this);
        }

        public void h() {
            OverFlingWebView.this.removeCallbacks(this);
            this.f26220a.abortAnimation();
            this.c = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller = this.f26220a;
            if (overScroller.computeScrollOffset()) {
                int currY = overScroller.getCurrY();
                float currVelocity = overScroller.getCurrVelocity();
                if (currVelocity == 0.0f) {
                    return;
                }
                float f = this.b;
                if (f == 0.0f || f / currVelocity < 20.0f) {
                    this.b = currVelocity;
                }
                if (this.i) {
                    OverFlingWebView.this.scrollTo(0, currY);
                }
                if (!overScroller.isFinished()) {
                    f();
                }
            }
        }

        public void g(int i, boolean z) {
            boolean z2;
            h();
            this.f26220a.fling(0, OverFlingWebView.this.getWebScrollY(), 0, i, 0, 0, 0, OverFlingWebView.this.getMaxScrollY());
            if (i < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.d = z2;
            this.c = true;
            this.b = Math.abs(i);
            this.i = z;
            f();
        }
    }

    public OverFlingWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void aD(boolean z) {
        this.aq.f26220a.computeScrollOffset();
        float f = this.aq.b;
        if (z) {
            f = -f;
        }
        f();
        aK((int) f);
    }

    private boolean aE(MotionEvent motionEvent, int i, int i2) {
        this.at = i;
        this.au = i2;
        this.az = false;
        this.ao = false;
        this.ap = false;
        this.ay = true;
        this.aq.h();
        startNestedScroll(2);
        return super.w(motionEvent);
    }

    private boolean aF(MotionEvent motionEvent, MotionEvent motionEvent2, int i, int i2) {
        int[] iArr;
        int maxScrollY;
        int i3 = this.at - i;
        int i4 = this.au - i2;
        if (!this.ao && !this.ap) {
            if (aJ(i3, i4)) {
                this.ap = true;
            } else if (aI(i3, i4)) {
                this.ao = true;
                if (canScrollHorizontally(i3)) {
                    requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        if (!this.ap) {
            motionEvent2.recycle();
            return super.w(motionEvent);
        }
        if (Math.abs(i4) > this.al) {
            if (i4 < 0) {
                maxScrollY = getWebScrollY();
            } else {
                maxScrollY = getMaxScrollY() - getWebScrollY();
            }
            if (maxScrollY >= this.al) {
                this.az = false;
            }
        }
        if (dispatchNestedPreScroll(0, i4, this.aw, this.av)) {
            i4 -= this.aw[1];
            motionEvent2.offsetLocation(0.0f, this.av[1]);
            this.ax += this.av[1];
        }
        int webScrollY = getWebScrollY();
        this.au = i2 - this.av[1];
        int max = Math.max(0, webScrollY + i4);
        int i5 = i4 - (max - webScrollY);
        if (dispatchNestedScroll(0, max - i5, 0, i5, this.av)) {
            this.au = this.au - this.av[1];
            motionEvent2.offsetLocation(0.0f, iArr[1]);
            this.ax += this.av[1];
        }
        return aG(motionEvent2, i2);
    }

    private boolean aG(MotionEvent motionEvent, int i) {
        boolean z;
        boolean z2 = false;
        if (this.aw[1] == 0 && this.av[1] == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!this.ay) {
                this.ay = true;
                this.az = true;
                motionEvent.setAction(0);
                super.w(motionEvent);
            } else {
                z2 = super.w(motionEvent);
            }
        } else if (Math.abs(this.au - i) >= this.al && this.ay) {
            this.ay = false;
            super.w(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        motionEvent.recycle();
        return z2;
    }

    private void aK(int i) {
        if (this.am.b() != 0 && Math.abs(i) >= this.ak) {
            com.xunmeng.pinduoduo.widget.nested.c.a.c(getClass().getSimpleName() + " dispatchOverFlingEvent " + i);
            this.am.c(this, i);
        }
    }

    private PddHandler getDetectContentHeightHandler() {
        if (this.ar == null) {
            this.ar = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, new a(this));
        }
        return this.ar;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.aA.m(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.aA.n(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.aA.k(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.aA.i(i, i2, i3, i4, iArr);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public void e(int i, boolean z) {
        boolean z2;
        com.xunmeng.pinduoduo.widget.nested.c.a.c(getClass().getSimpleName() + " fling " + i + " scrollY " + getWebScrollY());
        if (z && getWebScrollY() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.aq.g(i, z2);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public void f() {
        this.aq.h();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.aA.c();
    }

    @Override // android.view.View, android.support.v4.view.k
    public boolean isNestedScrollingEnabled() {
        return this.aA.f516a;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.aA.b(z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.aA.e(i);
    }

    @Override // android.view.View, android.support.v4.view.k
    public void stopNestedScroll() {
        this.aA.g();
    }

    public OverFlingWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aq = new c();
        this.as = 0;
        this.av = new int[2];
        this.aw = new int[2];
        this.ay = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.ak = viewConfiguration.getScaledMinimumFlingVelocity();
        this.al = viewConfiguration.getScaledTouchSlop();
        this.aA = new m(this);
        setNestedScrollingEnabled(true);
        this.am = new com.xunmeng.pinduoduo.widget.nested.b.a();
    }

    private boolean aH(MotionEvent motionEvent, int i) {
        boolean w;
        stopNestedScroll();
        if (this.az && i == 1) {
            super.w(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
            w = false;
        } else {
            w = super.w(motionEvent);
        }
        this.az = false;
        return w;
    }

    private boolean aI(int i, int i2) {
        if (Math.abs(i) > this.al && Math.abs(i) > Math.abs(i2)) {
            return true;
        }
        return false;
    }

    private boolean aJ(int i, int i2) {
        if (Math.abs(i2) > this.al && Math.abs(i2) > Math.abs(i)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aL(int i, long j) {
        getDetectContentHeightHandler().sendEmptyMessageDelayed("OverFlingWebView#sendEmptyMessageDelayed", i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMaxScrollY() {
        return Math.max(0, (int) (((getContentHeight() * getScale()) - 0.5f) - getHeight())) - 1;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean A_() {
        if (getWebScrollY() >= getMaxScrollY()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getView() != null) {
            getView().setOverScrollMode(2);
            getView().setHorizontalScrollBarEnabled(false);
            getView().setVerticalScrollBarEnabled(false);
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        com.xunmeng.pinduoduo.widget.nested.a.c cVar = this.aB;
        if (cVar != null) {
            cVar.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.FastJsWebView
    public boolean w(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int a2 = j.a(motionEvent);
        if (a2 == 0) {
            this.ax = 0;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        motionEvent.offsetLocation(0.0f, this.ax);
        if (a2 != 0) {
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3 && a2 != 5) {
                        return super.w(motionEvent);
                    }
                } else {
                    return aF(motionEvent, obtain, x, y);
                }
            }
            return aH(motionEvent, a2);
        }
        return aE(motionEvent, x, y);
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.FastJsWebView
    public void x(int i, int i2, boolean z, boolean z2) {
        super.x(i, i2, z, z2);
        if (this.aq.c) {
            if (i2 == 0 || i2 >= getMaxScrollY()) {
                aD(this.aq.d);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean z_() {
        if (getWebScrollY() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean d(int i) {
        return true;
    }

    public void setCustomOnScrollChangeListener(com.xunmeng.pinduoduo.widget.nested.a.c cVar) {
        this.aB = cVar;
    }

    public void setOnWebContentHeightChangeListener(b bVar) {
        this.aC = bVar;
    }

    public boolean ad() {
        return this.ao;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean c() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public com.xunmeng.pinduoduo.widget.nested.b.a getOverFlingRegistry() {
        return this.am;
    }
}
