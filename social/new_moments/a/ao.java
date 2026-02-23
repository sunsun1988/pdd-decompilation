package com.xunmeng.pinduoduo.social.new_moments.a;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ao extends f {
    private final boolean j = com.xunmeng.pinduoduo.social.common.util.y.C();

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.f
    public int g(Moment moment) {
        float displayWidth;
        int c;
        if (this.j) {
            displayWidth = ScreenUtil.getDisplayWidth() * 0.56f;
        } else {
            displayWidth = ((ScreenUtil.getDisplayWidth() * 0.69f) * 3.0f) / 4.0f;
        }
        int i = (int) displayWidth;
        boolean a2 = com.xunmeng.pinduoduo.timeline.extension.b.b.a(moment.getMomentScid());
        Moment.Goods goods = moment.getGoods();
        if (this.j && goods != null && goods.isSoldOut()) {
            c = com.xunmeng.pinduoduo.social.common.f.b;
        } else {
            c = com.xunmeng.pinduoduo.social.common.f.c(this.j, moment.isShowFollowBuyRed(), a2);
        }
        return ((i - f) - com.xunmeng.pinduoduo.social.common.f.f21824a) - c;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 110046;
    }
}
