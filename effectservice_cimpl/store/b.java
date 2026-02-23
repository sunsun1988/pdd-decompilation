package com.xunmeng.pinduoduo.effectservice_cimpl.store;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final String d = g.a("EffectCacheConfig");
    private static Map<String, b> g = new HashMap();
    private static boolean h;
    private String e;
    private CacheType f;

    static {
        boolean isFlowControl = External.instance.ab().isFlowControl("ab_effect_cache_6570", true);
        h = isFlowControl;
        if (isFlowControl) {
            l.I(g, "/api/dipper/material/tabs", new b("/api/dipper/material/tabs", CacheType.AYSNC_CACHE));
        }
    }

    public static b c(String str) {
        b bVar = (b) l.h(g, str);
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    private static void i(String str) {
        ELogger logger = External.instance.logger();
        String str2 = d;
        logger.i(str2, "println() called with: path = [" + str + "]");
    }

    public boolean b() {
        String str = "effect_" + this.e + "_6570";
        boolean isFlowControl = External.instance.ab().isFlowControl(str, true);
        i(str);
        return isFlowControl;
    }

    public b(String str, CacheType cacheType) {
        this.e = str;
        this.f = cacheType;
    }

    public CacheType a() {
        return this.f;
    }
}
