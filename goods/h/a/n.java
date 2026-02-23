package com.xunmeng.pinduoduo.goods.h.a;

import android.content.Context;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.holder.b.al;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        int i2 = com.xunmeng.pinduoduo.goods.h.b.a.b;
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            i2 = com.xunmeng.pinduoduo.goods.h.b.a.f15882a;
        }
        Context context = viewGroup.getContext();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        View g = com.xunmeng.pinduoduo.goods.h.b.a.g(context, R.layout.pdd_res_0x7f0c07df, i2);
        com.xunmeng.pinduoduo.goods.f.a.g(context, "goods_detail_section_sale_service_rule", elapsedRealtime);
        return new com.xunmeng.pinduoduo.goods.h.b.a(g, new al(), "goods_detail_section_sale_service_rule");
    }
}
