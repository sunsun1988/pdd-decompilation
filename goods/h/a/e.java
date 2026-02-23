package com.xunmeng.pinduoduo.goods.h.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        final int i2;
        View g;
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            i2 = com.xunmeng.pinduoduo.goods.h.b.a.f15882a;
        } else {
            i2 = com.xunmeng.pinduoduo.goods.h.b.a.b;
        }
        final Context context = viewGroup.getContext();
        if (com.xunmeng.pinduoduo.goods.g.a.b() != 0) {
            g = com.xunmeng.pinduoduo.goods.f.b.a.a(layoutInflater, viewGroup, "goods_detail_section_coupon_simplify", new com.xunmeng.pinduoduo.goods.f.b.b(context, i2) { // from class: com.xunmeng.pinduoduo.goods.h.a.f
                private final Context b;
                private final int c;

                @Override // com.xunmeng.pinduoduo.goods.f.b.b
                public View a() {
                    View g2;
                    g2 = com.xunmeng.pinduoduo.goods.h.b.a.g(this.b, R.layout.pdd_res_0x7f0c07cf, this.c);
                    return g2;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = context;
                    this.c = i2;
                }
            });
        } else {
            g = com.xunmeng.pinduoduo.goods.h.b.a.g(context, R.layout.pdd_res_0x7f0c07cf, i2);
        }
        return new com.xunmeng.pinduoduo.goods.h.b.a(g, new com.xunmeng.pinduoduo.goods.holder.b.d(m()), "goods_detail_section_coupon_simplify");
    }
}
