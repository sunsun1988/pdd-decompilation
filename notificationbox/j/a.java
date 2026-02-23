package com.xunmeng.pinduoduo.notificationbox.j;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static boolean a(View view, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, int i, RecyclerView recyclerView2) {
        int i2;
        int top = view.getTop() + ((View) recyclerView.getParent().getParent()).getTop() + recyclerView.getTop();
        int bottom = view.getBottom();
        int height = recyclerView.getHeight();
        if (top < 0) {
            i2 = -top;
        } else {
            i2 = 0;
        }
        int max = height - Math.max(0, bottom - recyclerView2.getHeight());
        View findViewByPosition = linearLayoutManager.findViewByPosition(i);
        if (findViewByPosition != null && findViewByPosition.getWidth() != 0 && findViewByPosition.getHeight() != 0) {
            int top2 = findViewByPosition.getTop();
            int bottom2 = findViewByPosition.getBottom();
            if (((Math.min(max, bottom2) - Math.max(i2, top2)) * 1.0f) / findViewByPosition.getHeight() >= 0.75f) {
                return true;
            }
        }
        return false;
    }
}
