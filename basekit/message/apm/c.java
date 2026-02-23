package com.xunmeng.pinduoduo.basekit.message.apm;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static com.xunmeng.pinduoduo.mmkv.a d() {
        return MMKVCompat.m(MMKVModuleSource.HX, "message_monitor", true);
    }

    public static void a(String str) {
        d().putString("message_error_info", str);
    }

    public static String b() {
        return d().getString("message_error_info", com.pushsdk.a.d);
    }

    public static void c() {
        d().clear();
    }
}
