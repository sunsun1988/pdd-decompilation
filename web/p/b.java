package com.xunmeng.pinduoduo.web.p;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements a {
    private static volatile b d;
    private static List<a> e;

    public static synchronized b a() {
        b bVar;
        synchronized (b.class) {
            if (d == null) {
                synchronized (b.class) {
                    if (d == null) {
                        d = new b();
                    }
                }
            }
            bVar = d;
        }
        return bVar;
    }

    public void b(a aVar) {
        if (e.contains(aVar)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765e\u0005\u0007%s", "0", aVar);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765f\u0005\u0007%s", "0", aVar);
        e.add(aVar);
    }

    @Override // com.xunmeng.pinduoduo.web.p.a
    public Map<String, String> c(String str) {
        if (l.u(e) == 0) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u000765A", "0");
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator V = l.V(e);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            Map<String, String> c = aVar.c(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766e\u0005\u0007%s\u0005\u0007%s", "0", c, aVar);
            hashMap.putAll(c);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766q\u0005\u0007%s", "0", hashMap);
        return hashMap;
    }

    private b() {
        e = Collections.synchronizedList(new ArrayList());
    }
}
