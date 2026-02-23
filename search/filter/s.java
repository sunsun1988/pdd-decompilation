package com.xunmeng.pinduoduo.search.filter;

import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s {
    public static int a(com.xunmeng.pinduoduo.search.filter.b.a aVar) {
        if (aVar == null) {
            return 0;
        }
        if (aVar.d() == 0) {
            int u = (com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.c()) / 3) + 1;
            if (aVar.d() == 0) {
                u++;
            }
            return ScreenUtil.dip2px((u * 38) + 46 + ((u - 1) * 4));
        } else if (3 == aVar.d()) {
            int u2 = (com.xunmeng.pinduoduo.aop_defensor.l.u(aVar.f().getItems()) / 3) + 1;
            return ScreenUtil.dip2px((u2 * 38) + 46 + ((u2 - 1) * 4));
        } else {
            return 0;
        }
    }

    public static int b(View view) {
        if (view == null) {
            return 0;
        }
        view.getLocationOnScreen(new int[2]);
        Rect rect = new Rect();
        view.getLocalVisibleRect(rect);
        return rect.bottom - rect.top;
    }

    public static int c(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        return -1;
    }

    public static int d(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        return -1;
    }
}
