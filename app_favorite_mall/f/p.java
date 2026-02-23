package com.xunmeng.pinduoduo.app_favorite_mall.f;

import android.support.v4.app.Fragment;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p {
    private static Boolean A;
    private static Boolean B;
    private static Boolean C;
    private static Boolean D;
    private static Boolean E;
    private static Boolean F;
    private static Boolean G;
    private static Boolean H;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7411a;
    private static Boolean y;
    private static Boolean z;

    public static boolean b(Fragment fragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment}, null, f7411a, true, 3836);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return fragment.getActivity() instanceof com.xunmeng.pinduoduo.interfaces.i;
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3838);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return NewAppConfig.debuggable() || com.xunmeng.pinduoduo.apollo.a.l().s("ab_favorite_mall_disc_cache_v2_6120", false);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3840);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return NewAppConfig.debuggable() || com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_mall_error_record_5190", true);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3841);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_mall_rec_mall_rec_panel_5220", true);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3843);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_mall_use_localdata_to_bind_for_push_5450", false);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3844);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_mall_enable_stop_load_more_5460", false);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3846);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_mall_enable_show_feeds_goods_rmb_blank_5800", true);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3847);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_mall_enable_reset_rec_module_5800", true);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3848);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (y == null) {
            y = Boolean.valueOf(AbTest.instance().isFlowControl("ab_fav_mall_enable_show_top_rec_6000", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(y);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3850);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (z == null) {
            z = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_preload_pic_5980", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(z);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3851);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (A == null) {
            A = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_preload_disk_cache_data_60400", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(A);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3852);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (B == null) {
            B = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_change_cold_start_6100", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(B);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3853);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (C == null) {
            C = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_fix_red_packet_6170", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(C);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3854);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (D == null) {
            D = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_show_tab_layout_6120", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(D);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3855);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_show_official_tag_6130", true);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3856);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_show_empty_content_6130", true);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3857);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (E == null) {
            E = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_change_price_info_6170", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(E);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3858);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (F == null) {
            F = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_show_entrance_6140", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(F);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3859);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (G == null) {
            G = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_fav_enable_show_view_pager_scroll_6160", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(G);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3860);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_fav_enable_new_water_mark_6430", true);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3861);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_fav_mall_page_size_6720", true);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7411a, true, 3862);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (H == null) {
            H = Boolean.valueOf(AbTest.isTrue("ab_fav_enable_upload_server_cost_6980", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(H);
    }

    public static boolean j() {
        return false;
    }
}
