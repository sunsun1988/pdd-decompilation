package com.xunmeng.pinduoduo.effect.foundation.a;

import android.app.Application;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends a {
    @Override // com.xunmeng.pinduoduo.effect.foundation.a.a, com.xunmeng.effect_core_api.foundation.a
    public Application a() {
        return NewBaseApplication.c();
    }

    @Override // com.xunmeng.pinduoduo.effect.foundation.a.a, com.xunmeng.effect_core_api.foundation.a
    public boolean f() {
        return NewAppConfig.debuggable();
    }
}
