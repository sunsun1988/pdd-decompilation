package com.xunmeng.pinduoduo.util.impr;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ChildRecyclerViewTrackableManager extends RecyclerViewTrackableManager {
    private static final String TAG = "ChildRecyclerViewTrackableManager";
    private boolean isInsideNestedScrollContainer;
    private float minVisibleRatio;
    private ViewGroup parentScrollContainer;

    @Override // com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager
    protected boolean isRecyclerViewOnScreen(RecyclerView recyclerView) {
        if (this.parentScrollContainer == null) {
            this.parentScrollContainer = ImprUtil.findParentViewOfType(recyclerView, RecyclerView.class);
        }
        if (this.parentScrollContainer == null || recyclerView.getHeight() == 0) {
            return false;
        }
        int[] computeChildVisibleSection = ImprUtil.computeChildVisibleSection(recyclerView, this.parentScrollContainer);
        int i = computeChildVisibleSection[0];
        int i2 = computeChildVisibleSection[1];
        if (i2 <= 0 || ((i2 - i) * 1.0f) / recyclerView.getHeight() < this.minVisibleRatio) {
            return false;
        }
        return true;
    }

    public ChildRecyclerViewTrackableManager(RecyclerView recyclerView, RecyclerView.Adapter adapter, ITrack iTrack) {
        super(recyclerView, adapter, iTrack);
        this.isInsideNestedScrollContainer = false;
        this.minVisibleRatio = 0.9f;
    }

    private int findVisibleTop(View view) {
        int top = view.getTop();
        for (ViewParent parent = view.getParent(); parent != null && parent != this.parentScrollContainer; parent = parent.getParent()) {
            top += ((ViewGroup) parent).getTop();
        }
        return top;
    }

    public void setIsInsideNestedScrollContainer(boolean z) {
        this.isInsideNestedScrollContainer = z;
    }

    public void setMinVisibleRatio(float f) {
        this.minVisibleRatio = f;
    }
}
