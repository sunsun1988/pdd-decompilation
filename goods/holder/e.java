package com.xunmeng.pinduoduo.goods.holder;

import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends RecyclerView.ItemDecoration {
    public static int a(int i) {
        return (i - com.xunmeng.pinduoduo.goods.utils.a.S) / 3;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof GridLayoutManager.b) {
            int c = ((GridLayoutManager.b) layoutParams).c();
            if (c == 0) {
                i = com.xunmeng.pinduoduo.goods.utils.a.o;
            } else if (c == 1) {
                i = com.xunmeng.pinduoduo.goods.utils.a.j;
            } else if (c == 2) {
                i = com.xunmeng.pinduoduo.goods.utils.a.e;
            } else {
                i = 0;
            }
            rect.set(i, 0, 0, 0);
        }
    }
}
