package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        try {
            super.onScrollStateChanged(i);
        } catch (Exception e) {
            Logger.e("MallStaggeredGridLayoutManager", e);
        }
    }

    public MallStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public MallStaggeredGridLayoutManager(int i, int i2) {
        super(i, i2);
    }
}
