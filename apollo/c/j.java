package com.xunmeng.pinduoduo.apollo.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.GlobalListener;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j extends GlobalListener {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.core.ab.api.GlobalListener f6764a;

    @Override // com.xunmeng.pinduoduo.arch.config.GlobalListener
    public void b() {
        this.f6764a.a();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.GlobalListener
    public void c() {
        this.f6764a.b();
    }

    @Override // com.xunmeng.pinduoduo.arch.config.GlobalListener
    public void d(int i, String str) {
        this.f6764a.c(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        return this.f6764a.equals(((j) obj).f6764a);
    }

    public int hashCode() {
        return l.q(this.f6764a);
    }

    public j(com.xunmeng.core.ab.api.GlobalListener globalListener) {
        this.f6764a = globalListener;
    }
}
