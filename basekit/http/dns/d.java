package com.xunmeng.pinduoduo.basekit.http.dns;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static CopyOnWriteArrayList<h> c = new CopyOnWriteArrayList<>();

    public static void a(h hVar) {
        if (hVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072K1", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072K2\u0005\u0007%s", "0", hVar);
        c.add(hVar);
    }

    public static List<String> b(HttpDns.HostIPMapType hostIPMapType, String str, List<String> list) {
        if (c.isEmpty()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ky", "0");
            return list;
        }
        Iterator<h> it = c.iterator();
        while (it.hasNext()) {
            list = it.next().c(hostIPMapType, str, list);
        }
        return list;
    }
}
