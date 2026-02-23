package com.xunmeng.pinduoduo.msg_base_resource.util;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static boolean c() {
        if (!TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_check_air_plane_mode_6160", "false"), "true") && !com.aimi.android.common.build.a.f883a) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (!TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_vibrate_check_silent_6170", "false"), "true") && !com.aimi.android.common.build.a.f883a) {
            return false;
        }
        return true;
    }

    public static boolean e() {
        return TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_enable_m_direct_jump_main_frame_6260", "true"));
    }

    public static boolean f() {
        if (!TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_enable_jump_splash_6620", "false")) && !com.aimi.android.common.build.a.f883a) {
            return false;
        }
        return true;
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_lfs_disable_home_tab_skip_frame_5740", true);
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_lfs_track_unshow_marmot_error_5800", false);
    }
}
