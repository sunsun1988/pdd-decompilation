package com.xunmeng.pinduoduo.l;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.l.d.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static void a(Throwable th) {
        g n;
        b d = a.c().d();
        if (d != null && (n = d.n()) != null) {
            n.a(th);
        }
        Logger.logI("Pdd.BandageInitTask", "finishCurActivity:" + l.r(th), "0");
    }

    public static void b(Throwable th) {
        g n;
        b d = a.c().d();
        if (d != null && (n = d.n()) != null) {
            n.b(th);
        }
        Logger.logI("Pdd.BandageInitTask", "finishPreviousActivity:" + l.r(th), "0");
    }

    public static void c(Throwable th) {
        g n;
        b d = a.c().d();
        if (d != null && (n = d.n()) != null) {
            n.c(th);
        }
        Logger.logI("Pdd.BandageInitTask", "upload crash:" + Log.getStackTraceString(th), "0");
    }

    public static void d(Throwable th) {
        Logger.logE("Pdd.BandageInitTask", Log.getStackTraceString(th), "0");
    }

    public static void e(String str) {
        g n;
        b d = a.c().d();
        if (d != null && (n = d.n()) != null) {
            n.d(str);
        }
        Logger.logI("Pdd.BandageInitTask", "startRouter:" + str, "0");
    }

    public static void f() {
        g n;
        b d = a.c().d();
        if (d != null && (n = d.n()) != null) {
            n.e();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gq", "0");
    }

    public static void g(b.C0696b c0696b, boolean z) {
        g n;
        b d = a.c().d();
        if (d != null && (n = d.n()) != null) {
            n.f(c0696b, z);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gr", "0");
    }
}
