package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements com.xunmeng.effect_core_api.foundation.h {
    @Override // com.xunmeng.effect_core_api.foundation.h
    public String a(String str, String str2) {
        String configuration = Configuration.getInstance().getConfiguration(str, str2);
        com.xunmeng.effect_core_api.foundation.d.a().configurationMonitorService().c(str, str2, configuration);
        return configuration;
    }
}
