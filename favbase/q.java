package com.xunmeng.pinduoduo.favbase;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.android_ui.DoubleColumnCommonProductViewHolder;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    com.xunmeng.pinduoduo.favbase.view.c f15216a;
    private com.xunmeng.pinduoduo.favbase.coupon.b f;

    public void b(MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.favbase.coupon.b bVar = this.f;
        if (bVar != null) {
            bVar.c(motionEvent);
        }
    }

    public boolean c(MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.favbase.coupon.b bVar = this.f;
        if (bVar != null) {
            return bVar.d(motionEvent);
        }
        return false;
    }

    public void d(String str, com.xunmeng.pinduoduo.favbase.entity.k kVar) {
        com.xunmeng.pinduoduo.favbase.coupon.b bVar = this.f;
        if (bVar != null) {
            bVar.e(str, kVar);
        }
    }

    public void e() {
        com.xunmeng.pinduoduo.favbase.coupon.b bVar = this.f;
        if (bVar != null) {
            bVar.n();
        }
    }

    public q(RecyclerView recyclerView, FavListAdapter favListAdapter) {
        this.f15216a = new com.xunmeng.pinduoduo.favbase.view.c(favListAdapter);
        if (com.xunmeng.pinduoduo.favbase.n.a.x()) {
            this.f = new com.xunmeng.pinduoduo.favbase.coupon.b(recyclerView, favListAdapter);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        if (recyclerView.getChildViewHolder(view) instanceof DoubleColumnCommonProductViewHolder) {
            this.f15216a.getItemOffsets(rect, view, recyclerView, state);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        com.xunmeng.pinduoduo.favbase.coupon.b bVar = this.f;
        if (bVar != null) {
            bVar.a();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int i = -1;
            if (layoutManager instanceof GridLayoutManager) {
                i = ((GridLayoutManager) layoutManager).findFirstVisibleItemPosition();
            }
            int itemCount = state.getItemCount();
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                if (i == childAdapterPosition && this.f.j(childAdapterPosition)) {
                    this.f.b(childAt, canvas, childAdapterPosition, itemCount);
                }
            }
        }
    }
}
