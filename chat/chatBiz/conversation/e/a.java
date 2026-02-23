package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(String str, String str2) {
        PLog.logI("ConversationLog_" + str, str2, "0", (Object[]) null);
    }

    public static void b(String str, String str2, Object... objArr) {
        PLog.logI("ConversationLog_" + str, str2, "0", objArr);
    }

    public static void c(String str, String str2) {
        PLog.logE("ConversationLog_" + str, str2, "0", (Object[]) null);
    }

    public static void d(String str, Throwable th) {
        PLog.e("ConversationLog_" + str, th);
    }
}
