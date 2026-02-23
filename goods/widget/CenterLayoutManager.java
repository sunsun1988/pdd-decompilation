package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.graphics.PointF;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CenterLayoutManager extends LinearLayoutManager {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private class a extends android.support.v7.widget.aa {
        @Override // android.support.v7.widget.aa
        public int p(int i, int i2, int i3, int i4, int i5) {
            return (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2));
        }

        a(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v7.widget.aa
        public float j(DisplayMetrics displayMetrics) {
            return 120.0f / displayMetrics.densityDpi;
        }

        @Override // android.support.v7.widget.RecyclerView.n
        public PointF v(int i) {
            return CenterLayoutManager.this.computeScrollVectorForPosition(i);
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        a aVar = new a(recyclerView.getContext());
        aVar.u(i);
        startSmoothScroll(aVar);
    }

    public CenterLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public CenterLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }
}
