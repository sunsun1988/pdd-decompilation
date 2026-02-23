package com.xunmeng.pinduoduo.lego.v8.core;

import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p implements com.xunmeng.pinduoduo.lego.dependency.g {
    @Override // com.xunmeng.pinduoduo.lego.dependency.g
    public void a(final u uVar) {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().H(new com.xunmeng.pinduoduo.apm.b.a() { // from class: com.xunmeng.pinduoduo.lego.v8.core.p.1
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                return uVar.a();
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoCrashReporter", "onAnrHappen");
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void e() {
                com.xunmeng.pinduoduo.apm.b.b.b(this);
            }
        });
        com.xunmeng.pinduoduo.apm.crash.core.a.l().J(new com.xunmeng.pinduoduo.apm.b.c() { // from class: com.xunmeng.pinduoduo.lego.v8.core.p.2
            @Override // com.xunmeng.pinduoduo.apm.b.c
            public void a(ExceptionBean exceptionBean) {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoCrashReporter", "onCrashHappen");
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                return uVar.a();
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.c
            public void c() {
                com.xunmeng.pinduoduo.apm.b.d.a(this);
            }
        });
        com.xunmeng.pinduoduo.apm.crash.core.a.l().G(new com.xunmeng.pinduoduo.apm.b.h() { // from class: com.xunmeng.pinduoduo.lego.v8.core.p.3
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoCrashReporter", "onExceptionHappen");
                return uVar.a();
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.h
            public void c(ExceptionBean exceptionBean) {
                com.xunmeng.pinduoduo.apm.b.i.a(this, exceptionBean);
            }
        });
        com.xunmeng.pinduoduo.apm.caton.b.u().x(new com.xunmeng.pinduoduo.apm.caton.a.a() { // from class: com.xunmeng.pinduoduo.lego.v8.core.p.4
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                return uVar.a();
            }

            @Override // com.xunmeng.pinduoduo.apm.caton.a.a
            public void c(com.xunmeng.pinduoduo.apm.caton.a aVar) {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoCrashReporter", "onCatonHappen");
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.g
    public void b(Throwable th) {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().z(th);
    }
}
