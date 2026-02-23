package com.xunmeng.pinduoduo.image_search.d;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.image_search.j.i;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends RecyclerView.ViewHolder {
    private com.xunmeng.pinduoduo.app_search_common.c.b c;

    public void a(i iVar) {
        this.c.c(iVar.K());
    }

    public g(View view, com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        super(view);
        com.xunmeng.pinduoduo.app_search_common.c.b bVar = new com.xunmeng.pinduoduo.app_search_common.c.b((ViewStub) view.findViewById(R.id.pdd_res_0x7f091ea8));
        this.c = bVar;
        bVar.b = gVar;
    }

    public static g b(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        return new g(layoutInflater.inflate(R.layout.pdd_res_0x7f0c029d, viewGroup, false), gVar);
    }
}
