package com.xunmeng.pinduoduo.web.recordreport;

import android.app.Activity;
import android.content.Context;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.fastjs.utils.k;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import com.xunmeng.pinduoduo.patch.PddPatchUtils;
import com.xunmeng.pinduoduo.web.AppWebInitTask;
import com.xunmeng.pinduoduo.web.activity.BaseWebActivity;
import com.xunmeng.pinduoduo.web.meepo.extension.PageLoadCountSubscriber;
import com.xunmeng.pinduoduo.web.modules.f;
import com.xunmeng.pinduoduo.web_util.q;
import com.xunmeng.pinduoduo.web_util.s;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static void h(Page page, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764Y\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(page.d()), str, page.o());
    }

    public static void i(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764Y\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", 0, str2, str);
    }

    public static Map<String, String> a(Page page) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        Object obj23;
        Object obj24;
        Object obj25;
        HashMap hashMap = new HashMap();
        String str = "0";
        if (page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007636", "0");
            return hashMap;
        }
        if (!page.w().o()) {
            obj = "0";
        } else {
            obj = "1";
        }
        l.I(hashMap, "string_is_bottom_sheet_container", obj);
        if (!q.E(page)) {
            obj2 = "0";
        } else {
            obj2 = "1";
        }
        l.I(hashMap, "string_is_container_resume", obj2);
        if (!q.r(page)) {
            obj3 = "0";
        } else {
            obj3 = "1";
        }
        l.I(hashMap, "string_is_web_recover_by_device", obj3);
        if (!q.y()) {
            obj4 = "0";
        } else {
            obj4 = "1";
        }
        l.I(hashMap, "string_is_low_end", obj4);
        l.I(hashMap, "webview_core_type", s.b(page));
        if (!page.O().a(2)) {
            obj5 = "0";
        } else {
            obj5 = "1";
        }
        l.I(hashMap, "is_cold_start", obj5);
        l.I(hashMap, "webview_pre_create_v2", q.s(page));
        if (!q.b(page)) {
            obj6 = "0";
        } else {
            obj6 = "1";
        }
        l.I(hashMap, "string_is_immerse", obj6);
        if (q.D(page) != 1) {
            obj7 = "0";
        } else {
            obj7 = "1";
        }
        l.I(hashMap, "string_is_first_web_fragment_create", obj7);
        if (!q.v(page)) {
            obj8 = "0";
        } else {
            obj8 = "1";
        }
        l.I(hashMap, "string_is_inset_page", obj8);
        if (!f(page)) {
            obj9 = "0";
        } else {
            obj9 = "1";
        }
        l.I(hashMap, "string_is_inset", obj9);
        if (!q.w(page)) {
            obj10 = "0";
        } else {
            obj10 = "1";
        }
        l.I(hashMap, "string_is_api_pre_request", obj10);
        if (!FastJS.isDelayInit) {
            obj11 = "0";
        } else {
            obj11 = "1";
        }
        l.I(hashMap, "is_delay_init_core", obj11);
        if (!m(page)) {
            obj12 = "0";
        } else {
            obj12 = "1";
        }
        l.I(hashMap, "string_is_used_pre_render", obj12);
        if (!g(page)) {
            obj13 = "0";
        } else {
            obj13 = "1";
        }
        l.I(hashMap, "string_is_page_show", obj13);
        PageTimeStampRecord G = page.G();
        if (G != null) {
            if (!G.f18134a) {
                obj23 = "0";
            } else {
                obj23 = "1";
            }
            l.I(hashMap, "string_is_direct_reach_in_cold_start", obj23);
            if (!G.h) {
                obj24 = "0";
            } else {
                obj24 = "1";
            }
            l.I(hashMap, "string_is_container_sdk_init", obj24);
            if (!G.i) {
                obj25 = "0";
            } else {
                obj25 = "1";
            }
            l.I(hashMap, "string_is_meco_init", obj25);
        }
        com.xunmeng.pinduoduo.meepo.core.message.b g = com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().g(page);
        if (g != null) {
            if (!g.f18135a) {
                obj14 = "0";
            } else {
                obj14 = "1";
            }
            l.I(hashMap, "string_is_start_parallel_request", obj14);
            if (!g.c) {
                obj15 = "0";
            } else {
                obj15 = "1";
            }
            l.I(hashMap, "string_is_build_parallel_request", obj15);
            if (!g.d) {
                obj16 = "0";
            } else {
                obj16 = "1";
            }
            l.I(hashMap, "string_is_used_parallel_request", obj16);
            if (!g.f) {
                obj17 = "0";
            } else {
                obj17 = "1";
            }
            l.I(hashMap, "string_is_parallel_request_on_response", obj17);
            if (!g.g) {
                obj18 = "0";
            } else {
                obj18 = "1";
            }
            l.I(hashMap, "string_is_quick_call_redirect", obj18);
            if (!g.i) {
                obj19 = "0";
            } else {
                obj19 = "1";
            }
            l.I(hashMap, "string_is_parallel_request_url_error", obj19);
            if (!g.e) {
                obj20 = "0";
            } else {
                obj20 = "1";
            }
            l.I(hashMap, "string_is_parallel_request_on_failure", obj20);
            if (!g.h) {
                obj21 = "0";
            } else {
                obj21 = "1";
            }
            l.I(hashMap, "string_is_change_page_url_before_load_url", obj21);
            if (!g.j) {
                obj22 = "0";
            } else {
                obj22 = "1";
            }
            l.I(hashMap, "string_is_quick_call_has_dns_process", obj22);
            if (g.E) {
                str = "1";
            }
            l.I(hashMap, "string_is_quick_call_multi_active_success", str);
        } else {
            l.I(hashMap, "string_is_start_parallel_request", "0");
        }
        return hashMap;
    }

    public static Map<String, String> b(Page page) {
        Object obj;
        HashMap hashMap = new HashMap();
        String str = "0";
        if (page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763D", "0");
            return hashMap;
        }
        l.I(hashMap, "webview_kernel_version", q.F(page));
        for (Map.Entry<String, String> entry : f.b().a().entrySet()) {
            l.I(hashMap, "string_mc_" + entry.getKey(), entry.getValue());
        }
        String b = page.H().b("uno_container_id");
        if (TextUtils.isEmpty(b)) {
            b = "null";
        }
        l.I(hashMap, "string_container_id", b);
        l.I(hashMap, "page_scene", q.z(page));
        l.I(hashMap, "string_load_scene", String.valueOf(q.q(page)));
        Context m = page.m();
        if (m != null) {
            l.I(hashMap, "patch_type", PddPatchUtils.a(m));
            if (!PddPatchUtils.b(m)) {
                obj = "0";
            } else {
                obj = "1";
            }
            l.I(hashMap, "string_is_tinker_patching", obj);
        }
        l.I(hashMap, "interval_version", com.aimi.android.common.build.a.n);
        l.I(hashMap, "patch_ext", PddPatchUtils.c());
        com.xunmeng.pinduoduo.meepo.core.message.b g = com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().g(page);
        if (g != null) {
            if (g.g) {
                l.I(hashMap, "string_quick_call_redirect_url", k(g.k));
            }
            if (g.i) {
                l.I(hashMap, "string_parallel_request_url_error", k(g.l));
            }
            if (g.e) {
                l.I(hashMap, "string_quick_call_on_failure_message", k(g.m));
            }
            if (g.b) {
                str = "1";
            }
            l.I(hashMap, "string_is_success_preconnect_before_parallel_request", str);
            if (g.E) {
                l.I(hashMap, "string_quick_call_multi_active_redirect_host", g.F);
            }
        }
        return hashMap;
    }

    public static Map<String, Long> c(Page page) {
        Map<String, Object> mecoCoreTrackInfo;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        HashMap hashMap = new HashMap();
        if (page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763K", "0");
            return hashMap;
        }
        l.I(hashMap, "long_active_webview_count", Long.valueOf(com.xunmeng.pinduoduo.fastjs.api.a.a.c));
        l.I(hashMap, "long_loading_webview_count", Long.valueOf(PageLoadCountSubscriber.getCountOfCurrentLoadingUrl()));
        l.I(hashMap, "long_global_container_count", Long.valueOf(q.D(page)));
        l.I(hashMap, "long_global_webview_count", Long.valueOf(q.B(page)));
        l.I(hashMap, "long_global_load_url_count", Long.valueOf(q.C(page)));
        l.I(hashMap, "webview_count", Long.valueOf(e(page)));
        PageTimeStampRecord G = page.G();
        if (G != null) {
            long j6 = G.b;
            l.I(hashMap, "long_route_to_interceptor_start", Long.valueOf(l(G.d, j6)));
            l.I(hashMap, "long_route_to_pre_render_route_intercept_start", Long.valueOf(l(G.f, j6)));
            l.I(hashMap, "long_route_to_pre_render_route_intercept_end", Long.valueOf(l(G.g, j6)));
            l.I(hashMap, "long_route_to_interceptor_end", Long.valueOf(l(G.e, j6)));
            l.I(hashMap, "long_route_to_interceptor_over", Long.valueOf(l(G.c, j6)));
            Activity n = page.n();
            if (n instanceof BaseWebActivity) {
                BaseWebActivity baseWebActivity = (BaseWebActivity) n;
                l.I(hashMap, "long_route_to_activity_init_start", Long.valueOf(l(baseWebActivity.au(), j6)));
                l.I(hashMap, "long_route_to_activity_init_end", Long.valueOf(l(baseWebActivity.av(), j6)));
                l.I(hashMap, "long_route_to_activity_create_start", Long.valueOf(l(baseWebActivity.A(), j6)));
            }
            Map<String, Long> x = G.x();
            for (Map.Entry<String, Long> entry : x.entrySet()) {
                l.I(hashMap, "long_route_to_" + entry.getKey(), Long.valueOf(l(p.c(entry.getValue()), j6)));
            }
            Long l = (Long) l.h(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_START.key);
            long j7 = -1;
            if (l != null) {
                j = p.c(l);
            } else {
                j = -1;
            }
            long j8 = com.xunmeng.pinduoduo.web.j.p.f25993a;
            if (j8 == -1) {
                j2 = -1;
            } else {
                j2 = j - j8;
            }
            l.I(hashMap, "long_app_background_show_to_WebFragment_onCreate_interval", Long.valueOf(j2));
            long j9 = AppWebInitTask.f25924a;
            if (j9 == -1) {
                j3 = -1;
            } else {
                j3 = j - j9;
            }
            l.I(hashMap, "long_app_web_init_task_exec_to_WebFragment_onCreate_start", Long.valueOf(j3));
            long j10 = com.aimi.android.common.build.b.f884a;
            if (j10 == -1) {
                j4 = -1;
            } else {
                j4 = j - j10;
            }
            l.I(hashMap, "long_main_process_start_to_WebFragment_onCreate_start", Long.valueOf(j4));
            long j11 = com.aimi.android.common.build.b.g;
            if (j11 == -1) {
                j5 = -1;
            } else {
                j5 = j - j11;
            }
            l.I(hashMap, "long_pdd_create_end_to_WebFragment_onCreate_start", Long.valueOf(j5));
            long j12 = k.f14941a;
            if (j12 != -1) {
                j7 = j - j12;
            }
            l.I(hashMap, "long_home_activity_ready_to_WebFragment_onCreate_start", Long.valueOf(j7));
            l.I(hashMap, "long_intercept_request_interval", Long.valueOf(G.j));
            l.I(hashMap, "long_intercept_request_html_interval", Long.valueOf(G.k));
            l.I(hashMap, "long_intercept_request_js_interval", Long.valueOf(G.l));
            l.I(hashMap, "long_intercept_request_css_interval", Long.valueOf(G.m));
            l.I(hashMap, "long_intercept_request_other_resources_interval", Long.valueOf(G.n));
            l.I(hashMap, "long_count_of_intercept_request", Long.valueOf(G.o));
            l.I(hashMap, "long_count_of_intercept_request_html", Long.valueOf(G.p));
            l.I(hashMap, "long_count_of_intercept_request_js", Long.valueOf(G.q));
            l.I(hashMap, "long_count_of_intercept_request_css", Long.valueOf(G.r));
            l.I(hashMap, "long_count_of_intercept_request_other_resources", Long.valueOf(G.s));
            l.I(hashMap, "long_fragment_init_args_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_START.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_END.key)));
            l.I(hashMap, "long_fragment_before_init_args_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_START.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_START.key)));
            l.I(hashMap, "long_fragment_after_init_args_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_INITARGS_END.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_END.key)));
            l.I(hashMap, "long_fragment_create_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_START.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATE_END.key)));
            l.I(hashMap, "long_fragment_create_view_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATEVIEW_START.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONCREATEVIEW_END.key)));
            l.I(hashMap, "long_fragment_view_create_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_START.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_END.key)));
            l.I(hashMap, "long_fragment_before_load_url_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONVIEWCREATE_START.key, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONLOADURL_START.key)));
            l.I(hashMap, "long_should_intercept_request_html_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.SHOULDINTERCEPTREQUEST_HTML_START.key, PageTimeStampRecord.TimeStampPoint.SHOULDINTERCEPTREQUEST_HTML_END.key)));
            l.I(hashMap, "long_before_page_start_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.SHOULDINTERCEPTREQUEST_HTML_END.key, PageTimeStampRecord.TimeStampPoint.ONPAGESTARTED_START.key)));
            l.I(hashMap, "long_page_start_to_commit_visible_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.ONPAGESTARTED_START.key, PageTimeStampRecord.TimeStampPoint.ONPAGECOMMITVISIBLE_START.key)));
            l.I(hashMap, "long_load_url_to_commit_page_finished_interval", Long.valueOf(j(x, PageTimeStampRecord.TimeStampPoint.WEBFRAGMENT_ONLOADURL_START.key, PageTimeStampRecord.TimeStampPoint.ONPAGEFINISHED_START.key)));
        }
        Map<String, Long> webViewKernelInitTimeInfo = FastJS.getWebViewKernelInitTimeInfo();
        if (webViewKernelInitTimeInfo != null) {
            for (Map.Entry<String, Long> entry2 : webViewKernelInitTimeInfo.entrySet()) {
                l.I(hashMap, entry2.getKey(), entry2.getValue());
            }
        }
        if (FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.MECO && (mecoCoreTrackInfo = FastJS.getMecoCoreTrackInfo()) != null) {
            for (Map.Entry<String, Object> entry3 : mecoCoreTrackInfo.entrySet()) {
                if (entry3.getValue() instanceof Long) {
                    l.I(hashMap, entry3.getKey(), (Long) entry3.getValue());
                }
            }
        }
        com.xunmeng.pinduoduo.meepo.core.message.b g = com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().g(page);
        if (g != null) {
            long j13 = g.n;
            l.I(hashMap, "long_route_to_parallel_request_start", Long.valueOf(l(j13, G.b)));
            l.I(hashMap, "long_parallel_request_task_id", Long.valueOf(g.I()));
            l.I(hashMap, "long_start_to_build_parallel_request", Long.valueOf(l(g.o, j13)));
            l.I(hashMap, "long_start_to_used_parallel_request", Long.valueOf(l(g.p, j13)));
            l.I(hashMap, "long_start_to_quick_call_start", Long.valueOf(l(g.q, j13)));
            l.I(hashMap, "long_start_to_quick_call_on_response", Long.valueOf(l(g.r, j13)));
            l.I(hashMap, "long_start_to_quick_call_on_failure", Long.valueOf(l(g.s, j13)));
            l.I(hashMap, "long_start_to_dns_start", Long.valueOf(l(g.t, j13)));
            l.I(hashMap, "long_start_to_dns_end", Long.valueOf(l(g.u, j13)));
            l.I(hashMap, "long_start_to_connect_start", Long.valueOf(l(g.v, j13)));
            l.I(hashMap, "long_start_to_connect_end", Long.valueOf(l(g.w, j13)));
            l.I(hashMap, "long_start_to_ssl_start", Long.valueOf(l(g.x, j13)));
            l.I(hashMap, "long_start_to_ssl_end", Long.valueOf(l(g.y, j13)));
            l.I(hashMap, "long_start_to_request_start", Long.valueOf(l(g.z, j13)));
            l.I(hashMap, "long_start_to_request_end", Long.valueOf(l(g.A, j13)));
            l.I(hashMap, "long_start_to_response_header_start", Long.valueOf(l(g.B, j13)));
            l.I(hashMap, "long_start_to_response_header_end", Long.valueOf(l(g.C, j13)));
            l.I(hashMap, "long_start_to_response_end", Long.valueOf(l(g.D, j13)));
            if (g.E) {
                l.I(hashMap, "long_start_to_multi_active_start", Long.valueOf(l(g.G, j13)));
                l.I(hashMap, "long_start_to_multi_active_end", Long.valueOf(l(g.H, j13)));
            }
        }
        return hashMap;
    }

    public static JSONObject d(JSONObject jSONObject, Page page) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                Logger.logE("Uno.PageAllNodeReportUtils", "toJsonObject: error is " + e, "0");
            }
        }
        for (Map.Entry<String, String> entry : a(page).entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : b(page).entrySet()) {
            jSONObject.put(entry2.getKey(), entry2.getValue());
        }
        for (Map.Entry<String, Long> entry3 : c(page).entrySet()) {
            jSONObject.put(entry3.getKey(), entry3.getValue());
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764k", "0");
        return jSONObject;
    }

    public static int e(Page page) {
        if (page != null && page.y() != null) {
            return page.y().getEngineCount();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764A", "0");
        return 0;
    }

    private static String k(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    private static long l(long j, long j2) {
        if (j > 0 && j2 > 0) {
            return j - j2;
        }
        return -1L;
    }

    public static boolean f(Page page) {
        View view;
        if (page.l() == null || (view = page.l().getView()) == null) {
            return false;
        }
        for (ViewParent parent = view.getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            if (parent instanceof ViewPager) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Page page) {
        if (q.v(page)) {
            if (q.o(page) && q.p(page)) {
                return true;
            }
            return false;
        }
        return q.o(page);
    }

    private static long j(Map<String, Long> map, String str, String str2) {
        Long l = (Long) l.h(map, str2);
        if (l == null) {
            Logger.logE("Uno.PageAllNodeReportUtils", "diffInterval end error key is : " + str2, "0");
            return 0L;
        }
        Long l2 = (Long) l.h(map, str);
        if (l2 == null) {
            Logger.logE("Uno.PageAllNodeReportUtils", "diffInterval start error key is : " + str, "0");
            return 0L;
        }
        return p.c(l) - p.c(l2);
    }

    private static boolean m(Page page) {
        return com.xunmeng.pinduoduo.web.prerender.a.a(page.l());
    }
}
