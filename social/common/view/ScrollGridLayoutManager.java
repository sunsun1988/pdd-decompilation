package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.graphics.PointF;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ScrollGridLayoutManager extends GridLayoutManager {
    public static final float i = com.xunmeng.pinduoduo.basekit.commonutil.b.g(Configuration.getInstance().getConfiguration("timeline.moments_rv_scroll_speed", "0.03"), 0.03f);
    public float j;
    private boolean k;

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (!this.k) {
            return false;
        }
        return super.canScrollVertically();
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i2) {
        android.support.v7.widget.aa aaVar = new android.support.v7.widget.aa(recyclerView.getContext()) { // from class: com.xunmeng.pinduoduo.social.common.view.ScrollGridLayoutManager.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public float j(DisplayMetrics displayMetrics) {
                if (ScrollGridLayoutManager.this.j < 1.0E-5d) {
                    ScrollGridLayoutManager.this.j = ScrollGridLayoutManager.i;
                }
                return ScrollGridLayoutManager.this.j / ScreenUtil.getDisplayDensity();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public int l(int i3) {
                if (i3 > 4000) {
                    i3 = 4000;
                }
                return super.l(i3);
            }

            @Override // android.support.v7.widget.RecyclerView.n
            public PointF v(int i3) {
                return ScrollGridLayoutManager.this.computeScrollVectorForPosition(i3);
            }

            @Override // android.support.v7.widget.aa
            protected int n() {
                return -1;
            }
        };
        aaVar.u(i2);
        startSmoothScroll(aaVar);
    }

    public ScrollGridLayoutManager(Context context, int i2) {
        super(context, i2);
        this.k = true;
        this.j = 0.0f;
    }

    @Override // android.support.v7.widget.GridLayoutManager, android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (IndexOutOfBoundsException e) {
            PLog.e("ScrollGridLayoutManager", "onLayoutChildren Exception", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.LinearLayoutManager
    public int getExtraLayoutSpace(RecyclerView.State state) {
        return 1000;
    }
}
