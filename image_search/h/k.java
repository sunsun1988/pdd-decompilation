package com.xunmeng.pinduoduo.image_search.h;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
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
    private static Boolean M;
    private static Boolean N;
    private static Boolean O;
    private static Boolean P;
    private static Boolean Q;
    private static Boolean R;
    private static Boolean S;
    private static Boolean T;
    private static Boolean U;
    private static Boolean V;
    private static Boolean W;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16473a;
    public static Boolean b;

    public static void A() {
        E = null;
    }

    public static void B() {
        L = null;
        P = null;
        S = null;
        T = null;
        U = null;
        W = null;
        R = null;
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8478);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (C == null) {
            C = Boolean.valueOf(AbTest.isTrue("ab_img_search_fix_rec_frame_rotation_65700", false));
            Logger.logI("ImgSearch.NAB", "fixRecognitionFrameRotation: " + C, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(C);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8479);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (D == null) {
            D = Boolean.valueOf(AbTest.isTrue("ab_img_search_paphos_mode_65900", false));
            Logger.logI("ImgSearch.NAB", "enablePaphosMode: " + D, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(D);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8480);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (E == null) {
            E = Boolean.valueOf(AbTest.isTrue("ab_img_search_out_filter_pref_68400", true));
            Logger.logI("ImgSearch.NAB", "enableOutFilterPref: " + E, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(E);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8481);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (F == null) {
            F = Boolean.valueOf(AbTest.isTrue("ab_search_disable_img_search_scan_exist", true));
            Logger.logI("ImgSearch.NAB", "disableImgSearchScanAllExist: " + F, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(F);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8482);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (G == null) {
            G = Boolean.valueOf(AbTest.isTrue("ab_img_search_oom_opt_67500", false));
            Logger.logI("ImgSearch.NAB", "enableReuseBytes: " + G, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(G);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8483);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (H == null) {
            H = Boolean.valueOf(AbTest.isTrue("ab_img_search_cpu_type_68600", true));
            Logger.logI("ImgSearch.NAB", "enableCPUType: " + H, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(H);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8484);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (I == null) {
            I = Boolean.valueOf(AbTest.isTrue("ab_img_search_lo_rq_cip_68700", true));
            Logger.logI("ImgSearch.NAB", "ulopadRqCip: " + I, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(I);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8485);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (J == null) {
            J = Boolean.valueOf(AbTest.isTrue("ab_img_search_result_dragging_container_ui_opt_68800", true));
            Logger.logI("ImgSearch.NAB", "draggingContainerUIOpt: " + J, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(J);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8486);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (K == null) {
            K = Boolean.valueOf(AbTest.isTrue("ab_img_search_image_cache_oom_fix_68900", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(K);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8487);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (L == null) {
            L = Boolean.valueOf(AbTest.isTrue("ab_search_foot_print_68900", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(L);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8488);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (M == null) {
            M = Boolean.valueOf(AbTest.isTrue("ab_img_search_special_hint_tips_68900", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(M);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8489);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (N == null) {
            N = Boolean.valueOf(AbTest.isTrue("ab_img_search_clear_cache_69000", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(N);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8490);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (O == null) {
            O = Boolean.valueOf(AbTest.isTrue("ab_img_search_clear_task_69300", false));
            Logger.logI("ImgSearch.NAB", "sClearTask: " + O, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(O);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8491);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (P == null) {
            P = Boolean.valueOf(AbTest.isTrue("ab_image_search_bottom_sheet_height_69200", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(P);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8492);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Q == null) {
            Q = Boolean.valueOf(AbTest.isTrue("ab_image_search_ret_browsed_notify_69300", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(Q);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8493);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_img_search_swipe_top_transparent_69400", true);
    }

    public static void s() {
        if (com.android.efix.d.c(new Object[0], null, f16473a, true, 8494).f1422a) {
            return;
        }
        boolean isTrue = AbTest.isTrue("ab_img_search_guide_ui_opt_69200", false);
        if (R == null) {
            R = Boolean.valueOf(isTrue);
            Logger.logI("ImgSearch.NAB", "updateGuideAndSomeUIOpt: " + R, "0");
        }
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8495);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = R;
        return bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8496);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (b == null) {
            b = Boolean.valueOf(AbTest.isTrue("ab_image_search_load_uri_69500", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(b);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8497);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (S == null) {
            S = Boolean.valueOf(AbTest.isTrue("ab_image_search_result_page_rebuild_69600", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(S);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8498);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (T == null) {
            T = Boolean.valueOf(AbTest.isTrue("ab_image_search_result_page_finish_69600", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(T);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8499);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (U == null) {
            U = Boolean.valueOf(AbTest.isTrue("ab_image_search_bitmap_69600", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(U);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8500);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (V == null) {
            V = Boolean.valueOf(AbTest.isTrue("ab_image_search_draw_on_surface_at_intervals_70000", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(V);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16473a, true, 8501);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (W == null) {
            W = Boolean.valueOf(AbTest.isTrue("ab_image_search_error_payload_report_69800", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(W);
    }
}
