package com.xunmeng.pinduoduo.home.base.b;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ViewHolder {
    public static a a(ViewGroup viewGroup) {
        View view = new View(viewGroup.getContext());
        StaggeredGridLayoutManager.b bVar = new StaggeredGridLayoutManager.b(-1, 1);
        bVar.height = b();
        bVar.c(true);
        view.setLayoutParams(bVar);
        return new a(view);
    }

    public static int b() {
        return ScreenUtil.dip2px(39.0f) + 1;
    }

    public a(View view) {
        super(view);
    }
}
