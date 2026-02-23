package com.xunmeng.pinduoduo.image_search.widget.sheet;

import android.support.design.widget.CoordinatorLayout;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    public static void a(View view, RecyclerView recyclerView) {
        CoordinatorLayout.b p;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof CoordinatorLayout.d) && (p = ((CoordinatorLayout.d) layoutParams).p()) != null && (p instanceof CustomBottomSheetBehavior)) {
            ((CustomBottomSheetBehavior) p).u(recyclerView);
        }
    }
}
