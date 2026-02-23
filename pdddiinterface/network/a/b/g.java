package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode;
import com.xunmeng.pinduoduo.pdddiinterface.network.a.b;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okhttp3.v;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements com.xunmeng.pinduoduo.pdddiinterface.network.b<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> {
    public final com.xunmeng.pinduoduo.pdddiinterface.network.a.a c;
    private final OkHttpClient g;
    private Map<String, String> h;
    private okhttp3.f i;

    private af j(aa aaVar, com.xunmeng.pinduoduo.pdddiinterface.network.a.a aVar, com.xunmeng.pinduoduo.pdddiinterface.network.c cVar) {
        d dVar;
        ag m;
        ab.a a2 = new ab.a().a(ab.h);
        Map<String, String> t = aVar.t();
        if (t != null) {
            for (Map.Entry<String, String> entry : t.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    a2.b(key, value);
                }
            }
        }
        if (!aVar.w()) {
            long j = 0;
            if (!TextUtils.isEmpty(aVar.n())) {
                Map<String, String> map = this.h;
                if (map != null && l.h(map, "speedLimit") != null) {
                    try {
                        j = Long.parseLong((String) l.h(this.h, "speedLimit"));
                    } catch (Exception e) {
                        Logger.logI("UploadCaller", e.toString(), "0");
                    }
                    if (com.xunmeng.pinduoduo.pdddiinterface.a.g() && f(j)) {
                        m = new f(aaVar, new File(aVar.n()), j);
                    } else {
                        m = ag.o(aaVar, new File(aVar.n()));
                    }
                } else {
                    m = ag.o(aaVar, new File(aVar.n()));
                }
            } else {
                com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a u = aVar.u();
                if (u != null) {
                    m = new a(aaVar, u);
                } else {
                    Map<String, String> map2 = this.h;
                    if (map2 != null && l.h(map2, "speedLimit") != null) {
                        try {
                            j = Long.parseLong((String) l.h(this.h, "speedLimit"));
                        } catch (Exception e2) {
                            Logger.logI("UploadCaller", e2.toString(), "0");
                        }
                        if (com.xunmeng.pinduoduo.pdddiinterface.a.g() && f(j)) {
                            m = new f(aaVar, aVar.o(), j);
                        } else {
                            m = ag.m(aaVar, aVar.o());
                        }
                    } else {
                        m = ag.m(aaVar, aVar.o());
                    }
                }
            }
            a2.c(aVar.p(), aVar.q(), m);
            dVar = new d(a2.e(), cVar);
        } else {
            String x = this.c.x();
            if (TextUtils.isEmpty(x)) {
                x = "{}";
            }
            dVar = new d(ag.l(aaVar, x), cVar);
        }
        af.a s = new af.a().l(aVar.m()).s(dVar);
        HashMap<String, List<String>> v = aVar.v();
        if (v != null) {
            com.xunmeng.pinduoduo.net_base.hera.model.c cVar2 = new com.xunmeng.pinduoduo.net_base.hera.model.c();
            cVar2.k(v);
            s.v(com.xunmeng.pinduoduo.net_base.hera.model.c.class, cVar2);
        }
        if (!aVar.s().isEmpty()) {
            s.q(v.m(aVar.m(), aVar.s()));
        }
        return s.y();
    }

    @Override // com.xunmeng.pinduoduo.pdddiinterface.network.b
    public void b() {
        okhttp3.f fVar = this.i;
        if (fVar != null && !fVar.isCanceled()) {
            this.i.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    @Override // com.xunmeng.pinduoduo.pdddiinterface.network.b
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.pdddiinterface.network.a.b a(com.xunmeng.pinduoduo.pdddiinterface.network.c r5) {
        /*
            r4 = this;
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.r()
            if (r0 == 0) goto L27
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = r0.r()     // Catch: java.lang.Throwable -> L13
            okhttp3.aa r0 = okhttp3.aa.b(r0)     // Catch: java.lang.Throwable -> L13
            goto L28
        L13:
            r0 = move-exception
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.String r0 = com.xunmeng.pinduoduo.aop_defensor.l.r(r0)
            r1[r2] = r0
            java.lang.String r0 = ""
            java.lang.String r2 = "\u0005\u00074jR\u0005\u0007%s"
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logE(r0, r2, r3, r1)
        L27:
            r0 = 0
        L28:
            if (r0 != 0) goto L71
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = com.xunmeng.pinduoduo.pdddiinterface.network.a.b.a.j()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.m()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.l(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode$ErrorCode r0 = com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode.ErrorCode.kECLocalInvalidParam
            int r0 = r0.value()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.m(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "unknown media type type: "
            r1.append(r2)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r2 = r4.c
            java.lang.String r2 = r2.r()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.r(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.q()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.k(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b r5 = r5.t()
            return r5
        L71:
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b.e r1 = new com.xunmeng.pinduoduo.pdddiinterface.network.a.b.e
            r1.<init>(r5)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r5 = r4.c
            okhttp3.af r5 = r4.j(r0, r5, r1)
            okhttp3.OkHttpClient r0 = r4.g
            okhttp3.f r5 = r0.aQ(r5)
            r4.i = r5
            if (r5 == 0) goto Lcc
            okhttp3.ah r5 = r5.execute()     // Catch: java.io.IOException -> L96
            long r0 = r1.a()     // Catch: java.io.IOException -> L96
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b r0 = r4.e(r0, r5)     // Catch: java.io.IOException -> L96
            r5.close()     // Catch: java.io.IOException -> L96
            return r0
        L96:
            r5 = move-exception
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r0 = com.xunmeng.pinduoduo.pdddiinterface.network.a.b.a.j()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r1 = r4.c
            java.lang.String r1 = r1.m()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r0 = r0.l(r1)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r1 = r4.c
            java.lang.String r1 = r1.n()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r0 = r0.k(r1)
            com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode$ErrorCode r1 = com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode.ErrorCode.kECLocalInvalidParam
            int r1 = r1.value()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r0 = r0.m(r1)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r0.r(r5)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.q()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.k(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b r5 = r5.t()
            return r5
        Lcc:
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = com.xunmeng.pinduoduo.pdddiinterface.network.a.b.a.j()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.m()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.l(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.n()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.k(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode$ErrorCode r0 = com.xunmeng.pinduoduo.pdddiinterface.network.ResponseCode.ErrorCode.kECOther
            int r0 = r0.value()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.m(r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "okcall is null, forbidden"
            r0.<init>(r1)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.r(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.a r0 = r4.c
            java.lang.String r0 = r0.q()
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b$a r5 = r5.k(r0)
            com.xunmeng.pinduoduo.pdddiinterface.network.a.b r5 = r5.t()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pdddiinterface.network.a.b.g.a(com.xunmeng.pinduoduo.pdddiinterface.network.c):com.xunmeng.pinduoduo.pdddiinterface.network.a.b");
    }

    public com.xunmeng.pinduoduo.pdddiinterface.network.a.b e(long j, ah ahVar) {
        int p;
        if (ahVar == null) {
            return b.a.j().l(this.c.m()).m(ResponseCode.ErrorCode.kECOther.value()).r(new NullPointerException("okhttp response is null")).k(this.c.n()).t();
        }
        b.a k = b.a.j().l(this.c.m()).k(this.c.q());
        v v = ahVar.v();
        if (v != null) {
            for (String str : v.f()) {
                k.q(str, v.a(str));
            }
        }
        k.n(ahVar.p());
        if (ahVar.q()) {
            p = ResponseCode.ErrorCode.kECOK.value();
        } else {
            p = ahVar.p();
            k.r(new IllegalStateException("http code:" + ahVar.p() + ", " + ahVar.r()));
        }
        k.m(p);
        if (ahVar.x() != null) {
            try {
                k.s(ahVar.x().l());
            } catch (IOException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        k.p(j).o(ahVar.D() - ahVar.C());
        return k.t();
    }

    public boolean f(long j) {
        if (j > 0 && j < 102400) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(OkHttpClient okHttpClient, com.xunmeng.pinduoduo.pdddiinterface.network.a.a aVar, Map<String, String> map) {
        this.g = okHttpClient;
        this.c = aVar;
        this.h = map;
    }
}
