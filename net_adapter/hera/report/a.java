package com.xunmeng.pinduoduo.net_adapter.hera.report;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.http.PddInetSocketAddress;
import com.xunmeng.pinduoduo.net_base.hera.model.d;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Protocol;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.f;
import okhttp3.r;
import okhttp3.u;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends r {
    @Override // okhttp3.r
    public void c(f fVar, String str) {
        super.c(fVar, str);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.f = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void d(f fVar, String str, List<InetAddress> list) {
        super.d(fVar, str, list);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.g = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void e(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.e(fVar, inetSocketAddress, proxy);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.r = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void f(f fVar) {
        super.f(fVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.h = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void g(f fVar, u uVar) {
        super.g(fVar, uVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.i = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void h(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        boolean z;
        String str;
        InetAddress address;
        super.h(fVar, inetSocketAddress, proxy, protocol);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (inetSocketAddress != null && (address = inetSocketAddress.getAddress()) != null) {
            str = address.getHostAddress();
            z = com.xunmeng.pinduoduo.net_base.hera.a.d.d(str);
        } else {
            z = false;
            str = com.pushsdk.a.d;
        }
        if (c != null) {
            c.t = SystemClock.elapsedRealtime();
            if (inetSocketAddress != null) {
                String str2 = "0";
                if (inetSocketAddress instanceof PddInetSocketAddress) {
                    com.xunmeng.pinduoduo.http.b bVar = ((PddInetSocketAddress) inetSocketAddress).dnsDetail;
                    if (bVar != null) {
                        c.v = String.valueOf(bVar.f16387a);
                        c.w = bVar.b;
                    }
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u000748R", "0");
                }
                c.u = str;
                if (z) {
                    str2 = "1";
                }
                c.z = str2;
            }
        }
    }

    @Override // okhttp3.r
    public void i(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        boolean z;
        String str;
        InetAddress address;
        super.i(fVar, inetSocketAddress, proxy, protocol, iOException);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (inetSocketAddress != null && (address = inetSocketAddress.getAddress()) != null) {
            str = address.getHostAddress();
            z = com.xunmeng.pinduoduo.net_base.hera.a.d.d(str);
        } else {
            z = false;
            str = com.pushsdk.a.d;
        }
        if (c != null) {
            c.s = SystemClock.elapsedRealtime();
            if (inetSocketAddress != null) {
                String str2 = "0";
                if (inetSocketAddress instanceof PddInetSocketAddress) {
                    com.xunmeng.pinduoduo.http.b bVar = ((PddInetSocketAddress) inetSocketAddress).dnsDetail;
                    if (bVar != null) {
                        c.v = String.valueOf(bVar.f16387a);
                        c.w = bVar.b;
                    }
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u000748R", "0");
                }
                c.u = str;
                if (z) {
                    str2 = "1";
                }
                c.z = str2;
            }
        }
    }

    @Override // okhttp3.r
    public void l(f fVar) {
        super.l(fVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.j = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void m(f fVar, af afVar) {
        super.m(fVar, afVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.k = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void n(f fVar) {
        super.n(fVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.l = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void o(f fVar, long j) {
        super.o(fVar, j);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.m = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void q(f fVar) {
        super.q(fVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.n = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void r(f fVar, ah ahVar) {
        super.r(fVar, ahVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.o = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void s(f fVar) {
        super.s(fVar);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.p = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.r
    public void t(f fVar, long j) {
        super.t(fVar, j);
        d.a c = com.xunmeng.pinduoduo.arch.quickcall.a.b.c(fVar);
        if (c != null) {
            c.q = SystemClock.elapsedRealtime();
        }
    }
}
