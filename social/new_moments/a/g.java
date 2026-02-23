package com.xunmeng.pinduoduo.social.new_moments.a;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.bx;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends a {
    public static final int f = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(74.0f);
    public static final int g = ScreenUtil.dip2px(90.0f);
    public static final int j = ScreenUtil.dip2px(16.0f);
    private final boolean k = com.xunmeng.pinduoduo.social.common.util.y.C();

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public void i() {
        Moment moment = this.f22316a;
        if (moment == null) {
            return;
        }
        List<Moment.Goods> goodsList = moment.getGoodsList();
        if (!goodsList.isEmpty() && this.k) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(goodsList);
            while (V.hasNext()) {
                Moment.Goods goods = (Moment.Goods) V.next();
                if (com.xunmeng.pinduoduo.social.common.view.a.a.a() && ci.be()) {
                    goods.setCacheGoodsPriceSpan(com.xunmeng.pinduoduo.social.common.view.a.a.d(NewBaseApplication.getContext(), goods, l(moment, goods)));
                } else if (goods.getPriceTextSizeEntity() == null) {
                    goods.setPriceTextSizeEntity(bx.b(goods, true, l(moment, goods)));
                }
            }
        }
    }

    private int l(Moment moment, Moment.Goods goods) {
        int d;
        boolean a2 = com.xunmeng.pinduoduo.timeline.extension.b.b.a(moment.getMomentScid());
        if (goods != null && goods.isSoldOut() && this.k) {
            d = com.xunmeng.pinduoduo.social.common.f.b;
        } else {
            d = com.xunmeng.pinduoduo.social.common.f.d(true, goods.isShowFollowBuyRed(), a2, moment.getType());
        }
        return ((f - g) - j) - d;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 110015;
    }
}
