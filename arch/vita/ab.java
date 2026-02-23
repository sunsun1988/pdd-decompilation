package com.xunmeng.pinduoduo.arch.vita;

import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.k;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class ab implements h {
    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public final k c(h hVar) {
        return new VitaManagerImpl(hVar);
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
    public e g() {
        return i.c(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public b h() {
        return i.d(this);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.h
    public k.a i() {
        return i.e(this);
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
    public void r(k kVar) {
        i.l(this, kVar);
    }
}
