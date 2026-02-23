package com.xunmeng.pinduoduo.apm.b;

import android.app.ApplicationExitInfo;
import android.app.Service;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.common.utils.j;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract /* synthetic */ class f {
    public static int a(e eVar, int i) {
        if (i == 4) {
            return 3;
        }
        return 100;
    }

    public static com.xunmeng.pinduoduo.apm.anr.cause.a G(e eVar) {
        return new com.xunmeng.pinduoduo.apm.anr.cause.a();
    }

    public static void O(final e eVar, Service service) {
        PapmThreadPool.b().f(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "report not succeed, exit report process!");
                Runtime.getRuntime().exit(0);
            }
        }, 5000L);
    }

    public static void u(e eVar, String str, boolean z) {
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        if ((o.Y() / 1000) - com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("lastStartUpReportTime", 0L) < eVar.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "startUp report too frequent, return.");
            return;
        }
        Map<String, String> a2 = com.xunmeng.pinduoduo.apm.common.d.a.a();
        Map<String, String> b = com.xunmeng.pinduoduo.apm.common.d.a.b();
        l.I(a2, "launch_type", str);
        l.I(b, "t_launch_type", str);
        o.I(10332L, b, a2, null, z);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Plugin.Callback", "reportUsageInfo");
        com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("lastStartUpReportTime", o.Y() / 1000).apply();
    }

    public static void B(e eVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
    }

    public static void N(e eVar, boolean z, boolean z2) {
    }

    public static void v(e eVar, int i, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
    }

    public static Map A(e eVar, int i) {
        return null;
    }

    public static void E(e eVar, ApplicationExitInfo applicationExitInfo) {
    }

    public static void L(e eVar, j.a aVar) {
    }

    public static long b(e eVar, int i) {
        return 0L;
    }

    public static boolean e(e eVar, ExceptionBean exceptionBean) {
        return false;
    }

    public static boolean i(e eVar, String str) {
        return false;
    }

    public static boolean C(e eVar) {
        return false;
    }

    public static com.xunmeng.pinduoduo.apm.crash.processexit.a D(e eVar) {
        return null;
    }

    public static com.xunmeng.pinduoduo.apm.common.b.f F(e eVar) {
        return null;
    }

    public static com.xunmeng.pinduoduo.apm.anr.cause.a.b H(e eVar) {
        return null;
    }

    public static com.xunmeng.pinduoduo.apm.anr.cause.a.c I(e eVar) {
        return null;
    }

    public static com.xunmeng.pinduoduo.apm.anr.cause.a.d J(e eVar) {
        return null;
    }

    public static boolean K(e eVar) {
        return false;
    }

    public static boolean M(e eVar) {
        return false;
    }

    public static long c(e eVar) {
        return 0L;
    }

    public static long d(e eVar) {
        return 30L;
    }

    public static boolean f(e eVar) {
        return true;
    }

    public static boolean g(e eVar) {
        return true;
    }

    public static boolean h(e eVar) {
        return false;
    }

    public static boolean j(e eVar) {
        return false;
    }

    public static boolean k(e eVar) {
        return false;
    }

    public static boolean l(e eVar) {
        return false;
    }

    public static boolean m(e eVar) {
        return false;
    }

    public static boolean n(e eVar) {
        return false;
    }

    public static boolean o(e eVar) {
        return false;
    }

    public static boolean p(e eVar) {
        return false;
    }

    public static boolean q(e eVar) {
        return false;
    }

    public static boolean r(e eVar) {
        return false;
    }

    public static void s(e eVar) {
    }

    public static g t(e eVar) {
        return null;
    }

    public static String w(e eVar) {
        return com.pushsdk.a.d;
    }

    public static String x(e eVar) {
        return com.pushsdk.a.d;
    }

    public static String y(e eVar) {
        return com.pushsdk.a.d;
    }

    public static String z(e eVar) {
        return com.pushsdk.a.d;
    }
}
