package com.xunmeng.pinduoduo.timeline.videoalbum.b;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a() {
        c("timeline_photo_migrate_album_api", true);
    }

    public static boolean b() {
        return d("timeline_photo_migrate_album_api", false);
    }

    public static void c(String str, boolean z) {
        new MMKVCompat.a(MMKVModuleSource.PXQ, "app_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f().putBoolean(str, z);
    }

    public static boolean d(String str, boolean z) {
        return new MMKVCompat.a(MMKVModuleSource.PXQ, "app_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f().getBoolean(str, z);
    }
}
