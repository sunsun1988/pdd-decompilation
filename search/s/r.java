package com.xunmeng.pinduoduo.search.s;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    public static void a(com.xunmeng.pinduoduo.search.entity.r rVar, String str, HttpError httpError, int i) {
        String str2;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_page_type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_query", rVar.toString());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "http_error_code", String.valueOf(i));
        if (httpError != null) {
            str2 = httpError.toString();
        } else {
            str2 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.app_search_common.g.c.b(5774, str2, hashMap);
    }

    public static void b(com.xunmeng.pinduoduo.search.entity.r rVar, String str, Exception exc) {
        String str2;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_page_type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "search_query", rVar.toString());
        if (exc != null) {
            str2 = exc.toString();
        } else {
            str2 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.app_search_common.g.c.b(5775, str2, hashMap);
    }
}
