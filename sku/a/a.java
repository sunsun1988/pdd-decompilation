package com.xunmeng.pinduoduo.sku.a;

import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20846a;
    private static Boolean w;

    public static boolean b() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22848);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_goods_sku_item_height_5410", false);
    }

    public static boolean c() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22851);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_checkout_order_detail_pre_render_5650", false);
    }

    public static boolean d() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22853);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_common_sku_common_cmt_5730", true);
    }

    public static void e(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f20846a, true, 22854).f1422a) {
            return;
        }
        w = Boolean.valueOf(z);
    }

    public static boolean f() {
        Boolean bool;
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22858);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.aimi.android.common.build.a.f883a && (bool = w) != null) {
            return p.g(bool);
        }
        return AbTest.instance().isFlowControl("ab_sku_checkout_sku_to_order_5810", true);
    }

    public static boolean g() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22860);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_common_send_order_created_event_message_5960", true);
    }

    public static boolean h() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22862);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_common_fix_number_layout_crash_6180", true);
    }

    public static boolean i() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22863);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_common_force_use_def_sku_6220", true);
    }

    public static boolean j() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22867);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_common_report_error_runtime_6420", true);
    }

    public static boolean k() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22870);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_sku_common_show_sku_price_6500", true);
    }

    public static boolean l() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22875);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_common_sold_out_pic_style_6770", false);
    }

    public static boolean m() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22880);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_common_yellow_label_new_style_6830", true);
    }

    public static boolean n() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22883);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("enable_normal_sku_show_hot_sold_x", false);
    }

    public static boolean o() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22888);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_enable_show_hot_sold_6920", true);
    }

    public static boolean p() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22889);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_enable_goods_source_type_6950", true);
    }

    public static boolean q() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22893);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_enable_checkout_avatars_6950", true);
    }

    public static boolean r() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22894);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_checkout_set_max_lines_6950", true);
    }

    public static boolean s() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22895);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_enable_modify_time_6950", true);
    }

    public static boolean t() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22900);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_new_append_data_6950", true);
    }

    public static boolean u() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22907);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_sku_enable_top_lego_remove_m1_cache_6960", true);
    }

    public static boolean v() {
        e c = com.android.efix.d.c(new Object[0], null, f20846a, true, 22912);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_disable_jump_to_size_spec_url_7010", true);
    }
}
