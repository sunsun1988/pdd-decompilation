package com.xunmeng.pinduoduo.apm.risk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.b.g;
import com.xunmeng.pinduoduo.apm.common.protocol.d;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.risk.c.e;
import com.xunmeng.pinduoduo.apm.risk.c.f;
import com.xunmeng.pinduoduo.apm.risk.core.RiskPluginJniBridge;
import com.xunmeng.pinduoduo.apm.risk.protocol.IOIssue;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements e.a, f {
    private static int p = 3600000;
    private static int q = 1200000;
    private static int r = 600000;
    private static volatile a t;

    /* renamed from: a  reason: collision with root package name */
    public Set<com.xunmeng.pinduoduo.apm.common.b.c> f6707a = new HashSet();
    com.xunmeng.pinduoduo.apm.risk.c.a b;
    g c;
    private com.xunmeng.pinduoduo.apm.risk.c.c k;
    private SharedPreferences l;
    private volatile boolean m;
    private long n;
    private String o;
    private com.xunmeng.pinduoduo.apm.risk.a.a s;

    @Override // com.xunmeng.pinduoduo.apm.risk.c.e.a
    public void h(com.xunmeng.pinduoduo.apm.risk.protocol.a aVar) {
        com.xunmeng.pinduoduo.apm.common.b.f("Papm.Risk.Plugin", "onIOCloseLeakHappened:%d", Integer.valueOf(aVar.h()));
        g(aVar);
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.f
    public void i(List<IOIssue> list) {
        for (int i = 0; i < l.u(list); i++) {
            g(com.xunmeng.pinduoduo.apm.risk.b.b.c((IOIssue) l.y(list, i)));
        }
    }

    public static a d() {
        if (t != null) {
            return t;
        }
        synchronized (a.class) {
            if (t == null) {
                t = new a();
            }
        }
        return t;
    }

    private void u() {
        com.xunmeng.pinduoduo.apm.risk.c.c cVar = this.k;
        if (cVar == null) {
            return;
        }
        if (cVar.h() || this.k.j() || this.k.i()) {
            RiskPluginJniBridge.install(this.k, this);
        }
        if (this.k.b()) {
            com.xunmeng.pinduoduo.apm.risk.a.a aVar = new com.xunmeng.pinduoduo.apm.risk.a.a(this);
            this.s = aVar;
            aVar.a();
        }
    }

    private void v(String str) {
        this.o = str;
        this.n = this.c.Y();
        this.l.edit().putString("lastUploadRiskStackTraceMd5", this.o).putLong("lastUploadRiskStackTraceTime", this.n).apply();
    }

    public void e(com.xunmeng.pinduoduo.apm.risk.c.c cVar) {
        if (this.m) {
            return;
        }
        this.m = true;
        this.c = com.xunmeng.pinduoduo.apm.common.c.h().o();
        this.k = cVar;
        if (com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.risk.a.1
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.apm.common.utils.f.d();
                }
            });
        }
        boolean a2 = cVar.a();
        if (!a2) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "init enable: " + a2);
            return;
        }
        this.o = l.Q(this.l, "lastUploadRiskStackTraceMd5", com.pushsdk.a.d);
        this.n = this.l.getLong("lastUploadRiskStackTraceTime", 0L);
        u();
    }

    private a() {
        com.xunmeng.pinduoduo.apm.risk.c.a cVar;
        if (com.xunmeng.pinduoduo.apm.common.protocol.a.a().j()) {
            cVar = new b();
        } else {
            cVar = new c();
        }
        this.b = cVar;
        this.l = com.xunmeng.pinduoduo.apm.common.c.h().x();
    }

    public void g(com.xunmeng.pinduoduo.apm.risk.protocol.a aVar) {
        String f = aVar.f();
        if (TextUtils.isEmpty(f)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "risk stack:" + f);
        if (this.c.Y() - this.n < r) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "onRiskIssueHappened in cd time, return.");
            return;
        }
        String e = com.xunmeng.pinduoduo.apm.common.utils.b.e(f);
        if (TextUtils.isEmpty(e)) {
            return;
        }
        if (l.R(e, this.o) && this.c.Y() - this.n < q) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "onRiskIssueHappened equal stack trace and in cd time, return.");
        } else if (com.xunmeng.pinduoduo.apm.common.c.h().p().endsWith("titan") && l.R(e, this.o) && this.c.Y() - this.n < p) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "onRiskIssueHappened equal stack trace and in titan process cd time, return.");
        } else {
            HashMap hashMap = new HashMap();
            JSONObject k = aVar.k();
            if (k != null) {
                hashMap.putAll(com.xunmeng.pinduoduo.apm.common.utils.g.b(k));
            }
            final d i = d.a.a().b(aVar.i()).d(com.xunmeng.pinduoduo.apm.common.c.h().o().Y()).f(aVar.b()).g(aVar.d()).e(f).h(hashMap).i();
            if (i == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "onRiskIssueHappened, info is null, return.");
                return;
            }
            this.b.a(f, aVar);
            PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.risk.a.2
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject a2 = com.xunmeng.pinduoduo.apm.common.utils.f.a(i, a.this.f6707a);
                    if (a2 == null) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "read json obj is null ");
                        return;
                    }
                    String b = com.xunmeng.pinduoduo.apm.common.utils.f.b(a2.toString());
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Risk.Plugin", "onRiskIssueHappened, upload filePath is: " + b);
                    com.xunmeng.pinduoduo.apm.common.utils.f.e(a2, b);
                }
            });
            v(f);
        }
    }

    public com.xunmeng.pinduoduo.apm.risk.c.c f() {
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.apm.risk.c.f
    public void j(com.xunmeng.pinduoduo.apm.risk.protocol.a aVar) {
        g(aVar);
    }
}
