package com.xunmeng.pinduoduo.app_widget.utils;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    public static int A(String str) {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_st_op_fast_cl_time_6530", GalerieService.APPID_OTHERS), 10);
    }

    public static boolean B(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_st_ma_cl_6530", "false");
        Logger.logI(str, "enableStManagerClock == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean C(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_fr_ss_6530", "false");
        Logger.logI(str, "enableFSs == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static long D(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_ss_de_time_6530", "1500");
        Logger.logI(str, "getSsOpDelayMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(y, VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS);
    }

    public static boolean E(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_wt_ph_6540", "false");
        Logger.logI(str, "enableWtPh == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean F(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_ore_wt_6540", "false");
        Logger.logI(str, "enableOReWt == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean G(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_rp_wt_re_6560", "false");
        Logger.logI(str, "enableRpWtRe == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean H(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_tk_st_6580", "false");
        Logger.logI(str, "enableTkSt == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static long I(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_st_check_time_6580", "120");
        Logger.logI(str, "getStCheckMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(y, 60L) * 60 * 1000;
    }

    public static String J(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_get_st_id_1_6580", com.pushsdk.a.d);
        Logger.logI(str, "getStId1 == " + y, "0");
        return y;
    }

    public static String K(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_get_st_id_2_6580", com.pushsdk.a.d);
        Logger.logI(str, "getStId2 == " + y, "0");
        return y;
    }

    public static String L(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_get_st_id_3_6580", com.pushsdk.a.d);
        Logger.logI(str, "getStId3 == " + y, "0");
        return y;
    }

    public static boolean M(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_tk_ck_st", "false");
        Logger.logI(str, "enableTkCkSt == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean N(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_ds_al_st_ac", "false");
        Logger.logI(str, "enableDsAlStAc == " + y, "0");
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", y);
    }

    public static boolean O(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_fre_st_ac", "false");
        Logger.logI(str, "enableFreSt == " + y, "0");
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", y);
    }

    public static String P(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_get_st_ds_txt", "快捷方式已失效，请长按图标并移除");
        Logger.logI(str, "getStDsTxt == " + y, "0");
        return y;
    }

    public static long Q(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_get_st_de", "3000");
        Logger.logI(str, "getStDeMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(y);
    }

    public static boolean R(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_need_read_had", "false");
        Logger.logI(str, "needReadHad == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean S(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_use_o_new_fr", "false");
        Logger.logI(str, "useONewFr == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean T(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_return_ds_in_ti", "true");
        Logger.logI(str, "returnDsInTi == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean U(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_cc_gd", "false");
        Logger.logI(str, "enableCcGd == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static long V(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_cc_ask_status_interval_mills", "100");
        Logger.logI(str, "askStatusIntervalMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(y);
    }

    public static long W(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_cc_ask_status_max_mills", "10000");
        Logger.logI(str, "askStatusMaxMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.b(y);
    }

    public static long a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_stub_ref_home_cd_5940", "30"), 30L);
    }

    public static long b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_stub_ref_update_cd_5940", "182"), 182L);
    }

    public static long c() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_stub_ref_titan_cd_5940", com.pushsdk.a.d), 400L);
    }

    @Deprecated
    public static boolean d() {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_ability_exp_group_6040", "true");
        boolean S = com.xunmeng.pinduoduo.aop_defensor.l.S("true", y);
        if (!S) {
            Logger.logW("widget_ability", "the device is not in exp group " + y, "0");
        }
        return S;
    }

    public static long e() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_get_min_code_title_6280", "130001113"), 130001113L);
    }

    public static boolean f() {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_remove_call_get_biz_6320", "false");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean g() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_enable_deal_manual_add_6350", "true"));
    }

    public static long h() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_guide_cfg_max_time_6350", "30"), 30L) * 60 * 1000;
    }

    public static String i() {
        return com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_local_update_jump_url_6340", "https://mobile.yangkeduo.com/index.html?_pdd_fs=1&pr_page_strategy=3");
    }

    public static boolean j() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_report_pa_refresh_6340", "true"));
    }

    public static boolean k() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_report_pa_refresh_device_6380", "true"));
    }

    public static long l() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_report_picker_refresh_time_6340", "30"), 30L) * 1000 * 60;
    }

    public static long m() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_report_picker_refresh_time_6340", "24"), 24L) * 1000 * 60 * 60;
    }

    public static boolean n() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_clear_all_p_flags_6370", "true"));
    }

    public static boolean o() {
        boolean g = g();
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_new_add_check_6380", "false");
        if (g && com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return true;
        }
        return false;
    }

    public static boolean p() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_new_local_ui_6450", "false"));
    }

    public static long q() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_widget_new_add_max_time_6380", "1000"), 1000L);
    }

    public static boolean r(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_fr_wh_su", "false");
        Logger.logI(str, "enableFrWhSu == " + y, "0");
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", y);
    }

    public static long s() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_f_fr_de_time_6502", "100"), 100L);
    }

    public static boolean t(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_a_b_fr_6502", "false");
        Logger.logI(str, "enableABFr == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean u(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_d_ss_6530", "false");
        Logger.logI(str, "enableDoSs == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static long v(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_ss_tit_mill_6530", "6000");
        Logger.logI(str, "getSsTimeoutMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(y, 6000L);
    }

    public static long w(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_ss_int_sec_6530", "14400");
        Logger.logI(str, "getSsInternalMills == " + y, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(y, 14400L) * 1000;
    }

    public static boolean x(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_enable_d_op_6530", "false");
        Logger.logI(str, "enableDOp == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static boolean y(String str) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_exclude_pl_in_st_6530", "true");
        Logger.logI(str, "excludePlInStatus == " + y, "0");
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
            return false;
        }
        return true;
    }

    public static long z() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.arch.config.m.j().y("exp_wjt_st_op_cd_min_6530", "1080"), 1080L);
    }
}
