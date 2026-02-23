package com.xunmeng.pinduoduo.image_search;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends RecyclerView.ItemDecoration {
    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (!(adapter instanceof com.xunmeng.pinduoduo.image_search.a.g)) {
                return;
            }
            int itemViewType = childViewHolder.getItemViewType();
            int layoutPosition = childViewHolder.getLayoutPosition();
            boolean z = true;
            int i5 = 0;
            if (itemViewType == 1) {
                if (((StaggeredGridLayoutManager.b) layoutParams).e() % 2 != 0) {
                    z = false;
                }
                if (layoutPosition < 6) {
                    z = ((com.xunmeng.pinduoduo.image_search.a.g) adapter).n(layoutPosition);
                }
                if (z) {
                    i5 = com.xunmeng.pinduoduo.app_search_common.b.a.c;
                    i4 = 0;
                } else {
                    i4 = com.xunmeng.pinduoduo.app_search_common.b.a.c;
                }
                i2 = com.xunmeng.pinduoduo.app_search_common.b.a.d;
                i3 = com.xunmeng.pinduoduo.app_search_common.b.a.b;
                int i6 = i5;
                i5 = i4;
                i = i6;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            rect.set(i5, i2, i, i3);
        }
    }
}
