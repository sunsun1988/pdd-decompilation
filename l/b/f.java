package com.xunmeng.pinduoduo.l.b;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements d {
    private boolean b(Throwable th) {
        StackTraceElement[] stackTrace;
        if (!(th instanceof IllegalArgumentException) || l.r(th) == null || !l.r(th).contains("reportSizeConfigurations: ActivityRecord not found for") || (stackTrace = th.getStackTrace()) == null) {
            return false;
        }
        for (int length = stackTrace.length - 1; length > -1 && stackTrace.length - length <= 20; length--) {
            StackTraceElement stackTraceElement = stackTrace[length];
            if (l.R("android.app.ActivityThread", stackTraceElement.getClassName()) && l.R("ActivityThread.java", stackTraceElement.getFileName()) && l.R("reportSizeConfigurations", stackTraceElement.getMethodName())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (b(th)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            com.xunmeng.pinduoduo.l.c.a(th);
            return true;
        }
        return false;
    }
}
