package com.xunmeng.pinduoduo.goods.k.d;

import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends Trackable<Goods> {

    /* renamed from: a  reason: collision with root package name */
    public int f16006a;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public String toString() {
        return "goods_id=" + ((Goods) this.t).getGoodsId();
    }

    public a(Goods goods, int i, String str) {
        super(goods, str);
        this.f16006a = i;
    }
}
