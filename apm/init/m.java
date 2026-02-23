package com.xunmeng.pinduoduo.apm.init;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m implements com.xunmeng.pinduoduo.apm.b.a {
    @Override // com.xunmeng.pinduoduo.apm.common.b.c
    public Map b() {
        return com.xunmeng.pinduoduo.apm.common.b.d.a(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.a
    public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
        PapmThreadPool.b().h().postDelayed("Papm#AnrNotKillCheckTask", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.m.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ErrorReportParams.a aVar2 = new ErrorReportParams.a();
                    aVar2.q(100487);
                    aVar2.o(89002);
                    aVar2.p("user not kill process after anr");
                    ITracker.PMMReport().errorReport(aVar2.F());
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.PddPapmAnrCallback", "AnrNotKillCheckTask error!", e);
                }
            }
        }, 20000L);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.c
    public Map d(Throwable th) {
        return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.a
    public void e() {
        com.xunmeng.pinduoduo.apm.b.b.b(this);
    }
}
