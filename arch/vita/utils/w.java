package com.xunmeng.pinduoduo.arch.vita.utils;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8594a;
    private static Boolean l;
    private static Boolean m;

    public static boolean b() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4612);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (l == null) {
            l = Boolean.valueOf((com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_access_recorder_7000", "false")) || com.aimi.android.common.build.a.f883a) ? true : true);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(l);
    }

    public static boolean c() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4616);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (m == null) {
            m = Boolean.valueOf((com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_version_recorder_6490", "false"))) ? true : true);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(m);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4618);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_patrol_report_meta_info_6770", "false"));
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4622);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || (b() && c() && com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_auto_clean_6660", "false")));
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4625);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_vita_client_all_component_use_pull_push_6810", false);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4629);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_opt_load_comp_sync_6840", "false"));
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4631);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_refresh_in_sub)thread_6840", "true"));
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4633);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (g.b() || f()) {
            return com.aimi.android.common.build.a.f883a || AbTest.isTrue("ab_vita_pull_push_fetch_6380", false);
        }
        return false;
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4635);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (g.b() || f()) {
            return com.aimi.android.common.build.a.f883a || AbTest.isTrue("ab_vita_pull_push_query_6380", false);
        }
        return false;
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8594a, true, 4640);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_client_test_6380", "false"));
    }
}
