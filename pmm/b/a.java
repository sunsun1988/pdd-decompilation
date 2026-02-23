package com.xunmeng.pinduoduo.pmm.b;

import android.app.PddActivityThread;
import android.util.Log;
import android.util.Pair;
import com.aimi.android.common.util.j;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.pmm.PMMReport;
import com.xunmeng.pinduoduo.pmm.a.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.report.cmt.CmtReporter;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.sensitive_api.storage.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements a.InterfaceC0782a {
    private static volatile a k;
    private c m;
    public boolean b = false;
    private boolean l = true;
    public boolean c = false;
    private final com.xunmeng.basiccomponent.connectivity.a n = new com.xunmeng.basiccomponent.connectivity.a() { // from class: com.xunmeng.pinduoduo.pmm.b.a.1
        @Override // com.xunmeng.basiccomponent.connectivity.a
        public void onNetworkChanged() {
            a.this.g();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pmm.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0783a {

        /* renamed from: a  reason: collision with root package name */
        static final a f19342a = new a();
    }

    public static a d() {
        if (k == null) {
            k = C0783a.f19342a;
        }
        return k;
    }

    private void o() {
        if (this.b) {
            return;
        }
        synchronized (a.class) {
            if (this.b) {
                return;
            }
            com.xunmeng.pinduoduo.pmm.a.a.a().b(this);
            boolean b = b.a().b();
            this.l = b;
            if (!b) {
                return;
            }
            if (this.m == null) {
                this.m = PMMReport.getInstance().getSoLoader();
            }
            if (!this.m.b("cmtreport")) {
                return;
            }
            if (AbTest.instance().isFlowControl("ab_pmm_crc_6240", true)) {
                CmtReporter.setAb(true);
            }
            CmtReporter.c(new com.xunmeng.pinduoduo.report.cmt.a() { // from class: com.xunmeng.pinduoduo.pmm.b.a.2
                @Override // com.xunmeng.pinduoduo.report.cmt.a
                public void b(String str, ByteBuffer[] byteBufferArr, int i, long j, String str2) {
                    AnonymousClass2 anonymousClass2;
                    Object obj;
                    byte[] bArr;
                    String str3;
                    String str4;
                    Pair<Object, String> makeReportData;
                    byte[] bArr2 = null;
                    try {
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass2 = this;
                        obj = null;
                    }
                    if (!com.xunmeng.pinduoduo.cmt_zeus.a.b().i(str) && !com.xunmeng.pinduoduo.cmt_zeus.a.b().j(str)) {
                        if (PMMReport.getInstance().isPMMReportUrl(str) && (makeReportData = PMMReport.getInstance().makeReportData(str, byteBufferArr, i, j, str2)) != null) {
                            obj = makeReportData.first;
                            try {
                                str4 = (String) makeReportData.second;
                                bArr2 = obj;
                            } catch (Throwable th2) {
                                th = th2;
                                anonymousClass2 = this;
                                a.this.h("makeReportData", th);
                                bArr = obj;
                                str3 = null;
                                com.xunmeng.pinduoduo.pmm.request.b.b().c(j, str, bArr, str3);
                            }
                        } else {
                            str4 = null;
                        }
                        str3 = str4;
                        bArr = bArr2;
                        com.xunmeng.pinduoduo.pmm.request.b.b().c(j, str, bArr, str3);
                    }
                    bArr2 = com.xunmeng.pinduoduo.cmt_zeus.a.b().h(str, byteBufferArr, j, str2);
                    str4 = null;
                    str3 = str4;
                    bArr = bArr2;
                    com.xunmeng.pinduoduo.pmm.request.b.b().c(j, str, bArr, str3);
                }
            });
            String valueOf = String.valueOf(PMMReport.getInstance().getVersionCode());
            if (!ac.d(valueOf)) {
                p(valueOf);
            }
            if (PMMReport.getInstance().isAppOnBackground()) {
                CmtReporter.cmtFreeze();
                this.c = true;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074oK", "0");
            }
            g();
            try {
                File a2 = l.a(NewBaseApplication.getContext(), SceneType.CMT);
                if (a2 == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074oW", "0");
                    return;
                }
                if (!com.xunmeng.pinduoduo.aop_defensor.l.G(a2)) {
                    com.xunmeng.pinduoduo.app_storage.monitor.a.a(a2, "com.xunmeng.pinduoduo.pmm.init.PddReportManager#a");
                }
                File file = new File(a2.getAbsolutePath() + "/" + r() + "/");
                if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                    com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.pmm.init.PddReportManager#a");
                }
                String absolutePath = file.getAbsolutePath();
                double a3 = com.xunmeng.pinduoduo.pmm.utils.a.a(file);
                Double.isNaN(a3);
                float f = (float) ((a3 / 1024.0d) / 1024.0d);
                int o = com.xunmeng.pinduoduo.pmm.a.a.a().o();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pj\u0005\u0007%s\u0005\u0007%d", "0", new DecimalFormat("##0.00").format(f), Integer.valueOf(o));
                if (f > o) {
                    CmtReporter.setStorageExpires(true, com.xunmeng.pinduoduo.pmm.a.a.a().p(), com.xunmeng.pinduoduo.pmm.a.a.a().q());
                }
                q(absolutePath);
                j.w(this.n);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pk\u0005\u0007%s", "0", absolutePath);
                this.b = true;
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074oX\u0005\u0007%s", "0", e.toString());
            }
        }
    }

    public boolean e() {
        if (this.b) {
            return true;
        }
        if (!this.l) {
            return false;
        }
        try {
            o();
        } catch (UnsatisfiedLinkError e) {
            Logger.logE("PddReport.PddReportManager", "init throw:" + e, "0");
        }
        return this.b;
    }

    public void g() {
        int f;
        int g;
        int m;
        if (!this.c && !PMMReport.getInstance().isAppOnBackground()) {
            f = com.xunmeng.pinduoduo.pmm.a.a.a().d();
            g = com.xunmeng.pinduoduo.pmm.a.a.a().e();
        } else {
            f = com.xunmeng.pinduoduo.pmm.a.a.a().f();
            g = com.xunmeng.pinduoduo.pmm.a.a.a().g();
        }
        int h = com.xunmeng.pinduoduo.pmm.a.a.a().h();
        Pair<Boolean, Integer> u = com.xunmeng.pinduoduo.pmm.a.a.a().u();
        if (p.g((Boolean) u.first)) {
            h = p.b((Integer) u.second);
            Logger.logI("PddReport.PddReportManager", "hitPeakPeriod, initDelay: " + h, "0");
        }
        if (j.j(NewBaseApplication.getContext())) {
            m = com.xunmeng.pinduoduo.pmm.a.a.a().l();
        } else {
            m = com.xunmeng.pinduoduo.pmm.a.a.a().m();
        }
        try {
            CmtReporter.setReportStrategy(f, g, h, m);
        } catch (UnsatisfiedLinkError e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074px\u0005\u0007%s", "0", e.toString());
            try {
                CmtReporter.setReportStrategy(f, g, h, m);
            } catch (UnsatisfiedLinkError e2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074py\u0005\u0007%s", "0", e2.toString());
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074pX\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%b", "0", Integer.valueOf(f), Integer.valueOf(g), Integer.valueOf(h), Integer.valueOf(m), Boolean.valueOf(this.c));
    }

    public void i() {
        if (!this.b) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BC, "PddReportManager#cmtFreezeInternal", new Runnable() { // from class: com.xunmeng.pinduoduo.pmm.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    CmtReporter.cmtFreeze();
                    Logger.logI("PddReport.PddReportManager", "CmtReporter.cmtFreeze() cost time(ms)(ms) : " + (System.currentTimeMillis() - currentTimeMillis), "0");
                } catch (UnsatisfiedLinkError e) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074oJ\u0005\u0007%s", "0", Log.getStackTraceString(e));
                    try {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        CmtReporter.cmtFreeze();
                        Logger.logI("PddReport.PddReportManager", "second CmtReporter.cmtFreeze() cost time(ms)(ms) : " + (System.currentTimeMillis() - currentTimeMillis2), "0");
                    } catch (UnsatisfiedLinkError unused) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074oY\u0005\u0007%s", "0", Log.getStackTraceString(e));
                    }
                }
                a.this.c = true;
                a.this.g();
            }
        });
    }

    private void p(String str) {
        try {
            CmtReporter.setClientVersion(str);
        } catch (UnsatisfiedLinkError e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074pY\u0005\u0007%s", "0", e.toString());
            try {
                CmtReporter.setClientVersion(str);
            } catch (UnsatisfiedLinkError e2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074qb\u0005\u0007%s", "0", e2.toString());
            }
        }
    }

    private void q(String str) {
        try {
            CmtReporter.init(str);
        } catch (UnsatisfiedLinkError e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074qc\u0005\u0007%s", "0", e.toString());
            try {
                CmtReporter.init(str);
            } catch (UnsatisfiedLinkError e2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074qF\u0005\u0007%s", "0", e2.toString());
            }
        }
    }

    private static String r() {
        return PddActivityThread.currentProcessName();
    }

    public void h(String str, Throwable th) {
        com.xunmeng.core.track.api.b d = ITracker.error().e(30200).d(-3);
        d.f(str + " has occur exception, exception : " + th).l();
    }

    public void j() {
        ThreadPool.getInstance().ioTask(ThreadBiz.BC, "PddReportManager#cmtUnFreezeInternal", new Runnable() { // from class: com.xunmeng.pinduoduo.pmm.b.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.b) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        CmtReporter.cmtUnFreeze(p.g((Boolean) com.xunmeng.pinduoduo.pmm.a.a.a().u().first));
                        Logger.logI("PddReport.PddReportManager", "CmtReporter.cmtUnFreeze() cost time(ms): " + (System.currentTimeMillis() - currentTimeMillis), "0");
                    } catch (UnsatisfiedLinkError e) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074oH\u0005\u0007%s", "0", Log.getStackTraceString(e));
                        try {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            CmtReporter.cmtUnFreeze(p.g((Boolean) com.xunmeng.pinduoduo.pmm.a.a.a().u().first));
                            Logger.logI("PddReport.PddReportManager", "second CmtReporter.cmtUnFreeze() cost time(ms)(ms) : " + (System.currentTimeMillis() - currentTimeMillis2), "0");
                        } catch (UnsatisfiedLinkError unused) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074p0\u0005\u0007%s", "0", Log.getStackTraceString(e));
                        }
                    }
                    a.this.c = false;
                    a.this.g();
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.pmm.a.a.InterfaceC0782a
    public void a() {
        g();
    }

    public boolean f() {
        return this.b;
    }
}
