package com.xunmeng.pinduoduo.glide.monitor;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    private static volatile l i;
    private b h;

    static l a() {
        if (i == null) {
            i = new l();
        }
        return i;
    }

    private static b k() {
        Class<? extends b> cls = com.xunmeng.pinduoduo.glide.e.d.b;
        if (cls != null) {
            try {
                a().h = cls.newInstance();
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073yw\u0005\u0007%s\u0005\u0007%s", "0", cls.toString(), e.toString());
            }
            return a().h;
        }
        return null;
    }

    public static int b() {
        return j().h().b();
    }

    public static int c() {
        return j().h().c();
    }

    public static int d() {
        return j().h().d();
    }

    public static int e() {
        return j().h().e();
    }

    public static int f() {
        return j().h().f();
    }

    public static int g() {
        return j().h().g();
    }

    private static b j() {
        b bVar = a().h;
        if (bVar == null) {
            bVar = k();
            a().h = bVar;
        }
        if (bVar == null) {
            return new f();
        }
        return bVar;
    }

    private l() {
    }
}
