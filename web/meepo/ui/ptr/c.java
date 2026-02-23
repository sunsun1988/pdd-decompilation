package com.xunmeng.pinduoduo.web.meepo.ui.ptr;

import android.os.Build;
import android.view.View;
import android.widget.AbsListView;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class c implements b {
    public static boolean a(View view) {
        if (Build.VERSION.SDK_INT < 14) {
            if (view instanceof AbsListView) {
                AbsListView absListView = (AbsListView) view;
                if (absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop())) {
                    return true;
                }
                return false;
            } else if (view.getScrollY() > 0) {
                return true;
            } else {
                return false;
            }
        }
        return view.canScrollVertically(-1);
    }

    public static boolean b(UPtrFrameLayout uPtrFrameLayout, View view, View view2) {
        return !a(view);
    }
}
