package com.xunmeng.pinduoduo.u;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.b.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.core.log.a.a, b {
    @Override // com.xunmeng.core.log.a.a
    public void A(String str, String str2, Object... objArr) {
        PLog.w(str, str2, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void D(String str, Throwable th, String str2) {
        PLog.logW(str, th, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void E(String str, String str2, Throwable th) {
        PLog.w(str, str2, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void H(String str, String str2, String str3) {
        PLog.logE(str, str2, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void I(String str, String str2, Object... objArr) {
        PLog.e(str, str2, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void L(String str, Throwable th, String str2) {
        PLog.logE(str, th, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void M(String str, String str2, Throwable th) {
        PLog.e(str, str2, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void b(String str, String str2, String str3) {
        PLog.logV(str, str2, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void c(String str, String str2, Object... objArr) {
        PLog.v(str, str2, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void f(String str, Throwable th, String str2) {
        PLog.logV(str, th, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void g(String str, String str2, Throwable th) {
        PLog.v(str, str2, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void j(String str, String str2, String str3) {
        PLog.logD(str, str2, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void k(String str, String str2, Object... objArr) {
        PLog.d(str, str2, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void n(String str, Throwable th, String str2) {
        PLog.logD(str, th, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void o(String str, String str2, Throwable th) {
        PLog.d(str, str2, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void r(String str, String str2, String str3) {
        PLog.logI(str, str2, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void s(String str, String str2, Object... objArr) {
        PLog.i(str, str2, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void v(String str, Throwable th, String str2) {
        PLog.logI(str, th, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void w(String str, String str2, Throwable th) {
        PLog.i(str, str2, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void z(String str, String str2, String str3) {
        PLog.logW(str, str2, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void B(String str, String str2, String str3, Object... objArr) {
        PLog.logW(str, str2, str3, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void F(String str, String str2, Throwable th, String str3) {
        PLog.logW(str, str2, th, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void J(String str, String str2, String str3, Object... objArr) {
        PLog.logE(str, str2, str3, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void N(String str, String str2, Throwable th, String str3) {
        PLog.logE(str, str2, th, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void d(String str, String str2, String str3, Object... objArr) {
        PLog.logV(str, str2, str3, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void h(String str, String str2, Throwable th, String str3) {
        PLog.logV(str, str2, th, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void l(String str, String str2, String str3, Object... objArr) {
        PLog.logD(str, str2, str3, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void p(String str, String str2, Throwable th, String str3) {
        PLog.logD(str, str2, th, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void t(String str, String str2, String str3, Object... objArr) {
        PLog.logI(str, str2, str3, objArr);
    }

    @Override // com.xunmeng.core.log.a.a
    public void x(String str, String str2, Throwable th, String str3) {
        PLog.logI(str, str2, th, str3);
    }

    @Override // com.xunmeng.core.log.a.a
    public void C(String str, Throwable th) {
        PLog.w(str, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void G(String str, String str2) {
        PLog.e(str, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void K(String str, Throwable th) {
        PLog.e(str, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void a(String str, String str2) {
        PLog.v(str, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void e(String str, Throwable th) {
        PLog.v(str, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void i(String str, String str2) {
        PLog.d(str, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void m(String str, Throwable th) {
        PLog.d(str, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void q(String str, String str2) {
        PLog.i(str, str2);
    }

    @Override // com.xunmeng.core.log.a.a
    public void u(String str, Throwable th) {
        PLog.i(str, th);
    }

    @Override // com.xunmeng.core.log.a.a
    public void y(String str, String str2) {
        PLog.w(str, str2);
    }

    @Override // com.xunmeng.core.log.b.b
    public com.xunmeng.core.log.a.a a() {
        return this;
    }
}
