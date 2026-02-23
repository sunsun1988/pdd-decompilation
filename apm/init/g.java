package com.xunmeng.pinduoduo.apm.init;

import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements com.xunmeng.pinduoduo.apm.b.g {
    @Override // com.xunmeng.pinduoduo.apm.b.g
    public void a() {
        com.xunmeng.pinduoduo.apm.process_record.a.a().c();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.g
    public void b(ExceptionBean exceptionBean, boolean z) {
        com.xunmeng.pinduoduo.apm.process_record.a.a().d(exceptionBean, z);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.g
    public void c() {
        com.xunmeng.pinduoduo.apm.process_record.a.a().e();
    }

    @Override // com.xunmeng.pinduoduo.apm.b.g
    public void d(com.xunmeng.pinduoduo.apm.anr.b bVar, boolean z) {
        com.xunmeng.pinduoduo.apm.process_record.a.a().f(bVar, z);
    }
}
