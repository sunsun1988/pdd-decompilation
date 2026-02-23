package com.xunmeng.pinduoduo.pdd_bandage.a;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Throwable th) {
        StackTraceElement[] stackTrace;
        if (th != null && (th instanceof ArrayIndexOutOfBoundsException) && (stackTrace = th.getStackTrace()) != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null && l.R("android.widget.OverScroller$SplineOverScroller", stackTraceElement.getClassName()) && l.R("OverScroller.java", stackTraceElement.getFileName()) && l.R("update", stackTraceElement.getMethodName())) {
                    return true;
                }
            }
        }
        return false;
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
