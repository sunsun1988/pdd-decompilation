package com.xunmeng.pinduoduo.effect.foundation.a;

import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class b implements com.xunmeng.effect_core_api.foundation.b {
    @Override // com.xunmeng.effect_core_api.foundation.b
    public int c() {
        return com.xunmeng.pinduoduo.apm.common.utils.c.l(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a());
    }

    @Override // com.xunmeng.effect_core_api.foundation.b
    public String a() {
        return Build.MODEL;
    }
}
