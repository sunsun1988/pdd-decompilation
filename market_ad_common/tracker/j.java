package com.xunmeng.pinduoduo.market_ad_common.tracker;

import com.xunmeng.core.log.Logger;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    private static String b = "MRS.PerformanceMonitor";

    public static void a(i iVar) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "net_work", Long.valueOf(iVar.f()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "before_schedule", Long.valueOf(iVar.g()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "schedule", Long.valueOf(iVar.h()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "impr", Long.valueOf(iVar.i()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "local", Long.valueOf(iVar.j()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg", Long.valueOf(iVar.k()));
        String str = b;
        Logger.logI(str, " track totalCost , " + hashMap, "0");
        g.o(0L, hashMap);
        hashMap.clear();
    }
}
