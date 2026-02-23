package com.xunmeng.pinduoduo.meepo.core.b;

import com.xunmeng.pinduoduo.meepo.core.base.Page;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.hybrid.b.a {
    private Page e;

    @Override // com.xunmeng.pinduoduo.hybrid.b.a
    public String a() {
        return this.e.o();
    }

    @Override // com.xunmeng.pinduoduo.hybrid.b.a
    public String b() {
        return this.e.C();
    }

    @Override // com.xunmeng.pinduoduo.hybrid.b.a
    public String c() {
        return this.e.D();
    }

    public c(Page page) {
        this.e = page;
    }

    @Override // com.xunmeng.pinduoduo.hybrid.b.a
    public String d() {
        return com.pushsdk.a.d;
    }
}
