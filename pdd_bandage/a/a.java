package com.xunmeng.pinduoduo.pdd_bandage.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.l.b.d {
    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if ((th instanceof UnsupportedOperationException) && l.R("Unknown error -22", l.r(th))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jd", "0");
            com.xunmeng.pinduoduo.l.c.c(th);
            return true;
        }
        return false;
    }
}
