package com.xunmeng.pinduoduo.app_base_photo_browser.a;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean d;
    private static Boolean e;
    private static Boolean f;

    public static boolean a() {
        if (d == null) {
            d = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_base_photo_browser_enable_report_6320", false));
        }
        return p.g(d);
    }

    public static boolean b() {
        if (e == null) {
            e = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_base_photo_browser_new_effect_holder_6310", false));
        }
        return p.g(e);
    }

    public static boolean c() {
        if (f == null) {
            f = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_base_photo_browser_pause_by_user_6340", false));
        }
        return p.g(f);
    }
}
