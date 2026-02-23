package com.xunmeng.pinduoduo.apm.common.c;

import android.app.Application;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static Object a(String str) {
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        if (n == null) {
            return null;
        }
        try {
            return n.getSystemService(str);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return null;
        }
    }
}
