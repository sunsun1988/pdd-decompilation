package com.xunmeng.pinduoduo.tea.tequlia;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final com.xunmeng.pinduoduo.mmkv.a h = new MMKVCompat.a(MMKVModuleSource.CS, "momo_mk").e().a(MMKVCompat.ProcessMode.multiProcess).f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b() {
        return h.getLong("app_last_momo_remove_time", 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long e() {
        return h.getLong("app_last_momo_user_use_time", 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long g() {
        return h.getLong("app_last_momo_track_time", 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        long h2 = e.h();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756i\u0005\u0007%s", "0", Long.valueOf(h2));
        h.putLong("app_last_momo_remove_time", h2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d() {
        long h2 = e.h();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756j\u0005\u0007%s", "0", Long.valueOf(h2));
        h.putLong("app_last_momo_user_use_time", h2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f() {
        long h2 = e.h();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756B\u0005\u0007%s", "0", Long.valueOf(h2));
        h.putLong("app_last_momo_track_time", h2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.mmkv.a a() {
        return h;
    }
}
