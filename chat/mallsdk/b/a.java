package com.xunmeng.pinduoduo.chat.mallsdk.b;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(String str, String str2) {
        PLog.logI("MallSDK_" + str, str2, "0", (Object[]) null);
    }

    public static void b(String str, String str2, Object... objArr) {
        PLog.logI("MallSDK_" + str, str2, "0", objArr);
    }

    public static void c(String str, String str2) {
        PLog.logE("MallSDK_" + str, str2, "0", (Object[]) null);
    }

    public static void d(String str, String str2, Object... objArr) {
        PLog.logE("MallSDK_" + str, str2, "0", objArr);
    }
}
