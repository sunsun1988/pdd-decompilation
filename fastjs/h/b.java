package com.xunmeng.pinduoduo.fastjs.h;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static void b(Map<String, String> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rk\u0005\u0007%s", "0", map);
        try {
            ITracker.PMMReport().customReport(new c.a().q(20012L).l(map).n(null).o(null).p(null).v());
        } catch (Exception e) {
            Logger.e("Uno.FastJsInitDisableReport", "report: ", e);
        }
    }

    public static void a(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "result", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qT\u0005\u0007%s", "0", str);
        b(hashMap);
    }
}
