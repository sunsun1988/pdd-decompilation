package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends Trackable<Goods> implements l {

    /* renamed from: a  reason: collision with root package name */
    private int f16326a;
    private String b;
    private int c;

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        if (this.t == 0) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(1440666).f("type", this.c).h("rec_goods_id", ((Goods) this.t).goods_id).k("p_rec", ((Goods) this.t).p_rec).h("main_goods_id", this.b).j(this.f16326a).o().p();
    }

    public p(int i, Goods goods, int i2, String str) {
        super(goods);
        this.c = i;
        this.f16326a = i2;
        this.b = str;
    }
}
