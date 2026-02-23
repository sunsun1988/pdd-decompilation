package com.xunmeng.pinduoduo.util;

import android.content.Intent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    private static Class<? extends IAlarmAnalyzer> c;
    private static volatile IAlarmAnalyzer d;

    public static IAlarmAnalyzer a() {
        if (d == null) {
            synchronized (d.class) {
                if (d == null) {
                    d = e(c);
                }
            }
        }
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xunmeng.pinduoduo.util.IAlarmAnalyzer e(java.lang.Class<? extends com.xunmeng.pinduoduo.util.IAlarmAnalyzer> r0) {
        /*
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Exception -> L9
            com.xunmeng.pinduoduo.util.IAlarmAnalyzer r0 = (com.xunmeng.pinduoduo.util.IAlarmAnalyzer) r0     // Catch: java.lang.Exception -> L9
            goto Le
        L9:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L12
            com.xunmeng.pinduoduo.util.IAlarmAnalyzer r0 = com.xunmeng.pinduoduo.util.e.f25193a
        L12:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.util.d.e(java.lang.Class):com.xunmeng.pinduoduo.util.IAlarmAnalyzer");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(Intent intent, int i) {
    }

    private d() {
    }
}
