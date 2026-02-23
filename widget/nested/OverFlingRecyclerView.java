package com.xunmeng.pinduoduo.widget.nested;

import android.content.Context;
import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.widget.nested.a.b;
import com.xunmeng.pinduoduo.widget.nested.b.a;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class OverFlingRecyclerView extends ProductListView implements b {
    private static final Interpolator j = new Interpolator() { // from class: com.xunmeng.pinduoduo.widget.nested.OverFlingRecyclerView.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private OverScroller g;
    private OverScroller h;
    private final a i;

    public OverFlingRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean A_() {
        return true ^ canScrollVertically(1);
    }

    @Override // android.support.v7.widget.RecyclerView
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        if (i4 != 0 && i5 == 1) {
            OverScroller overScroller = getOverScroller();
            float f = 0.0f;
            if (overScroller != null) {
                f = overScroller.getCurrVelocity();
            }
            if (i4 < 0) {
                f = -f;
            }
            if (com.xunmeng.pinduoduo.widget.nested.c.a.f26221a) {
                com.xunmeng.pinduoduo.widget.nested.c.a.c(getClass().getSimpleName() + " dispatchNestedScroll dyConsumed " + i2 + " dyUnconsumed " + i4 + " type " + i5);
            }
            this.i.c(this, (int) f);
        }
        return super.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public void e(int i, boolean z) {
        if (!z) {
            super.fling(0, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        OverScroller overScroller = this.h;
        if (overScroller != null) {
            overScroller.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        }
        return super.fling(i, i2);
    }

    protected OverScroller getOverScroller() {
        OverScroller overScroller = this.g;
        if (overScroller != null) {
            return overScroller;
        }
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean z_() {
        if (com.xunmeng.pinduoduo.widget.nested.c.a.f26221a) {
            StringBuilder sb = new StringBuilder();
            sb.append("OverFlingRecyclerView isScrollToTop ");
            sb.append(!canScrollVertically(-1));
            com.xunmeng.pinduoduo.widget.nested.c.a.c(sb.toString());
        }
        return !canScrollVertically(-1);
    }

    public OverFlingRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOverScrollMode(2);
        setSlowFlingMode(false);
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mViewFlinger");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Field declaredField2 = Class.forName("android.support.v7.widget.RecyclerView$ViewFlinger").getDeclaredField("mScroller");
            declaredField2.setAccessible(true);
            this.g = (OverScroller) declaredField2.get(obj);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (this.g == null) {
            this.h = new OverScroller(context, j);
        }
        this.i = new a();
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public void f() {
        OverScroller overScroller = getOverScroller();
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean d(int i) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public boolean c() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.b
    public a getOverFlingRegistry() {
        return this.i;
    }
}
