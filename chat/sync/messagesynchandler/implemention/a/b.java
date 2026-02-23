package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.base.c.s;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void a(String str, String str2) {
        PLog.logI("Sync_" + str, str2, "0", (Object[]) null);
    }

    public static void b(String str, String str2, Object... objArr) {
        PLog.logI("Sync_" + str, str2, "0", objArr);
    }

    public static void c(String str, String str2) {
        s.a("Sync_" + str, str2);
    }

    public static void d(String str, String str2) {
        PLog.logE("Sync_" + str, str2, "0", (Object[]) null);
    }

    public static void e(String str, String str2, Object... objArr) {
        PLog.logE("Sync_" + str, str2, "0", objArr);
    }
}
