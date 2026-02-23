package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.aa;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RecyclerBindBankCardLayoutManager extends LinearLayoutManager {
    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        aa aaVar = new aa(recyclerView.getContext()) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.RecyclerBindBankCardLayoutManager.1
            @Override // android.support.v7.widget.RecyclerView.n
            public PointF v(int i2) {
                return RecyclerBindBankCardLayoutManager.this.computeScrollVectorForPosition(i2);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public int k(int i2) {
                return 150;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public int l(int i2) {
                return 150;
            }

            @Override // android.support.v7.widget.aa
            protected int n() {
                return 1;
            }
        };
        aaVar.u(i);
        startSmoothScroll(aaVar);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return true;
    }

    public RecyclerBindBankCardLayoutManager(Context context) {
        super(context);
    }
}
