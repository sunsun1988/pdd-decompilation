package com.xunmeng.pinduoduo.rocket.core.a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    public static String b(Throwable th) {
        return String.format("ErrorMessage: %s\nStackTrace: %s", String.valueOf(th), a(th));
    }

    public static List<String> a(Throwable th) {
        ArrayList arrayList = new ArrayList();
        if (th == null) {
            return arrayList;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null && stackTrace.length != 0) {
            int length = stackTrace.length;
            for (StackTraceElement stackTraceElement : stackTrace) {
                arrayList.add(String.valueOf(stackTraceElement));
            }
        }
        return arrayList;
    }
}
