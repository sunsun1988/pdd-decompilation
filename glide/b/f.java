package com.xunmeng.pinduoduo.glide.b;

import com.xunmeng.basiccomponent.cdn.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.http.exception.UnexpectedCodeException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.ai;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements com.xunmeng.basiccomponent.cdn.f.a {
    public ai g;
    private okhttp3.f i;
    private final String k;
    public boolean h = false;
    private int j = 0;

    private void m(af.a aVar, com.xunmeng.basiccomponent.cdn.f.e eVar) {
        if (eVar != null && (eVar.h instanceof com.bumptech.glide.load.b.b)) {
            com.bumptech.glide.load.b.b bVar = (com.bumptech.glide.load.b.b) eVar.h;
            String bB = bVar.bB();
            if (bB != null) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "netlog_businessinfo", bB);
                aVar.v(Map.class, hashMap);
            }
            aVar.v(com.bumptech.glide.load.b.b.class, bVar);
        }
    }

    private void n(com.xunmeng.basiccomponent.cdn.f.e eVar) {
        if (eVar != null && (eVar.h instanceof com.bumptech.glide.load.b.b)) {
            ((com.bumptech.glide.load.b.b) eVar.h).aA = this.k;
        }
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public void d() {
        ai aiVar = this.g;
        if (aiVar != null) {
            aiVar.close();
        }
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public void f() {
        okhttp3.f fVar = this.i;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    public f(String str) {
        this.k = str;
    }

    private void l(af.a aVar, com.xunmeng.basiccomponent.cdn.f.e eVar) {
        aVar.n("User-Agent", com.xunmeng.pinduoduo.glide.e.a.f());
        Map<String, String> n = com.xunmeng.pinduoduo.glide.e.a.n();
        if (n != null && l.M(n) > 0) {
            for (Map.Entry<String, String> entry : n.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    aVar.n(key, value);
                }
            }
        }
        if (eVar != null && eVar.m() != null && l.M(eVar.m()) > 0) {
            for (Map.Entry<String, String> entry2 : eVar.m().entrySet()) {
                String key2 = entry2.getKey();
                String value2 = entry2.getValue();
                if (key2 != null && value2 != null) {
                    aVar.n(key2, value2);
                }
            }
        }
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public byte[] c(String str, com.xunmeng.basiccomponent.cdn.f.e eVar) throws Exception {
        String str2 = (String) com.xunmeng.pinduoduo.glide.config.c.c().e(str, eVar).first;
        ai aiVar = this.g;
        int i = 0;
        if (aiVar != null && this.h) {
            this.h = false;
            aiVar.close();
            Logger.logI("Image.CdnDataFetcher", "body close, corresponding fetchedCount:" + this.j, "0");
        }
        af.a l = new af.a().l(str2);
        m(l, eVar);
        l(l, eVar);
        n(eVar);
        af y = l.y();
        com.xunmeng.basiccomponent.cdn.i.e eVar2 = new com.xunmeng.basiccomponent.cdn.i.e();
        okhttp3.f aR = d.a().b().aR(y, eVar2);
        this.i = aR;
        byte[] bArr = null;
        this.j++;
        try {
            ah execute = aR.execute();
            if (execute != null) {
                this.g = execute.x();
                this.h = true;
                i = execute.p();
            }
            ai aiVar2 = this.g;
            if (aiVar2 != null) {
                bArr = aiVar2.j();
            }
            if (i < 400) {
                return bArr;
            }
            throw new UnexpectedCodeException(i, execute.r());
        } finally {
            if (eVar != null) {
                com.xunmeng.basiccomponent.cdn.i.c x = eVar2.x();
                eVar.o(x);
                eVar.q(x);
            }
        }
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public void e(String str, final d.a aVar, final com.xunmeng.basiccomponent.cdn.a aVar2) {
        String str2 = (String) com.xunmeng.pinduoduo.glide.config.c.c().e(str, aVar.m()).first;
        ai aiVar = this.g;
        if (aiVar != null) {
            aiVar.close();
            this.g = null;
        }
        af.a l = new af.a().l(str2);
        com.xunmeng.basiccomponent.cdn.f.e m = aVar.m();
        m(l, m);
        l(l, m);
        n(m);
        af y = l.y();
        final com.xunmeng.basiccomponent.cdn.i.e eVar = new com.xunmeng.basiccomponent.cdn.i.e();
        okhttp3.f aR = d.a().b().aR(y, eVar);
        this.i = aR;
        aR.enqueue(new okhttp3.g() { // from class: com.xunmeng.pinduoduo.glide.b.f.1
            @Override // okhttp3.g
            public void g(okhttp3.f fVar, ah ahVar) {
                byte[] bArr;
                byte[] bArr2 = null;
                int i = 0;
                if (ahVar != null) {
                    try {
                        f.this.g = ahVar.x();
                        f.this.h = true;
                        i = ahVar.p();
                    } catch (Exception e) {
                        e = e;
                    }
                }
                if (f.this.g != null) {
                    bArr = f.this.g.j();
                } else {
                    bArr = null;
                }
                byte[] bArr3 = bArr;
                e = null;
                bArr2 = bArr3;
                if (i >= 400) {
                    e = new UnexpectedCodeException(i, ahVar.r());
                }
                aVar.o(eVar.x());
                aVar2.f(bArr2, e);
            }

            @Override // okhttp3.g
            public void f(okhttp3.f fVar, IOException iOException) {
                aVar.o(eVar.x());
                aVar2.f(null, iOException);
            }
        });
    }

    @Override // com.xunmeng.basiccomponent.cdn.f.a
    public ah b(String str, com.xunmeng.basiccomponent.cdn.f.e eVar) {
        return null;
    }
}
