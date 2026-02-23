package com.xunmeng.pinduoduo.app_subjects.d;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean f;
    private static Boolean g;
    private static Boolean h;

    public static boolean a() {
        if (f == null) {
            f = Boolean.valueOf(AbTest.instance().isFlowControl("ab_app_subjects_custom_refer_context_6070", false));
        }
        return p.g(f);
    }

    public static boolean b() {
        if (g == null) {
            g = Boolean.valueOf(AbTest.instance().isFlowControl("ab_app_subjects_dispatch_back_event_6170", false));
        }
        return p.g(g);
    }

    public static boolean c() {
        if (h == null) {
            h = Boolean.valueOf(AbTest.instance().isFlowControl("ab_app_subjects_force_use_web_bundle_6290", false));
        }
        return p.g(h);
    }

    public static boolean e() {
        return AbTest.isTrue("ab_subjects_overwrite_subjects_6910", false);
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("ab_subjects_append_lego_url_6410", false);
    }
}
