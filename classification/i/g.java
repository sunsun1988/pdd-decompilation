package com.xunmeng.pinduoduo.classification.i;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends DefaultOnScreenCalculator {
    @Override // com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator, com.xunmeng.pinduoduo.util.impr.OnScreenCalculator
    public boolean isOnScreen(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, RecyclerView.Adapter adapter, int i) {
        int min;
        int max;
        int width;
        View findViewByPosition = linearLayoutManager.findViewByPosition(i);
        if (findViewByPosition == null || findViewByPosition.getWidth() == 0 || findViewByPosition.getHeight() == 0) {
            return false;
        }
        double d = 0.75d;
        if (recyclerView.findContainingViewHolder(findViewByPosition) instanceof com.xunmeng.pinduoduo.classification.f.c) {
            d = 0.1d;
        }
        if (recyclerView.getWidth() == 0 || recyclerView.getHeight() == 0) {
            return false;
        }
        int orientation = linearLayoutManager.getOrientation();
        if (orientation != 0) {
            if (orientation != 1) {
                min = 0;
                max = 0;
                width = 0;
            } else {
                min = Math.min(recyclerView.getHeight(), findViewByPosition.getBottom());
                max = Math.max(0, findViewByPosition.getTop());
                width = findViewByPosition.getHeight();
            }
        } else {
            min = Math.min(recyclerView.getWidth(), findViewByPosition.getRight());
            max = Math.max(0, findViewByPosition.getLeft());
            width = findViewByPosition.getWidth();
        }
        if (((min - max) * 1.0f) / width < d) {
            return false;
        }
        return true;
    }
}
