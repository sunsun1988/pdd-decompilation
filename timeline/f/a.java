package com.xunmeng.pinduoduo.timeline.f;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23121a;
    private final int b = ScreenUtil.dip2px(8.0f);

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!com.android.efix.d.c(new Object[]{rect, view, recyclerView, state}, this, f23121a, false, 23515).f1422a && (recyclerView.getAdapter() instanceof com.xunmeng.pinduoduo.timeline.c.a) && recyclerView.getChildAdapterPosition(view) == 0) {
            rect.set(this.b, 0, 0, 0);
        }
    }
}
