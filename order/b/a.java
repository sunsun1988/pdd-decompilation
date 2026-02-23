package com.xunmeng.pinduoduo.order.b;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ItemDecoration {
    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (!(adapter instanceof com.xunmeng.pinduoduo.order.a.a)) {
            rect.set(0, 0, 0, 0);
            return;
        }
        int itemViewType = adapter.getItemViewType(viewLayoutPosition);
        float f = 8.0f;
        if (itemViewType == 5) {
            rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
        } else if (itemViewType == 7) {
            if (((com.xunmeng.pinduoduo.order.a.a) adapter).C()) {
                f = 0.0f;
            }
            rect.set(0, 0, 0, ScreenUtil.dip2px(f));
        } else if (itemViewType == 14) {
            rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
        } else if (itemViewType == 11) {
            rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
        } else if (itemViewType == 1) {
            rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
        } else {
            rect.set(0, 0, 0, 0);
        }
    }
}
