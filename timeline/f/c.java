package com.xunmeng.pinduoduo.timeline.f;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.c.bs;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private final int f23123a = ScreenUtil.dip2px(8.0f);

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if ((recyclerView.getAdapter() instanceof bs) && recyclerView.getChildAdapterPosition(view) == 0) {
            rect.set(this.f23123a, 0, 0, 0);
        }
    }
}
