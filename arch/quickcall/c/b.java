package com.xunmeng.pinduoduo.arch.quickcall.c;

import android.text.TextUtils;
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
/* loaded from: classes3.dex */
public class b extends r {
    @Override // okhttp3.r
    public void b(f fVar) {
        super.b(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().w((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void c(f fVar, String str) {
        super.c(fVar, str);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().x((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void d(f fVar, String str, List<InetAddress> list) {
        super.d(fVar, str, list);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().y((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void e(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.e(fVar, inetSocketAddress, proxy);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().z((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void f(f fVar) {
        super.f(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().A((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void g(f fVar, u uVar) {
        super.g(fVar, uVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().B((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void h(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        String str;
        InetAddress address;
        super.h(fVar, inetSocketAddress, proxy, protocol);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            String str2 = (String) fVar.request().q();
            if (inetSocketAddress != null && (address = inetSocketAddress.getAddress()) != null) {
                str = address.getHostAddress();
            } else {
                str = com.pushsdk.a.d;
            }
            a.m().Q(str2, str);
            a.m().C(str2);
        }
    }

    @Override // okhttp3.r
    public void i(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        String str;
        InetAddress address;
        super.i(fVar, inetSocketAddress, proxy, protocol, iOException);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            String str2 = (String) fVar.request().q();
            if (inetSocketAddress != null && (address = inetSocketAddress.getAddress()) != null) {
                str = address.getHostAddress();
            } else {
                str = com.pushsdk.a.d;
            }
            a.m().Q(str2, str);
            a.m().D(str2);
        }
    }

    @Override // okhttp3.r
    public void j(f fVar, j jVar) {
        super.j(fVar, jVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().E((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void k(f fVar, j jVar) {
        super.k(fVar, jVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().F((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void l(f fVar) {
        super.l(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().G((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void m(f fVar, af afVar) {
        super.m(fVar, afVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().H((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void n(f fVar) {
        super.n(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().I((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void o(f fVar, long j) {
        super.o(fVar, j);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().J((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void q(f fVar) {
        super.q(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().K((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void r(f fVar, ah ahVar) {
        String[] split;
        super.r(fVar, ahVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            String str = (String) fVar.request().q();
            a.m().L(str);
            if (ahVar != null) {
                String t = ahVar.t("yak-timeinfo");
                if (!TextUtils.isEmpty(t) && (split = t.split("\\|")) != null && split.length == 2) {
                    a.m().R(str, com.xunmeng.pinduoduo.basekit.commonutil.b.f(split[1], -1L));
                }
            }
        }
    }

    @Override // okhttp3.r
    public void s(f fVar) {
        super.s(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().M((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void t(f fVar, long j) {
        super.t(fVar, j);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().N((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void v(f fVar) {
        super.v(fVar);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().O((String) fVar.request().q());
        }
    }

    @Override // okhttp3.r
    public void w(f fVar, IOException iOException) {
        super.w(fVar, iOException);
        if (fVar != null && fVar.request() != null && (fVar.request().q() instanceof String)) {
            a.m().P((String) fVar.request().q(), iOException);
        }
    }
}
