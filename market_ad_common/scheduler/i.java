package com.xunmeng.pinduoduo.market_ad_common.scheduler;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    private static String t = "MRS.MarketResourceServiceAB";

    public static boolean b() {
        boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_fix_system_timemillis_6020", "false"), "true");
        if (!com.aimi.android.common.build.a.f883a && !equals) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_enable_immutable_flag_6210", "true"), "true");
        if (!com.aimi.android.common.build.a.f883a && !equals) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (!com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.market_ad_common.util.b.c("ab_mrs_enable_clint_track_v2_6620", "true")) {
            return false;
        }
        return true;
    }

    public static boolean e() {
        boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_enable_track_local_v2_6160", "true"), "true");
        if (!com.aimi.android.common.build.a.f883a && !equals) {
            return false;
        }
        return true;
    }

    public static boolean f() {
        if (!com.aimi.android.common.build.a.f883a && !AbTest.instance().isFlowControl("ab_manage_resource_p_rec_param_5590", false)) {
            return false;
        }
        return true;
    }

    public static boolean g() {
        if (!com.aimi.android.common.build.a.f883a && !AbTest.instance().isFlowControl("ab_manage_resource_track_a_component_6570", false)) {
            return false;
        }
        return true;
    }

    public static boolean l() {
        return TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_titan_start_occasion_6620", "true"), "true");
    }

    public static boolean m() {
        boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_process_start_6620", "false"), "true");
        if (!com.aimi.android.common.build.a.f883a && !equals && !com.xunmeng.pinduoduo.bridge.a.e()) {
            return false;
        }
        return true;
    }

    public static boolean n() {
        boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_req_6620", "true"), "true");
        if (!com.aimi.android.common.build.a.f883a && !equals) {
            return false;
        }
        return true;
    }

    public static boolean o() {
        boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_receive_msg_6620", "true"), "true");
        if (!com.aimi.android.common.build.a.f883a && !equals) {
            return false;
        }
        return true;
    }

    public static String q() {
        String a2 = com.xunmeng.pinduoduo.market_ad_common.util.b.a("cs_mrs_wait_cold_ts_str_5680", "2000");
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        return Configuration.getInstance().getConfiguration("cs_group.config_resource_wait_cold_millis", "2000");
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_market_status_getter_5640", true);
    }

    public static boolean h() {
        return AbTest.instance().isFlowControl("ab_manage_resource_cancel_check_succ_5680", false);
    }

    public static boolean i() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_manage_resource_impr_fail_5420", false);
        String str = t;
        Logger.logI(str, " ab res manage impr_fail " + isFlowControl, "0");
        if (!com.aimi.android.common.build.a.f883a && !isFlowControl) {
            return false;
        }
        return true;
    }

    public static boolean j() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_manage_resource_req_timeout_5420", false);
        String str = t;
        Logger.logI(str, " ab res manage req timeout " + isFlowControl, "0");
        if (!com.aimi.android.common.build.a.f883a && !isFlowControl) {
            return false;
        }
        return true;
    }

    public static boolean k() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_manage_resource_priority_result_5420", false);
        if (!com.aimi.android.common.build.a.f883a && !isFlowControl) {
            return false;
        }
        return true;
    }

    public static String p() {
        if (!RomOsUtil.p() && !RomOsUtil.b()) {
            if (!RomOsUtil.c() && !RomOsUtil.d()) {
                return Configuration.getInstance().getConfiguration("cs_group.config_resource_impr_cold_millis", "30000");
            }
            return com.xunmeng.pinduoduo.market_ad_common.util.b.a("cs_mrs_imp_cold_o_v_5660", "30000");
        }
        return com.xunmeng.pinduoduo.market_ad_common.util.b.a("cs_mrs_imp_cold_h_m_5660", "30000");
    }

    public static long r() {
        try {
            return Long.parseLong(p());
        } catch (NumberFormatException e) {
            Logger.e(t, e);
            return 30000L;
        }
    }

    public static long s() {
        try {
            return Long.parseLong(q());
        } catch (NumberFormatException e) {
            Logger.e(t, e);
            return 30000L;
        }
    }
}
