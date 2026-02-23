package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_lego.v8.preload.bs;
import com.xunmeng.pinduoduo.lego.d.f;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bs implements com.xunmeng.pinduoduo.lego.v8.core.ae {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, com.xunmeng.pinduoduo.lego.a.f> f7548a = new HashMap();
    public static final android.support.v4.util.h<String, com.xunmeng.pinduoduo.lego.a.f> b = new android.support.v4.util.h<>(20);
    final Object[] c;
    a[] d;
    LePromise e;
    final String f;
    final boolean g;
    final boolean h;
    public final com.xunmeng.pinduoduo.lego.v8.utils.d i;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private class a {

        /* renamed from: a  reason: collision with root package name */
        final int f7549a;
        final String b;
        String c;
        String d;
        long e;
        int f;
        final boolean g;
        LePromise h;
        com.xunmeng.pinduoduo.lego.v8.utils.promise.s i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void m(final long j, final LePromise lePromise) {
            final boolean z;
            ILegoDebugServiceCore c;
            Integer num;
            if (!TextUtils.isEmpty(this.c)) {
                this.e = System.currentTimeMillis() - j;
                this.f = -2;
                lePromise.g(this.c);
            } else if (TextUtils.isEmpty(this.b)) {
                this.e = System.currentTimeMillis() - j;
                this.f = -3;
                lePromise.h("bad src");
            } else {
                com.xunmeng.pinduoduo.lego.a.f b = bs.b.b(this.b);
                if (b != null) {
                    this.f = 8;
                    this.c = b.f16740a;
                    this.d = b.g;
                    this.e = System.currentTimeMillis() - j;
                    lePromise.g(this.c);
                    com.xunmeng.pinduoduo.lego.v8.utils.d dVar = bs.this.i;
                    StringBuilder sb = new StringBuilder();
                    sb.append("load resource success from lru: ");
                    sb.append(this.b);
                    sb.append(", loaderType=");
                    sb.append(8);
                    sb.append(", time=");
                    sb.append(0);
                    sb.append(" template.length=");
                    String str = this.c;
                    if (str != null) {
                        num = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str));
                    } else {
                        num = null;
                    }
                    sb.append(num);
                    dVar.i("M2LibHolder", sb.toString());
                    return;
                }
                String str2 = this.b;
                if (com.xunmeng.pinduoduo.lego.dependency.a.g().e() && (c = com.xunmeng.pinduoduo.lego.v8.e.a.b().c()) != null && c.isLiveloadOn() && c.getLiveloadInfo(bs.this.f) != null && c.getLiveloadHttpAddress() != null) {
                    com.xunmeng.pinduoduo.lego.a.f fVar = (com.xunmeng.pinduoduo.lego.a.f) com.xunmeng.pinduoduo.aop_defensor.l.h(bs.f7548a, this.b);
                    if (fVar != null) {
                        this.f = 8;
                        this.c = fVar.f16740a;
                        this.d = fVar.g;
                        this.e = System.currentTimeMillis() - j;
                        lePromise.g(this.c);
                        return;
                    }
                    Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(this.b);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "bundle_protocol"))) {
                        str2 = com.xunmeng.pinduoduo.aop_defensor.h.h("%s/%s", c.getLiveloadHttpAddress(), com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "name"));
                    } else {
                        List<String> pathSegments = a2.getPathSegments();
                        str2 = com.xunmeng.pinduoduo.aop_defensor.h.h("%s/%s", c.getLiveloadHttpAddress(), com.xunmeng.pinduoduo.aop_defensor.l.y(pathSegments, com.xunmeng.pinduoduo.aop_defensor.l.u(pathSegments) - 1));
                    }
                    bs.this.i.i("M2LibHolder", "检测到本页面liveload中，下载地址从 %s 切换为 %s", this.b, str2);
                    z = true;
                } else {
                    z = false;
                }
                if (bs.this.h && com.xunmeng.pinduoduo.lego.v8.g.g.c(str2)) {
                    Uri a3 = com.xunmeng.pinduoduo.aop_defensor.r.a(str2);
                    String a4 = com.xunmeng.pinduoduo.aop_defensor.q.a(a3, "name");
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.aop_defensor.q.a(a3, "bundle_protocol")) && !TextUtils.isEmpty(a4)) {
                        str2 = com.xunmeng.pinduoduo.aop_defensor.h.h("https://%s/lgdownfs/%s", com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego_faasdowngrade_cdn_domain", "static-cross.pddpic.com"), a4);
                        com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = bs.this.i;
                        dVar2.i("M2LibHolder", "faas downgrade: " + str2);
                    }
                }
                String str3 = str2;
                final String a5 = com.xunmeng.pinduoduo.lego.v8.e.c.a();
                com.xunmeng.pinduoduo.lego.d.f fVar2 = new com.xunmeng.pinduoduo.lego.d.f(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), str3, bs.this.g, false);
                f.b bVar = new f.b() { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bs.a.2
                    @Override // com.xunmeng.pinduoduo.lego.d.f.b
                    public void f(String str4, String str5, int i, int i2) {
                        Integer num2;
                        com.xunmeng.pinduoduo.lego.v8.utils.d dVar3 = bs.this.i;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("load resource success: ");
                        sb2.append(str5);
                        sb2.append(", loaderType=");
                        sb2.append(i);
                        sb2.append(", time=");
                        sb2.append(i2);
                        sb2.append(" script.length=");
                        if (str4 != null) {
                            num2 = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str4));
                        } else {
                            num2 = null;
                        }
                        sb2.append(num2);
                        dVar3.i("M2LibHolder", sb2.toString());
                        try {
                            com.xunmeng.pinduoduo.lego.a.f a6 = com.xunmeng.pinduoduo.lego.a.e.a(str4);
                            if (a6 != null) {
                                a.this.c = a6.f16740a;
                                a.this.d = a6.g;
                                a.this.e = System.currentTimeMillis() - j;
                                a.this.f = i;
                                lePromise.g(a6.f16740a);
                                if (z) {
                                    bs.f7548a.put(a.this.b, a6);
                                }
                                bs.b.c(a.this.b, a6);
                            } else {
                                a.this.e = System.currentTimeMillis() - j;
                                a.this.f = i;
                                lePromise.h("load resource success, but read null");
                            }
                            if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                                com.xunmeng.pinduoduo.lego.v8.e.c.e(a.this.b, System.currentTimeMillis(), com.xunmeng.pinduoduo.lego.v8.e.c.b(System.currentTimeMillis(), j), new HashMap(), a5);
                            }
                        } catch (Exception e) {
                            com.xunmeng.pinduoduo.lego.v8.utils.d dVar4 = bs.this.i;
                            dVar4.d("M2LibHolder", "load resource success, but read fail: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                            a.this.e = System.currentTimeMillis() - j;
                            a.this.f = i;
                            lePromise.h(com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.lego.d.f.b
                    public void g(String str4, int i, int i2, Exception exc) {
                        String str5;
                        com.xunmeng.pinduoduo.lego.v8.utils.d dVar3 = bs.this.i;
                        dVar3.e("M2LibHolder", "load resource failed, url is:" + str4);
                        a.this.e = System.currentTimeMillis() - j;
                        a.this.f = i;
                        lePromise.h(com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                            String str6 = a.this.b;
                            long currentTimeMillis = System.currentTimeMillis();
                            float b2 = com.xunmeng.pinduoduo.lego.v8.e.c.b(System.currentTimeMillis(), j);
                            String a6 = com.xunmeng.pinduoduo.lego.v8.e.c.a();
                            if (exc != null) {
                                str5 = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
                            } else {
                                str5 = com.pushsdk.a.d;
                            }
                            com.xunmeng.pinduoduo.lego.v8.e.c.f(str6, currentTimeMillis, b2, a6, str5);
                        }
                    }
                };
                fVar2.c(new com.xunmeng.pinduoduo.lego.d.a(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ca
                    private final bs.a b;

                    @Override // com.xunmeng.pinduoduo.lego.d.a
                    public void a(int i) {
                        this.b.n(i);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                fVar2.d(bs.this.f);
                if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                    com.xunmeng.pinduoduo.lego.v8.e.c.d(str3, System.currentTimeMillis(), 0.0f, a5);
                }
                fVar2.f(bVar);
            }
        }

        private a(int i, String str, String str2, int i2, boolean z) {
            this.e = -1L;
            this.f = -1;
            this.f7549a = i;
            this.b = str;
            this.c = str2;
            boolean z2 = i2 == 1;
            this.g = z2;
            if (z2) {
                if (z) {
                    k();
                } else {
                    l();
                }
            }
        }

        public com.xunmeng.pinduoduo.lego.v8.utils.promise.s k() {
            com.xunmeng.pinduoduo.lego.v8.utils.promise.s sVar = this.i;
            if (sVar == null || sVar.F()) {
                this.i = com.xunmeng.pinduoduo.lego.v8.utils.promise.s.G(new com.xunmeng.pinduoduo.lego.v8.utils.promise.q(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.by
                    private final bs.a b;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.q
                    public void a(com.xunmeng.pinduoduo.lego.v8.utils.promise.s sVar2) {
                        this.b.p(sVar2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
            return this.i;
        }

        public LePromise l() {
            LePromise lePromise = this.h;
            if (lePromise == null || lePromise.a() == LePromise.LePromiseState.LePromiseStateRejected) {
                final long currentTimeMillis = System.currentTimeMillis();
                this.h = LePromise.r(new com.xunmeng.pinduoduo.lego.v8.utils.promise.p(this, currentTimeMillis) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bz

                    /* renamed from: a  reason: collision with root package name */
                    private final bs.a f7554a;
                    private final long b;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
                    public void c(LePromise lePromise2) {
                        this.f7554a.m(this.b, lePromise2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7554a = this;
                        this.b = currentTimeMillis;
                    }
                });
            }
            return this.h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void n(int i) {
            int i2;
            String str = "md5 check fail, url=" + this.b + " page=" + bs.this.f;
            PLog.logI("M2LibHolder", str, "0");
            if (i == 3) {
                i2 = 101001;
            } else {
                i2 = 101002;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_url", this.b);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_api", bs.this.f);
            com.xunmeng.pinduoduo.lego.dependency.a.g().ac(null, i2, 100032, hashMap, str);
            com.xunmeng.pinduoduo.lego.a.f(new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.cb

                /* renamed from: a  reason: collision with root package name */
                private final bs.a f7556a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7556a.o();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7556a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void o() {
            bs.b.e(this.b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void p(final com.xunmeng.pinduoduo.lego.v8.utils.promise.s sVar) {
            Integer num;
            if (TextUtils.isEmpty(this.c) && !TextUtils.isEmpty(this.b)) {
                com.xunmeng.pinduoduo.lego.a.f b = bs.b.b(this.b);
                if (b != null) {
                    this.f = 8;
                    this.c = b.f16740a;
                    this.d = b.g;
                    sVar.H(true, this.c);
                    StringBuilder sb = new StringBuilder();
                    sb.append("preload resource success from lru: ");
                    sb.append(this.b);
                    sb.append(", loaderType=");
                    sb.append(8);
                    sb.append(", time=");
                    sb.append(0);
                    sb.append(" template.length=");
                    String str = this.c;
                    if (str != null) {
                        num = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str));
                    } else {
                        num = null;
                    }
                    sb.append(num);
                    com.xunmeng.pinduoduo.lego.log.d.f("M2LibHolder", sb.toString());
                    return;
                }
                com.xunmeng.pinduoduo.lego.log.d.f("M2LibHolder", "preload resource lru cache miss: " + this.b);
                String str2 = this.b;
                if (bs.this.h && com.xunmeng.pinduoduo.lego.v8.g.g.c(str2)) {
                    Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str2);
                    String a3 = com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "name");
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "bundle_protocol")) && !TextUtils.isEmpty(a3)) {
                        str2 = com.xunmeng.pinduoduo.aop_defensor.h.h("https://%s/lgdownfs/%s", com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego_faasdowngrade_cdn_domain", "static-cross.pddpic.com"), a3);
                        com.xunmeng.pinduoduo.lego.log.d.f("M2LibHolder", "faas downgrade: " + str2);
                    }
                }
                com.xunmeng.pinduoduo.lego.d.f fVar = new com.xunmeng.pinduoduo.lego.d.f(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), str2, bs.this.g, false);
                f.b bVar = new f.b() { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bs.a.1
                    @Override // com.xunmeng.pinduoduo.lego.d.f.b
                    public void f(String str3, String str4, int i, int i2) {
                        Integer num2;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("preload resource success: ");
                        sb2.append(str4);
                        sb2.append(", loaderType=");
                        sb2.append(i);
                        sb2.append(", time=");
                        sb2.append(i2);
                        sb2.append(" script.length=");
                        if (str3 != null) {
                            num2 = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str3));
                        } else {
                            num2 = null;
                        }
                        sb2.append(num2);
                        com.xunmeng.pinduoduo.lego.log.d.f("M2LibHolder", sb2.toString());
                        try {
                            com.xunmeng.pinduoduo.lego.a.f a4 = com.xunmeng.pinduoduo.lego.a.e.a(str3);
                            if (a4 != null) {
                                a.this.c = a4.f16740a;
                                a.this.d = a4.g;
                                a.this.f = i;
                                bs.b.c(a.this.b, a4);
                                sVar.H(true, a4.f16740a);
                            } else {
                                a.this.f = i;
                                sVar.H(false, "preload resource success, but read null");
                            }
                        } catch (Exception e) {
                            sVar.H(false, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.lego.d.f.b
                    public void g(String str3, int i, int i2, Exception exc) {
                        com.xunmeng.pinduoduo.lego.log.d.b("M2LibHolder", "preload resource failed, url is:" + str3);
                        sVar.H(false, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                    }
                };
                fVar.d(bs.this.f);
                fVar.f(bVar);
                return;
            }
            sVar.H(true, this.c);
        }
    }

    static {
        com.xunmeng.pinduoduo.lego.dependency.a.g().r("M2LibHolder", bx.f7553a);
    }

    public boolean j() {
        a[] aVarArr;
        for (a aVar : this.d) {
            if (aVar.g && aVar.f == 3) {
                return false;
            }
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ae
    public String k(int i) {
        a[] aVarArr;
        for (a aVar : this.d) {
            if (aVar.f7549a == i) {
                return aVar.c;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ae
    public String l(int i) {
        a[] aVarArr;
        for (a aVar : this.d) {
            if (aVar.f7549a == i) {
                return aVar.d;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ae
    public LePromise m(int i) {
        a[] aVarArr;
        for (a aVar : this.d) {
            if (aVar.f7549a == i) {
                return aVar.l();
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ae
    public Map<String, Long> n() {
        a[] aVarArr;
        android.support.v4.util.a aVar = new android.support.v4.util.a();
        for (a aVar2 : this.d) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(aVar, aVar2.b, Long.valueOf(aVar2.e));
        }
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ae
    public Map<Integer, Integer> o() {
        a[] aVarArr;
        android.support.v4.util.a aVar = new android.support.v4.util.a();
        for (a aVar2 : this.d) {
            if (aVar2.g && aVar2.h != null && aVar2.h.c()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(aVar, Integer.valueOf(aVar2.f7549a), Integer.valueOf(aVar2.f));
            }
        }
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ae
    public int p() {
        a[] aVarArr;
        int i = 0;
        for (a aVar : this.d) {
            if (aVar.g && aVar.h != null && aVar.h.d()) {
                i++;
            }
        }
        return i;
    }

    public LePromise q() {
        a[] aVarArr;
        LePromise p;
        LePromise lePromise = this.e;
        if (lePromise != null && lePromise.a() != LePromise.LePromiseState.LePromiseStateRejected) {
            return this.e;
        }
        ArrayList arrayList = new ArrayList(this.d.length);
        for (a aVar : this.d) {
            if (aVar.g) {
                arrayList.add(aVar.l());
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
            p = LePromise.o(arrayList);
        } else {
            p = LePromise.p(null);
        }
        this.e = p;
        return p;
    }

    public com.xunmeng.pinduoduo.lego.v8.utils.promise.s r() {
        return com.xunmeng.pinduoduo.lego.v8.utils.promise.s.G(new com.xunmeng.pinduoduo.lego.v8.utils.promise.q(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bt
            private final bs b;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.q
            public void a(com.xunmeng.pinduoduo.lego.v8.utils.promise.s sVar) {
                this.b.s(sVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(final com.xunmeng.pinduoduo.lego.v8.utils.promise.s sVar) {
        a[] aVarArr;
        ArrayList arrayList = new ArrayList(this.d.length);
        for (a aVar : this.d) {
            if (aVar.g) {
                arrayList.add(aVar.k());
            }
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
        for (int i = 0; i < u; i++) {
            ((com.xunmeng.pinduoduo.lego.v8.utils.promise.s) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i)).I(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(atomicInteger, u, sVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bu
                private final AtomicInteger b;
                private final int c;
                private final com.xunmeng.pinduoduo.lego.v8.utils.promise.s d;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                public void a(Object obj) {
                    bs.u(this.b, this.c, this.d, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = atomicInteger;
                    this.c = u;
                    this.d = sVar;
                }
            }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(sVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bv
                private final com.xunmeng.pinduoduo.lego.v8.utils.promise.s b;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                public void a(Object obj) {
                    this.b.H(false, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = sVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bs(Object[] objArr, String str, boolean z, boolean z2, boolean z3, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        this.c = objArr;
        this.f = str;
        this.g = z;
        this.h = z2;
        this.i = dVar;
        this.d = new a[objArr.length / 4];
        int i = 0;
        while (true) {
            a[] aVarArr = this.d;
            if (i < aVarArr.length) {
                int i2 = i * 4;
                aVarArr[i] = new a(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) objArr[i2]), (String) objArr[i2 + 1], (String) objArr[i2 + 2], com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) objArr[i2 + 3]), z3);
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void u(AtomicInteger atomicInteger, int i, com.xunmeng.pinduoduo.lego.v8.utils.promise.s sVar, Object obj) {
        if (atomicInteger.incrementAndGet() == i) {
            sVar.H(true, com.pushsdk.a.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void v() {
        String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.lib_lru_max_size", com.pushsdk.a.d);
        PLog.logI("M2LibHolder", "lego.lib_lru_max_size " + v, "0");
        if (TextUtils.isEmpty(v)) {
            return;
        }
        try {
            final int parseInt = Integer.parseInt(v);
            if (parseInt != 20) {
                com.xunmeng.pinduoduo.lego.dependency.a.g().af("M2LibHolder", new Runnable(parseInt) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bw

                    /* renamed from: a  reason: collision with root package name */
                    private final int f7552a;

                    @Override // java.lang.Runnable
                    public void run() {
                        bs.b.a(this.f7552a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7552a = parseInt;
                    }
                });
            }
        } catch (Exception e) {
            PLog.w("M2LibHolder", "parseInt failed", e);
        }
    }
}
