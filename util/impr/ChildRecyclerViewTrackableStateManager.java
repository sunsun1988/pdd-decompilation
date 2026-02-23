package com.xunmeng.pinduoduo.util.impr;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChildRecyclerViewTrackableStateManager {
    private static final long MIN_CHECK_INTERVAL = 300;
    private boolean fixTracking;
    private PDDFragment fragment;
    private com.xunmeng.pinduoduo.base.lifecycle.a fvcListener;
    private ImpressionTracker impressionTracker;
    private long lastScrollCheckTime = 0;
    private View.OnAttachStateChangeListener onGoodsListAttachStateChangeListener;
    private RecyclerView.OnScrollListener onParentRecyclerViewScrollListener;
    private RecyclerView parentRecyclerView;
    private RecyclerView recyclerView;

    public void init(ImpressionTracker impressionTracker, RecyclerView recyclerView) {
        if (this.parentRecyclerView != null && this.fragment != null) {
            this.impressionTracker = impressionTracker;
            this.recyclerView = recyclerView;
            recyclerView.addOnAttachStateChangeListener(this.onGoodsListAttachStateChangeListener);
        }
    }

    public void init(ImpressionTracker impressionTracker, RecyclerView recyclerView, RecyclerView recyclerView2, PDDFragment pDDFragment) {
        this.impressionTracker = impressionTracker;
        this.recyclerView = recyclerView;
        this.parentRecyclerView = recyclerView2;
        this.fragment = pDDFragment;
        recyclerView.addOnAttachStateChangeListener(this.onGoodsListAttachStateChangeListener);
    }

    public ChildRecyclerViewTrackableStateManager() {
        boolean z = false;
        this.fixTracking = (NewAppConfig.debuggable() || AbTest.instance().isFlowControl("ab_recycleview_impr_5970", false)) ? true : true;
        this.onParentRecyclerViewScrollListener = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0 && ChildRecyclerViewTrackableStateManager.this.impressionTracker != null && ChildRecyclerViewTrackableStateManager.this.fragment != null && ChildRecyclerViewTrackableStateManager.this.fragment.hasBecomeVisible()) {
                    if (ChildRecyclerViewTrackableStateManager.this.fixTracking) {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.startOrContinueTracking();
                    } else {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.startTracking();
                    }
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - ChildRecyclerViewTrackableStateManager.this.lastScrollCheckTime >= ChildRecyclerViewTrackableStateManager.MIN_CHECK_INTERVAL && ChildRecyclerViewTrackableStateManager.this.fragment != null && ChildRecyclerViewTrackableStateManager.this.impressionTracker != null && ChildRecyclerViewTrackableStateManager.this.fragment.hasBecomeVisible()) {
                    if (ChildRecyclerViewTrackableStateManager.this.fixTracking) {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.startOrContinueTracking();
                    } else {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.startTracking();
                    }
                    ChildRecyclerViewTrackableStateManager.this.lastScrollCheckTime = currentTimeMillis;
                }
            }
        };
        this.fvcListener = new com.xunmeng.pinduoduo.base.lifecycle.a() { // from class: com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager.2
            @Override // com.xunmeng.pinduoduo.base.lifecycle.a
            public void S(boolean z2, VisibleType visibleType) {
                if (ChildRecyclerViewTrackableStateManager.this.impressionTracker == null) {
                    return;
                }
                if (z2) {
                    if (ChildRecyclerViewTrackableStateManager.this.fixTracking) {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.startOrContinueTracking();
                        return;
                    } else {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.startTracking();
                        return;
                    }
                }
                ChildRecyclerViewTrackableStateManager.this.impressionTracker.stopTracking();
            }
        };
        this.onGoodsListAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (ChildRecyclerViewTrackableStateManager.this.parentRecyclerView != null && ChildRecyclerViewTrackableStateManager.this.fragment != null && ChildRecyclerViewTrackableStateManager.this.impressionTracker != null) {
                    if (ChildRecyclerViewTrackableStateManager.this.fragment.hasBecomeVisible()) {
                        if (ChildRecyclerViewTrackableStateManager.this.fixTracking) {
                            ChildRecyclerViewTrackableStateManager.this.impressionTracker.startOrContinueTracking();
                        } else {
                            ChildRecyclerViewTrackableStateManager.this.impressionTracker.startTracking();
                        }
                    }
                    ChildRecyclerViewTrackableStateManager.this.fragment.addFVCListener(ChildRecyclerViewTrackableStateManager.this.fvcListener);
                    ChildRecyclerViewTrackableStateManager.this.parentRecyclerView.addOnScrollListener(ChildRecyclerViewTrackableStateManager.this.onParentRecyclerViewScrollListener);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (ChildRecyclerViewTrackableStateManager.this.parentRecyclerView != null && ChildRecyclerViewTrackableStateManager.this.fragment != null && ChildRecyclerViewTrackableStateManager.this.impressionTracker != null) {
                    if (ChildRecyclerViewTrackableStateManager.this.fragment.hasBecomeVisible()) {
                        ChildRecyclerViewTrackableStateManager.this.impressionTracker.stopTracking();
                    }
                    ChildRecyclerViewTrackableStateManager.this.fragment.removeFVCListener(ChildRecyclerViewTrackableStateManager.this.fvcListener);
                    ChildRecyclerViewTrackableStateManager.this.parentRecyclerView.removeOnScrollListener(ChildRecyclerViewTrackableStateManager.this.onParentRecyclerViewScrollListener);
                }
            }
        };
    }

    public void setBindFragment(PDDFragment pDDFragment) {
        this.fragment = pDDFragment;
    }

    public void setParentRecyclerView(RecyclerView recyclerView) {
        this.parentRecyclerView = recyclerView;
    }
}
