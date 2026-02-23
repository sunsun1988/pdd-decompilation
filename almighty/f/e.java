package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.almighty.report.AlmightyReporter;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements com.xunmeng.almighty.report.a.c {

    /* renamed from: a  reason: collision with root package name */
    private final AlmightyReporter f6335a;

    @Override // com.xunmeng.almighty.report.a.c
    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SA", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SB", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SC", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SD", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SE", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SF", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SG", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void l() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SH", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void o() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SI", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void p() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071SJ", "0");
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void q(String str, int i, int i2) {
        this.f6335a.reportKV(10208, new g().b(21).c("PluginId", str).c("Count", Integer.valueOf(i)).c("Reason", Integer.valueOf(i2)).d());
    }

    @Override // com.xunmeng.almighty.report.a.c
    public void r(String str, int i) {
        this.f6335a.reportKV(10208, new g().b(22).c("PluginId", str).c("Count", Integer.valueOf(i)).d());
    }

    public e(AlmightyReporter almightyReporter) {
        this.f6335a = almightyReporter;
    }

    @Override // com.xunmeng.almighty.report.a.c
    @Deprecated
    public void m() {
    }

    @Override // com.xunmeng.almighty.report.a.c
    @Deprecated
    public void n() {
    }
}
