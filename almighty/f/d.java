package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.almighty.report.AlmightyReporter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements com.xunmeng.almighty.report.a.b {
    private final AlmightyReporter e;

    @Override // com.xunmeng.almighty.report.a.b
    public void a(String str, String str2, String str3, String str4) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sd\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3, str4);
        HashMap hashMap = new HashMap(4);
        l.I(hashMap, "page_name", str3);
        l.I(hashMap, "page", str2);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30114).o(-1).p(str).l(str4).B(hashMap).F());
    }

    @Override // com.xunmeng.almighty.report.a.b
    public void d(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ss\u0005\u0007%s", "0", str);
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "page_name", str);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30114).o(-2).B(hashMap).F());
    }

    @Override // com.xunmeng.almighty.report.a.b
    public void b(String str, String str2) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "page", str2);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30114).o(630351).p(str).B(hashMap).F());
        this.e.reportCount(90486, 601);
    }

    @Override // com.xunmeng.almighty.report.a.b
    public void c(String str, String str2) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "page", str2);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30114).o(630352).p(str).B(hashMap).F());
        this.e.reportCount(90486, 602);
    }

    public d(AlmightyReporter almightyReporter) {
        this.e = almightyReporter;
    }
}
