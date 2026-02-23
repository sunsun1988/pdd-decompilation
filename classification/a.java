package com.xunmeng.pinduoduo.classification;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ItemDecoration {
    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i = adapter.getItemViewType(childAdapterPosition);
        } else {
            i = 9997;
        }
        if (i == 0) {
            int i5 = childAdapterPosition - 2;
            boolean z = true;
            if (i5 >= 3 ? ((StaggeredGridLayoutManager.b) view.getLayoutParams()).e() != 0 : i5 % 2 != 0) {
                z = false;
            }
            if (z) {
                i3 = com.xunmeng.pinduoduo.app_search_common.b.a.c;
                i2 = 0;
            } else {
                i2 = com.xunmeng.pinduoduo.app_search_common.b.a.c;
                i3 = 0;
            }
            if (i5 >= 2) {
                i4 = com.xunmeng.pinduoduo.app_search_common.b.a.e;
            } else {
                i4 = 0;
            }
            rect.set(i2, i4, i3, 0);
        }
    }
}
