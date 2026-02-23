package com.xunmeng.pinduoduo.widget;

import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private int f26210a;
    private int b;

    public f(int i, int i2) {
        this.f26210a = i;
        this.b = i2;
    }

    private boolean c(RecyclerView recyclerView, int i, int i2, int i3) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            return false;
        }
        int i4 = i3 % i2;
        int i5 = i3 / i2;
        if (i4 != 0) {
            i5++;
        }
        if (i5 != (i / i2) + 1) {
            return false;
        }
        return true;
    }

    private int d(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        return -1;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int d = d(recyclerView);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i = adapter.getItemCount();
        } else {
            i = 0;
        }
        boolean c = c(recyclerView, childAdapterPosition, d, i);
        int i2 = this.f26210a;
        int i3 = ((d - 1) * i2) / d;
        int i4 = (childAdapterPosition % d) * (i2 - i3);
        int i5 = i3 - i4;
        int i6 = this.b;
        if (c) {
            i6 = 0;
        }
        rect.set(i4, 0, i5, i6);
    }
}
