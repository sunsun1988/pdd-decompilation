package com.xunmeng.pinduoduo.search.left_brand_bar;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchSafeLinearLayoutManager extends LinearLayoutManager {
    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (Exception e) {
            if (!NewAppConfig.debuggable()) {
                com.xunmeng.pinduoduo.app_search_common.g.c.a(5773, "SearchSafeLinearLayoutManager#onLayoutChildren" + e.toString());
                Logger.e("SearchSafeLinearLayoutManager", e);
                return;
            }
            throw e;
        }
    }

    public SearchSafeLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public SearchSafeLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }
}
