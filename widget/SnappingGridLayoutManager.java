package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.graphics.PointF;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.aa;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SnappingGridLayoutManager extends GridLayoutManager implements h {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private class a extends aa {
        public a(Context context) {
            super(context);
        }

        @Override // android.support.v7.widget.RecyclerView.n
        public PointF v(int i) {
            return SnappingGridLayoutManager.this.computeScrollVectorForPosition(i);
        }

        @Override // android.support.v7.widget.aa
        protected int n() {
            return -1;
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        super.scrollToPositionWithOffset(i, 0);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        a aVar = new a(recyclerView.getContext());
        aVar.u(i);
        startSmoothScroll(aVar);
    }

    public SnappingGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public SnappingGridLayoutManager(Context context, int i) {
        super(context, i);
    }
}
