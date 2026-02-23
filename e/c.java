package com.xunmeng.pinduoduo.e;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static com.xunmeng.pinduoduo.mmkv.a b;

    private static synchronized com.xunmeng.pinduoduo.mmkv.a c() {
        com.xunmeng.pinduoduo.mmkv.a aVar;
        synchronized (c.class) {
            if (b == null) {
                b = MMKVCompat.m(MMKVModuleSource.Startup, "multi_process_cold_start_config", true);
            }
            aVar = b;
        }
        return aVar;
    }

    public static com.xunmeng.pinduoduo.mmkv.a a() {
        return c();
    }
}
