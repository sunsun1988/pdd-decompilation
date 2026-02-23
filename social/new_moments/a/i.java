package com.xunmeng.pinduoduo.social.new_moments.a;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i extends e {
    public static final int p = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(74.0f);
    public static final int q = ScreenUtil.dip2px(92.0f);

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.e
    public float n() {
        return Math.max(0.0f, ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(182.0f));
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.e
    public int o(Moment moment) {
        int d;
        boolean a2 = com.xunmeng.pinduoduo.timeline.extension.b.b.a(moment.getMomentScid());
        Moment.Goods goods = moment.getGoods();
        if (goods != null && goods.isSoldOut()) {
            d = com.xunmeng.pinduoduo.social.common.f.b;
        } else {
            d = com.xunmeng.pinduoduo.social.common.f.d(true, moment.isShowFollowBuyRed(), a2, moment.getType());
        }
        return ((p - q) - f) - d;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 110006;
    }
}
