package com.xunmeng.pinduoduo.almighty.d;

import com.xunmeng.almighty.report.AlmightyReporter;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n implements com.xunmeng.almighty.report.a {
    private com.xunmeng.almighty.report.a.c e;
    private com.xunmeng.almighty.report.a.b f;
    private com.xunmeng.almighty.report.a.d g;
    private com.xunmeng.almighty.report.a.a h;

    public n(AlmightyReporter almightyReporter) {
        this.e = new com.xunmeng.pinduoduo.almighty.f.e(almightyReporter);
        this.f = new com.xunmeng.pinduoduo.almighty.f.d(almightyReporter);
        this.g = new com.xunmeng.pinduoduo.almighty.f.f(almightyReporter);
        this.h = new com.xunmeng.pinduoduo.almighty.f.c(almightyReporter);
    }

    @Override // com.xunmeng.almighty.report.a
    public com.xunmeng.almighty.report.a.c a() {
        return this.e;
    }

    @Override // com.xunmeng.almighty.report.a
    public com.xunmeng.almighty.report.a.b b() {
        return this.f;
    }

    @Override // com.xunmeng.almighty.report.a
    public com.xunmeng.almighty.report.a.d c() {
        return this.g;
    }

    @Override // com.xunmeng.almighty.report.a
    public com.xunmeng.almighty.report.a.a d() {
        return this.h;
    }
}
