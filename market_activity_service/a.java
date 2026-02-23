package com.xunmeng.pinduoduo.market_activity_service;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.sensitive_api.e.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static boolean a() {
        boolean z = com.aimi.android.common.build.a.r;
        Logger.logI("Pdd.MarketActivityUtil", "isMarketActivity:" + z, "0");
        boolean z2 = true;
        if (!z) {
            return true;
        }
        if (!b.d() && !new MMKVCompat.a(MMKVModuleSource.HX, "pdd_market_activity").e().a(MMKVCompat.ProcessMode.multiProcess).f().g("dialog_enable")) {
            z2 = false;
        }
        Logger.logI("Pdd.MarketActivityUtil", "isEnable:" + z2, "0");
        return z2;
    }
}
