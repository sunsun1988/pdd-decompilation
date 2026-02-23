package com.xunmeng.pinduoduo.app_default_home.a;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.h;
import com.xunmeng.pinduoduo.app_default_home.a.b.d;
import com.xunmeng.pinduoduo.app_default_home.util.i;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static int a(boolean z, String str, d dVar, RecyclerView recyclerView) {
        int r;
        int d;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition;
        int e;
        if (z && !TextUtils.isEmpty(str) && dVar != null && recyclerView != null && (r = i.r(str, dVar)) >= 0 && (d = dVar.d() + r) < dVar.getItemCount() && (findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(d)) != null) {
            View view = findViewHolderForAdapterPosition.itemView;
            if ((view.getLayoutParams() instanceof StaggeredGridLayoutManager.b) && (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).getSpanCount() == 2 && (e = ((StaggeredGridLayoutManager.b) view.getLayoutParams()).e()) >= 0) {
                if (e == 0) {
                    return r + 2;
                }
                return r + 1;
            }
            return -1;
        }
        return -1;
    }

    public static boolean b(AlmightyClientService almightyClientService, String str) {
        h pluginState = almightyClientService.getPluginState(str);
        if (pluginState != null && pluginState.f1814a == 1) {
            return true;
        }
        return false;
    }
}
