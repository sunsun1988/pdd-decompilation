package com.xunmeng.pinduoduo.net_logger.a;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.dns.DnsConfigInfo;
import com.xunmeng.pinduoduo.net_base.hera.a.f;
import com.xunmeng.pinduoduo.net_logger.Entity.NetReqType;
import com.xunmeng.pinduoduo.net_logger.Entity.TrafficStatus;
import com.xunmeng.pinduoduo.net_logger.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.Map;
import okhttp3.af;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.http.c {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f18310a = new a();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.net_logger.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0750a implements com.xunmeng.pinduoduo.http.c {
        @Override // com.xunmeng.pinduoduo.http.c
        public void a(long j, af afVar, ah ahVar) {
            a.b().a(j, afVar, ahVar);
        }
    }

    private boolean e() {
        return AbTest.instance().isFlowControl("ab_enable_net_dispatcher_6469", true);
    }

    private boolean f() {
        return AbTest.instance().isFlowControl("ab_enable_httpdns_dispatcher_6469", true);
    }

    private boolean g() {
        return com.xunmeng.pinduoduo.net_logger.c.a.c().f18326a;
    }

    @Override // com.xunmeng.pinduoduo.http.c
    public void a(long j, af afVar, ah ahVar) {
        final String str;
        com.xunmeng.pinduoduo.net_logger.b.a c = com.xunmeng.pinduoduo.net_logger.b.b.b().c();
        if (c != null) {
            c.e(j, afVar, ahVar);
        }
        af n = ahVar.n();
        String str2 = com.pushsdk.a.d;
        if (n != null && ahVar.n().j() != null) {
            str = ahVar.n().j().toString();
        } else {
            str = com.pushsdk.a.d;
        }
        boolean e = e();
        if (!g() && e) {
            final String str3 = null;
            if (afVar != null) {
                try {
                    Map map = (Map) afVar.r(Map.class);
                    if (map != null) {
                        Object h = l.h(map, "netlog_businessinfo");
                        if (h instanceof String) {
                            str3 = (String) h;
                        }
                    }
                } catch (Exception e2) {
                    Logger.logE("NetLog.OkDp", e2.toString(), "0");
                }
            }
            Logger.logD("NetLog.OkDp", "back get business info " + str3 + "url: " + str, "0");
            boolean z = false;
            DnsConfigInfo h2 = com.xunmeng.pinduoduo.basekit.http.dns.a.d().h();
            if (h2 != null) {
                List<String> list = h2.hosts;
                if (!TextUtils.isEmpty(str)) {
                    str2 = f.b(str);
                }
                if (list != null && list.contains(str2)) {
                    Logger.logI("NetLog.OkDp", "belong to HTTPDNS, skip record: " + str, "0");
                    z = true;
                }
            }
            if (!f() || !z) {
                final int f = e.a().f();
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptOkDispatcher#recordTotalInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.OKHTTP_REQ, str, f);
                            com.xunmeng.pinduoduo.net_logger.f.c().i(str, str3);
                        } catch (Exception e3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074bo\u0005\u0007%s", "0", e3.toString());
                        }
                    }
                });
            }
        }
    }

    public void c(final String str, final boolean z) {
        boolean f = f();
        boolean g = g();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074b3\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(f), Boolean.valueOf(g));
        if (!g && f) {
            final int f2 = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptOkDispatcher#recordHttpDnsInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.JAVA_HTTPDNS_REQ, str, f2);
                        com.xunmeng.pinduoduo.net_logger.f.c().k(str, z);
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074b0\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    public void d(final String str, final String str2, final long j, final TrafficStatus trafficStatus) {
        if (!g()) {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptOkDispatcher#recordTotalTrafficInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (com.xunmeng.pinduoduo.net_logger.d.d().f18331a) {
                            com.xunmeng.pinduoduo.net_logger.f.c().j(str, str2, j, trafficStatus);
                        }
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bk\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    private a() {
    }

    public static a b() {
        return b.f18310a;
    }
}
