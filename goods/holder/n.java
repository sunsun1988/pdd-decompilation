package com.xunmeng.pinduoduo.goods.holder;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends RecyclerView.ItemDecoration {
    private static int c = 1;
    private static int f = ScreenUtil.dip2px(42.0f);

    /* renamed from: a  reason: collision with root package name */
    public int f15957a = 0;
    private int e = ScreenUtil.dip2px(12.0f);
    private int d = ScreenUtil.dip2px(4.0f);

    public static int b(int i) {
        return (i - f) / 3;
    }

    private int g(int i) {
        if (i / c == 0) {
            return this.e;
        }
        return this.d;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (view.getLayoutParams() != null) {
            int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
            int i = 0;
            int g = g(viewLayoutPosition);
            if (viewLayoutPosition + c >= this.f15957a) {
                i = this.e;
            }
            rect.set(g, rect.top, i, rect.bottom);
        }
    }
}
