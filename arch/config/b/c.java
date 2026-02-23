package com.xunmeng.pinduoduo.arch.config.b;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8133a;
    private static boolean g;
    private static boolean h;

    public static f<ABExpWorker.a> e(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar, List<String> list, long j, boolean z, long j2, c.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{eVar, list, new Long(j), new Byte(z ? (byte) 1 : (byte) 0), new Long(j2), aVar}, null, f8133a, true, 20897);
        if (c.f1422a) {
            return (f) c.b;
        }
        if (g && l.R("prod", xmg.mobilebase.a.a.d.c.a().i()) && com.xunmeng.pinduoduo.arch.config.e.g.o()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072RB", "0");
            return new b(eVar, list, j, z, j2, aVar);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Vh", "0");
        return new a(eVar, list, j, z, j2, aVar);
    }

    public static e f(String str, boolean z) throws Exception {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f8133a, true, 20903);
        if (c.f1422a) {
            return (e) c.b;
        }
        if (z && "prod".equals(xmg.mobilebase.a.a.d.c.a().i()) && AbTest.isTrue("open_config_use_system_call_7010", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Wh", "0");
            return d.b().d(str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Wm", "0");
        return d.b().c(str);
    }

    public static boolean d() {
        return h;
    }

    public static void b(boolean z) {
        g = z;
    }

    public static void c(boolean z) {
        h = z;
    }
}
