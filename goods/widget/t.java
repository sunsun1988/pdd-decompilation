package com.xunmeng.pinduoduo.goods.widget;

import android.support.v7.widget.RecyclerView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t implements RecyclerView.c {

    /* renamed from: a  reason: collision with root package name */
    private final RecyclerView f16297a;

    @Override // android.support.v7.widget.RecyclerView.c
    public int onGetChildDrawingOrder(int i, int i2) {
        boolean z = false;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            }
            if (this.f16297a.getChildViewHolder(this.f16297a.getChildAt(i3)).getItemViewType() == 1) {
                z = true;
                break;
            }
            i3++;
        }
        if (z) {
            return (i - 1) - i2;
        }
        return i2;
    }

    public t(RecyclerView recyclerView) {
        this.f16297a = recyclerView;
    }
}
