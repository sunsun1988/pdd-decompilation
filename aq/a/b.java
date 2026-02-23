package com.xunmeng.pinduoduo.aq.a;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static com.xunmeng.pinduoduo.mmkv.a b;

    private static com.xunmeng.pinduoduo.mmkv.a c() {
        if (b == null) {
            b = new MMKVCompat.a(MMKVModuleSource.CS, "lifecycle").f();
        }
        return b;
    }

    public static long a() {
        return c().e("last_process_end_time");
    }
}
