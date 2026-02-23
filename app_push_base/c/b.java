package com.xunmeng.pinduoduo.app_push_base.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(int i, String str) {
        b(i, str, null);
    }

    public static void c(int i, String str) {
        d(i, str, null);
    }

    public static void b(int i, String str, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        l.I(hashMap, "smaug_code", String.valueOf(i));
        e(700101, i, str, hashMap);
    }

    public static void d(int i, String str, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        l.I(hashMap, "smaug_code", String.valueOf(i));
        e(700102, i, str, hashMap);
    }

    private static void e(int i, int i2, String str, Map<String, String> map) {
        c.a(i, i2, str, map);
    }
}
