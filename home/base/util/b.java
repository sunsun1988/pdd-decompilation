package com.xunmeng.pinduoduo.home.base.util;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void c(String str, Map<String, String> map) {
        d(str, map, null);
    }

    public static void a(String str, String str2, int i) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorCode", String.valueOf(i));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "event", str);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "msg_details", str2);
        }
        g.c(10605L, hashMap2, null, hashMap);
    }

    public static void b(String str, String str2) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", str);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str2);
        }
        g.c(10605L, hashMap, null, null);
    }

    public static void d(String str, Map<String, String> map, Map<String, Long> map2) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", str);
        if (map != null) {
            hashMap.putAll(map);
        }
        g.c(10605L, hashMap, map2, null);
    }
}
