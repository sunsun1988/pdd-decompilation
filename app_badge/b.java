package com.xunmeng.pinduoduo.app_badge;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static com.xunmeng.pinduoduo.mmkv.a h = com.xunmeng.pinduoduo.ag.a.d("app_badge", true, "Chat");

    public static void c(String str, int i) {
        String b = com.xunmeng.pinduoduo.app_badge.a.a.b(false, str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071Zz\u0005\u0007%s\u0005\u0007%s", "0", b, Integer.valueOf(i));
        h.putInt(b, i);
    }

    public static void e(String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071ZQ\u0005\u0007%s", "0", str);
        h.putString("app_badge_icon_keys", str);
    }

    public static void d(String str) {
        String c = com.xunmeng.pinduoduo.app_badge.a.a.c("badge_key_bottom_tabs");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071ZP\u0005\u0007%s\u0005\u0007%s", "0", c, str);
        h.putString(c, str);
    }

    public static String f() {
        return h.b("app_badge_icon_keys");
    }

    public static String g() {
        return h.b(com.xunmeng.pinduoduo.app_badge.a.a.c("badge_key_bottom_tabs"));
    }

    public static void a(String str, int i) {
        String c = com.xunmeng.pinduoduo.app_badge.a.a.c(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071Zz\u0005\u0007%s\u0005\u0007%s", "0", c, Integer.valueOf(i));
        h.putInt(c, i);
    }

    public static int b(String str) {
        return h.d(com.xunmeng.pinduoduo.app_badge.a.a.c(str));
    }
}
