package com.xunmeng.pinduoduo.util_home_activity;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.e.i;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25216a;
    private static Boolean e;
    private static Boolean f;
    private static Boolean g;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25216a, true, 18075);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (e == null) {
            e = Boolean.valueOf(AbTest.isTrue("ab_home_page_stack_show_hide_6690", true));
        }
        return p.g(e);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25216a, true, 18080);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (f == null) {
            f = Boolean.valueOf(i.a("ab_home_dot_text_no_watcher_6830", false));
        }
        return p.g(f);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25216a, true, 18083);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (g == null) {
            g = Boolean.valueOf(i.a("ab_home_report_slow_touch_7000", false));
        }
        return p.g(g);
    }
}
