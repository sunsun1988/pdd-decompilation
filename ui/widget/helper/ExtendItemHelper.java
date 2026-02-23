package com.xunmeng.pinduoduo.ui.widget.helper;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ExtendItemHelper {
    public static void extendRecycler(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        extendRecycler(recyclerView, new SimpleExtendItemCallback());
    }

    public static void extendRecycler(RecyclerView recyclerView, ItemTouchHelperExtension.Callback callback) {
        if (recyclerView != null && callback != null) {
            new ItemTouchHelperExtension(callback).attachToRecyclerView(recyclerView);
        }
    }
}
