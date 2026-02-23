package com.xunmeng.pinduoduo.web_network_tool.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.web_network_tool.d;
import com.xunmeng.pinduoduo.web_network_tool.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "err_msg", str3);
        f(str, str2, null, 1, null, hashMap);
    }

    public static void b(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "err_msg", str3);
        f(str, str2, null, 2, null, hashMap);
    }

    public static void c(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "err_msg", str3);
        f(str, str2, null, 3, null, hashMap);
    }

    public static void d(int i) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "intercepted_res_count", Float.valueOf(i));
        f(com.pushsdk.a.d, com.pushsdk.a.d, null, 4, hashMap, null);
    }

    public static void e(String str, String str2, int i, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str));
        l.I(hashMap, "type", "clear_cache");
        l.I(hashMap, Consts.STATUS_CODE, String.valueOf(i));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "request_url", str2);
        l.I(hashMap2, "page_url", str);
        l.I(hashMap2, "response_header", JSONFormatUtils.toJson(map));
        Logger.logI(com.pushsdk.a.d, "\u0005\u000768s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        ITracker.PMMReport().customReport(new c.a().q(90791L).l(hashMap).o(null).n(hashMap2).v());
    }

    private static void f(String str, String str2, Map<String, String> map, int i, Map<String, Float> map2, Map<String, String> map3) {
        d i2 = e.f26160a.i();
        if (i2 != null) {
            Logger.logI("WebNetTool.WebNetToolTraceInfoUtil", "report: payload %s, errCode %d, pageUrl %s, failingUrl %s, numPayload %s, tags %s", "0", q.d(map), Integer.valueOf(i), str, str2, q.d(map2), q.d(map3));
            i2.f(10232, i, str, str2, map, map2, map3);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000768L", "0");
    }
}
