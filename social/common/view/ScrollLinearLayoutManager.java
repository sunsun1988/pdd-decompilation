package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.graphics.PointF;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ScrollLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public static final float f22169a = com.xunmeng.pinduoduo.basekit.commonutil.b.g(Configuration.getInstance().getConfiguration("timeline.moments_rv_scroll_speed", "0.03"), 0.03f);
    public float b;
    private boolean e;

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (!this.e) {
            return false;
        }
        return super.canScrollVertically();
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        android.support.v7.widget.aa aaVar = new android.support.v7.widget.aa(recyclerView.getContext()) { // from class: com.xunmeng.pinduoduo.social.common.view.ScrollLinearLayoutManager.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public float j(DisplayMetrics displayMetrics) {
                if (ScrollLinearLayoutManager.this.b < 1.0E-5d) {
                    ScrollLinearLayoutManager.this.b = ScrollLinearLayoutManager.f22169a;
                }
                return ScrollLinearLayoutManager.this.b / ScreenUtil.getDisplayDensity();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public int l(int i2) {
                if (i2 > 4000) {
                    i2 = 4000;
                }
                return super.l(i2);
            }

            @Override // android.support.v7.widget.RecyclerView.n
            public PointF v(int i2) {
                return ScrollLinearLayoutManager.this.computeScrollVectorForPosition(i2);
            }

            @Override // android.support.v7.widget.aa
            protected int n() {
                return -1;
            }
        };
        aaVar.u(i);
        startSmoothScroll(aaVar);
    }

    public ScrollLinearLayoutManager(Context context) {
        super(context);
        this.e = true;
        this.b = 0.0f;
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (IndexOutOfBoundsException e) {
            PLog.logI("ScrollLinearLayoutManager", "onLayoutChildren Exception, " + e.toString(), "0");
        }
    }

    public void c(boolean z) {
        this.e = z;
    }

    public void d(float f) {
        this.b = f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.LinearLayoutManager
    public int getExtraLayoutSpace(RecyclerView.State state) {
        return 1000;
    }
}
