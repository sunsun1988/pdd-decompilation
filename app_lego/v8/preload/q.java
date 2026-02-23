package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM;
import com.xunmeng.pinduoduo.lego.d.f;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class q implements bq {

    /* renamed from: a  reason: collision with root package name */
    protected static final com.xunmeng.pinduoduo.lego.v8.core.a f7573a = new com.xunmeng.pinduoduo.lego.v8.core.ai();
    protected final String b;
    protected String c;
    protected final bg d;
    protected final LegoV8LoadFSM e;
    protected LegoV8LoadFSM.a f;
    protected final com.xunmeng.pinduoduo.lego.v8.utils.d g;
    protected com.xunmeng.pinduoduo.lego.v8.core.ao h;
    protected boolean i;

    /* JADX INFO: Access modifiers changed from: protected */
    public LePromise t(o oVar) {
        return u(oVar, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public bh v(g gVar) {
        try {
            return i.m(p(), gVar, this.b, SystemClock.elapsedRealtime(), -1L, -1L, this.c, this.g, this.h, false);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.v8.core.a o = o();
            Context p = p();
            o.f(null, p, 101004, "reset handleCacheResult fail: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public void j(LegoV8LoadFSM.a aVar) {
        this.f = aVar;
        if (this.d.i) {
            this.f.n(this.d);
        }
        this.e.a(LegoV8LoadFSM.LoadEvent.VIEW_READY_EVENT, this.f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
        LegoV8LoadFSM.a aVar = this.f;
        if (aVar != null) {
            aVar.n(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
        LegoV8LoadFSM.a aVar = this.f;
        if (aVar != null) {
            aVar.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m() {
        LegoV8LoadFSM.a aVar = this.f;
        if (aVar != null) {
            aVar.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LePromise n(final String str, final boolean z) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8BaseHolder", "downloadBundle: " + str);
        return LePromise.r(new com.xunmeng.pinduoduo.lego.v8.utils.promise.p(this, str, z) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.r

            /* renamed from: a  reason: collision with root package name */
            private final q f7575a;
            private final String b;
            private final boolean d;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                this.f7575a.y(this.b, this.d, lePromise);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7575a = this;
                this.b = str;
                this.d = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LePromise u(o oVar, boolean z) {
        Integer num;
        final g o = i.o(oVar.f7572a, oVar.b, oVar.c, oVar.d, s(), this.i, z, false, this.g);
        Object[] objArr = new Object[2];
        objArr[0] = o;
        if (o != null && o.f7561a != null) {
            num = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(o.f7561a));
        } else {
            num = null;
        }
        objArr[1] = num;
        com.xunmeng.pinduoduo.lego.log.d.g("LegoV8BaseHolder", "toCacheResult cache = %s, cache.templateStr.length = %s", objArr);
        if (o != null && com.xunmeng.pinduoduo.lego.dependency.a.g().P(p(), o.g)) {
            r(com.xunmeng.pinduoduo.aop_defensor.h.h("请升级app: %s < %s", com.xunmeng.pinduoduo.lego.dependency.a.g().Q(p()), o.g));
            o = null;
        }
        if (o != null && o.y != null) {
            return o.y.q().j(new com.xunmeng.pinduoduo.lego.v8.utils.promise.r(o) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.s

                /* renamed from: a  reason: collision with root package name */
                private final g f7576a;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.r
                public Object c(Object obj) {
                    return q.x(this.f7576a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7576a = o;
                }
            }, t.f7577a);
        }
        if (o != null) {
            return LePromise.p(o);
        }
        return LePromise.q(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(final String str, boolean z, final LePromise lePromise) {
        com.xunmeng.pinduoduo.lego.d.f fVar = new com.xunmeng.pinduoduo.lego.d.f(p(), str, this.i, z);
        f.b bVar = new f.b() { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.q.1
            @Override // com.xunmeng.pinduoduo.lego.d.f.b
            public void f(String str2, String str3, int i, int i2) {
                Integer num;
                StringBuilder sb = new StringBuilder();
                sb.append("load resource success: ");
                sb.append(str3);
                sb.append(", loaderType=");
                sb.append(i);
                sb.append(", time=");
                sb.append(i2);
                sb.append(" script.length=");
                if (str2 != null) {
                    num = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
                } else {
                    num = null;
                }
                sb.append(num);
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8BaseHolder", sb.toString());
                lePromise.g(new o(str2, str3, i, i2));
            }

            @Override // com.xunmeng.pinduoduo.lego.d.f.b
            public void g(String str2, int i, int i2, Exception exc) {
                com.xunmeng.pinduoduo.lego.log.d.d("LegoV8BaseHolder", "load resource failed, url is:" + str2, exc);
                lePromise.h(null);
                if (i == 3 && q.this.f != null) {
                    q.this.f.p();
                }
            }
        };
        fVar.c(new com.xunmeng.pinduoduo.lego.d.a(this, str) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.u
            private final q b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.lego.d.a
            public void a(int i) {
                this.b.z(this.c, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
        fVar.f(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(String str, int i) {
        int i2;
        String str2 = "md5 check fail, url=" + str + " page=" + this.b;
        PLog.logI("LegoV8BaseHolder", str2, "0");
        if (i == 3) {
            i2 = 101001;
        } else {
            i2 = 101002;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_url", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page", this.b);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_api", s());
        com.xunmeng.pinduoduo.lego.dependency.a.g().ac(null, i2, 100032, hashMap, str2);
        com.xunmeng.pinduoduo.lego.v8.core.ah.e(new RuntimeException(str2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public q(String str, String str2) {
        this.d = new bg();
        this.h = new com.xunmeng.pinduoduo.lego.v8.core.ao();
        this.b = str;
        com.xunmeng.pinduoduo.lego.v8.utils.j jVar = new com.xunmeng.pinduoduo.lego.v8.utils.j(str2);
        this.g = jVar;
        this.e = new LegoV8LoadFSM(jVar);
        this.i = B(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public q(String str, String str2, String str3) {
        this(str, str3);
        this.c = str2;
    }

    private boolean B(String str) {
        if (cc.b(com.xunmeng.pinduoduo.aop_defensor.r.a(str), "forbid_compackage", 0) != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static bh q(g gVar, String str, String str2, long j, long j2, String str3, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, boolean z) throws Exception {
        return i.m(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), gVar, str, SystemClock.elapsedRealtime(), j, j2, str3, dVar, aoVar, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context p() {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().l();
    }

    protected void r(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "unknown reason";
        }
        this.g.e("LegoV8BaseHolder", str);
        o().f(null, p(), 101003, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object x(g gVar, Object obj) {
        return gVar;
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public void A() {
        br.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.xunmeng.pinduoduo.lego.v8.core.a o() {
        return f7573a;
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public String s() {
        return null;
    }
}
