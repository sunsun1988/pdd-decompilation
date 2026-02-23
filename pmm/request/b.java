package com.xunmeng.pinduoduo.pmm.request;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.util.j;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pmm.PMMReport;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.report.cmt.CmtReporter;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import okhttp3.aa;
import okhttp3.ag;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static b o;
    private boolean p;
    private int q;
    private ReportRequestConfig r;
    private String s;
    private final Set<QuickCall> t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static final b f19353a = new b();
    }

    public void g(String str) {
        this.q = 0;
        if (this.p) {
            this.p = false;
            Logger.logI("PddReport.ReportRequestManager", "recoverOriginHostState, opportunity:" + str, "0");
        }
    }

    private boolean A(com.xunmeng.pinduoduo.pmm.request.a aVar) {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig == null || reportRequestConfig.downgradeCodeList == null || !TextUtils.equals(aVar.h, D()) || !reportRequestConfig.downgradeCodeList.contains(Integer.valueOf(aVar.g))) {
            return false;
        }
        return true;
    }

    private boolean B(int i) {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && reportRequestConfig.ignoreCodeList != null) {
            return reportRequestConfig.ignoreCodeList.contains(Integer.valueOf(i));
        }
        return false;
    }

    private String D() {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && !TextUtils.isEmpty(reportRequestConfig.originHost)) {
            return reportRequestConfig.originHost;
        }
        return "apm-a.pinduoduo.com";
    }

    private String G() {
        if (this.s == null) {
            this.s = new String(com.xunmeng.pinduoduo.basekit.commonutil.a.b("YXBtLmh1dGFvamllLmNvbQ=="));
        }
        return this.s;
    }

    private int J() {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && reportRequestConfig.retryCount > 0) {
            return reportRequestConfig.retryCount;
        }
        return 2;
    }

    private int K() {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && reportRequestConfig.retryInterval > 0) {
            return reportRequestConfig.retryInterval;
        }
        return 5;
    }

    private int L() {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && reportRequestConfig.hostBanThreshold > 0) {
            return reportRequestConfig.hostBanThreshold;
        }
        return 5;
    }

    private int M() {
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && reportRequestConfig.hostRecoverInterval > 0) {
            return reportRequestConfig.hostRecoverInterval;
        }
        return 300;
    }

    public static b b() {
        if (o == null) {
            o = a.f19353a;
        }
        return o;
    }

    private String u(com.xunmeng.pinduoduo.pmm.request.a aVar) {
        int i = aVar.f19345a;
        if (i == 2) {
            aVar.h = H();
            return "http://" + H() + aVar.f;
        } else if (i == 0) {
            return aVar.f;
        } else {
            if (!aVar.f.startsWith("/")) {
                return C() + "://" + aVar.f;
            }
            String C = C();
            String D = D();
            if (aVar.c >= J() || A(aVar) || this.p || I()) {
                if (i == 3) {
                    D = F();
                } else {
                    D = E();
                }
                C = "http";
            }
            aVar.h = D;
            String str = aVar.f;
            if (str.contains("?")) {
                str = i.b(str, 0, str.indexOf("?"));
            }
            return C + "://" + D + str;
        }
    }

    private void v(final com.xunmeng.pinduoduo.pmm.request.a aVar) {
        int i = aVar.c;
        if (i >= J()) {
            x(aVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pP\u0005\u0007%s", "0", aVar.toString());
        } else if (B(aVar.g)) {
            x(aVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pQ\u0005\u0007%s", "0", aVar.toString());
        } else {
            aVar.c = i + 1;
            ThreadPool.getInstance().delayTask(ThreadBiz.BC, "ReportRequestManager#retryReportRequest", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.pmm.request.b.3
                @Override // java.lang.Runnable
                public void run() {
                    b.this.d(aVar);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return z.a(this);
                }
            }, K() * 1000);
        }
    }

    private void x(com.xunmeng.pinduoduo.pmm.request.a aVar) {
        z(aVar.b, aVar.f, 0, 200L);
    }

    private void y(com.xunmeng.pinduoduo.pmm.request.a aVar) {
        z(aVar.b, aVar.f, 1, 0L);
    }

    public void c(long j, String str, Object obj, String str2) {
        int i;
        if (obj == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074oF", "0");
            z(j, str, 0, 200L);
        } else if (str == null) {
            m();
            z(j, com.pushsdk.a.d, 0, 200L);
        } else {
            if (PMMReport.getInstance().isPMMReportUrl(str)) {
                i = 3;
            } else if (com.xunmeng.pinduoduo.cmt_zeus.a.b().i(str)) {
                i = 1;
            } else if (str.startsWith("http") && str.contains("cmt")) {
                i = 0;
            } else if (com.xunmeng.pinduoduo.cmt_zeus.a.b().j(str)) {
                i = 2;
            } else {
                n(str);
                z(j, str, 0, 200L);
                return;
            }
            d(new com.xunmeng.pinduoduo.pmm.request.a(i, obj, j, str, str2));
        }
    }

    public String i(String str) {
        if (str.contains("?")) {
            str = i.b(str, 0, str.indexOf("?"));
        }
        if (I()) {
            return "http://" + G() + str;
        }
        return C() + "://" + D() + str;
    }

    public void j(final String str, byte[] bArr, final String str2) {
        if (bArr == null) {
            return;
        }
        QuickCall L = QuickCall.n(i(str)).C(false).o("Content-Encoding", "gzip").u(ag.m(aa.b(TitanApiRequest.OCTET_STREAM), bArr)).L();
        if (k(L)) {
            return;
        }
        L.w(new QuickCall.b<String>() { // from class: com.xunmeng.pinduoduo.pmm.request.b.5
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074oD\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Log.getStackTraceString(iOException));
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<String> fVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074oC\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Integer.valueOf(fVar.b()));
            }
        });
    }

    public void l() {
        synchronized (b.class) {
            if (this.t.isEmpty()) {
                return;
            }
            for (QuickCall quickCall : this.t) {
                if (!PMMReport.getInstance().isAppOnBackground()) {
                    quickCall.x();
                }
            }
            this.t.clear();
        }
    }

    private b() {
        this.p = false;
        this.q = 0;
        this.t = new HashSet();
        a();
        Configuration.getInstance().registerListener("pmm.request_config", new d() { // from class: com.xunmeng.pinduoduo.pmm.request.b.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "pmm.request_config")) {
                    b.this.a();
                }
            }
        });
    }

    private String C() {
        if (I()) {
            return "http";
        }
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && !TextUtils.isEmpty(reportRequestConfig.reportScheme)) {
            return reportRequestConfig.reportScheme;
        }
        return "https";
    }

    private String E() {
        if (I()) {
            return G();
        }
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && !TextUtils.isEmpty(reportRequestConfig.cmtBackupHost)) {
            return reportRequestConfig.cmtBackupHost;
        }
        return "apm.pinduoduo.com";
    }

    private String F() {
        if (I()) {
            return G();
        }
        ReportRequestConfig reportRequestConfig = this.r;
        if (reportRequestConfig != null && !TextUtils.isEmpty(reportRequestConfig.pmmBackupHost)) {
            return reportRequestConfig.pmmBackupHost;
        }
        return "apm.pinduoduo.com";
    }

    private String H() {
        if (I()) {
            return new String(com.xunmeng.pinduoduo.basekit.commonutil.a.b("dGsuaHV0YW9qaWUuY29t"));
        }
        return "ac.pinduoduo.com";
    }

    private boolean I() {
        return PMMReport.getInstance().isHtjEnv();
    }

    private String N(com.xunmeng.pinduoduo.pmm.request.a aVar) {
        long j;
        int m;
        String O = O(O(O(com.pushsdk.a.d, "app", PMMReport.getInstance().getAppID()), "pid", PMMReport.getInstance().getPid()), "reqId", String.valueOf(aVar.b));
        if (aVar.d instanceof byte[]) {
            m = ((byte[]) aVar.d).length;
        } else if (aVar.d instanceof String) {
            m = l.m((String) aVar.d);
        } else {
            j = 0;
            String O2 = O(O, "length", String.valueOf(j));
            aVar.i = O2;
            return O2;
        }
        j = m;
        String O22 = O(O, "length", String.valueOf(j));
        aVar.i = O22;
        return O22;
    }

    private String O(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str2 + "=" + str3;
        }
        return str + "&" + str2 + "=" + str3;
    }

    private void w(com.xunmeng.pinduoduo.pmm.request.a aVar) {
        if (A(aVar)) {
            this.q++;
        }
        if (this.q >= L() && !this.p) {
            this.p = true;
            Logger.logI("PddReport.ReportRequestManager", "originHost is banned, originHostDowngradeCount:" + this.q, "0");
            ThreadPool.getInstance().delayTask(ThreadBiz.BC, "ReportRequestManager#recoverOriginHostState", new Runnable() { // from class: com.xunmeng.pinduoduo.pmm.request.b.4
                @Override // java.lang.Runnable
                public void run() {
                    b.this.g("delayTask");
                }
            }, (long) (M() * 1000));
        }
    }

    private void z(long j, String str, int i, long j2) {
        try {
            CmtReporter.cmtSendCallback(j, str, i, j2);
        } catch (UnsatisfiedLinkError e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074qi\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(j2), e.toString());
            try {
                CmtReporter.cmtSendCallback(j, str, i, j2);
            } catch (UnsatisfiedLinkError e2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074qj\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(j2), e2.toString());
            }
        }
    }

    public void a() {
        String configuration = Configuration.getInstance().getConfiguration("pmm.request_config", "{\n    \"origin_host\": \"apm-a.pinduoduo.com\",\n    \"report_scheme\": \"https\",\n    \"pmm_backup_host\": \"apm.pinduoduo.com\",\n    \"cmt_backup_host\": \"apm.pinduoduo.com\",\n    \"retry_count\": 2,\n    \"retry_interval\": 5,\n    \"host_ban_threshold\": 5,\n    \"host_recover_interval\": 300,\n    \"downgrade_code_list\": [\n        502,\n        503,\n        504\n    ],\n    \"ignore_code_list\": []\n}");
        Logger.logI("PddReport.ReportRequestManager", "parseReportRequestConfig, requestConfigStr:" + configuration, "0");
        this.r = (ReportRequestConfig) JSONFormatUtils.fromJson(configuration, ReportRequestConfig.class);
    }

    public void d(final com.xunmeng.pinduoduo.pmm.request.a aVar) {
        if (PMMReport.getInstance().isAppOnBackground() && !aVar.f.contains("background_allow")) {
            y(aVar);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074p2\u0005\u0007%s", "0", aVar);
            return;
        }
        HashMap hashMap = new HashMap();
        if (aVar.f.contains("background_allow") && aVar.e != null) {
            l.I(hashMap, "netlog_businessinfo", aVar.e);
        }
        QuickCall.a h = QuickCall.n(u(aVar)).C(false).A(Map.class, hashMap).h("ignoreWrapRisk", "true");
        if (aVar.d instanceof byte[]) {
            h.n("Content-Encoding", "gzip").u(ag.m(aa.b(TitanApiRequest.OCTET_STREAM), (byte[]) aVar.d));
        } else if (aVar.d instanceof String) {
            h.r((String) aVar.d);
        }
        if (aVar.f19345a == 3) {
            h.n("x-pmm-info", N(aVar));
        }
        if (AbTest.isTrue("ab_pmm_remove_header_6650", true)) {
            h.H(false);
        }
        final boolean isTrue = AbTest.isTrue("ab_pmm_async_handle_request_6620", false);
        if (isTrue) {
            h.E(false);
        }
        h.L().w(new QuickCall.b<String>() { // from class: com.xunmeng.pinduoduo.pmm.request.b.2
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(final IOException iOException) {
                if (isTrue) {
                    HandlerBuilder.shareHandler(ThreadBiz.BC).post("PMMReport#handleOnFailure", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.pmm.request.b.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.f(iOException, aVar);
                        }

                        @Override // com.xunmeng.pinduoduo.threadpool.an
                        public String getSubName() {
                            return ao.a(this);
                        }

                        @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                        public boolean isNoLog() {
                            return z.a(this);
                        }
                    });
                } else {
                    b.this.f(iOException, aVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(final f<String> fVar) {
                if (isTrue) {
                    HandlerBuilder.shareHandler(ThreadBiz.BC).post("PMMReport#handleOnResponse", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.pmm.request.b.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.e(fVar, aVar);
                        }

                        @Override // com.xunmeng.pinduoduo.threadpool.an
                        public String getSubName() {
                            return ao.a(this);
                        }

                        @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                        public boolean isNoLog() {
                            return z.a(this);
                        }
                    });
                } else {
                    b.this.e(fVar, aVar);
                }
            }
        });
    }

    public void e(f<String> fVar, com.xunmeng.pinduoduo.pmm.request.a aVar) {
        aVar.g = fVar.b();
        if (fVar.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pc\u0005\u0007%s", "0", aVar.toString());
            x(aVar);
            if (l.R(D(), aVar.h)) {
                g("originHostSuccess");
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074pd\u0005\u0007%s", "0", aVar.toString());
        v(aVar);
        w(aVar);
    }

    public void f(IOException iOException, com.xunmeng.pinduoduo.pmm.request.a aVar) {
        if (j.l(NewBaseApplication.getContext())) {
            aVar.g = com.xunmeng.pinduoduo.http.exception.a.a(iOException);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pD\u0005\u0007%s\u0005\u0007%s", "0", aVar.toString(), iOException.getMessage());
            v(aVar);
            w(aVar);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074pE\u0005\u0007%s\u0005\u0007%s", "0", aVar.toString(), iOException.getMessage());
        z(aVar.b, aVar.f, 2, 0L);
    }

    public boolean h(String str) {
        if (!str.contains(D()) && !str.contains(F()) && !str.contains(E())) {
            return false;
        }
        return true;
    }

    public boolean k(QuickCall quickCall) {
        if (PMMReport.getInstance().isAppOnBackground()) {
            synchronized (b.class) {
                if (this.t.size() < 50) {
                    this.t.add(quickCall);
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074qv", "0");
                }
            }
            return true;
        }
        return false;
    }

    public void m() {
        PMMReport.getInstance().internalErrorReport(-1, "url is null");
    }

    public void n(String str) {
        PMMReport pMMReport = PMMReport.getInstance();
        pMMReport.internalErrorReport(-2, "url is " + str);
    }
}
