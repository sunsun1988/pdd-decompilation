package com.xunmeng.pinduoduo.l.b;

import android.os.DeadSystemException;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements d {
    private boolean b(Throwable th) {
        StackTraceElement[] stackTrace;
        if ((th instanceof RuntimeException) && (th.getCause() instanceof DeadSystemException) && (stackTrace = th.getStackTrace()) != null && stackTrace.length > 0) {
            StackTraceElement stackTraceElement = stackTrace[0];
            if (l.R("android.app.servertransaction.PendingTransactionActions$StopInfo", stackTraceElement.getClassName()) && l.R("PendingTransactionActions.java", stackTraceElement.getFileName()) && l.R("run", stackTraceElement.getMethodName())) {
                return true;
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
