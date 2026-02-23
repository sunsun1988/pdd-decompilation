package com.xunmeng.pinduoduo.image_search.h;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static Boolean M;
    private static Boolean N;
    private static Boolean O;
    private static Boolean P;
    private static Boolean Q;
    private static Boolean R;
    private static Boolean S;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16468a;

    public static boolean B() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22198);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (M == null) {
            M = Boolean.valueOf((AbTest.instance().getGrayValue("ab_search_fix_photo_search_62700", false) || !com.aimi.android.common.build.a.Y()) ? true : true);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(M);
    }

    public static boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22199);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (N == null) {
            N = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_hide_qr_scan_entrance_62800", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(N);
    }

    public static boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22212);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_first_capture_6280", true);
    }

    public static boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22223);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_retry_detector_6280", false);
    }

    public static boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22230);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (O == null) {
            O = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_fix_recent_pic_search_63000", true));
            Logger.logI("ImageSearchAbTestUtils", "enableFixRecentPictureSearch: " + O, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(O);
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22233);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.aimi.android.common.build.a.Y()) {
            return true;
        }
        boolean grayValue = AbTest.instance().getGrayValue("ab_img_search_opt_byte_alloc_63700", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073IT\u0005\u0007%b", "0", Boolean.valueOf(grayValue));
        return grayValue;
    }

    public static boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22235);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.aimi.android.common.build.a.Y()) {
            return true;
        }
        boolean grayValue = AbTest.instance().getGrayValue("ab_img_search_opt_byte_alloc_sync_63700", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073IU\u0005\u0007%b", "0", Boolean.valueOf(grayValue));
        return grayValue;
    }

    public static boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22236);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (P == null) {
            P = Boolean.valueOf(AbTest.instance().getGrayValue("ab_img_search_fix_result_display_black_63900", false));
            Logger.logI("ImageSearchAbTestUtils", "fixImgSearchResultDisplayBlack: " + P, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(P);
    }

    public static boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22237);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Q == null) {
            Q = Boolean.valueOf(AbTest.instance().isFlowControl("ab_img_search_low_ver_auto_download_64000", false));
            Logger.logI("ImageSearchAbTestUtils", "fixLowVersionAutoDownloadComp: " + Q, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(Q);
    }

    public static boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22243);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (R == null) {
            R = Boolean.valueOf(AbTest.instance().isFlowControl("ab_img_search_use_our_double_col_layout_64600", false));
            Logger.logI("ImageSearchAbTestUtils", "useOurDoubleColLayout: " + R, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(R);
    }

    public static boolean L() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22244);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (S == null) {
            S = Boolean.valueOf(AbTest.instance().isFlowControl("ab_img_search_result_tab_save_instance_65400", false));
            Logger.logI("ImageSearchAbTestUtils", "enableImgResultTabSaveInstance: " + S, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(S);
    }

    public static boolean b(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f16468a, true, 22101);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s(str, z);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22106);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_activity_slide_vertical_4870", true);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22114);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_switch_capture_tip_5120", false);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22115);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_fix_list_aop_error_5160", false);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22121);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_hw_parallel_5170", true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22123);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_upload_image_spider_5230", false);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22126);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_light_detection_5240", true);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22128);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_speed_api_fix_5250", true);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22129);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_low_size_preview_5430", false);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22131);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_report_error_5460", false);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22132);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_fix_file_5450", false);
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22134);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_album_guess_you_like_5590", false);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22138);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_list_set_corner_5760", false);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22140);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_camera_dialog_6010", true);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22145);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_limit_height_6020", false);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22146);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_weak_task_6020", false);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22147);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_period_task_6080", false);
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22150);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_enable_code_mode_6090", false);
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22151);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_dialog_show_6100", true);
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22155);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_lock_screen_camera_6100", false);
    }

    public static boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22156);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_light_tip_6100", false);
    }

    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22157);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_focus_6100", false);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22158);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_searchmet_6120", true);
    }

    public static boolean y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22159);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_qr_open_6120", false);
    }

    public static boolean z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22164);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_image_search_fix_qr_open_62400", false);
    }

    public static int A() {
        String str = "0";
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16468a, true, 22183);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        try {
            String stringValue = AbTest.getStringValue("ab_image_search_open_camera_error_limit", "0");
            Logger.logI("ImageSearchAbTestUtils", "getOpenCameraLimitCount: " + stringValue, "0");
            if (stringValue != null && stringValue.length() != 0) {
                str = stringValue;
            }
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }
}
