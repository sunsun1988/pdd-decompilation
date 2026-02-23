package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.pinduoduo.apm.common.FinalizeWatcher;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k implements com.xunmeng.effect_core_api.foundation.n {
    @Override // com.xunmeng.effect_core_api.foundation.n
    public void a(Object obj, final Runnable runnable) {
        FinalizeWatcher.d(obj, new FinalizeWatcher.a() { // from class: com.xunmeng.pinduoduo.effect.foundation.a.k.1
            @Override // com.xunmeng.pinduoduo.apm.common.FinalizeWatcher.a
            public void a() {
                runnable.run();
            }
        });
    }
}
