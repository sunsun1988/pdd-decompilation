package com.xunmeng.pinduoduo.rich;

import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private static final int f19955a = ScreenUtil.dip2px(40.0f);
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    public f(int i, int i2, int i3) {
        this(i, i2, i3, f19955a);
    }

    public f(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.e = i4;
        this.d = i3;
    }

    private boolean f(RecyclerView recyclerView, int i, int i2, int i3) {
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

    private int g(RecyclerView recyclerView) {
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
        int g = g(recyclerView);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i = adapter.getItemCount();
        } else {
            i = 0;
        }
        boolean f = f(recyclerView, childAdapterPosition, g, i);
        int i2 = this.b;
        int i3 = ((g - 1) * i2) / g;
        int i4 = (childAdapterPosition % g) * (i2 - i3);
        int i5 = i3 - i4;
        int i6 = this.c;
        if (f) {
            i6 = this.e;
        }
        rect.set(i4, this.d, i5, i6);
    }
}
