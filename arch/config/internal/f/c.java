package com.xunmeng.pinduoduo.arch.config.internal.f;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c extends a {
    private final com.xunmeng.pinduoduo.arch.foundation.a r;

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c
    public void a(String str) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072nZ\u0005\u0007%s\u0005\u0007%s", "0", this.r.h(), str);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c
    public void b(String str, boolean z) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072o0\u0005\u0007%s\u0005\u0007%s", "0", this.r.h(), str);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.f.a
    public void o() {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072o1\u0005\u0007%s", "0", this.r.h());
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.f.a
    public void p(List<String> list, Long l, String str) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072o6\u0005\u0007%s", "0", this.r.h());
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.f.a
    public void q(String str) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072oA\u0005\u0007%s", "0", this.r.h());
    }

    public c(h_0 h_0Var) {
        super(h_0Var);
        this.r = com.xunmeng.pinduoduo.arch.foundation.c.c().e();
    }
}
