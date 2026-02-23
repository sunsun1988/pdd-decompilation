package com.xunmeng.pinduoduo.arch.vita;

import android.app.Application;
import android.app.PddActivityThread;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ad implements h {
    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public Map<String, String> a() {
        return new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.p.a b(String str, boolean z, String str2) {
        return new com.xunmeng.pinduoduo.arch.vita.d.h();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public k c(h hVar) {
        return new aj(hVar);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public e g() {
        return new com.xunmeng.pinduoduo.arch.vita.d.e();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public b h() {
        return new com.xunmeng.pinduoduo.arch.vita.d.a();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public k.a i() {
        return new com.xunmeng.pinduoduo.arch.vita.d.i();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public boolean d() {
        return i.a(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public VitaClient.Env e() {
        return i.b(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public Application f() {
        return PddActivityThread.currentApplication();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.n.a j() {
        return i.f(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.n.b k() {
        return i.g(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public j l() {
        return i.h(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public com.xunmeng.pinduoduo.arch.vita.o.a m() {
        return i.i(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public String o() {
        return i.j(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public String p() {
        return i.k(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public boolean s() {
        return i.m(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public boolean t() {
        return i.n(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public boolean u() {
        return i.o(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public boolean v() {
        return i.p(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public long n() {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public String q() {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public void r(k kVar) {
        i.l(this, kVar);
    }
}
