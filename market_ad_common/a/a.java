package com.xunmeng.pinduoduo.market_ad_common.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.market_ad_common.c.b {
    @Override // com.xunmeng.pinduoduo.market_ad_common.c.b
    public boolean a(String str) {
        if (!l.R("ANT_ONLINE_STATE_CHANGED", str)) {
            return true;
        }
        if (RomOsUtil.o()) {
            return AbTest.instance().isFlowControl("ab_market_huawei_ant_online_5350", true);
        }
        if (RomOsUtil.m()) {
            return AbTest.instance().isFlowControl("ab_market_oppo_ant_online_5350", false);
        }
        if (RomOsUtil.r()) {
            return AbTest.instance().isFlowControl("ab_market_xiaomi_ant_online_5350", true);
        }
        return AbTest.instance().isFlowControl("ab_market_ad_ant_online_5290", false);
    }

    public String toString() {
        return "AntOnlineFilter";
    }
}
