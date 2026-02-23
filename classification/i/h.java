package com.xunmeng.pinduoduo.classification.i;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static List<Integer> a(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView recyclerView2, float f) {
        RecyclerView.ViewHolder findContainingViewHolder;
        ArrayList arrayList = new ArrayList();
        if (recyclerView != null && viewHolder != null && recyclerView2 != null && viewHolder.itemView.getTop() < recyclerView.getMeasuredHeight() && viewHolder.itemView.getBottom() > 0) {
            int childCount = recyclerView2.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView2.getChildAt(i);
                if (childAt != null && (findContainingViewHolder = recyclerView2.findContainingViewHolder(childAt)) != null) {
                    int measuredHeight = findContainingViewHolder.itemView.getMeasuredHeight();
                    if (((Math.min(recyclerView.getHeight(), d(recyclerView, findContainingViewHolder.itemView)) - Math.max(0, c(recyclerView, findContainingViewHolder.itemView))) * 1.0f) / measuredHeight >= 0.75f) {
                        arrayList.add(Integer.valueOf(findContainingViewHolder.getAdapterPosition()));
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<Integer> b(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView recyclerView2) {
        return a(recyclerView, viewHolder, recyclerView2, 0.75f);
    }

    public static int c(RecyclerView recyclerView, View view) {
        int top = view.getTop();
        if (view == recyclerView) {
            return 0;
        }
        return top + c(recyclerView, (View) view.getParent());
    }

    public static int d(RecyclerView recyclerView, View view) {
        return c(recyclerView, view) + view.getMeasuredHeight();
    }
}
