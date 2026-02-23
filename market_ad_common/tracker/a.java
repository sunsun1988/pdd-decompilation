package com.xunmeng.pinduoduo.market_ad_common.tracker;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.market_ad_common.tracker.constant.EventSubType;
import com.xunmeng.pinduoduo.market_ad_common.tracker.constant.EventType;
import com.xunmeng.pinduoduo.market_ad_common.tracker.f;
import com.xunmeng.pinduoduo.market_ad_common.tracker.h;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static ReportConfig o;

    public static void f(String str, String str2, boolean z, String str3) {
        g(str, str2, z, true, str3);
    }

    static {
        ReportConfig reportConfig;
        o = ReportConfig.defaultConfig();
        try {
            String stringValue = AbTest.getStringValue("ab_mac_report_config_6820", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(stringValue) && !"{}".equals(stringValue) && (reportConfig = (ReportConfig) JSONFormatUtils.fromJson(stringValue, ReportConfig.class)) != null) {
                o = reportConfig;
                Logger.logI("MRS.NewReporterUtil", "use remote report config " + JSONFormatUtils.toJson(o), "0");
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Xf", "0");
            Logger.e("MRS.NewReporterUtil", th);
        }
    }

    public static boolean a() {
        if (!com.xunmeng.pinduoduo.market_ad_common.util.b.d("ab_mac_enable_new_report_6760", false) && !com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.bridge.a.e()) {
            return false;
        }
        return true;
    }

    public static void g(String str, String str2, boolean z, boolean z2, String str3) {
        String str4;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("local_notification", str2)) {
            str2 = "bres";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("a_resource", str2)) {
            str2 = "ares";
        }
        String str5 = "0";
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("bres", str2) && o.getBUnReportReasons().contains(str3)) {
            Logger.logD("MRS.NewReporterUtil", "brea skip report impr fail " + str3, "0");
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("ares", str2) && o.getAUnReportReasons().contains(str3)) {
            Logger.logD("MRS.NewReporterUtil", "area skip report impr fail " + str3, "0");
        } else {
            h.a i = h.a(91308L).f(EventType.Ab, EventSubType.ImprFail).i("occasion", str).i("resource_type", str2);
            if (!z) {
                str4 = "0";
            } else {
                str4 = "1";
            }
            h.a i2 = i.i("pre_impr_succ", str4);
            if (z2) {
                str5 = "1";
            }
            h.a i3 = i2.i("is_biz_ready", str5).i("un_show_reason", str3);
            if (com.xunmeng.pinduoduo.bridge.a.e()) {
                i3.m("MRS.NewReporterUtil");
                return;
            }
            Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.ImprFail.getValue());
            if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
                i3.l(p.b(num));
            } else {
                i3.k();
            }
        }
    }

    public static void l(f.a aVar) {
        if (aVar == null) {
            return;
        }
        String h = aVar.h();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("local_notification", h)) {
            h = "bres";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("a_resource", h)) {
            h = "ares";
        }
        h.a h2 = h.a(91308L).f(EventType.Ab, EventSubType.ImprCostTime).i("impr_cost_time_interval", p(aVar.c())).i("resource_type", h).i("occasion", String.valueOf(aVar.g())).g("ack_id", aVar.e()).h("impr_cost_time", aVar.c());
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            h2.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.ImprCostTime.getValue());
        if (num != null) {
            h2.l(p.b(num));
        }
    }

    public static void m(String str) {
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_mrs_enable_code_exec_report_6970", true) && !TextUtils.isEmpty(str)) {
            n(str, null);
        }
    }

    public static void n(String str, String str2) {
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_mrs_enable_code_exec_report_6970", true) && !TextUtils.isEmpty(str)) {
            h.a(91308L).f(EventType.Other, EventSubType.CodeExecute).i("code_position_tag", str).i("history_ab_value", str2).k();
        }
    }

    private static String p(long j) {
        long j2 = (j / 1000) + 1;
        if (j2 < 0) {
            j2 = -1;
        } else if (j2 > 10) {
            j2 = 99;
        }
        return String.valueOf(j2);
    }

    public static void b(String str, String str2, String str3) {
        h.a j = h.a(91308L).f(EventType.Ab, EventSubType.DataArriveSuccess).i("occasion", str).i("resource_type", str2).j("request_id", str3);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.DataArriveSuccess.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            j.l(p.b(num));
        } else {
            j.k();
        }
    }

    public static void c(String str, String str2) {
        h.a g = h.a(91308L).f(EventType.Ab, EventSubType.DataArriveEmpty).i("occasion", str).g("request_id", str2);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            g.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.DataArriveEmpty.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            g.l(p.b(num));
        } else {
            g.k();
        }
    }

    public static void d(String str) {
        h.a i = h.a(91308L).f(EventType.Ab, EventSubType.ApiTimeout).i("occasion", str);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            i.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.ApiTimeout.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            i.l(p.b(num));
        } else {
            i.k();
        }
    }

    public static void e(String str, String str2, String str3) {
        int[] e = com.xunmeng.pinduoduo.market_ad_common.c.a.e();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("local_notification", str2)) {
            str2 = "bres";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("a_resource", str2)) {
            str2 = "ares";
        }
        h.a j = h.a(91308L).f(EventType.Ab, EventSubType.ImprSuccess).i("occasion", str).i("resource_type", str2).i("a_impr_count", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(e, 0))).i("b_impr_count", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(e, 1))).j("ack_id", str3);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.ImprSuccess.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            j.l(p.b(num));
        } else {
            j.k();
        }
    }

    public static void h(String str, String str2, String str3) {
        h.a j = h.a(91308L).f(EventType.Ab, EventSubType.ResClick).i("resource_type", str).j("click_url", str2).j("ack_id", str3);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.ResClick.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            j.l(p.b(num));
        } else {
            j.k();
        }
    }

    public static void i(String str, boolean z, String str2) {
        String str3;
        h.a i = h.a(91308L).f(EventType.Ab, EventSubType.Jump).i("mid_ac", str2);
        String str4 = "1";
        if (z) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        h.a i2 = i.i("url_valid", str3);
        if (!TextUtils.isEmpty(str)) {
            str4 = "0";
        }
        h.a j = i2.i("url_empty", str4).j("jump_url", str);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.Jump.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            j.l(p.b(num));
        } else {
            j.k();
        }
    }

    public static void j(boolean z, String str, String str2, String str3) {
        EventSubType eventSubType;
        EventSubType eventSubType2;
        h.a a2 = h.a(91308L);
        EventType eventType = EventType.Plugin;
        if (z) {
            eventSubType = EventSubType.PluginSuccess;
        } else {
            eventSubType = EventSubType.PluginFail;
        }
        h.a j = a2.f(eventType, eventSubType).i("plugin_name", str).i("plugin_ver", str2).j("plug_err", str3);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j.m("MRS.NewReporterUtil");
            return;
        }
        Map<String, Integer> sampleConfig = o.getSampleConfig();
        if (z) {
            eventSubType2 = EventSubType.PluginSuccess;
        } else {
            eventSubType2 = EventSubType.PluginFail;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(sampleConfig, eventSubType2.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            j.l(p.b(num));
        } else {
            j.k();
        }
    }

    public static void k(String str) {
        h.a j = h.a(91308L).f(EventType.Ab, EventSubType.ActionUnknown).j("unknown_action", str);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j.m("MRS.NewReporterUtil");
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(o.getSampleConfig(), EventSubType.ActionUnknown.getValue());
        if (num != null && p.b(num) >= 0 && p.b(num) <= 100) {
            j.l(p.b(num));
        } else {
            j.k();
        }
    }
}
