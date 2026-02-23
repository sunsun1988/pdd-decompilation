package com.xunmeng.pinduoduo.goods.holder.decoration;

import android.support.constraint.ConstraintLayout;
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
public class m extends a {
    private DecorationGoodsView w;
    private DecorationGoodsView x;
    private DecorationGoodsView y;

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void s() {
        DecorationGoodsView decorationGoodsView = this.w;
        if (decorationGoodsView != null) {
            GlideUtils.clear(decorationGoodsView);
        }
        DecorationGoodsView decorationGoodsView2 = this.x;
        if (decorationGoodsView2 != null) {
            GlideUtils.clear(decorationGoodsView2);
        }
        DecorationGoodsView decorationGoodsView3 = this.y;
        if (decorationGoodsView3 != null) {
            GlideUtils.clear(decorationGoodsView3);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public int u(GoodsDecoration goodsDecoration) {
        return this.f15946a / 3;
    }

    public static m v(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new m(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0786, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void q(View view) {
        this.w = (DecorationGoodsView) view.findViewById(R.id.pdd_res_0x7f0905b6);
        this.x = (DecorationGoodsView) view.findViewById(R.id.pdd_res_0x7f0905b7);
        this.y = (DecorationGoodsView) view.findViewById(R.id.pdd_res_0x7f0905b8);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void r(GoodsDecoration goodsDecoration, GoodsDecoration goodsDecoration2) {
        List<GoodsDecoration.DecorationItem> contents = goodsDecoration.getContents();
        if (contents != null && com.xunmeng.pinduoduo.aop_defensor.l.u(contents) >= 3) {
            if (goodsDecoration2 == null) {
                ay.r(this.itemView, 0);
            } else {
                ay.r(this.itemView, com.xunmeng.pinduoduo.goods.utils.a.d);
            }
            ((ConstraintLayout.LayoutParams) this.w.getLayoutParams()).height = this.f15946a / 3;
            ((ConstraintLayout.LayoutParams) this.x.getLayoutParams()).height = this.f15946a / 3;
            ((ConstraintLayout.LayoutParams) this.y.getLayoutParams()).height = this.f15946a / 3;
            DecorationGoodsView decorationGoodsView = this.w;
            if (decorationGoodsView != null) {
                decorationGoodsView.a(goodsDecoration, (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 0));
            }
            DecorationGoodsView decorationGoodsView2 = this.x;
            if (decorationGoodsView2 != null) {
                decorationGoodsView2.a(goodsDecoration, (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 1));
            }
            DecorationGoodsView decorationGoodsView3 = this.y;
            if (decorationGoodsView3 != null) {
                decorationGoodsView3.a(goodsDecoration, (GoodsDecoration.DecorationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(contents, 2));
            }
        }
    }

    private m(View view) {
        super(view);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.decoration.e
    public void t(View view) {
    }
}
