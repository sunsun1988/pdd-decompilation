package com.xunmeng.pinduoduo.net_interface.hera;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static a g;
    private Map<String, String> e = new HashMap();
    private ConcurrentHashMap<String, String> f = new ConcurrentHashMap<>();
    private CopyOnWriteArrayList<InterfaceC0748a> h = new CopyOnWriteArrayList<>();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.net_interface.hera.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0748a {
        void b();
    }

    public static a a() {
        if (g == null) {
            synchronized (a.class) {
                if (g == null) {
                    g = new a();
                }
            }
        }
        return g;
    }

    public String b(String str) {
        return (String) l.g(this.f, str);
    }

    public boolean c(Map<String, String> map, boolean z) {
        boolean z2;
        if (!map.equals(this.e)) {
            this.e = map;
            this.f.putAll(map);
            if (z) {
                Iterator<InterfaceC0748a> it = this.h.iterator();
                while (it.hasNext()) {
                    InterfaceC0748a next = it.next();
                    if (next != null) {
                        next.b();
                    }
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074b5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), this.f.toString(), Boolean.valueOf(z));
        return z2;
    }

    public void d(InterfaceC0748a interfaceC0748a) {
        if (!this.h.contains(interfaceC0748a)) {
            this.h.add(interfaceC0748a);
            Logger.logI("ClientInfoManager", "registerChangeListener:" + interfaceC0748a, "0");
        }
    }

    private a() {
    }
}
