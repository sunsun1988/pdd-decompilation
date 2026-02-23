package com.xunmeng.pinduoduo.arch.config.internal.f;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.ab.ABWorker;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.a;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.g;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import com.xunmeng.pinduoduo.arch.config.internal.util.d;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a implements com.xunmeng.pinduoduo.arch.config.internal.c, c.a {
    private String A;
    private String B;
    public final e<g> m;
    private final h_0 r;
    private final e<com.xunmeng.pinduoduo.arch.config.internal.ab.b> s;
    private final e<com.xunmeng.pinduoduo.arch.config.internal.abexp.c> t;
    private final e<com.xunmeng.pinduoduo.arch.config.internal.ab.c> u;
    private final e<com.xunmeng.pinduoduo.arch.config.internal.abexp.a> v;
    private final e<com.xunmeng.pinduoduo.arch.config.internal.d.b> w;
    private final Object x = new Object();
    private boolean y = p.g(Boolean.TRUE);
    private boolean z = false;

    private e<Boolean> C(String str, e<com.xunmeng.pinduoduo.arch.config.internal.ab.a> eVar) {
        com.xunmeng.pinduoduo.arch.config.internal.ab.a aVar;
        int i;
        boolean z;
        final Boolean bool = null;
        if (eVar == null || eVar.get() == null) {
            return null;
        }
        try {
            aVar = eVar.get();
            i = aVar.c;
        } catch (Throwable th) {
            Logger.e("PinRC.ContextTrigger", "checkAccount exception", th);
            HashMap hashMap = new HashMap();
            l.I(hashMap, "ab_key", str);
            l.I(hashMap, "report_error", l.r(th));
            i.e(ErrorCode.GetAbException.code, "getAbException", hashMap);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                    }
                } else {
                    String h = m.d().h();
                    if (h != null && h.equals(ABWorker.k())) {
                        z = Boolean.valueOf(aVar.b);
                    }
                }
                return new e<Boolean>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.7
                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                    /* renamed from: c */
                    public Boolean get() {
                        return bool;
                    }
                };
            }
            z = Boolean.valueOf(aVar.b);
        } else {
            z = false;
        }
        bool = z;
        return new e<Boolean>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.7
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: c */
            public Boolean get() {
                return bool;
            }
        };
    }

    public synchronized boolean n() {
        return this.z;
    }

    public abstract void o();

    public abstract void p(List<String> list, Long l, String str);

    public abstract void q(String str);

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public com.xunmeng.pinduoduo.arch.config.internal.ab.b d() {
        return this.s.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public final com.xunmeng.pinduoduo.arch.config.internal.d.b e() {
        return this.w.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public final com.xunmeng.pinduoduo.arch.config.internal.abexp.a g() {
        return this.v.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public com.xunmeng.pinduoduo.arch.config.internal.abexp.c h() {
        return this.t.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public final g i() {
        return this.m.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public e<Boolean> j(String str) {
        com.xunmeng.pinduoduo.arch.config.internal.ab.b bVar = this.s.get();
        if (TextUtils.isEmpty(this.A)) {
            this.A = com.xunmeng.pinduoduo.arch.config.e.a.H();
        }
        if (com.xunmeng.pinduoduo.arch.foundation.b.e.c(this.w.get().b(this.A, com.pushsdk.a.d), Boolean.TRUE.toString())) {
            return C(str, bVar.E(str));
        }
        if (ABWorker.i() >= p.c(this.u.get().d().get())) {
            return C(str, bVar.E(str));
        }
        D();
        e<Boolean> apply = this.u.get().apply(str);
        if (apply == null) {
            return C(str, bVar.E(str));
        }
        com.xunmeng.pinduoduo.arch.config.internal.e.b.d.f(str, apply.get().toString(), false, true);
        return apply;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public com.xunmeng.pinduoduo.arch.config.internal.ab.c l() {
        return this.u.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(h_0 h_0Var) {
        long currentTimeMillis = System.currentTimeMillis();
        this.r = h_0Var;
        this.w = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<com.xunmeng.pinduoduo.arch.config.internal.d.b>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.1
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public com.xunmeng.pinduoduo.arch.config.internal.d.b get() {
                return new com.xunmeng.pinduoduo.arch.config.internal.d.b();
            }
        });
        this.u = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<com.xunmeng.pinduoduo.arch.config.internal.ab.c>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.2
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public com.xunmeng.pinduoduo.arch.config.internal.ab.c get() {
                return new com.xunmeng.pinduoduo.arch.config.internal.ab.c(com.xunmeng.pinduoduo.arch.foundation.c.c().d());
            }
        });
        this.s = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<com.xunmeng.pinduoduo.arch.config.internal.ab.b>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.3
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public com.xunmeng.pinduoduo.arch.config.internal.ab.b get() {
                return new com.xunmeng.pinduoduo.arch.config.internal.ab.b();
            }
        });
        this.t = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<com.xunmeng.pinduoduo.arch.config.internal.abexp.c>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.4
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public com.xunmeng.pinduoduo.arch.config.internal.abexp.c get() {
                return new com.xunmeng.pinduoduo.arch.config.internal.abexp.c();
            }
        });
        this.v = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<com.xunmeng.pinduoduo.arch.config.internal.abexp.a>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.5
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public com.xunmeng.pinduoduo.arch.config.internal.abexp.a get() {
                return new com.xunmeng.pinduoduo.arch.config.internal.abexp.a();
            }
        });
        this.m = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<g>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.a.6
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public g get() {
                return new g();
            }
        });
        this.A = com.xunmeng.pinduoduo.arch.config.e.a.H();
        this.B = com.xunmeng.pinduoduo.arch.config.e.a.I();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        Logger.logI("PinRC.ContextTrigger", "ContextTrigger init cost time: " + currentTimeMillis2, "0");
        d.c("context_trigger", currentTimeMillis2);
    }

    private void D() {
        if (!com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            return;
        }
        synchronized (this.x) {
            if (this.y) {
                this.y = false;
                this.z = true;
            } else {
                this.z = false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public a.C0452a k(String str) {
        a.b bVar;
        com.xunmeng.pinduoduo.arch.config.internal.abexp.c h = h();
        e<a.b> E = h.E(str);
        if (E != null && (bVar = E.get()) != null && !h.m(bVar) && bVar.b == 1) {
            if (TextUtils.isEmpty(this.B)) {
                this.B = com.xunmeng.pinduoduo.arch.config.e.a.I();
            }
            boolean f = this.w.get().f(this.B, false);
            a.C0452a c0452a = bVar.d;
            if (f) {
                return c0452a;
            }
            String str2 = c0452a.i;
            if (TextUtils.isEmpty(str2)) {
                return c0452a;
            }
            if (com.xunmeng.pinduoduo.arch.config.e.a.t(com.aimi.android.common.build.a.h, str2)) {
                return c0452a;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072nL\u0005\u0007%s\u0005\u0007%s", "0", str, c0452a);
            i.f(ErrorCode.NotMeetAppVerExp.code, "get not meet app ver exp", str, com.xunmeng.pinduoduo.arch.config.internal.util.b.a("versionLimit", str2).c());
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c
    public final c.a c() {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c.a
    public final h_0 f() {
        return this.r;
    }
}
