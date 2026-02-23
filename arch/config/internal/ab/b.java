package com.xunmeng.pinduoduo.arch.config.internal.ab;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.internal.d;
import com.xunmeng.pinduoduo.arch.config.internal.f;
import com.xunmeng.pinduoduo.arch.config.internal.g;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b extends com.xunmeng.pinduoduo.arch.config.internal.d.a<a> {
    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void d(com.xunmeng.pinduoduo.arch.config.bean.a aVar, boolean z) {
        g.f8225a.d(aVar, z);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void e(boolean z, boolean z2, boolean z3) {
        g.f8225a.e(z, z2, z3);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void f(Set<String> set) {
        g.f8225a.g(set);
        g.f8225a.f();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void g(boolean z, String str, boolean z2, boolean z3) {
        g.f8225a.h(z, str, z2, z3);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void h(String str) {
        g.f8225a.i(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void i(String str) {
        g.f8225a.j(str);
    }

    public b() {
        this.s = "ab_update_flag";
        this.t = "ab_update_time";
        this.u = true;
        this.r = d.b().f("ab_update_time", com.pushsdk.a.d);
        this.v = new com.xunmeng.pinduoduo.arch.config.internal.util.g("ab_net_update_lock_prefix");
        this.A = com.xunmeng.pinduoduo.arch.config.internal.a.a.f8164a;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public boolean a() {
        return f.b().i("mango_ab");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void b() {
        f.b().d("mango_ab");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public void c(int i) {
        f.b().e("mango_ab", i);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public e<j> j() {
        return m.d().s("mango_ab", true);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public e<a> k(String str, String str2) {
        final a g = a.g(str2);
        return new e<a>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.b.1
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: c */
            public a get() {
                return g;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.d.a
    public long l() {
        String f = d.b().f("abworker_ab_header_ver", "0");
        try {
            return Long.parseLong(f);
        } catch (Throwable th) {
            Logger.e("PinRC.ABNewStore", "getVersion Wrong headerVer: " + f, th);
            return 0L;
        }
    }
}
