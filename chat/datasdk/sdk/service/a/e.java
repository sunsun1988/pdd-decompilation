package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.base.c.s;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static void a(String str, String str2) {
        PLog.logI("MsgSDK_" + str, str2, "0", (Object[]) null);
    }

    public static void b(String str, String str2, Object... objArr) {
        PLog.logI("MsgSDK_" + str, str2, "0", objArr);
    }

    public static void c(String str, String str2) {
        s.a("MsgSDK_" + str, str2);
    }

    public static void d(String str, String str2) {
        PLog.logE("MsgSDK_" + str, str2, "0", (Object[]) null);
    }

    public static void e(String str, String str2, Object... objArr) {
        PLog.logE("MsgSDK_" + str, str2, "0", objArr);
    }
}
