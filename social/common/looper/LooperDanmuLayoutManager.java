package com.xunmeng.pinduoduo.social.common.looper;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LooperDanmuLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a  reason: collision with root package name */
    private static final String f21850a = b.class.getSimpleName();

    private void c(int i, RecyclerView.k kVar) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && i > 0 && childAt.getRight() < 0) {
                removeAndRecycleView(childAt, kVar);
                String str = f21850a;
                PLog.logD(str, "循环: 移除 一个view  childCount=" + getChildCount(), "0");
            }
        }
    }

    private int b(int i, RecyclerView.k kVar) {
        View m;
        if (i > 0) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return 0;
            }
            int position = getPosition(childAt);
            if (childAt.getRight() < getWidth()) {
                if (position == getItemCount() - 1) {
                    m = kVar.m(0);
                } else {
                    m = kVar.m(position + 1);
                }
                View view = m;
                addView(view);
                measureChildWithMargins(view, 0, 0);
                int decoratedMeasuredWidth = getDecoratedMeasuredWidth(view);
                layoutDecorated(view, childAt.getRight(), 0, childAt.getRight() + decoratedMeasuredWidth, getDecoratedMeasuredHeight(view));
            }
        }
        return i;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public LooperDanmuLayoutManager() {
        setMeasurementCacheEnabled(false);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        int i;
        super.onLayoutChildren(kVar, state);
        if (getItemCount() > 0 && !state.isPreLayout() && state.didStructureChange()) {
            detachAndScrapAttachedViews(kVar);
            int i2 = 0;
            int i3 = 0;
            while (i3 < getWidth()) {
                if (i2 == getItemCount()) {
                    i = 0;
                } else {
                    i = i2;
                }
                View m = kVar.m(i);
                addView(m);
                measureChildWithMargins(m, 0, 0);
                int decoratedMeasuredWidth = getDecoratedMeasuredWidth(m);
                int decoratedMeasuredHeight = getDecoratedMeasuredHeight(m);
                int i4 = i3 + decoratedMeasuredWidth;
                layoutDecorated(m, i3, 0, i4, decoratedMeasuredHeight);
                String str = f21850a;
                PLog.logD(str, "i-" + i + ", width = " + decoratedMeasuredWidth + ", height = " + decoratedMeasuredHeight + ", actualWidth = " + i4 + ", total = " + getWidth(), "0");
                i2 = i + 1;
                i3 = i4;
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.k kVar, RecyclerView.State state) {
        int b = b(i, kVar);
        if (b == 0) {
            return 0;
        }
        offsetChildrenHorizontal(b * (-1));
        c(i, kVar);
        return b;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return false;
    }
}
