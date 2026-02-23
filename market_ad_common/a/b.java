package com.xunmeng.pinduoduo.market_ad_common.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.market_ad_common.c.b {
    @Override // com.xunmeng.pinduoduo.market_ad_common.c.b
    public boolean a(String str) {
        if (l.R("com.xunmeng.pinduoduo.ls_card.update", str)) {
            return AbTest.instance().isFlowControl("ab_market_ad_sale_broadcast_5290", false);
        }
        return true;
    }

    public String toString() {
        return "BroadFilter";
    }
}
