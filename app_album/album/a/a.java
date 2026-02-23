package com.xunmeng.pinduoduo.app_album.album.a;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean v() {
        return AbTest.isTrue("ab_album_glide_uri_6940", false);
    }

    public static boolean w() {
        return AbTest.isTrue("ab_album_fix_gallery_select_size_6980", true);
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_album_invalid_file_5130", false);
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_album_fix_pv_5170", false);
    }

    public static boolean c() {
        return AbTest.instance().isFlowControl("ab_album_auto_scroll_to_first_checked_position_5170", false);
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("ab_album_preview_with_delete_at_bottom_5190", false);
    }

    public static boolean e() {
        return AbTest.instance().isFlowControl("min_number_of_photo_selected_5290", false);
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("enable_status_bar_dark_mode_5490", true);
    }

    public static boolean g() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("enable_reduce_query_5610", false);
    }

    public static boolean h() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("enable_adapt_target_30_5600", true) && Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static boolean i() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_format_size_M_5930", true);
    }

    public static boolean j() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_delete_internal_file_5970", false);
    }

    public static boolean k() {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_preview_camera_5970", false) || NewAppConfig.e()) {
            return false;
        }
        return true;
    }

    public static boolean l() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_replace_app_lifecycle_manager_6160", true);
    }

    public static boolean m() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_fix_multithreading_problem_6260", true);
    }

    public static boolean n() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_request_storage_permission_6280", true);
    }

    public static boolean o() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_album_invalid_video_6360", true);
    }

    public static boolean p() {
        return AbTest.instance().isFlowControl("ab_album_load_finish_6540", true);
    }

    public static boolean q() {
        return AbTest.instance().isFlowControl("ab_album_permission_scene_6540", true);
    }

    public static boolean r() {
        return AbTest.instance().getGrayValue("ab_album_live_screen_shot_permission_6610", true);
    }

    public static boolean s() {
        return AbTest.instance().getGrayValue("ab_album_screen_shot_report_6700", true);
    }

    public static boolean t() {
        return AbTest.instance().getGrayValue("ab_album_file_provider_6780", true);
    }

    public static boolean u() {
        return AbTest.instance().getGrayValue("ab_album_fix_mi_screen_shot_6900", true);
    }
}
