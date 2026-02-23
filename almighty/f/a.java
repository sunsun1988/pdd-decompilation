package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.almighty.report.AlmightyReporter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(boolean z) {
        String str;
        HashMap hashMap = new HashMap(2);
        if (z) {
            str = "40";
        } else {
            str = "41";
        }
        l.I(hashMap, "EventId", str);
        c().reportKV(10231, hashMap, null, null, null);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sh\u0005\u0007%s", "0", hashMap);
    }

    public static void b() {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "EventId", "42");
        c().reportKV(10231, hashMap, null, null, null);
    }

    private static AlmightyReporter c() {
        com.xunmeng.almighty.sdk.a b = com.xunmeng.almighty.client.a.b();
        if (b == null) {
            return new com.xunmeng.almighty.client.d.a();
        }
        return b.p();
    }
}
