package com.xunmeng.pinduoduo.chat.messagebox.b;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static com.xunmeng.pinduoduo.mmkv.a c = new MMKVCompat.a(MMKVModuleSource.Chat, "message_box").a(MMKVCompat.ProcessMode.multiProcess).f();

    public static void a(String str, String str2) {
        c.putString(str, str2);
    }

    public static String b(String str) {
        return c.b(str);
    }
}
