package com.xunmeng.pinduoduo.lego.v8.utils.promise;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s extends LePromise {
    public synchronized boolean F() {
        return d();
    }

    public synchronized void H(boolean z, Object obj) {
        if (z) {
            g(obj);
        } else {
            h(obj);
        }
    }

    public synchronized void I(t tVar, t tVar2) {
        if (!b()) {
            i(tVar, tVar2);
        } else if (c()) {
            Object e = e();
            if (tVar != null) {
                tVar.a(e);
            }
        } else if (d()) {
            Object f = f();
            if (tVar2 != null) {
                tVar2.a(f);
            }
        }
    }

    public static s G(q qVar) {
        if (qVar == null) {
            return null;
        }
        s sVar = new s();
        qVar.a(sVar);
        return sVar;
    }
}
