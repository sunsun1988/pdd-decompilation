package com.xunmeng.pinduoduo.chat.foundation.baseComponent.b;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.d;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.f;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a<M extends d, V extends b> implements e<M, V>, com.xunmeng.pinduoduo.chat.foundation.baseComponent.e {
    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.d D;
    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.c E;
    public f F;
    private M b;
    private V c;

    public void M() {
        this.c = null;
        this.D = null;
        this.E = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void N(com.xunmeng.pinduoduo.arch.foundation.a.a<V> aVar) {
        V v = this.c;
        if (v != null) {
            aVar.a(v);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean O(com.xunmeng.pinduoduo.arch.foundation.a.c<com.xunmeng.pinduoduo.chat.foundation.baseComponent.d, Boolean> cVar, boolean z) {
        return p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.D).h(cVar).j(Boolean.valueOf(z)));
    }

    public a(V v, M m) {
        this.b = m;
        this.c = v;
    }

    public void I(Event event) {
    }

    public boolean J(Event event) {
        return false;
    }

    public final V G() {
        return this.c;
    }

    public final M H() {
        return this.b;
    }

    public void K() {
    }

    public void L() {
    }
}
