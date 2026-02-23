package com.xunmeng.pinduoduo.app_home.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.e.i;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean i;
    private static Boolean j;
    private static Boolean k;

    public static boolean a() {
        if (i == null) {
            i = Boolean.valueOf(e.a("ab_app_home_detect_touch_event_5860", false, true));
        }
        return p.g(i);
    }

    public static boolean b() {
        if (j == null) {
            j = Boolean.valueOf(i.a("ab_app_home_opt_layout_68200", false));
        }
        return p.g(j);
    }

    public static boolean d() {
        return e.c("ab_home_hot_query_with_tab_6500", false);
    }

    public static boolean e() {
        return e.c("ab_home_no_search_shadow_from_cache_6600", false);
    }

    public static boolean f() {
        return AbTest.isTrue("ab_home_jump_home_back_front_6650", false);
    }

    public static boolean g() {
        return AbTest.isTrue("ab_home_no_draw_shade_6670", false);
    }

    public static boolean h() {
        if (k == null) {
            k = Boolean.valueOf(i.a("exp_home_ban_pager_slide_6920", false));
        }
        return p.g(k);
    }

    public static boolean c() {
        return AbTest.instance().isFlowControl("ab_home_home_popup_filter_6460", false);
    }
}
