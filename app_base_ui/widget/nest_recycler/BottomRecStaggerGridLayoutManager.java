package com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BottomRecStaggerGridLayoutManager extends StaggeredGridLayoutManager {
    private ParentProductListView H;

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        ParentProductListView parentProductListView = this.H;
        if (parentProductListView != null) {
            ChildRecyclerView findNestedScrollingChildRecyclerView = parentProductListView.findNestedScrollingChildRecyclerView();
            if (findNestedScrollingChildRecyclerView == null) {
                return this.H.v.get();
            }
            if (!findNestedScrollingChildRecyclerView.a()) {
                return false;
            }
            if (!this.H.v.get() && !findNestedScrollingChildRecyclerView.a()) {
                return false;
            }
            return true;
        }
        return super.canScrollVertically();
    }

    public BottomRecStaggerGridLayoutManager(ParentProductListView parentProductListView, int i, int i2) {
        super(i, i2);
        this.H = parentProductListView;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void addDisappearingView(View view) {
        try {
            super.addDisappearingView(view);
        } catch (Exception e) {
            b.a("BottomRecStaggerGridLayoutManager addDisappearingView", null, e);
            Logger.e("BottomRecStaggerGridLayoutManager", e);
        }
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (Exception e) {
            b.a("BottomRecStaggerGridLayoutManager onLayoutChildren", null, e);
            Logger.e("BottomRecStaggerGridLayoutManager", e);
        }
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.k kVar, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, kVar, state);
        } catch (Exception e) {
            b.a("BottomRecStaggerGridLayoutManager scrollVerticallyBy", null, e);
            Logger.e("BottomRecStaggerGridLayoutManager", e);
            return 0;
        }
    }

    public BottomRecStaggerGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }
}
