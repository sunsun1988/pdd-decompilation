package com.xunmeng.pinduoduo.pdd_bandage.a;

import android.text.TextUtils;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Throwable th) {
        StackTraceElement[] stackTrace;
        if (!(th instanceof WindowManager.BadTokenException) || TextUtils.isEmpty(l.r(th)) || !l.r(th).contains("is not valid; is your activity running?") || (stackTrace = th.getStackTrace()) == null) {
            return false;
        }
        for (int length = stackTrace.length - 1; length > -1 && stackTrace.length - length <= 20; length--) {
            StackTraceElement stackTraceElement = stackTrace[length];
            if (l.R("android.widget.Toast$TN", stackTraceElement.getClassName()) && l.R("Toast.java", stackTraceElement.getFileName()) && l.R("handleShow", stackTraceElement.getMethodName())) {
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
