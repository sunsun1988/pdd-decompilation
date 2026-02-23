package com.xunmeng.pinduoduo.home.base.util;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.core.log.Logger;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SafeStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    private void H(String str, Exception exc) {
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", String.valueOf(exc));
        Logger.logE("AppHome.SafeStaggeredGridLayoutManager", str + ", e=" + exc, "0");
        g.d(6241, str, hashMap, null);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void addDisappearingView(View view) {
        try {
            super.addDisappearingView(view);
        } catch (Exception e) {
            H("SafeStaggeredGridLayoutManager#addDisappearingView", e);
        }
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (Exception e) {
            H("SafeStaggeredGridLayoutManager#onLayoutChildren", e);
        }
    }

    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.k kVar, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, kVar, state);
        } catch (Exception e) {
            H("SafeStaggeredGridLayoutManager#scrollVerticallyBy", e);
            return 0;
        }
    }

    public SafeStaggeredGridLayoutManager(int i, int i2) {
        super(i, i2);
    }

    public SafeStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
