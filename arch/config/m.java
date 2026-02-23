package com.xunmeng.pinduoduo.arch.config;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.pmm.PMMReportType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class m {
    private static volatile m al;
    private static String aq;
    private static String ar;
    public static String b;
    private static k am = new o();
    private static final Object an = new Object();
    private static final Map<Integer, Boolean> ao = new ConcurrentHashMap();
    private static boolean ap = false;

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8260a = false;
    public static boolean c = true;

    public abstract String A(String str);

    public abstract String B(Map<String, String> map);

    public abstract String C(String str);

    public abstract String D(String str);

    public abstract boolean E(String str, Map<String, String> map);

    public abstract void F(String str);

    public abstract void G(d dVar);

    public abstract void H(d dVar);

    public abstract void I(c cVar);

    public abstract void J(c cVar);

    public abstract void K(b bVar);

    public abstract void L(b bVar);

    public abstract void M();

    public abstract void N();

    public abstract void O();

    public abstract void P();

    public abstract String Q();

    public abstract String R();

    public abstract long S();

    public abstract long T();

    public abstract void U(String str, boolean z);

    public abstract void V();

    public abstract boolean W(int i);

    public abstract Object X(int i);

    public abstract String Y(String str, String str2);

    public abstract String ab(boolean z, PMMReportType pMMReportType, long j, Map<String, String> map, Map<String, String> map2, Map<String, List<Long>> map3, Map<String, List<Float>> map4);

    public abstract boolean l(String str, boolean z, a aVar);

    public abstract boolean m(String str, boolean z, e eVar);

    public abstract boolean n(String str, e eVar);

    public abstract void o(a aVar);

    public abstract void p(String str, boolean z, f fVar);

    public abstract void q(String str, f fVar);

    public abstract boolean r(int i);

    public abstract boolean s(int i);

    public abstract String t(String str, String str2);

    public abstract com.xunmeng.pinduoduo.arch.config.debugger.a u();

    public abstract com.xunmeng.pinduoduo.arch.config.debugger.a v();

    public abstract com.xunmeng.pinduoduo.arch.config.debugger.a w();

    public abstract boolean x(String str, boolean z);

    public abstract String y(String str, String str2);

    public abstract boolean z(String str, boolean z);

    public static void Z(boolean z, int i) {
        Map<Integer, Boolean> map = ao;
        synchronized (map) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, Integer.valueOf(i), Boolean.valueOf(z));
        }
    }

    public static boolean aa(int i) {
        boolean z;
        Map<Integer, Boolean> map = ao;
        synchronized (map) {
            Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, Integer.valueOf(i));
            if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public static k d() {
        if (am instanceof o) {
            com.xunmeng.pinduoduo.arch.config.internal.util.d.o("com.xunmeng.pinduoduo.arch.config.DummyRcProvider", new Throwable());
        }
        return am;
    }

    public static void e(k kVar) {
        am = kVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mH", "0");
    }

    public static String i(boolean z) {
        if (z) {
            return aq;
        }
        return ar;
    }

    public static m j() {
        if (al == null) {
            synchronized (an) {
                if (al == null) {
                    long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    m as = as();
                    if (as instanceof com.xunmeng.pinduoduo.arch.config.internal.b) {
                        Logger.logI("PinRC.RemoteConfig", "rcProvider is dummy, instanceTemp: " + as, "0");
                        com.xunmeng.pinduoduo.arch.config.internal.util.d.o("com.xunmeng.pinduoduo.arch.config.RConfig", new Throwable());
                        return as;
                    }
                    al = as;
                    Logger.logI("PinRC.RemoteConfig", "INSTANCE: " + al, "0");
                    if (elapsedRealtime > 0) {
                        com.xunmeng.pinduoduo.arch.config.internal.util.d.d("ab-init", SystemClock.elapsedRealtime() - elapsedRealtime, SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
                    }
                    com.xunmeng.pinduoduo.arch.config.internal.i.a("remote_config_instance", elapsedRealtime);
                }
            }
        }
        return al;
    }

    public static boolean k() {
        if (al != null) {
            return true;
        }
        return false;
    }

    public final z ac() {
        return new p();
    }

    public static boolean ad(String str, boolean z, a aVar) {
        return com.xunmeng.pinduoduo.arch.config.internal.e.d().h(str, z, aVar);
    }

    public static boolean ae(String str, a aVar) {
        return com.xunmeng.pinduoduo.arch.config.internal.e.d().i(str, aVar);
    }

    public static boolean af(String str, boolean z, e eVar) {
        return com.xunmeng.pinduoduo.arch.config.internal.e.d().k(str, z, eVar);
    }

    public static boolean ag(String str, e eVar) {
        return com.xunmeng.pinduoduo.arch.config.internal.e.d().x(str, eVar);
    }

    public static void ah(GlobalListener globalListener) {
        com.xunmeng.pinduoduo.arch.config.internal.e.d().v(globalListener);
    }

    public static void ai(GlobalListener globalListener) {
        com.xunmeng.pinduoduo.arch.config.internal.e.d().w(globalListener);
    }

    public static void aj(String str, boolean z, f fVar) {
        com.xunmeng.pinduoduo.arch.config.internal.e.d().e(str, z, fVar);
    }

    public static void ak(String str, f fVar) {
        com.xunmeng.pinduoduo.arch.config.internal.e.d().f(str, fVar);
    }

    private static m as() {
        long currentTimeMillis = System.currentTimeMillis();
        k kVar = am;
        if (kVar instanceof o) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072mN", "0");
            return new com.xunmeng.pinduoduo.arch.config.internal.b();
        }
        com.xunmeng.pinduoduo.arch.foundation.a.e<j> s = kVar.s("mango-config", true);
        long currentTimeMillis2 = System.currentTimeMillis();
        m c2 = com.xunmeng.pinduoduo.arch.config.internal.d.c(s);
        long currentTimeMillis3 = System.currentTimeMillis();
        com.xunmeng.pinduoduo.arch.config.internal.util.d.c("create_mmkv", currentTimeMillis2 - currentTimeMillis);
        com.xunmeng.pinduoduo.arch.config.internal.util.d.c("onInit-cost", currentTimeMillis3 - currentTimeMillis2);
        return c2;
    }

    public boolean g() {
        return ap;
    }

    public static void f(boolean z) {
        c = z;
    }

    public static void h(boolean z) {
        f8260a = z;
    }
}
