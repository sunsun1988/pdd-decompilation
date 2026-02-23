package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class MallTabPageView extends MallBaseTabPageView {
    protected com.xunmeng.pinduoduo.mall.q.h aC;
    protected ImpressionTracker aD;
    protected Context aE;

    public abstract RecyclerView getScrollView();

    public void aF() {
        com.xunmeng.pinduoduo.mall.q.h hVar = this.aC;
        if (hVar != null) {
            hVar.g();
        }
    }

    public void aG() {
        com.xunmeng.pinduoduo.mall.q.h hVar = this.aC;
        if (hVar != null) {
            hVar.h();
        }
    }

    public void f(boolean z) {
        ImpressionTracker impressionTracker = this.aD;
        if (impressionTracker != null) {
            if (z) {
                if (!impressionTracker.isStarted()) {
                    this.aD.startTracking();
                }
            } else if (impressionTracker.isStarted()) {
                this.aD.stopTracking();
            }
        }
    }

    public MallTabPageView(Context context) {
        super(context);
        this.aE = context;
    }

    protected void d(WeakReference<BaseFragment> weakReference) {
    }

    public void e(boolean z) {
    }
}
