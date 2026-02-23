package com.xunmeng.pinduoduo.net_adapter.hera.report;

import android.os.SystemClock;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Protocol;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.f;
import okhttp3.j;
import okhttp3.r;
import okhttp3.u;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends r {
    private static com.xunmeng.pinduoduo.net_base.hera.model.b x(f fVar) {
        if (fVar != null && fVar.request() != null) {
            return (com.xunmeng.pinduoduo.net_base.hera.model.b) fVar.request().r(com.xunmeng.pinduoduo.net_base.hera.model.b.class);
        }
        return null;
    }

    @Override // okhttp3.r
    public void b(f fVar) {
        String httpUrl;
        super.b(fVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            if (x.F) {
                x.H = SystemClock.elapsedRealtime();
            } else {
                x.f18288a = SystemClock.elapsedRealtime();
            }
            if (fVar != null && fVar.request() != null && (httpUrl = fVar.request().j().toString()) != null) {
                x.B = com.xunmeng.pinduoduo.net_base.hera.a.f.c(httpUrl);
                x.C = com.xunmeng.pinduoduo.net_base.hera.a.f.b(httpUrl);
                x.D = com.xunmeng.pinduoduo.net_base.hera.a.f.a(httpUrl);
            }
        }
    }

    @Override // okhttp3.r
    public void c(f fVar, String str) {
        super.c(fVar, str);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.A = true;
            x.c = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void d(f fVar, String str, List<InetAddress> list) {
        super.d(fVar, str, list);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.A = true;
            x.b = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void e(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.e(fVar, inetSocketAddress, proxy);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.o = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void f(f fVar) {
        super.f(fVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.m = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void g(f fVar, u uVar) {
        super.g(fVar, uVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.l = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void h(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        super.h(fVar, inetSocketAddress, proxy, protocol);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.n = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void i(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        super.i(fVar, inetSocketAddress, proxy, protocol, iOException);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.p = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void l(f fVar) {
        super.l(fVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.g = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void m(f fVar, af afVar) {
        super.m(fVar, afVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.f = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void n(f fVar) {
        super.n(fVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.e = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void o(f fVar, long j) {
        super.o(fVar, j);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.d = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void p(f fVar, IOException iOException) {
        super.p(fVar, iOException);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.q = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void q(f fVar) {
        super.q(fVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.k = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void r(f fVar, ah ahVar) {
        super.r(fVar, ahVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.j = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void s(f fVar) {
        super.s(fVar);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.i = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void t(f fVar, long j) {
        super.t(fVar, j);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.h = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void u(f fVar, IOException iOException) {
        super.u(fVar, iOException);
        com.xunmeng.pinduoduo.net_base.hera.model.b x = x(fVar);
        if (x != null) {
            x.r = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void v(f fVar) {
        super.v(fVar);
    }

    @Override // okhttp3.r
    public void j(f fVar, j jVar) {
        super.j(fVar, jVar);
    }

    @Override // okhttp3.r
    public void k(f fVar, j jVar) {
        super.k(fVar, jVar);
    }

    @Override // okhttp3.r
    public void w(f fVar, IOException iOException) {
        super.w(fVar, iOException);
    }
}
