package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.effect_core_api.foundation.m;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j implements com.xunmeng.effect_core_api.foundation.m {
    private static final String f = com.xunmeng.effect_core_api.c.a("C_Exception");
    private final Map<m.b, b> g = new ConcurrentHashMap();
    private final Map<m.a, a> h = new ConcurrentHashMap();
    private final Map<m.d, c> i = new ConcurrentHashMap();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a implements com.xunmeng.pinduoduo.apm.b.a {

        /* renamed from: a  reason: collision with root package name */
        private final m.a f14476a;

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map<String, String> b() {
            return this.f14476a.extraInfo();
        }

        public a(m.a aVar) {
            this.f14476a = aVar;
        }

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map d(Throwable th) {
            return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
        }

        @Override // com.xunmeng.pinduoduo.apm.b.a
        public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
            com.xunmeng.pinduoduo.apm.b.b.a(this, aVar);
        }

        @Override // com.xunmeng.pinduoduo.apm.b.a
        public void e() {
            com.xunmeng.pinduoduo.apm.b.b.b(this);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class b implements com.xunmeng.pinduoduo.apm.b.c {
        private final m.b e;

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map<String, String> b() {
            return this.e.extraInfo();
        }

        public b(m.b bVar) {
            this.e = bVar;
        }

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map d(Throwable th) {
            return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
        }

        @Override // com.xunmeng.pinduoduo.apm.b.c
        public void a(ExceptionBean exceptionBean) {
            com.xunmeng.pinduoduo.apm.b.d.b(this, exceptionBean);
        }

        @Override // com.xunmeng.pinduoduo.apm.b.c
        public void c() {
            com.xunmeng.pinduoduo.apm.b.d.a(this);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class c implements com.xunmeng.pinduoduo.apm.b.h {

        /* renamed from: a  reason: collision with root package name */
        private final m.d f14477a;

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map<String, String> b() {
            return this.f14477a.extraInfo();
        }

        public c(m.d dVar) {
            this.f14477a = dVar;
        }

        @Override // com.xunmeng.pinduoduo.apm.common.b.c
        public Map d(Throwable th) {
            return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
        }

        @Override // com.xunmeng.pinduoduo.apm.b.h
        public void c(ExceptionBean exceptionBean) {
            com.xunmeng.pinduoduo.apm.b.i.a(this, exceptionBean);
        }
    }

    @Override // com.xunmeng.effect_core_api.foundation.m
    public void c(m.b bVar) {
        b bVar2 = new b(bVar);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.g, bVar, bVar2);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().J(bVar2);
    }

    @Override // com.xunmeng.effect_core_api.foundation.m
    public void d(m.a aVar) {
        a aVar2 = new a(aVar);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.h, aVar, aVar2);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().H(aVar2);
    }

    @Override // com.xunmeng.effect_core_api.foundation.m
    public void e(m.d dVar) {
        c cVar = new c(dVar);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.i, dVar, cVar);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().G(cVar);
    }

    @Override // com.xunmeng.effect_core_api.foundation.m
    public void a(Throwable th) {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().v(th);
    }

    @Override // com.xunmeng.effect_core_api.foundation.m
    public void b(Throwable th) {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
    }
}
