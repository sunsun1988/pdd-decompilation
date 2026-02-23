package com.xunmeng.pinduoduo.pdd_bandage.a;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Thread thread, Throwable th) {
        String r;
        if (!l.R(thread.getName(), "GoogleApiHandler") || !(th instanceof IllegalStateException) || (r = l.r(th)) == null || !r.contains("Results have already been set")) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (b(thread, th)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            return true;
        }
        return false;
    }
}
