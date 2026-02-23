package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.almighty.report.AlmightyReporter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(String str, com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar, float f) {
        ContainerCode containerCode = dVar.f1812a;
        com.xunmeng.almighty.service.container.a e = dVar.e();
        if (e == null) {
            e = new com.xunmeng.almighty.service.container.a();
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "PluginId", str);
        l.I(hashMap, "ErrorCode", String.valueOf(containerCode.getValue()));
        l.I(hashMap, "DownloadPlugin", String.valueOf(e.f2044a));
        l.I(hashMap, "DownloadCtn", String.valueOf(e.b));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "CostTime", Float.valueOf(f));
        l.I(hashMap2, "DownloadPluginTime", Float.valueOf(e.c));
        l.I(hashMap2, "DownloadCtnTime", Float.valueOf(e.d));
        c().reportKV(10596, hashMap, null, null, hashMap2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sg\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
    }

    public static void b(String str, float f) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "PluginId", str);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "CostTime", Float.valueOf(f));
        c().reportKV(10598, hashMap, null, null, hashMap2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sp\u0005\u0007%s\u0005\u0007%f", "0", str, Float.valueOf(f));
    }

    private static AlmightyReporter c() {
        com.xunmeng.almighty.sdk.a b = com.xunmeng.almighty.client.a.b();
        if (b == null) {
            return new com.xunmeng.almighty.client.d.a();
        }
        return b.p();
    }
}
