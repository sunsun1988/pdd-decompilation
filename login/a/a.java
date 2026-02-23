package com.xunmeng.pinduoduo.login.a;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.di_framework.a.c;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.nio.charset.Charset;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17043a;
    public static final Charset b = Charset.forName("UTF-8");
    public static String c = BaseFragment.EXTRA_KEY_SCENE;
    public static String d = "CHANGE_LOGIN";
    public static String e = "NORMAL_LOGIN";

    public static String C() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8804);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/galen/grayscale";
    }

    public static String D() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8806);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/galilei/valid/token";
    }

    public static String E() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8810);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/galen/all/countries/tel_code_with_default";
    }

    public static String F() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8814);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/apollo/v3/user/account/change_login_info";
    }

    public static String G() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8815);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/account/change/login";
    }

    public static String H() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8817);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/check_change_login";
    }

    public static String I() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8820);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/remove_account";
    }

    public static String J() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8823);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/francis/mobile/code/query";
    }

    public static boolean K() {
        boolean z = false;
        e c2 = d.c(new Object[0], null, f17043a, true, 8825);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.aimi.android.common.build.a.q && com.xunmeng.pinduoduo.login.util.a.f(-1) > 0) {
            z = true;
        }
        return !z;
    }

    public static boolean L() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8828);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return TextUtils.equals(m.j().y("ab_login_logged_message_remind_5930", "0"), "1");
    }

    public static boolean M() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8829);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_phone_number_report_6060", true);
    }

    public static String N() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8831);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/verify/unbind_login";
    }

    public static String O() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8832);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/growth/nagato/login/user_query";
    }

    public static boolean P() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8834);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_wx_btn_bounce_protection_6210", true) && l.R("1", m.j().y("ab_login_wx_btn_bounce_6210", "0"));
    }

    public static boolean Q() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8836);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return ((AbTest.instance().isFlowControl("ab_login_no_weibo_in_google_65200", true) && com.aimi.android.common.build.a.l) || com.aimi.android.common.build.a.q || com.xunmeng.pinduoduo.login.util.a.f(-1) <= 0) ? false : true;
    }

    public static boolean R() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8839);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return c.a("com.xunmeng.pinduoduo.login.weibo", "com.xunmeng.pinduoduo.login.sina_plugin.SinaLoginHandler") != null;
    }

    public static boolean S() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8841);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_notify_popup_6260", true);
    }

    public static boolean T() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8844);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_weibo_report_6280", true);
    }

    public static boolean U() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8845);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_yzm_6310", true);
    }

    public static boolean V() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8847);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_refresh_token_report_6330", true);
    }

    public static boolean W() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8850);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_top_margin_6330", true);
    }

    public static boolean X() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8851);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_refresh_token_main_6330", true);
    }

    public static boolean Y() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8853);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_internation_6360", true);
    }

    public static boolean Z() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8859);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_login_google_show_protocol_and_select_63900", true);
    }

    public static boolean aA() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8892);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_report_login_style_6990", true);
    }

    private static boolean aB(String str) {
        e c2 = d.c(new Object[]{str}, null, f17043a, true, 8855);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue(str, true);
        Logger.logI("PDD.LoginConstants", str + " = " + isTrue, "0");
        return isTrue;
    }

    private static boolean aC(String str) {
        e c2 = d.c(new Object[]{str}, null, f17043a, true, 8857);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        boolean isTrue = AbTest.isTrue(str, false);
        Logger.logI("PDD.LoginConstants", str + " = " + isTrue, "0");
        return isTrue;
    }

    public static boolean aa() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8860);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_fix_saved_page_ui_63900");
    }

    public static boolean ab() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8861);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_fix_split_ui_64200");
    }

    public static boolean ac() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8862);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_fix_switch_account_field_appid_64600");
    }

    public static boolean ad() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8863);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_fix_account_sort_64900");
    }

    public static boolean ae() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8865);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aC("ab_login_use_wifi_ssis_65000");
    }

    public static boolean af() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8866);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_check_token_refresh_65000");
    }

    public static boolean ag() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8868);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_use_memory_old_token_65400");
    }

    public static boolean ah() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8869);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_force_refresh_token_656000");
    }

    public static boolean ai() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8870);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aC("ab_login_show_new_clause_65800");
    }

    public static boolean aj() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8872);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aC("ab_login_show_weibo_66000");
    }

    public static boolean ak() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8873);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aC("ab_login_send_new_token_after_rt_66000");
    }

    public static boolean al() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8874);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String y = m.j().y("ab_login_logintime_66100", "0");
        Logger.logI("PDD.LoginConstants", "abSaveLoginTime = " + y, "0");
        return aB("ab_login_save_login_time_66100") && TextUtils.equals(y, "1");
    }

    public static boolean am() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8875);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_fix_load_67700");
    }

    public static boolean an() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8876);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_fix_appid_67900");
    }

    public static boolean ao() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8877);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_refresh_country_code_68000");
    }

    public static boolean ap() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8878);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_hide_token_68000");
    }

    public static boolean aq() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8879);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_show_protocol_direct_login_68400");
    }

    public static boolean ar() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8880);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aB("ab_login_force_bind_phone_68900");
    }

    public static boolean as() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8881);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aC("ab_login_fix_last_login_69200");
    }

    public static boolean at() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8882);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_login_fix_69600", true);
    }

    public static boolean au() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8884);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_login_init_qq_async_69600", false);
    }

    public static boolean av() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8885);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_login_use_custom_view_69600", false);
    }

    public static boolean aw() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8887);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_login_reset_country_by_id_6970", true);
    }

    public static boolean ax() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8889);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_expand_range_69700", true);
    }

    public static boolean ay() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8890);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_login_foo_69700", true);
    }

    public static boolean az() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8891);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.isTrue("ab_change_country_id_default_6990", true);
    }

    public static String f() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8742);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return b.a(NewBaseApplication.getContext());
    }

    public static HashMap<String, String> g() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8745);
        if (c2.f1422a) {
            return (HashMap) c2.b;
        }
        return com.xunmeng.pinduoduo.aj.c.b();
    }

    public static String h() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8746);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/login";
    }

    public static String i() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8748);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/login_mobile";
    }

    public static String j() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8750);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return "terms_list.html?pr_skip_native=1&ts=" + System.currentTimeMillis();
    }

    public static String k() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8751);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/verification_code_picture";
    }

    public static String l() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8754);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/galilei/refresh/token";
    }

    public static String m() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8756);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/galilei/refresh/ack";
    }

    public static String n() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8759);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/user/profile/me";
    }

    public static String o() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8764);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/login_ticket_mobile";
    }

    public static String p() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8775);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/ticket/mobile/code/request";
    }

    public static String q() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8779);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/mobile/code/request";
    }

    public static String r() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8782);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/login_credit_mobile";
    }

    public static String s() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8784);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/sdk/info";
    }

    public static String t() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8786);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/virtual/mobile/login";
    }

    public static String u(String str) {
        e c2 = d.c(new Object[]{str}, null, f17043a, true, 8788);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (str != null) {
            return "/psnl_phone_binding.html?" + str;
        }
        return "/psnl_phone_binding.html";
    }

    public static String v(String str) {
        e c2 = d.c(new Object[]{str}, null, f17043a, true, 8792);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (str != null) {
            return "/psnl_phone_unbinding.html?" + str;
        }
        return "/psnl_phone_unbinding.html";
    }

    public static String w() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8794);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/verify/login";
    }

    public static boolean x() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8797);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_phone_login_support_gangaitai_6240", false);
    }

    public static String y() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8800);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/sigerus/logout";
    }

    public static String z() {
        e c2 = d.c(new Object[0], null, f17043a, true, 8802);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return f() + "/api/philo/settings/check?pdduid=" + com.aimi.android.common.auth.b.g();
    }

    public static boolean A() {
        return !com.aimi.android.common.build.a.q;
    }

    public static String B() {
        return "/commercial_pre_orders.html?_t_module_name=psnl_internation_code&refer_scene=login";
    }
}
