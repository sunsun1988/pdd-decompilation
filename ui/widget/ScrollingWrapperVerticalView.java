package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.support.v4.view.n;
import android.support.v4.view.p;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.xunmeng.pinduoduo.basekit.log.LogUtils;
import com.xunmeng.pinduoduo.widget.nested.a.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ScrollingWrapperVerticalView extends FrameLayout implements n {
    private boolean interceptVerticalMove;
    protected boolean intercepted;
    private int lastScrollState;
    private boolean listened;
    protected Scroller mFlingScroller;
    protected Scroller mScroller;
    protected int mTouchSlop;
    protected p nestedScrollingParentHelper;
    protected c onScrollChangeListener;
    private boolean overscroll;
    private boolean overscrolled;
    private int screenWidth;
    private boolean scrolled;
    protected RecyclerView targetView;
    protected int velocityY;

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        this.velocityY = (int) f2;
        return false;
    }

    private void init() {
        this.nestedScrollingParentHelper = new p(this);
        this.mScroller = new Scroller(getContext(), new DecelerateInterpolator());
        this.mFlingScroller = new Scroller(getContext(), new DecelerateInterpolator());
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private void listen() {
        this.targetView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (!ScrollingWrapperVerticalView.this.overscrolled && ScrollingWrapperVerticalView.this.scrolled && i == 0 && ScrollingWrapperVerticalView.this.lastScrollState == 2) {
                    ScrollingWrapperVerticalView.this.overscroll();
                }
                if (i == 0) {
                    ScrollingWrapperVerticalView.this.scrolled = false;
                }
                ScrollingWrapperVerticalView.this.lastScrollState = i;
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 != 0) {
                    ScrollingWrapperVerticalView.this.scrolled = true;
                }
            }
        });
    }

    private boolean overscrollEnabled() {
        if (this.interceptVerticalMove && this.overscroll) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            invalidate();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        if (this.interceptVerticalMove) {
            return 3;
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        if (this.interceptVerticalMove) {
            return 5;
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.f517a;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (!this.intercepted) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            if (abs2 > this.mTouchSlop && abs2 > abs) {
                requestParentDisallowInterceptTouchEvent(true);
            }
        } else if (getScrollY() < 0 && i2 > 0) {
            if (getScrollY() + i2 >= 0) {
                i2 = Math.abs(getScrollY());
            }
            LogUtils.d("ScrollingWrapperView", "consumed_y=" + i2);
            iArr[1] = i2;
            scrollBy(0, i2);
        } else if (getScrollY() > 0 && i2 < 0) {
            if (getScrollY() + i2 <= 0) {
                i2 = -Math.abs(getScrollY());
            }
            LogUtils.d("ScrollingWrapperView", "consumed_y=" + i2);
            iArr[1] = i2;
            scrollBy(0, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.nestedScrollingParentHelper.b(view, view2, i);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        c cVar = this.onScrollChangeListener;
        if (cVar != null) {
            cVar.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onStopNestedScroll(View view) {
        this.nestedScrollingParentHelper.d(view);
        requestParentDisallowInterceptTouchEvent(false);
        settle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void overscroll() {
        int i;
        RecyclerView recyclerView = this.targetView;
        if (this.velocityY > 0) {
            i = this.mTouchSlop;
        } else {
            i = -this.mTouchSlop;
        }
        if (u.b(recyclerView, i)) {
            return;
        }
        this.mFlingScroller.fling(0, 0, 0, this.velocityY, Integer.MIN_VALUE, Integer.MAX_VALUE, -40, 40);
        int finalY = this.mFlingScroller.getFinalY();
        this.mScroller.startScroll(0, 0, 0, finalY, distanceToDuration(finalY, 6));
        post();
    }

    protected void post() {
        u.m(this, new Runnable() { // from class: com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView.2
            @Override // java.lang.Runnable
            public void run() {
                if (ScrollingWrapperVerticalView.this.mScroller.computeScrollOffset()) {
                    ScrollingWrapperVerticalView.this.scrollTo(ScrollingWrapperVerticalView.this.mScroller.getCurrX(), ScrollingWrapperVerticalView.this.mScroller.getCurrY());
                    ScrollingWrapperVerticalView.this.post();
                    return;
                }
                ScrollingWrapperVerticalView.this.settle();
            }
        });
    }

    protected void requestParentDisallowInterceptTouchEvent(boolean z) {
        this.intercepted = z;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public ScrollingWrapperVerticalView(Context context) {
        super(context);
        this.interceptVerticalMove = true;
        this.overscroll = true;
        this.intercepted = false;
        this.listened = false;
        this.lastScrollState = 0;
        this.velocityY = 0;
        this.scrolled = false;
        this.overscrolled = false;
    }

    public ScrollingWrapperVerticalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.interceptVerticalMove = true;
        this.overscroll = true;
        this.intercepted = false;
        this.listened = false;
        this.lastScrollState = 0;
        this.velocityY = 0;
        this.scrolled = false;
        this.overscrolled = false;
        init();
    }

    public ScrollingWrapperVerticalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.interceptVerticalMove = true;
        this.overscroll = true;
        this.intercepted = false;
        this.listened = false;
        this.lastScrollState = 0;
        this.velocityY = 0;
        this.scrolled = false;
        this.overscrolled = false;
        init();
    }

    public ScrollingWrapperVerticalView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.interceptVerticalMove = true;
        this.overscroll = true;
        this.intercepted = false;
        this.listened = false;
        this.lastScrollState = 0;
        this.velocityY = 0;
        this.scrolled = false;
        this.overscrolled = false;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void settle() {
        this.mScroller.startScroll(0, getScrollY(), 0, -getScrollY(), distanceToDuration(getScrollY(), 10));
        invalidate();
    }

    protected int distanceToDuration(int i, int i2) {
        int abs = Math.abs(i) * i2;
        if (abs > 400) {
            return 400;
        }
        return abs;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollBy(0, ((int) (i4 * (1.0f - Math.abs((getScrollY() * 1.0f) / getHeight())))) / 2);
        if (!this.overscrolled && i4 != 0) {
            this.overscrolled = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if (!overscrollEnabled()) {
            return false;
        }
        this.targetView = (RecyclerView) view2;
        if (!this.listened) {
            listen();
            this.listened = true;
        }
        this.overscrolled = false;
        if (i != 2) {
            return false;
        }
        return true;
    }

    public void setInterceptVerticalMove(boolean z) {
        this.interceptVerticalMove = z;
    }

    public void setOnScrollChangeListener(c cVar) {
        this.onScrollChangeListener = cVar;
    }

    public void setOverscroll(boolean z) {
        this.overscroll = z;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }
}
