package com.xunmeng.pinduoduo.goods.holder.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.holder.ae;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends b {
    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return com.xunmeng.pinduoduo.goods.z.a.c((ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b, com.xunmeng.pinduoduo.goods.dynamic.d.b
    public List<com.xunmeng.pinduoduo.goods.dynamic.d.b> h() {
        return Collections.singletonList(new com.xunmeng.pinduoduo.goods.dynamic.d.c(16452097, com.xunmeng.pinduoduo.goods.z.h.a()));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.a.b
    public RecyclerView.ViewHolder a(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, Map<Object, RecyclerView.ViewHolder> map) {
        View inflate;
        if (com.xunmeng.pinduoduo.goods.g.a.b() != 0) {
            inflate = com.xunmeng.pinduoduo.goods.f.b.a.b(layoutInflater, viewGroup, "goods_detail_item_product_comments", R.layout.pdd_res_0x7f0c077e);
        } else {
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c077e, viewGroup, false);
        }
        ae aeVar = new ae(m(), inflate);
        if (map != null) {
            l.I(map, "ProductDetailCommentsHolder", aeVar);
        }
        return aeVar;
    }
}
