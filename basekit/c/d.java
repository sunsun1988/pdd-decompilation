package com.xunmeng.pinduoduo.basekit.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.c.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static Boolean e;

    public static boolean a() {
        boolean z;
        Boolean bool = e;
        if (bool != null) {
            return p.g(bool);
        }
        if (!g.g() && !j.g() && !i.g()) {
            z = false;
        } else {
            z = true;
        }
        e = Boolean.valueOf(z);
        Logger.logI("Pdd.FoldCompatHelper", "isFoldModel:" + e, "0");
        return p.g(e);
    }

    public static int b() {
        if (g.g()) {
            return g.f();
        }
        if (j.g()) {
            return j.f();
        }
        if (i.g()) {
            return i.f();
        }
        return -1;
    }

    public static void c(a.InterfaceC0484a interfaceC0484a) {
        if (g.g()) {
            g.e().a(interfaceC0484a);
        } else if (j.g()) {
            j.e().a(interfaceC0484a);
        } else if (i.g()) {
            i.e().a(interfaceC0484a);
        }
    }

    public static void d(a.InterfaceC0484a interfaceC0484a) {
        if (g.g()) {
            g.e().b(interfaceC0484a);
        } else if (j.g()) {
            j.e().b(interfaceC0484a);
        } else if (i.g()) {
            i.e().b(interfaceC0484a);
        }
    }
}
