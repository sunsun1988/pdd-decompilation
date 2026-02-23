package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final com.xunmeng.pinduoduo.mmkv.a e = new MMKVCompat.a(MMKVModuleSource.Chat, "pdd_timeline").f();

    public static boolean a() {
        com.xunmeng.pinduoduo.mmkv.a aVar = e;
        return aVar.getBoolean("MOMENTS_NOTIFICATION_SETTING_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void b(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a aVar = e;
        aVar.putBoolean("MOMENTS_NOTIFICATION_SETTING_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static void c(long j, long j2) {
        com.xunmeng.pinduoduo.mmkv.a aVar = e;
        aVar.putLong("MOMENTS_CHAT_SOUND_VIDEO_DOWNLOAD_TIME" + com.aimi.android.common.auth.b.N() + j, j2);
    }

    public static long d(long j) {
        com.xunmeng.pinduoduo.mmkv.a aVar = e;
        return aVar.getLong("MOMENTS_CHAT_SOUND_VIDEO_DOWNLOAD_TIME" + com.aimi.android.common.auth.b.N() + j, 0L);
    }
}
