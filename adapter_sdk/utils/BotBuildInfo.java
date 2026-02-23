package com.xunmeng.pinduoduo.adapter_sdk.utils;

import com.aimi.android.common.build.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotBuildInfo {
    public static boolean DEBUG = a.f883a;
    public static String APPLICATION_ID = a.b;
    public static String INTERVAL_VERSION = a.n;
    public static String COMMIT_ID = a.o;
    public static boolean LITE_MODE = a.q;
    public static int TARGET_SDK_VERSION = a.v;
    public static int PATCH_VERSION = a.P;

    public static void setRealVersionCode(int i) {
        a.V(i);
    }

    public static void setRealVersionName(String str) {
        a.W(str);
    }

    public static int getRealVersionCode() {
        return a.g;
    }

    public static String getRealVersionName() {
        return a.h;
    }
}
