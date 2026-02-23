package com.xunmeng.pinduoduo.goods.h.a;

import android.content.Context;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return e(i, viewGroup, layoutInflater, new com.xunmeng.pinduoduo.goods.holder.b.c(), "goods_detail_icon_text_common_cell");
    }

    public RecyclerView.ViewHolder e(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.goods.holder.b.c cVar, String str) {
        int i2 = com.xunmeng.pinduoduo.goods.h.b.a.b;
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            i2 = com.xunmeng.pinduoduo.goods.h.b.a.f15882a;
        }
        Context context = viewGroup.getContext();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        View g = com.xunmeng.pinduoduo.goods.h.b.a.g(context, R.layout.pdd_res_0x7f0c07d7, i2);
        com.xunmeng.pinduoduo.goods.f.a.g(context, str, elapsedRealtime);
        return new com.xunmeng.pinduoduo.goods.h.b.a(g, cVar, str);
    }
}
