package com.xunmeng.pinduoduo.common.upload.task;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.entity.g;
import com.xunmeng.pinduoduo.common.upload.entity.k;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f13847a = new c();
    }

    public void c(final com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.common.upload.task.c.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073d2\u0005\u0007%s", "0", Thread.currentThread().getName());
                if (dVar.am()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073d3\u0005\u0007%s", "0", dVar.toString());
                    return;
                }
                c.this.b(dVar);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073dn\u0005\u0007%s", "0", Thread.currentThread().getName());
            }
        };
        dVar.G = runnable;
        com.xunmeng.pinduoduo.common.upload.a.b.a().c("UploadFileServiceImpl#asyncUpload", runnable);
    }

    public boolean d(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        if (aVar == null) {
            return false;
        }
        k p = k.a.h().i(18).j("Task Is Canceled").p();
        if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.d) {
            d.D().r(p, aVar, null);
        } else if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) {
            e.D().r(p, aVar, null);
        }
        Logger.logI("Galerie.Upload.UploadFileServiceImpl", "cancel task, req:" + aVar.toString(), "0");
        aVar.ak();
        return true;
    }

    public boolean e(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        if (aVar == null) {
            return false;
        }
        k p = k.a.h().i(18).j("Task Is Canceled").p();
        if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.d) {
            d.D().r(p, aVar, null);
        } else if (aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) {
            e.D().r(p, aVar, null);
        }
        aVar.ak();
        Logger.logI("Galerie.Upload.UploadFileServiceImpl", "cancel task, req:" + aVar.toString(), "0");
        return true;
    }

    public void g(final com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.common.upload.task.c.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cY\u0005\u0007%s", "0", Thread.currentThread().getName());
                if (eVar.am()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073d3\u0005\u0007%s", "0", eVar.toString());
                    return;
                }
                c.this.f(eVar);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ds\u0005\u0007%s", "0", Thread.currentThread().getName());
            }
        };
        eVar.G = runnable;
        com.xunmeng.pinduoduo.common.upload.a.b.a().c("UploadFileServiceImpl#asyncImageUpload", runnable);
    }

    public void h(final com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.common.upload.task.c.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cX\u0005\u0007%s", "0", Thread.currentThread().getName());
                if (dVar.am()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073d3\u0005\u0007%s", "0", dVar.toString());
                    return;
                }
                dVar.cb(true);
                com.xunmeng.pinduoduo.common.upload.b.b applicationHostStrategy = GalerieService.getInstance().getGalerieInnerImpl().getApplicationHostStrategy();
                if (applicationHostStrategy != null) {
                    com.xunmeng.pinduoduo.common.upload.entity.g f = g.a.c().e(applicationHostStrategy.d()).d(applicationHostStrategy.b()).f();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073d4\u0005\u0007%s", "0", f.toString());
                    dVar.bG(f);
                    if (GalerieService.getInstance().getGalerieInnerImpl().isForceIpv6Domain()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dm", "0");
                        dVar.bq(true);
                    }
                    g.D().E(dVar);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073e1\u0005\u0007%s", "0", Thread.currentThread().getName());
                    return;
                }
                k p = k.a.h().i(29).j("Host Strategy Empty").p();
                com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, p);
                g.D().r(p, dVar, null);
            }
        };
        dVar.G = runnable;
        com.xunmeng.pinduoduo.common.upload.a.b.a().c("UploadFileServiceImpl#asyncVideoUpload", runnable);
    }

    public void i(final com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.common.upload.task.c.4
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073dv\u0005\u0007%s", "0", Thread.currentThread().getName());
                if (dVar.am()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073d3\u0005\u0007%s", "0", dVar.toString());
                    return;
                }
                com.xunmeng.pinduoduo.common.upload.b.b applicationHostStrategy = GalerieService.getInstance().getGalerieInnerImpl().getApplicationHostStrategy();
                if (applicationHostStrategy != null) {
                    com.xunmeng.pinduoduo.common.upload.entity.g f = g.a.c().e(applicationHostStrategy.d()).d(applicationHostStrategy.b()).f();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073d4\u0005\u0007%s", "0", f.toString());
                    dVar.bG(f);
                    if (GalerieService.getInstance().getGalerieInnerImpl().isForceIpv6Domain()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dm", "0");
                        dVar.bq(true);
                    }
                    f.D().E(dVar);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073f5\u0005\u0007%s", "0", Thread.currentThread().getName());
                    return;
                }
                k p = k.a.h().i(29).j("Host Strategy Empty").p();
                com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, p);
                f.D().r(p, dVar, null);
            }
        };
        dVar.G = runnable;
        com.xunmeng.pinduoduo.common.upload.a.b.a().c("UploadFileServiceImpl#asyncVideoFlowUpload", runnable);
    }

    private c() {
        com.xunmeng.pinduoduo.common.upload.a.a.o();
    }

    public String b(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        com.xunmeng.pinduoduo.common.upload.b.b applicationHostStrategy = GalerieService.getInstance().getGalerieInnerImpl().getApplicationHostStrategy();
        if (applicationHostStrategy != null) {
            com.xunmeng.pinduoduo.common.upload.entity.g f = g.a.c().e(applicationHostStrategy.d()).d(applicationHostStrategy.b()).f();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073d4\u0005\u0007%s", "0", f.toString());
            dVar.bG(f);
            if (GalerieService.getInstance().getGalerieInnerImpl().isForceIpv6Domain()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073dm", "0");
                dVar.bq(true);
            }
            return d.D().E(dVar);
        }
        k p = k.a.h().i(29).j("Host Strategy Empty").p();
        com.xunmeng.pinduoduo.common.upload.c.c.c(dVar, p);
        d.D().r(p, dVar, null);
        return null;
    }

    public com.xunmeng.pinduoduo.common.upload.entity.c f(com.xunmeng.pinduoduo.common.upload.entity.e eVar) {
        com.xunmeng.pinduoduo.common.upload.b.b applicationHostStrategy = GalerieService.getInstance().getGalerieInnerImpl().getApplicationHostStrategy();
        if (applicationHostStrategy != null) {
            com.xunmeng.pinduoduo.common.upload.entity.g f = g.a.c().e(applicationHostStrategy.d()).d(applicationHostStrategy.b()).f();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073d4\u0005\u0007%s", "0", f.toString());
            eVar.bG(f);
            if (GalerieService.getInstance().getGalerieInnerImpl().isForceIpv6Domain()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073dm", "0");
                eVar.bq(true);
            }
            return e.D().E(eVar);
        }
        k p = k.a.h().i(29).j("Host Strategy Empty").p();
        com.xunmeng.pinduoduo.common.upload.c.c.c(eVar, p);
        e.D().r(p, eVar, null);
        return null;
    }

    public static c a() {
        return a.f13847a;
    }
}
