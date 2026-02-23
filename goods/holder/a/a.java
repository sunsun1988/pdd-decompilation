package com.xunmeng.pinduoduo.goods.holder.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.holder.z;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder a(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, Map<Object, RecyclerView.ViewHolder> map) {
        View inflate;
        if (com.xunmeng.pinduoduo.goods.g.a.b() != 0) {
            inflate = com.xunmeng.pinduoduo.goods.f.b.a.b(layoutInflater, viewGroup, "goods_detail_layout_product_detail_slider", R.layout.pdd_res_0x7f0c07b6);
        } else {
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07b6, viewGroup, false);
        }
        z zVar = new z(m(), inflate);
        if (map != null) {
            l.I(map, "GoodsDetail.ProductDetailBanner", zVar);
        }
        return zVar;
    }
}
