package com.xunmeng.pinduoduo.classification.widgets;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.o;
import android.support.v4.view.p;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.classification.viewmodel.ClassificationViewModel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NestedScrollContainer2 extends LinearLayout implements o {

    /* renamed from: a  reason: collision with root package name */
    protected RecyclerView f13326a;
    private final p b;
    private final ClassificationViewModel c;
    private View d;
    private View e;

    public NestedScrollContainer2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.support.v4.view.o
    public void onStopNestedScroll(View view, int i) {
        if (i == 1) {
            System.out.println("onStopNestedScroll");
        }
        this.b.e(view, i);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.f517a;
    }

    @Override // android.support.v4.view.o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        View view2;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.c.k() && (view2 = this.d) != null) {
            if (i2 > 0 && view2.getScrollY() < this.c.m()) {
                z = true;
            } else {
                z = false;
            }
            if (i2 < 0 && this.d.getScrollY() >= 0 && !u.b(view, -1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.c.o(z3);
            if (z3) {
                this.d.scrollBy(0, i2);
                iArr[1] = i2;
            }
        } else if (!u.b(view, 1)) {
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                recyclerView.stopScroll();
                recyclerView.stopNestedScroll();
            }
        } else if (!u.b(view, -1)) {
            this.c.o(true);
        }
    }

    @Override // android.support.v4.view.o
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.b.c(view, view2, i, i2);
    }

    @Override // android.support.v4.view.o
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        if (view2 instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view2;
            this.f13326a = recyclerView;
            recyclerView.stopScroll();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.e.stopNestedScroll();
        }
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        PLog.logD("NestedScrollContainer2", "scrollTo:" + i2, "0");
        boolean z = false;
        if (i2 < 0) {
            i2 = 0;
        }
        ClassificationViewModel classificationViewModel = this.c;
        if (i2 != 0) {
            z = true;
        }
        classificationViewModel.b(z);
        super.scrollTo(i, i2);
    }

    public NestedScrollContainer2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new p(this);
        this.c = (ClassificationViewModel) ViewModelProviders.of((FragmentActivity) context).get(ClassificationViewModel.class);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.e = getChildAt(0);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    public void setScrollView(View view) {
        this.d = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }
}
