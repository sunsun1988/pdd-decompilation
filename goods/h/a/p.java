package com.xunmeng.pinduoduo.goods.h.a;

import android.content.Context;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.holder.b.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        Context context = viewGroup.getContext();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (com.xunmeng.pinduoduo.goods.util.j.p()) {
            View g = com.xunmeng.pinduoduo.goods.h.b.a.g(context, R.layout.pdd_res_0x7f0c0795, -2);
            com.xunmeng.pinduoduo.goods.f.a.g(context, "goods_detail_item_product_phone_attributes_icon_v2", elapsedRealtime);
            return new com.xunmeng.pinduoduo.goods.h.b.a(g, new com.xunmeng.pinduoduo.goods.holder.b.a.b(), "goods_detail_item_product_phone_attributes_icon_v2");
        }
        View g2 = com.xunmeng.pinduoduo.goods.h.b.a.g(context, R.layout.pdd_res_0x7f0c0792, com.xunmeng.pinduoduo.goods.h.b.a.f);
        com.xunmeng.pinduoduo.goods.f.a.g(context, "goods_detail_item_product_phone_attributes_icon_v2", elapsedRealtime);
        return new com.xunmeng.pinduoduo.goods.h.b.a(g2, new x(), "goods_detail_item_product_phone_attributes_icon_v2");
    }
}
