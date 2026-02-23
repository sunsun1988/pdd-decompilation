package com.xunmeng.pinduoduo.social.new_moments.a;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class an extends e {
    @Override // com.xunmeng.pinduoduo.social.new_moments.a.e
    public float n() {
        return Math.max(0.0f, (ScreenUtil.getDisplayWidth() * 0.59f) - ScreenUtil.dip2px(16.0f));
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.e
    public int o(Moment moment) {
        int d;
        int displayWidth = (int) (ScreenUtil.getDisplayWidth() * 0.56f);
        boolean a2 = com.xunmeng.pinduoduo.timeline.extension.b.b.a(moment.getMomentScid());
        Moment.Goods goods = moment.getGoods();
        if (goods != null && goods.isSoldOut()) {
            d = com.xunmeng.pinduoduo.social.common.f.b;
        } else {
            d = com.xunmeng.pinduoduo.social.common.f.d(true, moment.isShowFollowBuyRed(), a2, moment.getType());
        }
        return (displayWidth - f) - d;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 110003;
    }
}
