package com.xunmeng.pinduoduo.deprecated.chat.adapter;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BrokableGridLayoutManager extends GridLayoutManager {
    private boolean j;
    private boolean k;

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.j && super.canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.k && super.canScrollVertically()) {
            return true;
        }
        return false;
    }

    public BrokableGridLayoutManager(Context context, int i) {
        super(context, i);
        this.j = true;
        this.k = true;
    }

    public BrokableGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.j = true;
        this.k = true;
    }

    public void i(boolean z) {
        this.k = z;
    }
}
