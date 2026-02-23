package com.xunmeng.pinduoduo.social.topic.b;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aj {
    public static void a(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_social_topic").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putLong("TOPIC_LIKE_TIP_SHOW_TIME_" + com.aimi.android.common.auth.b.N(), j);
    }

    public static long b() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_social_topic").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        return f.getLong("TOPIC_LIKE_TIP_SHOW_TIME_" + com.aimi.android.common.auth.b.N(), 0L);
    }
}
