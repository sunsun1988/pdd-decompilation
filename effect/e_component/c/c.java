package com.xunmeng.pinduoduo.effect.e_component.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f14402a = new HashMap();
    private final com.xunmeng.pinduoduo.effect.e_component.d.a h = com.xunmeng.pinduoduo.effect.e_component.d.a.d();
    private volatile boolean i = false;
    private final d g = new d() { // from class: com.xunmeng.pinduoduo.effect.e_component.c.c.1
        @Override // com.xunmeng.effect_core_api.foundation.m.c
        public Map<String, String> extraInfo() {
            return c.this.f14402a;
        }
    };

    public synchronized void d(String str, String str2) {
        c();
        l.I(this.f14402a, str, str2);
    }

    public void e() {
        this.i = false;
        f();
        com.xunmeng.pinduoduo.effect.e_component.d.a aVar = this.h;
        if (aVar != null) {
            aVar.f();
        }
        a.e().c(this.g);
    }

    public synchronized void f() {
        this.f14402a.clear();
    }

    public static c b() {
        return new c();
    }

    public void c() {
        if (this.i) {
            return;
        }
        this.i = true;
        com.xunmeng.pinduoduo.effect.e_component.d.a aVar = this.h;
        if (aVar != null) {
            aVar.e("destroy");
        }
        a.e().b(this.g);
    }

    protected void finalize() throws Throwable {
        com.xunmeng.pinduoduo.effect.e_component.d.a aVar = this.h;
        if (aVar != null) {
            aVar.g();
        }
        super.finalize();
    }

    private c() {
        c();
    }
}
