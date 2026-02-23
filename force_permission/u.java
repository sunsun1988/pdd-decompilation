package com.xunmeng.pinduoduo.force_permission;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    public static void a(boolean z, boolean z2, boolean z3, boolean z4) {
        b(z, z2, z3, z4, false);
    }

    public static void b(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Logger.logI("ForcePermissionHelper", com.xunmeng.pinduoduo.aop_defensor.h.h("lamerTimeOut[%s],showPrivacyDialog[%s],showImeiDialog[%s],isFirstRequest[%s],skipPrivacy[%s]", Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)), "0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "lamerTimeOut", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "showPrivacyDialog", String.valueOf(z2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "showImeiDialog", String.valueOf(z3));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "skipPrivacy", String.valueOf(z5));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "isFirstRequest", String.valueOf(z4));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "root", String.valueOf(g.l() ? 1 : 0));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "debug", String.valueOf(g.k() ? 1 : 0));
        ITracker.PMMReport().customReport(new c.a().q(70126L).l(linkedHashMap).v());
    }

    public static void c(int i, int i2, boolean z, int i3, Map<String, Long> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "CostTime", Integer.toString(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "FirstRequest", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "Channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap2, "SampleCount", Long.valueOf(i2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap2, "RequestCostTime", Long.valueOf(i3));
        linkedHashMap2.putAll(map);
        ITracker.PMMReport().customReport(new c.a().q(90558L).l(linkedHashMap).o(linkedHashMap2).v());
    }
}
