package com.xunmeng.pinduoduo.l.b;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements d {
    private boolean b(Throwable th) {
        String r;
        if (!(th instanceof IndexOutOfBoundsException) || (r = l.r(th)) == null) {
            return false;
        }
        if (!r.endsWith("has end before start") && !r.endsWith("starts before 0") && !r.contains("ends beyond length")) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (b(th)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            return true;
        }
        return false;
    }
}
