package com.xunmeng.pinduoduo.search;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchStaggeredGridLayoutManager extends StaggeredGridLayoutManager implements com.xunmeng.pinduoduo.widget.h {
    public int H() {
        int[] w = w(null);
        int i = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < getSpanCount(); i2++) {
            i = Math.max(i, w[i2]);
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.widget.h
    public int findFirstVisibleItemPosition() {
        int[] t = t(null);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < getSpanCount(); i2++) {
            i = Math.min(i, t[i2]);
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.widget.h
    public int findLastVisibleItemPosition() {
        int[] v = v(null);
        int i = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < getSpanCount(); i2++) {
            i = Math.max(i, v[i2]);
        }
        return i;
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (Exception e) {
            if (!NewAppConfig.debuggable()) {
                PLog.logE("SearchStaggeredGridLayoutManager", e.toString(), "0");
                return;
            }
            throw e;
        }
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.k kVar, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, kVar, state);
        } catch (Exception e) {
            if (!NewAppConfig.debuggable()) {
                PLog.logE("SearchStaggeredGridLayoutManager", e.toString(), "0");
                return 0;
            }
            throw e;
        }
    }

    public SearchStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return false;
    }

    public SearchStaggeredGridLayoutManager(int i, int i2) {
        super(i, i2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
