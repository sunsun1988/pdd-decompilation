package com.xunmeng.pinduoduo.arch.quickcall.a.a;

import java.io.IOException;
import okhttp3.aa;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okhttp3.z;
import okio.d;
import okio.j;
import okio.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements z {
    private ag a(final ag agVar) {
        return new ag() { // from class: com.xunmeng.pinduoduo.arch.quickcall.a.a.a.1
            @Override // okhttp3.ag
            public aa a() {
                return agVar.a();
            }

            @Override // okhttp3.ag
            public void c(d dVar) throws IOException {
                d c = m.c(new j(dVar));
                agVar.c(c);
                c.close();
            }

            @Override // okhttp3.ag
            public long b() {
                return -1L;
            }
        };
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        af a2 = aVar.a();
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) a2.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        if (cVar != null && cVar.c && a2.p() != null && a2.n("Content-Encoding") == null) {
            return aVar.b(a2.t().n("Content-Encoding", "gzip").t(a2.l(), a(a2.p())).y());
        }
        return aVar.b(a2);
    }
}
