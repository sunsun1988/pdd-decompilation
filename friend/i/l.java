package com.xunmeng.pinduoduo.friend.i;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15463a;
    public int b;

    public void c(RecyclerView recyclerView, int i) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ws\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(childLayoutPosition), Integer.valueOf(childLayoutPosition2));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wt\u0005\u0007%s", "0", Integer.valueOf(i));
        if (recyclerView.getChildCount() == 0) {
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
            return;
        }
        if (i < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i);
        } else if (i <= childLayoutPosition2) {
            int i2 = i - childLayoutPosition;
            if (i2 >= 0 && i2 < recyclerView.getChildCount()) {
                int top = recyclerView.getChildAt(i2).getTop();
                recyclerView.smoothScrollBy(0, top);
                PLog.logI("ScrollSpecPosHelper", "top=%s", "0", Integer.valueOf(top));
            }
        } else {
            recyclerView.smoothScrollToPosition(childLayoutPosition2);
            this.b = i;
            this.f15463a = true;
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.friend.i.l.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i3) {
                super.onScrollStateChanged(recyclerView2, i3);
                if (l.this.f15463a && i3 == 0) {
                    recyclerView2.removeOnScrollListener(this);
                    l.this.f15463a = false;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073wk\u0005\u0007%s", "0", Integer.valueOf(l.this.b));
                    l lVar = l.this;
                    lVar.c(recyclerView2, lVar.b);
                }
            }
        });
    }
}
