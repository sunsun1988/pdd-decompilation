package com.xunmeng.pinduoduo.pdd_bandage.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Throwable th) {
        StackTraceElement[] stackTrace;
        if (th instanceof NullPointerException) {
            NullPointerException nullPointerException = (NullPointerException) th;
            if (TextUtils.equals("Attempt to invoke interface method 'int java.lang.CharSequence.length()' on a null object reference", nullPointerException.getMessage()) && (stackTrace = nullPointerException.getStackTrace()) != null && stackTrace.length >= 5) {
                StackTraceElement stackTraceElement = stackTrace[0];
                if (l.R("android.text.SpannableStringBuilder", stackTraceElement.getClassName()) && l.R("replace", stackTraceElement.getMethodName())) {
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
            com.xunmeng.pinduoduo.l.c.a(th);
            return true;
        }
        return false;
    }
}
