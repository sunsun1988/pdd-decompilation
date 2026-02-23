package com.xunmeng.pinduoduo.favbase.view;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.android_ui.DoubleColumnCommonProductViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.holder.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.favbase.c.d f15266a;

    public c(com.xunmeng.pinduoduo.favbase.c.d dVar) {
        this.f15266a = dVar;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        if (childViewHolder instanceof DoubleColumnCommonProductViewHolder) {
            int adapterPosition = childViewHolder.getAdapterPosition() - this.f15266a.p();
            if (adapterPosition % 2 == 0) {
                i2 = com.xunmeng.pinduoduo.favbase.f.a.e;
                i = 0;
            } else {
                i = com.xunmeng.pinduoduo.favbase.f.a.e;
                i2 = 0;
            }
            if (adapterPosition >= 2) {
                i3 = com.xunmeng.pinduoduo.favbase.f.a.g;
            } else {
                i3 = com.xunmeng.pinduoduo.favbase.f.a.c;
            }
            rect.set(i, i3, i2, 0);
        } else if (childViewHolder.getAdapterPosition() == 0 && (childViewHolder instanceof e)) {
            rect.set(0, -ScreenUtil.dip2px(0.5f), 0, 0);
        }
    }
}
