package com.xunmeng.pinduoduo.pdd_bandage.a;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j implements com.xunmeng.pinduoduo.l.b.d {
    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        String r;
        if ((th instanceof NullPointerException) && (r = l.r(th)) != null && r.startsWith("Attempt to invoke virtual method 'void ") && r.endsWith(".qs.external.ll111.l11l11ll1()' on a null object reference")) {
            com.xunmeng.pinduoduo.l.c.c(th);
            return true;
        }
        return false;
    }
}
