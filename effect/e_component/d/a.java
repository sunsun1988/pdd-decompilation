package com.xunmeng.pinduoduo.effect.e_component.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static volatile e c;
    private static final c i;
    private Throwable j;
    private static final a h = new a();

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f14404a = com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().f();
    public static volatile d b = new b();

    static {
        c cVar = new c();
        i = cVar;
        c = cVar;
    }

    public static a d() {
        if (!f14404a) {
            return h;
        }
        return new a();
    }

    public void e(String str) {
        if (str != null) {
            if (this != h && f14404a) {
                this.j = new Throwable("Explicit termination method '" + str + "' not called");
                c.a(this.j);
                return;
            }
            return;
        }
        throw new NullPointerException("closer == null");
    }

    public void f() {
        c.b(this.j);
        this.j = null;
    }

    public void g() {
        if (this.j != null && f14404a) {
            b.a("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", this.j);
        }
    }

    private a() {
    }
}
