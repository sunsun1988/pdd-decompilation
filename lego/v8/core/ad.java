package com.xunmeng.pinduoduo.lego.v8.core;

import java.util.Map;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class ad {
    public static void b(ac acVar) {
        acVar.ac("router_preload_consume");
    }

    public static void a(ac acVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            acVar.H((String) entry.getKey(), com.xunmeng.pinduoduo.aop_defensor.p.d((Float) entry.getValue()));
        }
    }
}
