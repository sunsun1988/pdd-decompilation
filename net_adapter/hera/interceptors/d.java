package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.m;
import okhttp3.n;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends a {
    private final n n;

    private static String o(List<m> list) {
        StringBuilder sb = new StringBuilder();
        int u = l.u(list);
        for (int i = 0; i < u; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            m mVar = (m) l.y(list, i);
            sb.append(mVar.a());
            sb.append('=');
            sb.append(mVar.b());
        }
        return sb.toString();
    }

    private af p(af afVar) {
        n nVar = this.n;
        if (nVar != null) {
            List<m> d = nVar.d(afVar.j());
            if (!d.isEmpty()) {
                return afVar.t().n("Cookie", o(d)).y();
            }
            return afVar;
        }
        return afVar;
    }

    private void q(ah ahVar) {
        HttpUrl j;
        List<m> l;
        if (this.n != null && (j = ahVar.n().j()) != null && ahVar.v() != null && (l = m.l(j, ahVar.v())) != null && !l.isEmpty()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u0007486\u0005\u0007%s\u0005\u0007%s", "0", j, l.toString());
            this.n.c(j, l);
        }
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public void l(ah ahVar) {
        if (ahVar != null) {
            q(ahVar);
        }
    }

    public d(n nVar) {
        this.n = nVar;
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public af i(af afVar) {
        boolean z;
        af.a t = afVar.t();
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) afVar.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        com.xunmeng.pinduoduo.arch.quickcall.b.c b = com.xunmeng.pinduoduo.arch.quickcall.b.c.b();
        if (cVar != null && !com.xunmeng.pinduoduo.aop_defensor.h.g(cVar.n("isForceAntiToken"))) {
            z = false;
        } else {
            z = true;
        }
        b.wrapAntiToken(t, afVar, z);
        try {
            com.xunmeng.pinduoduo.arch.quickcall.b.c.b().wrapSignature(t, afVar);
        } catch (Exception e) {
            Logger.logW("LongLinkInterceptor", "add signature error:" + e.toString(), "0");
        }
        return t.y();
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public af k(af afVar) {
        return p(afVar);
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public boolean m(String str) {
        if (!TextUtils.isEmpty(str)) {
            return com.xunmeng.basiccomponent.titan.api.a.b.a().h(com.xunmeng.pinduoduo.net_base.hera.a.f.a(str));
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public boolean a(af afVar) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public void j(long j, ah ahVar) {
        c.c(j, ahVar);
    }

    @Override // com.xunmeng.pinduoduo.net_adapter.hera.interceptors.a
    public boolean h() {
        return true;
    }
}
