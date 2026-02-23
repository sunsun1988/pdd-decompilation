package com.xunmeng.pinduoduo.apm.vss;

import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class WVPreAllocTrimmer {
    static native boolean installHooksNative(int i, ClassLoader classLoader, boolean z);

    public static boolean a() {
        return installHooksNative(Build.VERSION.SDK_INT, WVPreAllocTrimmer.class.getClassLoader(), false);
    }

    WVPreAllocTrimmer() {
    }
}
