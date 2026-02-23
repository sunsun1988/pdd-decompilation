package com.xunmeng.pinduoduo.mall.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallSearchStickyView extends LinearLayout implements android.support.v4.view.n {
    private int b;
    private OverScroller c;
    private boolean d;

    private void e(Context context) {
        this.b = ScreenUtil.dip2px(50.0f);
        this.c = new OverScroller(context);
    }

    public void a(int i, int i2) {
        this.c.fling(0, getScrollY(), 0, i, 0, 0, 0, i2);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.c.computeScrollOffset()) {
            scrollTo(0, this.c.getCurrY());
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.d && getScrollY() == 0) {
            return false;
        }
        if (f2 > 0.0f) {
            int scrollY = getScrollY();
            int i = this.b;
            if (scrollY < i) {
                a((int) f2, i);
                return true;
            }
        }
        if (f2 >= 0.0f || getScrollY() <= 0) {
            return false;
        }
        a((int) f2, 0);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        if (!this.d && getScrollY() == 0) {
            return;
        }
        if (i2 > 0 && getScrollY() < this.b) {
            z = true;
        } else {
            z = false;
        }
        if (i2 < 0 && getScrollY() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            scrollBy(0, i2);
            iArr[1] = i2;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.b;
        if (i2 > i3) {
            i2 = i3;
        }
        if (i2 != getScrollY()) {
            super.scrollTo(i, i2);
        }
    }

    public MallSearchStickyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context);
    }

    public MallSearchStickyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScrollAccepted(View view, View view2, int i) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onStopNestedScroll(View view) {
    }

    public void setHeaderHeight(int i) {
        this.b = i;
    }

    public void setScrollEnabled(boolean z) {
        this.d = z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
    }
}
