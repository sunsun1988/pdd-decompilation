package com.xunmeng.pinduoduo.effectservice_cimpl.reporter;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final String d = g.a("Reporter_10474");

    protected static Map<String, String> a(b bVar) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "effect_download_url", bVar.b);
        External.instance.logger().d(d, hashMap.toString());
        return hashMap;
    }

    protected static Map<String, Float> b(b bVar) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "effect_download_success", Float.valueOf(bVar.c));
        l.I(hashMap, "effect_download_errCode", Float.valueOf(bVar.d));
        l.I(hashMap, "effect_download_speed", Float.valueOf(bVar.e));
        l.I(hashMap, "effect_material_size", Float.valueOf(bVar.f));
        l.I(hashMap, "effect_download_duration", Float.valueOf(bVar.g));
        l.I(hashMap, "effect_use_effect_service_kit", Float.valueOf(bVar.h));
        External.instance.logger().d(d, hashMap.toString());
        return hashMap;
    }

    public static void c(b bVar) {
        Object obj;
        Object obj2;
        Map<String, Float> b = b(bVar);
        if (b == null) {
            External.instance.logger().e(d, "Report Fail, float map is null");
            return;
        }
        ELogger logger = External.instance.logger();
        String str = d;
        logger.d(str, "float report, floatMap: " + b.toString());
        Map<String, String> a2 = a(bVar);
        if (a2 == null) {
            External.instance.logger().e(str, "Report Fail, string map is null");
            return;
        }
        ELogger logger2 = External.instance.logger();
        logger2.d(str, "string report, stringMap: " + a2.toString());
        String str2 = "true";
        if (p.d((Float) l.h(b, "effect_use_effect_service_kit")) == 1.0f) {
            obj = "true";
        } else {
            obj = "false";
        }
        if (p.d((Float) l.h(b, "effect_download_success")) == 1.0f) {
            obj2 = "true";
        } else {
            obj2 = "false";
        }
        if (p.d((Float) l.h(b, "effect_download_duration")) <= 0.0f) {
            str2 = "false";
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "e_effect_use_effect_service_kit", obj);
        l.I(hashMap, "e_effect_download_success", obj2);
        l.I(hashMap, "e_effect_download_valid", str2);
        ELogger logger3 = External.instance.logger();
        logger3.d(str, "tags report, tagsMap: " + hashMap.toString());
        External.instance.cmt().cmtPBReportWithTags(10474L, hashMap, a2, b);
    }
}
