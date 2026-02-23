package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l implements com.xunmeng.effect_core_api.foundation.o {
    @Override // com.xunmeng.effect_core_api.foundation.o
    public void a(String str, String str2) {
        Logger.logV(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0");
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void b(String str, String str2) {
        Logger.logD(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0");
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void c(String str, String str2, Object... objArr) {
        Logger.logD(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0", objArr);
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void e(String str, String str2) {
        Logger.logI(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0");
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void f(String str, String str2, Object... objArr) {
        Logger.logI(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0", objArr);
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void g(String str, String str2) {
        Logger.logW(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0");
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void h(String str, String str2, Object... objArr) {
        Logger.logW(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0", objArr);
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void j(String str, String str2) {
        Logger.logE(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0");
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void k(String str, String str2, Object... objArr) {
        Logger.logE(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), "0", objArr);
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void l(String str, Throwable th) {
        if (!com.xunmeng.pinduoduo.effect.foundation.utils.a.a().b(getClass().getName())) {
            Logger.e(str, th);
            return;
        }
        throw new RuntimeException(str + " frequent");
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void m(String str, String str2, Throwable th) {
        Logger.e(str, com.xunmeng.pinduoduo.effect.foundation.utils.b.b(str2), th);
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void d(String str, Throwable th) {
        Logger.d(str, th);
    }

    @Override // com.xunmeng.effect_core_api.foundation.o
    public void i(String str, Throwable th) {
        Logger.w(str, th);
    }
}
