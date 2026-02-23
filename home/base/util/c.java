package com.xunmeng.pinduoduo.home.base.util;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16366a;
    private static Boolean e;
    private static Boolean f;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16366a, true, 22058);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (e == null) {
            e = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_bottom_tab_skin_6690", false));
        }
        return p.g(e);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16366a, true, 22059);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_home_pass_prop_6880", false);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16366a, true, 22061);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (f == null) {
            f = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_top_opt_target_home_fix_7010", false));
        }
        return p.g(f);
    }
}
