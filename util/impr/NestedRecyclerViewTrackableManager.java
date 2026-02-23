package com.xunmeng.pinduoduo.util.impr;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class NestedRecyclerViewTrackableManager extends RecyclerViewTrackableManager {
    private ViewGroup mOuterVisibleContainer;
    private int mVisibleBottom;
    private int mVisibleTop;

    @Override // com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager, com.xunmeng.pinduoduo.util.impr.TrackableManager
    public List<Trackable> getVisibleTrackable() {
        int i;
        int i2;
        try {
            if (isRecyclerViewOnScreen(this.mRecyclerView)) {
                RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    i2 = linearLayoutManager.findFirstVisibleItemPosition();
                    i = linearLayoutManager.findLastVisibleItemPosition();
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    int[] findOnScreenPositionRange = ImprUtil.findOnScreenPositionRange((StaggeredGridLayoutManager) layoutManager);
                    if (findOnScreenPositionRange[0] != Integer.MAX_VALUE && findOnScreenPositionRange[1] != Integer.MIN_VALUE) {
                        i2 = findOnScreenPositionRange[0];
                        i = findOnScreenPositionRange[1];
                    } else {
                        i = -1;
                        i2 = -1;
                    }
                } else {
                    throw new IllegalArgumentException("unsupported LayoutManager");
                }
                if (i2 != -1 && i != -1) {
                    int visibleTop = getVisibleTop();
                    int visibleBottom = getVisibleBottom();
                    ArrayList arrayList = new ArrayList();
                    while (i2 <= i) {
                        RecyclerView.ViewHolder findViewHolderForLayoutPosition = this.mRecyclerView.findViewHolderForLayoutPosition(i2);
                        if (findViewHolderForLayoutPosition != null && findViewHolderForLayoutPosition.itemView.getHeight() > 0) {
                            View view = findViewHolderForLayoutPosition.itemView;
                            if (visibleTop <= view.getTop() || visibleBottom >= view.getBottom()) {
                                arrayList.add(Integer.valueOf(i2));
                            }
                        }
                        i2++;
                    }
                    return this.mTrack.findTrackables(arrayList);
                }
                return null;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager
    protected List<Integer> getVisiblePositions() {
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return getVisiblePositionsInLinearLayout((LinearLayoutManager) layoutManager);
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return getVisiblePositionsInStaggerLayout((StaggeredGridLayoutManager) layoutManager);
        }
        throw new IllegalArgumentException("UnSupported LayoutManager");
    }

    @Override // com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager
    protected boolean isRecyclerViewOnScreen(RecyclerView recyclerView) {
        if (this.mVisibleTop >= 0 && this.mVisibleBottom > 0) {
            return true;
        }
        return false;
    }

    public void updateListVisibleSection() {
        if (this.mOuterVisibleContainer == null) {
            return;
        }
        int[] computeChildVisibleSection = ImprUtil.computeChildVisibleSection(this.mRecyclerView, this.mOuterVisibleContainer);
        this.mVisibleTop = computeChildVisibleSection[0];
        this.mVisibleBottom = computeChildVisibleSection[1];
    }

    public NestedRecyclerViewTrackableManager(RecyclerView recyclerView, RecyclerView.Adapter adapter, ITrack iTrack) {
        super(recyclerView, adapter, iTrack);
        this.mVisibleTop = 0;
        this.mVisibleBottom = 0;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager
    protected List<Integer> getVisiblePositionsInLinearLayout(LinearLayoutManager linearLayoutManager) {
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition != -1 && findLastVisibleItemPosition != -1) {
            ArrayList arrayList = new ArrayList();
            while (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                if (isOnScreen(this.mRecyclerView, linearLayoutManager, findFirstVisibleItemPosition)) {
                    arrayList.add(Integer.valueOf(findFirstVisibleItemPosition));
                }
                findFirstVisibleItemPosition++;
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager
    protected List<Integer> getVisiblePositionsInStaggerLayout(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        int[] findOnScreenPositionRange = ImprUtil.findOnScreenPositionRange(staggeredGridLayoutManager);
        int i = findOnScreenPositionRange[0];
        int i2 = findOnScreenPositionRange[1];
        if (i != Integer.MAX_VALUE && i2 != Integer.MIN_VALUE) {
            ArrayList arrayList = new ArrayList();
            while (i <= i2) {
                if (isOnScreen(this.mRecyclerView, staggeredGridLayoutManager, i)) {
                    arrayList.add(Integer.valueOf(i));
                }
                i++;
            }
            return arrayList;
        }
        return null;
    }

    public void setOuterVisibleContainer(ViewGroup viewGroup) {
        this.mOuterVisibleContainer = viewGroup;
    }

    public int getVisibleBottom() {
        return this.mVisibleBottom;
    }

    public int getVisibleTop() {
        return this.mVisibleTop;
    }
}
