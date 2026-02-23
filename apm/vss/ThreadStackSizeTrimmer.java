package com.xunmeng.pinduoduo.apm.vss;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ThreadStackSizeTrimmer {
    public static native void installHooksNative(boolean z);

    public static native boolean setThreadStackShrinkIgnoredCreatorSoPatternsNative(String[] strArr);

    public static int a(String[] strArr, boolean z) {
        boolean threadStackShrinkIgnoredCreatorSoPatternsNative = setThreadStackShrinkIgnoredCreatorSoPatternsNative(strArr);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "setThreadStackShrinkIgnoredCreatorSoPatternsNative res: " + threadStackShrinkIgnoredCreatorSoPatternsNative);
        installHooksNative(z);
        return -1;
    }

    ThreadStackSizeTrimmer() {
    }
}
