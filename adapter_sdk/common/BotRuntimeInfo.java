package com.xunmeng.pinduoduo.adapter_sdk.common;

import com.aimi.android.common.build.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotRuntimeInfo {
    public static final int COMPONENT_TYPE_ACTIVITY = 0;
    public static final int COMPONENT_TYPE_PROVIDER = 3;
    public static final int COMPONENT_TYPE_RECEIVER = 2;
    public static final int COMPONENT_TYPE_SERVICE = 1;
    public static long APP_START_ELAPSED_TIME = b.f884a;
    public static long APP_START_MILLIS_TIME = b.b;
    public static String PROCESS_NAME = b.c;

    public static boolean checkFirstProcess() {
        return b.r();
    }

    public static long getProcessAliveDuration() {
        return b.h();
    }

    public static String getProcessStartCompName() {
        return b.s();
    }

    public static boolean isFirstProcess() {
        return b.q();
    }

    public static boolean isFixProcess() {
        return b.m();
    }

    public static boolean isLifecycleProcess() {
        return b.j();
    }

    public static boolean isMainProcess() {
        return b.i();
    }

    public static boolean isMeepoProcess() {
        return b.n();
    }

    public static boolean isPatchProcess() {
        return b.o();
    }

    public static boolean isProcessStartByUser() {
        return b.v();
    }

    public static boolean isSupportProcess() {
        return b.l();
    }

    public static boolean isTitanProcess() {
        return b.k();
    }

    public static void setInLowPowerMode(boolean z) {
        b.p(z);
    }

    public static void setProcessStartCompName(String str) {
        b.t(str);
    }

    public static void setProcessStartCompType(int i) {
        b.u(i);
    }

    public static int getProcessStartCompType() {
        return b.f;
    }

    public static boolean isInLowPowerMode() {
        return b.d;
    }

    public static boolean isTitanProcessStart() {
        return b.e;
    }
}
