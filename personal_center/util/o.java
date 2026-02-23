package com.xunmeng.pinduoduo.personal_center.util;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.support.v7.widget.aa;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static void a(RecyclerView recyclerView, int i, final int i2) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            aa aaVar = new aa(recyclerView.getContext()) { // from class: com.xunmeng.pinduoduo.personal_center.util.o.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.support.v7.widget.aa, android.support.v7.widget.RecyclerView.n
                public void g(View view, RecyclerView.State state, RecyclerView.n.a aVar) {
                    super.g(view, state, aVar);
                    int r = r(view, m());
                    int q = q(view, -1);
                    int k = k((int) Math.sqrt((r * r) + (q * q)));
                    if (k > 0) {
                        aVar.d(-r, (-q) - i2, k, this.b);
                    }
                }
            };
            aaVar.u(i);
            layoutManager.startSmoothScroll(aaVar);
        }
    }
}
