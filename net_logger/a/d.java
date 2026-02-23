package com.xunmeng.pinduoduo.net_logger.a;

import com.xunmeng.basiccomponent.titan.util.b;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.net_logger.Entity.NetReqType;
import com.xunmeng.pinduoduo.net_logger.e;
import com.xunmeng.pinduoduo.net_logger.f;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements b.a {
    public d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bc\u0005\u0007%b\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(AbTest.instance().isFlowControl("ab_enable_net_dispatcher_6469", true)), Boolean.valueOf(AbTest.instance().isFlowControl("ab_test_enable_ok_net_helper_6469", true)), Boolean.valueOf(AbTest.instance().isFlowControl("ab_test_enable_titan_net_helper_6469", true)));
    }

    private boolean a() {
        return AbTest.instance().isFlowControl("ab_enable_net_dispatcher_6469", true);
    }

    private boolean j() {
        return AbTest.instance().isFlowControl("ab_enable_httpdns_dispatcher_6469", true);
    }

    private boolean k() {
        return com.xunmeng.pinduoduo.net_logger.c.a.c().f18326a;
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void b(final String str, final long j, final long j2, long j3) {
        com.xunmeng.pinduoduo.net_logger.b.a c = com.xunmeng.pinduoduo.net_logger.b.b.b().c();
        if (c != null) {
            c.d(str, j, j2, j3);
        }
        if (!k() && a()) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordTitanInnerInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_INNER_REQ, str, f);
                        f.c().o(str, j, j2);
                        if (com.xunmeng.pinduoduo.net_logger.d.d().f18331a) {
                            f.c().p(str, j, j2);
                        }
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bb\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void c(final String str, final long j, final long j2, long j3, String str2) {
        com.xunmeng.pinduoduo.net_logger.b.a c = com.xunmeng.pinduoduo.net_logger.b.b.b().c();
        if (c != null) {
            c.c(str, j, j2, j3, str2);
        }
        if (!k() && a()) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordTitanApiInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_API_REQ, str, f);
                        f.c().q(str, j, j2);
                        if (com.xunmeng.pinduoduo.net_logger.d.d().f18331a) {
                            f.c().r(str, j, j2);
                        }
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bE\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void d(final String str, final long j, final long j2, long j3) {
        com.xunmeng.pinduoduo.net_logger.b.a c = com.xunmeng.pinduoduo.net_logger.b.b.b().c();
        if (c != null) {
            c.b(str, j, j2, j3);
        }
        boolean a2 = a();
        boolean k = k();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074bD\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(a2), Boolean.valueOf(k));
        if (!k && a2) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordGslbNetInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_GSLB_REQ, str, f);
                        f.c().m(str);
                        if (com.xunmeng.pinduoduo.net_logger.d.d().b) {
                            f.c().n(str, j, j2);
                        }
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bC\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void e(long j, long j2, String str) {
        com.xunmeng.pinduoduo.net_logger.b.a c = com.xunmeng.pinduoduo.net_logger.b.b.b().c();
        if (c != null) {
            c.a(j, j2, str);
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void f() {
        if (!k() && a()) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordTitanConnect", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_CONNECT_REQ, "TitanConnect", f);
                        f.c().s();
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bA\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void g(final long j) {
        if (!k() && a()) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordTitanPing", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_PING_REQ, "TitanPing", f);
                        f.c().t();
                        if (com.xunmeng.pinduoduo.net_logger.d.d().b) {
                            f.c().u(j);
                        }
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074by\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void h(final String str, final long j) {
        if (!k() && a()) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordTitanPush", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_PUSH_REQ, str, f);
                        f.c().v(str);
                        if (com.xunmeng.pinduoduo.net_logger.d.d().b) {
                            f.c().w(str, j);
                        }
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bx\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.basiccomponent.titan.util.b.a
    public void i(final String str) {
        boolean j = j();
        boolean k = k();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074bH\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(j), Boolean.valueOf(k));
        if (!k && j) {
            final int f = e.a().f();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("NetInterceptTitanDispatcher#recordTitanHttpDnsInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.net_logger.a.d.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.xunmeng.pinduoduo.net_logger.c.c.a(NetReqType.TITAN_HTTPDNS_REQ, str, f);
                        f.c().l(str);
                    } catch (Exception e) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bB\u0005\u0007%s", "0", e.toString());
                    }
                }
            });
        }
    }
}
