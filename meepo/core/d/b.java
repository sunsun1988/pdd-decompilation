package com.xunmeng.pinduoduo.meepo.core.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.meepo.core.base.c;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static Map<Class<? extends c>, Class<? extends Proxy>> c = new ConcurrentHashMap();

    public static void a(com.xunmeng.pinduoduo.meepo.core.a.c cVar) {
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007407", "0");
            return;
        }
        Iterator V = l.V(cVar.a());
        while (V.hasNext()) {
            Class cls = (Class) V.next();
            if (((Class) l.h(c, cls)) == null) {
                l.I(c, cls, cVar.b());
            }
        }
    }

    public static Class<? extends Proxy> b(Class<? extends c> cls) {
        return (Class) l.h(c, cls);
    }
}
