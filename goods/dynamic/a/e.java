package com.xunmeng.pinduoduo.goods.dynamic.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsImportSection;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.z.ac;
import com.xunmeng.pinduoduo.util.ItemFlex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends com.xunmeng.pinduoduo.goods.holder.a.b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public void d(RecyclerView.ViewHolder viewHolder, int i, ItemFlex itemFlex, com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.goods.dynamic.section.h) {
            ((com.xunmeng.pinduoduo.goods.dynamic.section.h) viewHolder).a(ab.k(mVar), productDetailFragment, viewHolder.itemView);
        }
    }

    public static boolean e(com.xunmeng.pinduoduo.goods.model.m mVar) {
        GoodsImportSection k = ab.k(mVar);
        if (k != null && k.getLogisticsInfo() != null) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return ac.c(6205974);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    protected RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new com.xunmeng.pinduoduo.goods.dynamic.section.h(m(), layoutInflater.inflate(R.layout.pdd_res_0x7f0c0769, viewGroup, false));
    }
}
