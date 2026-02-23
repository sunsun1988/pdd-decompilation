package com.xunmeng.pinduoduo.uno.web.track;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static final boolean b = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_page_path_report_6400", com.xunmeng.pinduoduo.operation.a.a.f18618a);

    private static void c(String str, Map<String, String> map, Map<String, String> map2) {
        ITracker.PMMReport().customReport(new c.a().q(90875L).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).l(map).n(map2).o(null).v());
    }

    public static void a(boolean z, Map<String, String> map, String str, String str2, int i) {
        String str3;
        String str4 = "0";
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_http_error_tracker_6380", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075tz", "0");
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str));
        if (TextUtils.equals(str, str2)) {
            str4 = "1";
        }
        l.I(hashMap, "is_for_main_frame", str4);
        if (z) {
            str3 = "web";
        } else {
            str3 = "third_party_web";
        }
        l.I(hashMap, "container_type", str3);
        l.I(hashMap, Consts.STATUS_CODE, String.valueOf(i));
        HashMap hashMap2 = new HashMap();
        hashMap2.putAll(map);
        l.I(hashMap2, "page_url", str);
        l.I(hashMap2, "problem_url", str2);
        c(str, hashMap, hashMap2);
    }
}
