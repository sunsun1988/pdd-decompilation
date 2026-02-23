package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static com.xunmeng.pinduoduo.mmkv.a e = new MMKVCompat.a(MMKVModuleSource.Chat, "message_sync").a(MMKVCompat.ProcessMode.multiProcess).f();

    private static String f(int i) {
        return "seqId_" + com.aimi.android.common.auth.b.g() + "_" + i;
    }

    private static String g(int i) {
        return "first_sync_" + com.aimi.android.common.auth.b.g() + "_" + i;
    }

    public static long a(int i) {
        return e.getLong(f(i), 0L);
    }

    public static void b(int i, long j) {
        e.putLong(f(i), j);
    }

    public static void c(int i, boolean z) {
        e.putBoolean(g(i), z);
    }

    public static boolean d(int i) {
        return e.getBoolean(g(i), false);
    }
}
