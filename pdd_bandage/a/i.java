package com.xunmeng.pinduoduo.pdd_bandage.a;

import android.os.TransactionTooLargeException;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Thread thread, Throwable th) {
        StackTraceElement[] stackTrace;
        if ((th instanceof RuntimeException) && (th.getCause() instanceof TransactionTooLargeException) && (stackTrace = th.getStackTrace()) != null && stackTrace.length > 0) {
            for (int length = stackTrace.length - 1; length > -1; length--) {
                StackTraceElement stackTraceElement = stackTrace[length];
                if (stackTraceElement != null && l.R("android.app.servertransaction.PendingTransactionActions$StopInfo", stackTraceElement.getClassName()) && l.R("PendingTransactionActions.java", stackTraceElement.getFileName()) && l.R("run", stackTraceElement.getMethodName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (b(thread, th)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            com.xunmeng.pinduoduo.l.c.b(th);
            return true;
        }
        return false;
    }
}
