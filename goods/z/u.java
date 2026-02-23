package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u extends Trackable<Goods> implements l {

    /* renamed from: a  reason: collision with root package name */
    private int f16327a;
    private final int b;
    private final String c;

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        Goods goods = (Goods) this.t;
        if (goods == null) {
            return;
        }
        b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(context);
        com.xunmeng.android_ui.util.l.b(goods, b.f16223a);
        b.b(96513).f("tab_idx", this.b).h("tab_name", this.c).h("rec_goods_id", goods.goods_id).f("orientation", 0).k("p_rec", goods.p_rec).j(this.f16327a).o().p();
    }

    public u(int i, String str, Goods goods, int i2) {
        super(goods);
        this.f16327a = i2;
        this.b = i;
        this.c = str;
    }
}
