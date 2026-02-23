package com.xunmeng.pinduoduo.apm.init;

import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b extends com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i {
    @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
    public void a(boolean z) {
        super.a(z);
        PapmThreadPool.b().h().post("#Papm#onStartupComplete", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.b.1
            @Override // java.lang.Runnable
            public void run() {
                PddPapmHelper.A();
                PddPapmHelper.u();
                PddPapmHelper.F();
                PddPapmHelper.B();
                PddPapmHelper.C();
                PddPapmHelper.D();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
    public void b(boolean z) {
        super.b(z);
        PddPapmHelper.G();
    }

    @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
    public void c(boolean z) {
        super.c(z);
    }
}
