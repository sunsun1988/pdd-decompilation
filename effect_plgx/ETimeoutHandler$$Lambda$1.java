package com.xunmeng.pinduoduo.effect_plgx;

import com.xunmeng.pinduoduo.effect.e_component.g.a;
import com.xunmeng.pinduoduo.effect_plgx.ETimeoutHandler;

/* loaded from: classes4.dex */
public final /* synthetic */ class ETimeoutHandler$$Lambda$1 implements ETimeoutHandler.Timeout {
    private final a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ETimeoutHandler.Timeout a(a aVar) {
        return new ETimeoutHandler$$Lambda$1(aVar);
    }

    @Override // com.xunmeng.pinduoduo.effect_plgx.ETimeoutHandler.Timeout
    public boolean stop() {
        return this.b.a();
    }

    private ETimeoutHandler$$Lambda$1(a aVar) {
        this.b = aVar;
    }
}
