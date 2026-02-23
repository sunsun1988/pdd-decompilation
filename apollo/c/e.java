package com.xunmeng.pinduoduo.apollo.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements com.xunmeng.core.config.c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6763a;
    private Map<com.xunmeng.core.config.d, com.xunmeng.pinduoduo.apollo.g.f> b = new ConcurrentHashMap();
    private Map<com.xunmeng.core.config.a, com.xunmeng.pinduoduo.arch.config.c> c = new ConcurrentHashMap();
    private Map<com.xunmeng.core.config.b, com.xunmeng.pinduoduo.arch.config.d> d = new ConcurrentHashMap();

    @Override // com.xunmeng.core.config.c
    public String getConfiguration(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, f6763a, false, 3364);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.apollo.a.l().y(str, str2);
    }

    @Override // com.xunmeng.core.config.c
    public boolean isUpdatedCurrentProcess() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6763a, false, 3374);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return m.j().s(2);
    }

    @Override // com.xunmeng.core.config.c
    public void registerConfigStatListener(com.xunmeng.core.config.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f6763a, false, 3370).f1422a || bVar == null || ((com.xunmeng.pinduoduo.arch.config.d) l.h(this.d, bVar)) != null) {
            return;
        }
        bVar.getClass();
        com.xunmeng.pinduoduo.arch.config.d a2 = h.a(bVar);
        l.I(this.d, bVar, a2);
        com.xunmeng.pinduoduo.apollo.a.l().z(a2);
    }

    @Override // com.xunmeng.core.config.c
    public void registerConfigVersionListener(com.xunmeng.core.config.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f6763a, false, 3366).f1422a || aVar == null || ((com.xunmeng.pinduoduo.arch.config.c) l.h(this.c, aVar)) != null) {
            return;
        }
        aVar.getClass();
        com.xunmeng.pinduoduo.arch.config.c a2 = g.a(aVar);
        l.I(this.c, aVar, a2);
        com.xunmeng.pinduoduo.apollo.a.l().F(a2);
    }

    @Override // com.xunmeng.core.config.c
    public boolean registerListener(String str, com.xunmeng.core.config.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, dVar}, this, f6763a, false, 3350);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dVar == null || ((com.xunmeng.pinduoduo.apollo.g.f) l.h(this.b, dVar)) != null) {
            return false;
        }
        dVar.getClass();
        com.xunmeng.pinduoduo.apollo.g.f a2 = f.a(dVar);
        l.I(this.b, dVar, a2);
        return com.xunmeng.pinduoduo.apollo.a.l().w(str, a2);
    }

    @Override // com.xunmeng.core.config.c
    public boolean staticRegisterListener(String str, boolean z, com.xunmeng.core.config.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), dVar}, this, f6763a, false, 3354);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dVar == null) {
            return false;
        }
        return m.af(str, z, new i(dVar));
    }

    @Override // com.xunmeng.core.config.c
    public boolean staticUnregisterListener(String str, com.xunmeng.core.config.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, dVar}, this, f6763a, false, 3361);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dVar == null) {
            return false;
        }
        return m.ag(str, new i(dVar));
    }

    @Override // com.xunmeng.core.config.c
    public void unRegisterConfigStatListener(com.xunmeng.core.config.b bVar) {
        com.xunmeng.pinduoduo.arch.config.d dVar;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f6763a, false, 3372).f1422a || bVar == null || (dVar = (com.xunmeng.pinduoduo.arch.config.d) l.h(this.d, bVar)) == null) {
            return;
        }
        this.d.remove(bVar);
        com.xunmeng.pinduoduo.apollo.a.l().E(dVar);
    }

    @Override // com.xunmeng.core.config.c
    public void unRegisterConfigVersionListener(com.xunmeng.core.config.a aVar) {
        com.xunmeng.pinduoduo.arch.config.c cVar;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f6763a, false, 3369).f1422a || aVar == null || (cVar = (com.xunmeng.pinduoduo.arch.config.c) l.h(this.c, aVar)) == null) {
            return;
        }
        this.c.remove(aVar);
        com.xunmeng.pinduoduo.apollo.a.l().G(cVar);
    }

    @Override // com.xunmeng.core.config.c
    public boolean unregisterListener(String str, com.xunmeng.core.config.d dVar) {
        com.xunmeng.pinduoduo.apollo.g.f fVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, dVar}, this, f6763a, false, 3358);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dVar == null || (fVar = (com.xunmeng.pinduoduo.apollo.g.f) l.h(this.b, dVar)) == null) {
            return false;
        }
        this.b.remove(dVar);
        return com.xunmeng.pinduoduo.apollo.a.l().x(str, fVar);
    }
}
