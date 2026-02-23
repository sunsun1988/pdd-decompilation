package com.xunmeng.pinduoduo.sensitive_api_impl.h;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static Method b;

    static {
        try {
            b = Class.forName("com.xunmeng.pinduoduo.ra.TestAutomationUtils").getMethod("report", String.class, String.class, String.class, Throwable.class);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    public static void a(String str, String str2, String str3, Throwable th) {
        Method method = b;
        if (method != null) {
            try {
                method.invoke(null, str, str2, str3, th);
            } catch (Throwable th2) {
                ThrowableExtension.printStackTrace(th2);
            }
        }
    }
}
