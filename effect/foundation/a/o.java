package com.xunmeng.pinduoduo.effect.foundation.a;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o implements com.xunmeng.effect_core_api.foundation.s {
    @Override // com.xunmeng.effect_core_api.foundation.s
    public String a(String str, String str2) {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y(str, str2);
        com.xunmeng.effect_core_api.foundation.d.a().configurationMonitorService().c(str, str2, y);
        return y;
    }

    @Override // com.xunmeng.effect_core_api.foundation.s
    public boolean b(String str, Map<String, String> map) {
        return com.xunmeng.pinduoduo.arch.config.m.j().E(str, map);
    }
}
