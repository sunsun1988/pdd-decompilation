package com.xunmeng.pinduoduo.home.base.util;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Boolean j;
    private static Boolean k;
    private static Boolean l;
    private static Boolean m;
    private static Boolean n;
    private static Boolean o;
    private static Boolean p;

    public static boolean a() {
        if (j == null) {
            boolean z = true;
            j = Boolean.valueOf((g.b() && com.xunmeng.pinduoduo.e.e.a("ab_app_home_enable_snapshot_5730", false, true)) ? false : false);
        }
        return p.g(j);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.e.e.a("ab_app_home_base_check_preload_tab_list_5890", true, true);
    }

    public static boolean c() {
        if (k == null) {
            k = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_home_skin_fix_6310", false));
        }
        return p.g(k);
    }

    public static Boolean d() {
        if (l == null) {
            l = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_app_default_home_skin_use_new_scale_63200", false));
        }
        return l;
    }

    public static boolean e() {
        if (m == null) {
            m = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_home_bottom_tab_buffer_refresh_6410", false));
        }
        return p.g(m);
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.e.e.c("ab_home_hardcode_bottom_sel_skin_6470", false);
    }

    public static boolean g() {
        if (n == null) {
            n = Boolean.valueOf(com.xunmeng.pinduoduo.e.e.c("ab_home_out_ads_pull_refresh_6540", false));
        }
        return p.g(n);
    }

    public static boolean h() {
        if (o == null) {
            o = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("exp_default_home_immersive_tab_6950", false));
        }
        if (!p.g(o) || com.aimi.android.common.auth.b.S()) {
            return false;
        }
        return true;
    }

    public static boolean i() {
        if (p == null) {
            p = Boolean.valueOf(AbTest.isTrue("ab_home_gray_back_recommend_refresh_6950", false));
        }
        return p.g(p);
    }
}
