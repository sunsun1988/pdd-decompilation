package com.xunmeng.pinduoduo.util.impr;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import com.xunmeng.pinduoduo.widget.h;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DefaultOnScreenCalculator implements OnScreenCalculator {
    @Override // com.xunmeng.pinduoduo.util.impr.OnScreenCalculator
    public boolean isOnScreen(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, RecyclerView.Adapter adapter, int i) {
        int min;
        int max;
        int width;
        View findViewByPosition = linearLayoutManager.findViewByPosition(i);
        if (findViewByPosition == null || findViewByPosition.getWidth() == 0 || findViewByPosition.getHeight() == 0 || recyclerView.getWidth() == 0 || recyclerView.getHeight() == 0) {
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
        if (((min - max) * 1.0f) / width < 0.75d) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.OnScreenCalculator
    public boolean isOnScreen(RecyclerView recyclerView, StaggeredGridLayoutManager staggeredGridLayoutManager, RecyclerView.Adapter adapter, int i) {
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
        if (width2 > 0 && width > 0 && (width * 1.0f) / width2 < 0.75d) {
            if (max != 0 || min != width) {
                return false;
            }
            return true;
        } else if (((min - max) * 1.0f) / width2 < 0.75d) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.OnScreenCalculator
    public boolean isOnScreen(RecyclerView recyclerView, h hVar, RecyclerView.Adapter adapter, int i) {
        int min;
        int max;
        int width;
        View findViewByPosition = hVar.findViewByPosition(i);
        if (findViewByPosition == null || findViewByPosition.getWidth() == 0 || findViewByPosition.getHeight() == 0 || recyclerView.getWidth() == 0 || recyclerView.getHeight() == 0) {
            return false;
        }
        int orientation = hVar.getOrientation();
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
        if (((min - max) * 1.0f) / width < 0.75d) {
            return false;
        }
        return true;
    }
}
