package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t {
    private static com.xunmeng.pinduoduo.mmkv.a g = new MMKVCompat.a(MMKVModuleSource.Chat, "chat_voip_mmkv").a(MMKVCompat.ProcessMode.multiProcess).f();

    public static void a(String str) {
        g.putString("chat_voip", str);
    }

    public static String b() {
        return g.b("chat_voip");
    }

    public static void c(long j) {
        g.putLong("chat_voip_time", j);
    }

    public static long d() {
        return g.getLong("chat_voip_time", 0L);
    }

    public static boolean e() {
        return g.getBoolean("chat_voip_has_alert_video_float_hint", false);
    }

    public static void f() {
        g.putBoolean("chat_voip_has_alert_video_float_hint", true);
    }
}
