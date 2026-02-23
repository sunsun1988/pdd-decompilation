package com.xunmeng.pinduoduo.app_runtime.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a c;
    private final Object d = new Object();
    private Map<String, Set<b>> e = new ConcurrentHashMap();

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public void b(c cVar) {
        String str;
        if (cVar != null && cVar.a() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("post event ");
            sb.append(cVar.a());
            if (cVar.b() != null) {
                str = " data:" + cVar.b();
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            Logger.logI("Pdd.AppRuntime", sb.toString(), "0");
            Set<b> set = null;
            synchronized (this.d) {
                Set set2 = (Set) l.h(this.e, cVar.a());
                if (set2 != null) {
                    set = Collections.synchronizedSet(new LinkedHashSet(1));
                    set.addAll(set2);
                }
            }
            if (set != null) {
                for (b bVar : set) {
                    bVar.a(cVar);
                }
            }
        }
    }

    private a() {
    }
}
