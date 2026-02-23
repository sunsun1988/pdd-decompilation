package com.xunmeng.pinduoduo.timeline.extension.utils;

import com.aimi.android.common.auth.b;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static long a() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline_extension").f();
        return f.getLong("app_timeline_extension_friend_last_modify_time_key_" + b.g(), 0L);
    }

    public static void b(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline_extension").f();
        f.putLong("app_timeline_extension_friend_last_modify_time_key_" + b.g(), j);
    }
}
