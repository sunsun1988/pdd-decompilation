package com.xunmeng.pinduoduo.embedded;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private static void f(Map<String, String> map, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073jD\u0005\u0007%s", "0", map);
        ITracker.PMMReport().customReport(new c.a().q(90982L).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).l(map).n(null).o(null).v());
    }

    public static void a(String str, boolean z, HighLayerLoadStatus highLayerLoadStatus) {
        Object obj;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "event", "load_status");
        String str2 = "fail";
        if (z) {
            obj = "fail";
        } else {
            obj = "success";
        }
        l.I(hashMap, "h5_Load_status", obj);
        l.I(hashMap, "high_layer_load_status", String.valueOf(highLayerLoadStatus));
        if (!z && highLayerLoadStatus == HighLayerLoadStatus.LOAD_SUCCESS) {
            str2 = "success";
        }
        l.I(hashMap, "embedded_load_status", str2);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str));
        f(hashMap, str);
    }

    public static void b(String str, String str2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "stage", GestureAction.ACTION_START);
        l.I(hashMap, "refresh_source", str);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str2));
        f(hashMap, str2);
    }

    public static void c(String str, String str2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "stage", "load_error");
        l.I(hashMap, "refresh_source", str);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str2));
        f(hashMap, str2);
    }

    public static void d(String str, String str2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "stage", "imprn");
        l.I(hashMap, "refresh_source", str);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str2));
        f(hashMap, str2);
    }

    public static void e(String str, String str2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "event", "refresh");
        l.I(hashMap, "refresh_source", str2);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str));
        f(hashMap, str);
    }
}
