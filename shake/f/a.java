package com.xunmeng.pinduoduo.shake.f;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static int a(String str) {
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("operation", false, "Popup");
        return d.getInt("ack_popup_shown_count_" + str, 0);
    }

    public static void c(String str, int i) {
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("operation", false, "Popup");
        d.putInt("ack_popup_shown_count_" + str, i);
    }

    public static void d(String str, boolean z) {
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("operation", false, "Popup");
        d.putBoolean("enable_shake_activity_" + str, z);
    }

    public static boolean e(String str) {
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("operation", false, "Popup");
        return d.getBoolean("enable_shake_activity_" + str, true);
    }

    public static int b(String str) {
        int a2 = a(str) + 1;
        c(str, a2);
        return a2;
    }
}
