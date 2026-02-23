package com.xunmeng.pinduoduo.social.new_moments.a;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.bx;
import com.xunmeng.pinduoduo.social.common.util.ci;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class f extends a {
    public static final int f = ScreenUtil.dip2px(8.0f);
    private final boolean j = com.xunmeng.pinduoduo.social.common.util.y.C();

    public abstract int g(Moment moment);

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public void i() {
        Moment.Goods goods;
        Moment moment = this.f22316a;
        if (moment == null || (goods = moment.getGoods()) == null) {
            return;
        }
        if (this.j && com.xunmeng.pinduoduo.social.common.view.a.a.a() && ci.be()) {
            goods.setCacheGoodsPriceSpan(com.xunmeng.pinduoduo.social.common.view.a.a.d(NewBaseApplication.getContext(), goods, g(moment)));
        } else if (goods.getPriceTextSizeEntity() == null) {
            goods.setPriceTextSizeEntity(bx.b(goods, !this.j, g(moment)));
        }
    }
}
