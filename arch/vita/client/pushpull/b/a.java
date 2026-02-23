package com.xunmeng.pinduoduo.arch.vita.client.pushpull.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.cdn.CDNCheckResp;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(CDNCheckResp cDNCheckResp, boolean z) {
        long b;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Iterator V = l.V(cDNCheckResp.objectList);
        while (V.hasNext()) {
            CDNCheckResp.CDNCheckCompResult cDNCheckCompResult = (CDNCheckResp.CDNCheckCompResult) V.next();
            if (!cDNCheckCompResult.allowDownload) {
                String str = (String) l.h(hashMap, cDNCheckCompResult.compId);
                if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str) || com.xunmeng.pinduoduo.vita.patch.b.d.a("INVALID_VERSION", str)) {
                    l.I(hashMap, cDNCheckCompResult.compId, "INVALID_VERSION");
                }
                l.I(hashMap2, cDNCheckCompResult.compId, Integer.valueOf(cDNCheckCompResult.code));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072tr\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", cDNCheckCompResult.compId, cDNCheckCompResult.buildNo, Integer.valueOf(cDNCheckCompResult.code));
            } else {
                l.I(hashMap, cDNCheckCompResult.compId, cDNCheckCompResult.buildNo);
            }
        }
        for (String str2 : hashMap.keySet()) {
            String str3 = (String) l.h(hashMap, str2);
            if (com.xunmeng.pinduoduo.vita.patch.b.d.a(str3, "INVALID_VERSION")) {
                Integer num = (Integer) l.h(hashMap2, str2);
                if (num == null) {
                    b = -1;
                } else {
                    b = p.b(num);
                }
                c(str2, b, z);
            } else {
                b(str2, str3, z);
            }
        }
    }

    private static void b(String str, String str2, boolean z) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        l.I(hashMap, "isAllow", "true");
        l.I(hashMap, "autoUpgrade", String.valueOf(z));
        try {
            hashMap2.put("buildNo", Long.valueOf(str2));
        } catch (Exception e) {
            Logger.e("Vita.PullPush.CDNCheckResultReporter", "exception : %s", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tx\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91154L, hashMap, null, null, hashMap2);
    }

    private static void c(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        l.I(hashMap, "isAllow", "false");
        l.I(hashMap, "autoUpgrade", String.valueOf(z));
        l.I(hashMap2, "checkCode", Long.valueOf(j));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tX\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91154L, hashMap, null, null, hashMap2);
    }
}
