package com.xunmeng.pinduoduo.apm.avoid;

import com.bytedance.android.bytehook.ByteHook;
import com.xunmeng.pinduoduo.dynamic_so.aa;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AvoidHelper {
    private static boolean j;

    static native void checkHook();

    static native void enableHookAssertNoErrors();

    static native void enableHookCompileMethod();

    static native void enableHookEglSetDamageRegionKHR();

    static native void enableHookJitCompileMethod_();

    static native void enableHookLogHeapCorruption();

    static native void enableHookPthreadExit();

    static native void enableHookUnsafeLogFatalForThreadSuspendAllTimeout(long[] jArr);

    static native void enableHookeEglCreateWindowSurface();

    static native long[] obtainSymbols();

    static {
        try {
            aa.a("crashAvoid");
            j = true;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Aovid", "load crashAvoid fail.", th);
        }
    }

    public static int a(long[] jArr) {
        if (!j) {
            return -1;
        }
        enableHookUnsafeLogFatalForThreadSuspendAllTimeout(jArr);
        return 0;
    }

    public static int b() {
        if (!j) {
            return -1;
        }
        enableHookCompileMethod();
        return 0;
    }

    public static int c() {
        if (!j) {
            return -1;
        }
        enableHookJitCompileMethod_();
        return 0;
    }

    public static long[] d() {
        if (!j) {
            return null;
        }
        return obtainSymbols();
    }

    public static void e() {
        if (!j) {
            return;
        }
        enableHookAssertNoErrors();
    }

    public static int f() {
        if (!j) {
            return -1;
        }
        if (ByteHook.c() != 0) {
            return -2;
        }
        enableHookeEglCreateWindowSurface();
        return 0;
    }

    public static int g() {
        if (!j) {
            return -1;
        }
        if (ByteHook.c() != 0) {
            return -2;
        }
        enableHookPthreadExit();
        return 0;
    }

    public static int h() {
        if (!j) {
            return -1;
        }
        if (ByteHook.c() != 0) {
            return -2;
        }
        enableHookEglSetDamageRegionKHR();
        return 0;
    }

    public static int i() {
        if (!j) {
            return -1;
        }
        enableHookLogHeapCorruption();
        return 0;
    }
}
