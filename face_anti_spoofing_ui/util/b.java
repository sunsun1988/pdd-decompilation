package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static boolean j() {
        return AbTest.isTrue("ab_fas_is_gray_opt_6800", false);
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_fas_liveness_type_flash_5780", true);
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_flash_random_density_5780", false);
    }

    public static boolean c() {
        return AbTest.instance().isFlowControl("ab_secure_report_5660", true);
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("ab_secure_report_meta_info_5660", true);
    }

    public static boolean e() {
        return AbTest.instance().isFlowControl("ab_secure_report_extra_info_5660", true);
    }

    public static boolean f() {
        return AbTest.instance().isFlowControl("ab_report_boundary_state_5690", true);
    }

    public static boolean g() {
        return AbTest.instance().isFlowControl("ab_report_face_app_id_5670", true);
    }

    public static boolean h() {
        return AbTest.instance().isFlowControl("ab_fas_auth_prompt_5940", true);
    }

    public static boolean i() {
        return AbTest.instance().isFlowControl("ab_fas_dialog_text_6130", true);
    }
}
