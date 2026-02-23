package com.xunmeng.pinduoduo.apm.leak;

import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6655a;
    private static volatile b g;
    private com.xunmeng.pinduoduo.apm.leak.a.f h;
    private com.xunmeng.pinduoduo.apm.leak.a.e i;

    public static b b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f6655a, true, 20241);
        if (c.f1422a) {
            return (b) c.b;
        }
        if (g == null) {
            synchronized (b.class) {
                if (g == null) {
                    g = new b();
                }
            }
        }
        return g;
    }

    public void f(com.xunmeng.pinduoduo.apm.leak.a.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f6655a, false, 20262).f1422a) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "sdk version < 26, return.");
        } else {
            h.t().G(aVar);
        }
    }

    public void c(com.xunmeng.pinduoduo.apm.leak.a.e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f6655a, false, 20255).f1422a) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 21) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "sdk version < 21, return.");
            } else if (eVar == null) {
                com.xunmeng.pinduoduo.apm.common.b.g("Papm.Leak.Detector", "init leakPluginCallback is null!");
            } else {
                h.t().D(eVar);
                this.i = eVar;
                this.h = eVar.u();
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Leak.Detector", "LeakPlugin init error!", e);
        }
    }

    private b() {
    }

    public com.xunmeng.pinduoduo.apm.leak.a.f d() {
        return this.h;
    }

    public com.xunmeng.pinduoduo.apm.leak.a.e e() {
        return this.i;
    }
}
