package com.xunmeng.pinduoduo.goods.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aw extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.goods.b.h f16273a;
    private int b = -1;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;

    private int h(int i) {
        com.xunmeng.pinduoduo.goods.b.h hVar = this.f16273a;
        if (hVar == null) {
            return 0;
        }
        return hVar.getItemViewType(i);
    }

    public aw(com.xunmeng.pinduoduo.goods.b.h hVar) {
        this.f16273a = hVar;
        int dip2px = ScreenUtil.dip2px(1.5f);
        this.c = dip2px;
        this.d = 0;
        this.f = dip2px;
        this.e = dip2px * 2;
        this.g = 0;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).e();
            h(recyclerView.getChildAdapterPosition(view));
            rect.set(0, 0, 0, 0);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
    }
}
