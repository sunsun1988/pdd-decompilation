package com.xunmeng.pinduoduo.l.b;

import android.text.TextUtils;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements d {
    private boolean c(Throwable th) {
        if ((th instanceof WindowManager.BadTokenException) && !TextUtils.isEmpty(l.r(th)) && l.r(th).contains("is not valid; is your activity running?")) {
            if (b()) {
                return true;
            }
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace == null) {
                return false;
            }
            for (int length = stackTrace.length - 1; length > -1 && stackTrace.length - length <= 20; length--) {
                StackTraceElement stackTraceElement = stackTrace[length];
                if (l.R("android.app.ActivityThread", stackTraceElement.getClassName()) && l.R("ActivityThread.java", stackTraceElement.getFileName()) && l.R("handleResumeActivity", stackTraceElement.getMethodName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.l.a.c().n("ab_bandage_all_bad_token_exception_63100");
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (c(th)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            com.xunmeng.pinduoduo.l.c.a(th);
            return true;
        }
        return false;
    }
}
