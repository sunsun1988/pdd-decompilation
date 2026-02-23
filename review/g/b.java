package com.xunmeng.pinduoduo.review.g;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.review.a.af;
import com.xunmeng.pinduoduo.review.f.ax;
import com.xunmeng.pinduoduo.review.utils.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    private af f19863a;
    private com.xunmeng.pinduoduo.review.h.c b;

    private void c(int i, int i2, int i3, RecyclerView recyclerView) {
        af afVar;
        int c;
        int z;
        if (this.b != null && (afVar = this.f19863a) != null && i <= (z = this.b.z() + (c = afVar.c())) && i2 >= c) {
            if (i < c) {
                i = c;
            }
            if (i2 > z) {
                i2 = z;
            }
            while (i <= i2) {
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                if (findViewHolderForAdapterPosition instanceof ax) {
                    ax axVar = (ax) findViewHolderForAdapterPosition;
                    if (axVar.g(i3)) {
                        if (this.b.M() && axVar.f()) {
                            return;
                        }
                    } else {
                        axVar.h();
                    }
                }
                i++;
            }
        }
    }

    public b(com.xunmeng.pinduoduo.review.h.c cVar, af afVar) {
        this.b = cVar;
        this.f19863a = afVar;
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            c(r.b(staggeredGridLayoutManager), r.a(staggeredGridLayoutManager), i2, recyclerView);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
    }
}
