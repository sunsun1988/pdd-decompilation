package com.xunmeng.pinduoduo.social.common.view.switchpanel.input;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends RecyclerView.ItemDecoration {
    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int dip2px;
        if (((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition() == p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(recyclerView.getAdapter()).h(g.f22202a).j(0)) - 1) {
            dip2px = 0;
        } else {
            dip2px = ScreenUtil.dip2px(6.0f);
        }
        rect.set(0, 0, 0, dip2px);
    }
}
