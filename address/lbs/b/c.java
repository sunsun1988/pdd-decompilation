package com.xunmeng.pinduoduo.address.lbs.b;

import android.location.Location;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.address.lbs.b.b;
import com.xunmeng.pinduoduo.address.lbs.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void c(int i, com.xunmeng.pinduoduo.location_api.c cVar, String str) {
        d(i, cVar, str, null, null);
    }

    public static void d(int i, com.xunmeng.pinduoduo.location_api.c cVar, String str, Location location, String str2) {
        e(i, cVar, str, location, str2, false);
    }

    public static void g(int i, String str, String str2) {
        h(i, str, str2, null, null);
    }

    public static void j(int i, long j, Location location, com.xunmeng.pinduoduo.location_api.c cVar, String str) {
        k(i, j, location, cVar, str, null);
    }

    public static void a(int i, String str) {
        new b.a().i(i).h(str).k(r(i)).o().a();
    }

    public static void e(int i, com.xunmeng.pinduoduo.location_api.c cVar, String str, Location location, String str2, boolean z) {
        String provider;
        b.a h = new b.a().i(i).j(cVar.g()).m(cVar).h(str);
        if (location == null) {
            provider = null;
        } else {
            provider = location.getProvider();
        }
        h.l("provider", provider).l("supportProviders", str2).l("background", String.valueOf(z)).k(r(i)).o().a();
        a.a().a(i).c(cVar).b(str).d(location).e(str2).g();
    }

    public static void h(int i, String str, String str2, Location location, String str3) {
        String provider;
        b.a l = new b.a().i(i).j(false).k(r(i)).h(str2).l("message", str);
        if (location == null) {
            provider = null;
        } else {
            provider = location.getProvider();
        }
        l.l("provider", provider).l("supportProviders", str3).o().a();
        a.a().a(i).b(str2).d(location).e(str3).g();
    }

    public static void i(int i, long j, boolean z, String str) {
        new b.a().i(i).h(str).k(r(i)).l("speed", String.valueOf(j)).l("success", String.valueOf(z)).o().a();
    }

    public static void k(int i, long j, Location location, com.xunmeng.pinduoduo.location_api.c cVar, String str, String str2) {
        boolean z;
        String provider;
        b.a k = new b.a().i(i).j(cVar.g()).m(cVar).h(str).n(location).k(r(i));
        if (location != null) {
            z = true;
        } else {
            z = false;
        }
        b.a l = k.l("isSuccess", String.valueOf(z));
        String str3 = null;
        if (location == null) {
            provider = null;
        } else {
            provider = location.getProvider();
        }
        b.a l2 = l.l("provider", provider).l("supportProviders", str2);
        if (location != null) {
            str3 = location.toString();
        }
        l2.l("location", str3).l("speed", String.valueOf(j)).o().a();
        a.a().f(j).a(i).b(str).d(location).e(str2).g();
    }

    public static void l(int i, long j, Location location, String str) {
        String provider;
        boolean z = false;
        b.a k = new b.a().i(i).j(false).h(str).k(r(i));
        if (location != null) {
            z = true;
        }
        b.a l = k.l("isSuccess", String.valueOf(z));
        String str2 = null;
        if (location == null) {
            provider = null;
        } else {
            provider = location.getProvider();
        }
        b.a l2 = l.l("provider", provider);
        if (location != null) {
            str2 = location.toString();
        }
        l2.l("location", str2).l("speed", String.valueOf(j)).o().a();
        a.a().f(j).a(i).b(str).d(location).g();
    }

    public static void o() {
        if (AbTest.isTrue("ab_location_report_wifi_error_67300", true)) {
            com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(7).f("use wifi cache error").l();
        }
    }

    public static void p() {
        if (AbTest.isTrue("ab_location_report_location_ser_deny_67600", true)) {
            com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(67600).f("location service disable").l();
        }
    }

    public static void b(Location location, Map<String, String> map) {
        if (!h.J()) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(2);
        l.I(hashMap2, "choose_provider", location.getProvider());
        l.I(hashMap2, "available_provider", (String) l.h(map, "providers"));
        for (String str : map.keySet()) {
            if (!str.endsWith("_accuracy") && !str.endsWith("_cost")) {
                if (str.endsWith("_ll")) {
                    l.I(hashMap2, str, (String) l.h(map, str));
                } else if (str.endsWith("_succeed")) {
                    l.I(hashMap2, str, (String) l.h(map, str));
                }
            } else {
                l.I(hashMap, str, Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.b((String) l.h(map, str))));
            }
        }
        com.xunmeng.core.track.api.pmm.params.c v = new c.a().q(90909L).o(hashMap).l(hashMap2).v();
        Logger.logI("Pdd.LocationMonitor", "longPayloadMap = " + hashMap + ", tagsMap = " + hashMap2, "0");
        ITracker.PMMReport().customReport(v);
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_location_monitor_enable_5360", false);
    }

    public static void m(long j, long j2, double d, Location location) {
        if (AbTest.instance().isFlowControl("ab_location_cmt_10594_5980", true)) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "request_timeout", Long.valueOf(j2));
        l.I(hashMap, "cost_time", Long.valueOf(j));
        l.I(hashMap, "request_accuracy", Long.valueOf((long) d));
        if (location != null) {
            l.I(hashMap, "real_accuracy", Long.valueOf(location.getAccuracy()));
            l.I(hashMap, "is_success", 1L);
        } else {
            l.I(hashMap, "is_success", 0L);
        }
        Logger.logI("Pdd.LocationMonitor", hashMap.toString(), "0");
        com.aimi.android.common.cmt.a.a().G(10594L, new HashMap(), hashMap);
    }

    public static void n(String str, String str2) {
        if (AbTest.instance().isFlowControl("ab_location_report_no_scene_64900", true)) {
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, "api_name", str);
            l.I(hashMap, "page_url", str2);
            com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(5).f("no scene param").g(hashMap);
        }
    }

    public static void q() {
        if (AbTest.instance().isFlowControl("ab_location_report_use_get_api_65500", true)) {
            com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(6).f("use deprecate api").l();
        }
    }

    public static String r(int i) {
        switch (i) {
            case 0:
                return "business_use";
            case 1:
                return "failed_url_error";
            case 2:
                return "failed_params_mismatch";
            case 3:
                return "failed_permission_forbid";
            case 4:
                return "failed_permission_deny";
            case 5:
                return "failed_location_service_disable";
            case 6:
                return "failed_empty_activity";
            case 7:
                return "failed_request_system";
            case 8:
                return "success_wifi_cache";
            case 9:
                return "success_local_fallback";
            case 10:
                return "success_request_system";
            case 11:
                return "success_system_last_known_location";
            case 12:
                return "success_fast_fallback";
            case 13:
                return "success_net_provider";
            case 14:
                return "success_wifi_cache_with_unsuitable_accuracy";
            default:
                switch (i) {
                    case 100:
                        return "speed_business";
                    case 101:
                        return "speed_request_system";
                    case 102:
                        return "speed_scan_wifi";
                    default:
                        switch (i) {
                            case 201:
                                return "system_once_accepted";
                            case 202:
                                return "net_once_accepted";
                            case 203:
                                return "system_timeout_accepted";
                            case 204:
                                return "net_timeout_accepted";
                            default:
                                switch (i) {
                                    case 305:
                                        return "net_request";
                                    case 306:
                                        return "net_success";
                                    case 307:
                                        return "net_fail";
                                    default:
                                        return com.pushsdk.a.d;
                                }
                        }
                }
        }
    }
}
