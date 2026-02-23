package com.xunmeng.pinduoduo.f.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static b d;
    private static Class<? extends b> e;

    private static synchronized b f() {
        synchronized (c.class) {
            if (d == null) {
                g(e);
                b bVar = d;
                if (bVar != null) {
                    return bVar;
                }
                d = new a();
            }
            return d;
        }
    }

    private static void g(Class<? extends b> cls) {
        if (cls != null) {
            try {
                d = cls.newInstance();
            } catch (Exception unused) {
            }
        }
    }

    private static void h() {
        e = com.xunmeng.pinduoduo.g.c.class;
    }

    public static String a() {
        return f().a();
    }

    public static String b(String str) {
        return f().b(str);
    }

    public static String c(String str) {
        return f().c(str);
    }

    static {
        h();
    }
}
