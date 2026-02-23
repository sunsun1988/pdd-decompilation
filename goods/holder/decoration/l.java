package com.xunmeng.pinduoduo.goods.holder.decoration;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDecoration;
import com.xunmeng.pinduoduo.goods.util.ay;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends a {
    private DecorationGoodsView w;

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void s() {
        DecorationGoodsView decorationGoodsView = this.w;
        if (decorationGoodsView != null) {
            GlideUtils.clear(decorationGoodsView);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public int u(GoodsDecoration goodsDecoration) {
        double d = this.f15946a;
        Double.isNaN(d);
        return (int) (d / 2.618d);
    }

    public static l v(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new l(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0785, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void q(View view) {
        this.w = (DecorationGoodsView) view.findViewById(R.id.pdd_res_0x7f0905b5);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void r(GoodsDecoration goodsDecoration, GoodsDecoration goodsDecoration2) {
        List<GoodsDecoration.DecorationItem> contents = goodsDecoration.getContents();
        if (contents != null && !contents.isEmpty()) {
            if (goodsDecoration2 == null) {
                ay.r(this.itemView, 0);
            } else {
                ay.r(this.itemView, com.xunmeng.pinduoduo.goods.utils.a.d);
            }
            GoodsDecoration.DecorationItem decorationItem = (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 0);
            DecorationGoodsView decorationGoodsView = this.w;
            if (decorationGoodsView != null) {
                decorationGoodsView.a(goodsDecoration, decorationItem);
            }
        }
    }

    private l(View view) {
        super(view);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void t(View view) {
    }
}
