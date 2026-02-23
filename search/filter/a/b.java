package com.xunmeng.pinduoduo.search.filter.a;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private int f20137a;
    private int b;
    private int c;

    public b(int i, int i2, int i3) {
        this.f20137a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        super.getItemOffsets(rect, view, recyclerView, state);
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        int layoutPosition = childViewHolder.getLayoutPosition();
        if (childViewHolder.getItemViewType() != 1) {
            if (layoutPosition >= this.f20137a) {
                i = this.b;
            }
            i = 0;
        } else {
            if (layoutPosition != 0) {
                i = this.b;
            }
            i = 0;
        }
        rect.set(0, i, this.c, 0);
    }
}
