package com.xunmeng.pinduoduo.pisces.widget;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public int f19327a;

    public p(int i) {
        this.f19327a = i;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (childAdapterPosition == 0) {
            rect.left = 0;
            rect.right = this.f19327a / 2;
        } else if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
            rect.left = this.f19327a / 2;
            rect.right = this.f19327a / 2;
        } else {
            rect.left = this.f19327a / 2;
            rect.right = 0;
        }
    }
}
