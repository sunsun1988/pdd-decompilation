package com.xunmeng.pinduoduo.goods.z;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends DefaultOnScreenCalculator {
    @Override // com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator, com.xunmeng.pinduoduo.util.impr.OnScreenCalculator
    public boolean isOnScreen(RecyclerView recyclerView, StaggeredGridLayoutManager staggeredGridLayoutManager, RecyclerView.Adapter adapter, int i) {
        int t;
        if ((adapter instanceof k) && (t = ((k) adapter).t(i)) > 0) {
            return a(recyclerView, staggeredGridLayoutManager, adapter, i, t);
        }
        return super.isOnScreen(recyclerView, staggeredGridLayoutManager, adapter, i);
    }

    private boolean a(RecyclerView recyclerView, StaggeredGridLayoutManager staggeredGridLayoutManager, RecyclerView.Adapter adapter, int i, int i2) {
        int width;
        int min;
        int max;
        int width2;
        View findViewByPosition = staggeredGridLayoutManager.findViewByPosition(i);
        if (findViewByPosition == null || findViewByPosition.getWidth() == 0 || findViewByPosition.getHeight() == 0 || recyclerView.getWidth() == 0 || recyclerView.getHeight() == 0) {
            return false;
        }
        int orientation = staggeredGridLayoutManager.getOrientation();
        if (orientation != 0) {
            if (orientation != 1) {
                min = 0;
                width = 0;
                width2 = 0;
                max = 0;
            } else {
                width = recyclerView.getHeight();
                min = Math.min(recyclerView.getHeight(), findViewByPosition.getBottom());
                max = Math.max(0, findViewByPosition.getTop());
                width2 = findViewByPosition.getHeight();
            }
        } else {
            width = recyclerView.getWidth();
            min = Math.min(recyclerView.getWidth(), findViewByPosition.getRight());
            max = Math.max(0, findViewByPosition.getLeft());
            width2 = findViewByPosition.getWidth();
        }
        int i3 = min - max;
        if (i3 < i2 && width2 > 0 && width > 0) {
            if ((max != 0 || min != width) && i3 < width2) {
                return false;
            }
            return true;
        } else if (i3 < i2) {
            return false;
        } else {
            return true;
        }
    }
}
