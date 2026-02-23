package com.xunmeng.pinduoduo.e;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    private static com.xunmeng.pinduoduo.mmkv.a b;

    private static synchronized com.xunmeng.pinduoduo.mmkv.a c() {
        com.xunmeng.pinduoduo.mmkv.a aVar;
        synchronized (l.class) {
            if (b == null) {
                b = new MMKVCompat.a(MMKVModuleSource.Startup, "ignore_time_cost").e().a(MMKVCompat.ProcessMode.multiProcess).f();
            }
            aVar = b;
        }
        return aVar;
    }

    public static com.xunmeng.pinduoduo.mmkv.a a() {
        return c();
    }
}
