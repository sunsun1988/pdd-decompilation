package com.xunmeng.pinduoduo.goods.bottom.section;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomNotice;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q extends a {
    private TextView b;
    private boolean w;

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07a0, viewGroup, false);
        this.b = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919e4);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        BottomNotice bottomNotice;
        GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a(mVar);
        if (a2 != null) {
            bottomNotice = a2.getUserNoticeDynamic();
        } else {
            bottomNotice = null;
        }
        if (bottomNotice == null) {
            r(8);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.r(this.b, bottomNotice.getNotice());
        if (!this.w) {
            this.w = true;
            int type = bottomNotice.getType();
            if (type == 1) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(40625).o().p();
            } else if (type == 2) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(5526743).o().p();
            }
        }
    }

    public q(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.M;
    }
}
