package com.xunmeng.pinduoduo.apm.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a e;
    private com.xunmeng.pinduoduo.apm.a.a.a f;

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }

    public void b(com.xunmeng.pinduoduo.apm.a.a.a aVar) {
        this.f = aVar;
        c.l().m();
    }

    public String d() {
        return c.l().s();
    }

    private a() {
    }

    public com.xunmeng.pinduoduo.apm.a.a.a c() {
        return this.f;
    }
}
