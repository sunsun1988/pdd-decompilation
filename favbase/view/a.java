package com.xunmeng.pinduoduo.favbase.view;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.Adapter f15263a;

    public a(RecyclerView.Adapter adapter) {
        this.f15263a = adapter;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getChildViewHolder(view).getAdapterPosition() == this.f15263a.getItemCount() - 1) {
            rect.set(rect.left, rect.top, rect.right, com.xunmeng.pinduoduo.favbase.f.a.C);
        }
    }
}
