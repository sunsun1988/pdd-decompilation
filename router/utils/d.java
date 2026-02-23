package com.xunmeng.pinduoduo.router.utils;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static com.xunmeng.pinduoduo.mmkv.a e;

    private static com.xunmeng.pinduoduo.mmkv.a f() {
        com.xunmeng.pinduoduo.mmkv.a aVar = e;
        if (aVar == null) {
            com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.Router, "app_router_5780").e().a(MMKVCompat.ProcessMode.multiProcess).f();
            e = f;
            return f;
        }
        return aVar;
    }

    public static String a() {
        return f().b("key_last_page_4540");
    }

    public static void b(String str) {
        f().putString("key_last_page_4540", str);
    }

    public static long c() {
        return f().getLong("last_activity_time_6190", 0L);
    }

    public static void d() {
        f().putLong("last_activity_time_6190", System.currentTimeMillis());
    }
}
