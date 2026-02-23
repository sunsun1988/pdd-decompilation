package com.xunmeng.pinduoduo.effect.e_component.utils;

import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final String c = com.xunmeng.effect_core_api.c.a("ConfigUtil");

    public static long a(String str, long j) {
        Long l = (Long) d(str, Long.valueOf(j));
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = c;
        LOG.e(str2, "getLongConfiguration:" + l);
        return p.c(l);
    }

    public static float b(String str, float f) {
        Float f2 = (Float) d(str, Float.valueOf(f));
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str2 = c;
        LOG.e(str2, "getFloatConfiguration:" + f2);
        return p.d(f2);
    }

    private static <T extends Number> T d(String str, T t) {
        Object obj;
        String a2 = com.xunmeng.effect_core_api.foundation.d.a().CONFIGURATION().a(str, null);
        if (a2 != null) {
            try {
                if (t instanceof Long) {
                    return Long.valueOf(a2.trim());
                }
                if (t instanceof Float) {
                    return Float.valueOf(a2.trim());
                }
                StringBuilder sb = new StringBuilder();
                sb.append("defaultValue:");
                if (t == null) {
                    obj = "null";
                } else {
                    obj = t.getClass();
                }
                sb.append(obj);
                throw new IllegalArgumentException(sb.toString());
            } catch (Throwable th) {
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str2 = c;
                LOG.l(str2, th);
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, str2);
            }
        }
        return t;
    }
}
