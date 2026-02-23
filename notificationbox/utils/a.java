package com.xunmeng.pinduoduo.notificationbox.utils;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18559a;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18559a, true, 10120);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_enable_coupon_revision_new_style_test_6840", true);
    }

    public static String c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18559a, true, 10121);
        if (c.f1422a) {
            return (String) c.b;
        }
        return AbTest.getStringValue("ab_test_show_coupon_revision_new_style_6840", "0");
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18559a, true, 10122);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !l.R(c(), "0");
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18559a, true, 10124);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("app_chat_enable_remove_listener_when_refresh_6980", true);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18559a, true, 10125);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("app_chat_enable_show_small_msg_box_6990", true);
    }
}
