package com.xunmeng.pinduoduo.arch.config;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class n {
    private static volatile n n;

    protected abstract void c();

    public abstract String d(String str, String str2);

    public abstract void e(String str);

    public abstract void f(String str, boolean z);

    public abstract String g();

    public abstract String h();

    public abstract String i();

    public abstract boolean j();

    public abstract void k();

    public abstract boolean l();

    public abstract Object m();

    public static n a() {
        if (n == null) {
            synchronized (com.xunmeng.pinduoduo.arch.config.newstartup.c.class) {
                if (n == null) {
                    n = new com.xunmeng.pinduoduo.arch.config.newstartup.c();
                }
            }
        }
        return n;
    }

    public static void b() {
        a().c();
    }
}
