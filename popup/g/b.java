package com.xunmeng.pinduoduo.popup.g;

import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19427a;

    public static boolean b() {
        e c = d.c(new Object[0], null, f19427a, true, 10691);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (NetworkDowngradeManager.e().h()) {
            return AbTest.isTrue("ab_popup_enable_global_request", false);
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_app_float_popup_4530", true);
    }

    public static boolean c() {
        e c = d.c(new Object[0], null, f19427a, true, 10692);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_request_when_biz_empty_5090", false);
    }

    public static boolean d() {
        e c = d.c(new Object[0], null, f19427a, true, 10694);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_dismiss_popup_when_host_invisible_5040", false);
    }

    public static boolean e() {
        e c = d.c(new Object[0], null, f19427a, true, 10695);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_cancel_request_when_pause_5530", false);
    }

    public static boolean f() {
        e c = d.c(new Object[0], null, f19427a, true, 10696);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_report_h5_float_5780", true);
    }

    public static boolean g() {
        e c = d.c(new Object[0], null, f19427a, true, 10698);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_force_init_popup_manager_6420", true);
    }

    public static boolean h() {
        e c = d.c(new Object[0], null, f19427a, true, 10699);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_uni_popup_app_highlayer_check_show_6570", true);
    }

    public static boolean i() {
        e c = d.c(new Object[0], null, f19427a, true, 10700);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_uni_popup_disable_render_container_loading_6960", false);
    }

    public static boolean j() {
        e c = d.c(new Object[0], null, f19427a, true, 10701);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_popup_h5_high_layer_hardware_opt_6990", true);
    }
}
