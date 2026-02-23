package com.xunmeng.pinduoduo.review.c;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static Boolean A;
    private static Boolean B;
    private static Boolean C;
    private static Boolean D;
    private static Boolean E;
    private static Boolean F;
    private static Boolean G;
    private static Boolean H;
    private static Boolean I;
    private static Boolean J;
    private static Boolean K;
    private static Boolean L;
    private static Boolean w;
    private static Boolean x;
    private static Boolean y;
    private static Boolean z;

    public static boolean a() {
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_comment_fix_fragment_invisible_6870", true);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_comment_save_effect_fail_process_6870", true);
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_comment_save_effect_fail_process_6830", true);
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_comment_pause_when_stop_6330", false);
    }

    public static boolean e() {
        return com.xunmeng.pinduoduo.goods.a.a.a("ab_goods_comment_replay_num_text_6290", false);
    }

    public static Boolean f() {
        if (w == null) {
            w = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_no_pxq_params_6210", false));
        }
        return w;
    }

    public static boolean g() {
        if (x == null) {
            x = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_new_pic_quality_6120", false));
        }
        return p.g(x);
    }

    public static boolean h() {
        if (y == null) {
            y = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_fix_hot_reply_leak_6100", false));
        }
        return p.g(y);
    }

    public static boolean i() {
        if (z == null) {
            z = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_load_picture_list_6070", false));
        }
        return p.g(z);
    }

    public static boolean j() {
        if (A == null) {
            A = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_new_pgc_api_6040", true));
        }
        return p.g(A);
    }

    public static boolean k() {
        if (B == null) {
            B = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_pmm_report_6110", true));
        }
        return p.g(B);
    }

    public static boolean l() {
        if (C == null) {
            C = Boolean.valueOf(AbTest.instance().isFlowControl("ab_comment_review_track_end_5910", true));
        }
        return p.g(C);
    }

    public static boolean m() {
        if (D == null) {
            D = Boolean.valueOf(AbTest.instance().isFlowControl("ab_goods_comment_video_ui_5980", false));
        }
        return p.g(D);
    }

    public static boolean n() {
        if (E == null) {
            E = Boolean.valueOf(AbTest.instance().isFlowControl("ab_global_screen_4800", true));
        }
        return p.g(E);
    }

    public static boolean o() {
        if (F == null) {
            F = Boolean.valueOf(AbTest.instance().isFlowControl("ab_comment_pic_share_fix_5530", true));
        }
        return p.g(F);
    }

    public static boolean p() {
        if (G == null) {
            G = Boolean.valueOf(AbTest.instance().getGrayValue("ab_goods_review_fix_pgc_fav_sync_63900", true));
        }
        return p.g(G);
    }

    public static String q() {
        return com.xunmeng.pinduoduo.goods.a.a.c("pdd_comment_list_image_quailty_6410", "80");
    }

    public static boolean r() {
        if (H == null) {
            H = Boolean.valueOf(AbTest.instance().getGrayValue("ab_goods_review_js_input_reply_add_click_phrase_64600", true));
        }
        return p.g(H);
    }

    public static boolean s() {
        if (I == null) {
            I = Boolean.valueOf(AbTest.instance().getGrayValue("ab_goods_review_add_group_buy_65800", true));
        }
        return p.g(I);
    }

    public static boolean t() {
        if (J == null) {
            J = Boolean.valueOf(AbTest.instance().getGrayValue("ab_goods_review_enable_returning_customer_tag_68800", true));
        }
        return p.g(J);
    }

    public static boolean u() {
        if (K == null) {
            K = Boolean.valueOf(AbTest.isTrue("ab_goods_review_enable_positive_text_69000", true));
        }
        return p.g(K);
    }

    public static boolean v() {
        if (L == null) {
            L = Boolean.valueOf(AbTest.isTrue("ab_goods_review_enable_fix_photo_view_listener_69800", true));
        }
        return p.g(L);
    }
}
