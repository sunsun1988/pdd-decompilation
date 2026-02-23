package com.xunmeng.pinduoduo.classification.g;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends EmptyHolder {
    private com.xunmeng.pinduoduo.app_search_common.c.b c;

    public void a(com.xunmeng.pinduoduo.app_search_common.filter.a aVar) {
        this.c.c(aVar.j());
    }

    public d(View view, com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        super(view);
        com.xunmeng.pinduoduo.app_search_common.c.b bVar = new com.xunmeng.pinduoduo.app_search_common.c.b((ViewStub) view.findViewById(R.id.pdd_res_0x7f091ea8));
        this.c = bVar;
        bVar.b = gVar;
    }

    public static d b(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c00cb, viewGroup, false), gVar);
    }
}
