package com.xunmeng.pinduoduo.app_activity.a;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.e.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean e;
    private static Boolean f;

    public static boolean a() {
        return e.c("ab_activity_aop_report_6090", false);
    }

    public static boolean b() {
        if (e == null) {
            e = Boolean.valueOf(e.c("ab_base_activity_new_page_multi_window_trans_6600", false));
        }
        return p.g(e);
    }

    public static boolean c() {
        if (f == null) {
            f = Boolean.valueOf(e.c("ab_app_activity_monitor_transparent_activity_6590", true));
        }
        return p.g(f);
    }

    public static boolean d() {
        return e.c("ab_app_activity_key_down_dispatch_6950", true);
    }
}
