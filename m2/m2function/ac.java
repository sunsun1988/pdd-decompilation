package com.xunmeng.pinduoduo.m2.m2function;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ac {
    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str = (String) cVar.cl("routerUrl");
        if (str == null) {
            ar.k(fVar);
            return;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : b(str).entrySet()) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, entry.getKey(), new com.xunmeng.pinduoduo.m2.core.ah(entry.getValue()));
        }
        ar.g(hashMap, fVar);
    }

    public static Map<String, String> b(String str) {
        Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "origin", "pinduoduo://com.xunmeng.pinduoduo/");
        StringBuilder sb = new StringBuilder();
        sb.append("pinduoduo://com.xunmeng.pinduoduo/");
        if (str.startsWith("/")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        sb.append(str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "href", sb.toString());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "protocol", "pinduoduo:");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "host", "com.xunmeng.pinduoduo");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pathname", a2.getPath());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search", "?" + a2.getEncodedQuery());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "port", com.pushsdk.a.d + a2.getPort());
        return hashMap;
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) == 0) {
            ar.k(fVar);
            return;
        }
        String ahVar = ar.n(0, fVar).toString();
        if (!TextUtils.isEmpty(ahVar)) {
            cVar.cE(ahVar);
        }
        ar.k(fVar);
    }

    public static String[] d(String str) {
        Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
        String[] strArr = new String[14];
        strArr[0] = "origin";
        strArr[1] = "pinduoduo://com.xunmeng.pinduoduo/";
        strArr[2] = "href";
        StringBuilder sb = new StringBuilder();
        sb.append("pinduoduo://com.xunmeng.pinduoduo/");
        if (str.startsWith("/")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        sb.append(str);
        strArr[3] = sb.toString();
        strArr[4] = "protocol";
        strArr[5] = "pinduoduo:";
        strArr[6] = "host";
        strArr[7] = "com.xunmeng.pinduoduo";
        strArr[8] = "pathname";
        strArr[9] = a2.getPath();
        strArr[10] = "search";
        strArr[11] = "?" + a2.getEncodedQuery();
        strArr[12] = "port";
        strArr[13] = com.pushsdk.a.d + a2.getPort();
        return strArr;
    }
}
