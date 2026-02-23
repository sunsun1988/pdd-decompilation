package com.xunmeng.pinduoduo.timeline.f;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private final int f23122a = ScreenUtil.dip2px(4.0f);
    private final int b = ScreenUtil.dip2px(2.0f);

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof com.xunmeng.pinduoduo.timeline.moment_detail.a.a) {
            com.xunmeng.pinduoduo.timeline.moment_detail.a.a aVar = (com.xunmeng.pinduoduo.timeline.moment_detail.a.a) adapter;
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemViewType = aVar.getItemViewType(childAdapterPosition);
            if (itemViewType != 31 && itemViewType != 32) {
                rect.set(0, 0, 0, 0);
                return;
            }
            int ax = childAdapterPosition - aVar.ax();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.b) {
                if (((StaggeredGridLayoutManager.b) layoutParams).e() % 2 == 0) {
                    rect.left = 0;
                    rect.right = this.b;
                } else {
                    rect.left = this.b;
                    rect.right = 0;
                }
            } else if (ax % 2 == 0) {
                rect.left = 0;
                rect.right = this.b;
            } else {
                rect.left = this.b;
                rect.right = 0;
            }
            if (ax != 0 && ax != 1) {
                rect.top = this.f23122a;
            } else {
                rect.top = 0;
            }
        }
    }
}
