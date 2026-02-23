package com.xunmeng.pinduoduo.effect.codec.api;

import com.xunmeng.pinduoduo.effect.codec.api.External;
import com.xunmeng.pinduoduo.effect.e_component.g.a;

/* loaded from: classes4.dex */
public final /* synthetic */ class External$$Lambda$0 implements External.Timeout {
    private final a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static External.Timeout a(a aVar) {
        return new External$$Lambda$0(aVar);
    }

    @Override // com.xunmeng.pinduoduo.effect.codec.api.External.Timeout
    public boolean stop() {
        return this.b.a();
    }

    private External$$Lambda$0(a aVar) {
        this.b = aVar;
    }
}
