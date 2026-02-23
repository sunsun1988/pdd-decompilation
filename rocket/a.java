package com.xunmeng.pinduoduo.rocket;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.rocket.core.c;
import com.xunmeng.pinduoduo.rocket.core.h;
import java.util.HashSet;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static String f19975a = "PddRocket";
    private static c w;
    private static i x;
    private static final d o = new d();
    private static boolean p = false;
    public static int b = 0;
    private static boolean q = false;
    private static final Object r = new Object();
    private static boolean s = false;
    private static final Object t = new Object();
    private static boolean u = false;
    private static final Object v = new Object();

    private static void B() {
        b = 1;
        c cVar = w;
        if (cVar != null) {
            cVar.a();
        }
    }

    private static void C() {
        b = 2;
        c cVar = w;
        if (cVar != null) {
            cVar.b();
        }
    }

    public static void i() {
        b = 3;
        c cVar = w;
        if (cVar != null) {
            cVar.c();
        }
    }

    private static com.xunmeng.pinduoduo.rocket.core.a A() {
        com.xunmeng.pinduoduo.rocket.core.a c = o.c();
        if (c != null) {
            c.k(new c.a() { // from class: com.xunmeng.pinduoduo.rocket.a.2
                @Override // com.xunmeng.pinduoduo.rocket.core.c.a
                public void a(com.xunmeng.pinduoduo.rocket.core.c cVar) {
                    if (!(cVar instanceof com.xunmeng.pinduoduo.rocket.a.a)) {
                        a.k(cVar.f);
                    }
                }

                @Override // com.xunmeng.pinduoduo.rocket.core.c.a
                public void b(com.xunmeng.pinduoduo.rocket.core.c cVar) {
                    if (!(cVar instanceof com.xunmeng.pinduoduo.rocket.a.a)) {
                        a.l(cVar.f);
                    }
                }
            });
            c.d();
        }
        return c;
    }

    public static void c(b bVar) {
        String str = f19975a;
        Logger.logI(str, "Rocket preload starts >>> " + bVar.f19977a, "0");
        if (y(bVar, true)) {
            Logger.logI(f19975a, "\u0005\u00074Gi", "0");
        } else {
            Logger.logI(f19975a, "\u0005\u00074Gj", "0");
        }
    }

    public static void d(b bVar) {
        String str = f19975a;
        Logger.logI(str, "Rocket preload starts >>> " + bVar.f19977a, "0");
        B();
        if (y(bVar, false)) {
            Logger.logI(f19975a, "\u0005\u00074GA", "0");
        } else {
            Logger.logI(f19975a, "\u0005\u00074GB", "0");
        }
        Logger.logI(f19975a, "\u0005\u00074GC", "0");
        C();
        z();
        com.xunmeng.pinduoduo.rocket.core.a A = A();
        Logger.logI(f19975a, "\u0005\u00074GD", "0");
        if (A == null) {
            Logger.logI(f19975a, "\u0005\u00074GE", "0");
            i();
            return;
        }
        A.i(new h.b() { // from class: com.xunmeng.pinduoduo.rocket.a.1
            @Override // com.xunmeng.pinduoduo.rocket.core.h.b, com.xunmeng.pinduoduo.rocket.core.h.a
            public void a(com.xunmeng.pinduoduo.rocket.core.a aVar, List<com.xunmeng.pinduoduo.rocket.core.c> list) {
                aVar.j(this);
                Logger.logI(a.f19975a, "\u0005\u00074Gh", "0");
                a.i();
            }
        });
    }

    public static void e() {
        synchronized (r) {
            if (!q) {
                Logger.logI(f19975a, "\u0005\u00074GX\u0005\u0007%s", "0", "onHomeReady");
                com.xunmeng.pinduoduo.rocket.a.a aVar = com.xunmeng.pinduoduo.rocket.a.b.d;
                if (aVar != null) {
                    aVar.a();
                }
                q = true;
            }
        }
    }

    public static void f() {
        synchronized (t) {
            if (!s) {
                Logger.logI(f19975a, "\u0005\u00074GX\u0005\u0007%s", "0", "onHomeIdle");
                com.xunmeng.pinduoduo.rocket.a.a aVar = com.xunmeng.pinduoduo.rocket.a.b.e;
                if (aVar != null) {
                    aVar.a();
                }
                s = true;
            }
        }
    }

    public static void g() {
        synchronized (v) {
            if (!u) {
                Logger.logI(f19975a, "\u0005\u00074GX\u0005\u0007%s", "0", "onUserIdle");
                com.xunmeng.pinduoduo.rocket.a.a aVar = com.xunmeng.pinduoduo.rocket.a.b.f;
                if (aVar != null) {
                    aVar.a();
                }
                u = true;
            }
        }
    }

    public static void k(String str) {
        i iVar = x;
        if (iVar != null) {
            iVar.a(str);
        }
    }

    public static void l(String str) {
        i iVar = x;
        if (iVar != null) {
            iVar.b(str);
        }
    }

    public static HashSet<String> m() {
        return o.d();
    }

    public static HashSet<String> n() {
        return o.e();
    }

    private static boolean y(b bVar, boolean z) {
        synchronized (a.class) {
            if (p) {
                return true;
            }
            o.a(bVar, z);
            p = true;
            return false;
        }
    }

    private static void z() {
        List<PddRocketTask> b2 = o.b();
        if (b2 != null) {
            for (PddRocketTask pddRocketTask : b2) {
                k(pddRocketTask.j());
                pddRocketTask.run(NewBaseApplication.c());
                l(pddRocketTask.j());
            }
        }
    }

    public static void h(c cVar) {
        w = cVar;
    }

    public static void j(i iVar) {
        x = iVar;
    }
}
