package com.xunmeng.pinduoduo.event.domain;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.config.EventDomainConfig;
import com.xunmeng.pinduoduo.event.filter.Filter;
import com.xunmeng.pinduoduo.event.i.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f14638a;
    private final String l;
    private final String m;
    private boolean p;
    private boolean q;
    private Runnable s;
    private boolean w;
    private long x;
    private int y;
    private int z;
    private final String k = "Event.Domain";
    private final com.xunmeng.pinduoduo.event.entity.b n = new com.xunmeng.pinduoduo.event.entity.b();
    private final com.xunmeng.pinduoduo.event.entity.b o = new com.xunmeng.pinduoduo.event.entity.b();
    private final Set<String> r = new HashSet();
    private long t = Long.MAX_VALUE;
    private int u = 1;
    private boolean v = false;

    private void D() {
        this.s = null;
        this.u = 1;
        this.t = Long.MAX_VALUE;
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(List list, com.xunmeng.pinduoduo.event.i.f fVar) {
        boolean z;
        String str;
        if (fVar != null && fVar.d()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.l);
        if (z) {
            str = "success";
        } else {
            str = "failed";
        }
        sb.append(str);
        sb.append(", response=");
        sb.append(fVar);
        sb.append(", logs=");
        sb.append(com.xunmeng.pinduoduo.event.k.a.e(list));
        com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", sb.toString());
        this.w = false;
        if (z) {
            this.z = 0;
            this.y = 0;
            E(list);
        } else {
            if (fVar != null && fVar.f14654a >= 300) {
                this.z++;
            } else {
                this.y++;
            }
            F();
        }
        D();
    }

    private boolean A() {
        if (this.w || this.s == null) {
            return false;
        }
        int K = K();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.t;
        if (K + elapsedRealtime >= j && elapsedRealtime < j) {
            return false;
        }
        com.xunmeng.pinduoduo.event.e.a.f14645a.removeCallbacks(this.s);
        D();
        return true;
    }

    private void B() {
        if (this.n.f() + this.o.f() == 0 || this.s != null) {
            return;
        }
        Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.event.domain.d

            /* renamed from: a  reason: collision with root package name */
            private final a f14641a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14641a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14641a = this;
            }
        };
        this.s = runnable;
        this.u = J();
        int K = K();
        com.xunmeng.pinduoduo.event.h.a.b("Event.Domain", this.l + "report next after %d", Integer.valueOf(K));
        long j = (long) K;
        this.t = SystemClock.elapsedRealtime() + j;
        com.xunmeng.pinduoduo.event.e.a.f14645a.postDelayed("Event.interval", runnable, j);
    }

    private void C(String str, e.a aVar) {
        String str2;
        String str3 = this.m;
        EventDomainConfig b = com.xunmeng.pinduoduo.event.config.a.a().b(this.m);
        if (!TextUtils.isEmpty(b.getRedirectUrl())) {
            str3 = b.getRedirectUrl();
        }
        if (b.isHttpsEnabled()) {
            str2 = "https://" + str3;
        } else {
            str2 = "http://" + str3;
        }
        com.xunmeng.pinduoduo.event.i.a aVar2 = new com.xunmeng.pinduoduo.event.i.a(str2, str, new HashMap<String, String>() { // from class: com.xunmeng.pinduoduo.event.domain.Domain$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                put("tk-ext", "_ch=" + a.this.f14638a);
            }
        }, b.isGzipEnabled());
        aVar2.d = b.getEncryptLevel();
        com.xunmeng.pinduoduo.event.i.b.a(aVar2, aVar);
    }

    private void E(final List<String> list) {
        if (list != null && l.u(list) != 0) {
            this.n.b(list);
            this.o.b(list);
            com.xunmeng.pinduoduo.event.e.a.b.post("Event.delete", new Runnable(list) { // from class: com.xunmeng.pinduoduo.event.domain.e

                /* renamed from: a  reason: collision with root package name */
                private final List f14642a;

                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.event.j.a.f(this.f14642a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14642a = list;
                }
            });
            if (this.q) {
                this.r.addAll(list);
            }
            F();
        }
    }

    private void G(final int i) {
        if (i != 0 && !this.q && !this.p) {
            final int f = this.n.f() + this.o.f();
            this.q = true;
            com.xunmeng.pinduoduo.event.e.a.b.post("Event.load", new Runnable(this, i, f) { // from class: com.xunmeng.pinduoduo.event.domain.f

                /* renamed from: a  reason: collision with root package name */
                private final a f14643a;
                private final int b;
                private final int c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14643a.d(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14643a = this;
                    this.b = i;
                    this.c = f;
                }
            });
        }
    }

    private int J() {
        if (!this.v) {
            return 1;
        }
        Iterator<com.xunmeng.pinduoduo.event.entity.c> it = this.n.iterator();
        int i = -2;
        while (it.hasNext()) {
            i = Math.max(i, it.next().k());
        }
        return i;
    }

    public void b(final com.xunmeng.pinduoduo.event.entity.a aVar) {
        boolean z;
        if (aVar == null) {
            return;
        }
        EventDomainConfig b = com.xunmeng.pinduoduo.event.config.a.a().b(this.m);
        if (b.getCustomFlushIntervalControl() != null) {
            z = true;
        } else {
            z = false;
        }
        this.v = z;
        if (b.isDeprecated()) {
            if (!this.p) {
                this.p = true;
                com.xunmeng.pinduoduo.event.e.a.b.post("Event.deprecate", new Runnable(this) { // from class: com.xunmeng.pinduoduo.event.domain.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a f14639a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f14639a.j();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14639a = this;
                    }
                });
                return;
            }
            return;
        }
        this.n.e(aVar);
        com.xunmeng.pinduoduo.event.j.a.b(aVar);
        com.xunmeng.pinduoduo.event.e.a.b.post("Event.save", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.event.domain.c

            /* renamed from: a  reason: collision with root package name */
            private final a f14640a;
            private final com.xunmeng.pinduoduo.event.entity.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14640a.i(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14640a = this;
                this.b = aVar;
            }
        });
        if (this.v && aVar.k() > this.u) {
            this.u = aVar.k();
            if (A()) {
                com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", this.l + "reset timer (higher importance)");
                return;
            }
        }
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(final int i, int i2) {
        final List<? extends com.xunmeng.pinduoduo.event.entity.c> d = com.xunmeng.pinduoduo.event.j.a.d(this.m, this.f14638a, i, i2);
        com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.load", new Runnable(this, d, i) { // from class: com.xunmeng.pinduoduo.event.domain.g

            /* renamed from: a  reason: collision with root package name */
            private final a f14644a;
            private final List b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f14644a.e(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14644a = this;
                this.b = d;
                this.c = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(List list, int i) {
        if (list == null || l.u(list) < i) {
            this.p = true;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.event.entity.c cVar = (com.xunmeng.pinduoduo.event.entity.c) V.next();
                String f = cVar.f();
                if (!TextUtils.isEmpty(f)) {
                    if (!this.n.i(cVar) && !this.o.i(cVar) && !this.r.contains(f)) {
                        this.o.e(cVar);
                        arrayList.add(f);
                    } else {
                        this.p = false;
                    }
                }
            }
            com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", this.l + "get logs from db: " + com.xunmeng.pinduoduo.event.k.a.e(arrayList));
        }
        this.q = false;
        this.r.clear();
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(com.xunmeng.pinduoduo.event.entity.a aVar) {
        com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", this.l + "save logId=" + aVar.f());
        com.xunmeng.pinduoduo.event.j.a.a(aVar);
        com.xunmeng.pinduoduo.event.j.a.c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j() {
        com.xunmeng.pinduoduo.event.j.a.g(this.m);
    }

    public a(String str, int i) {
        this.l = "[" + str + ":" + i + "] ";
        this.m = str;
        this.f14638a = i;
        F();
    }

    private void F() {
        EventDomainConfig b = com.xunmeng.pinduoduo.event.config.a.a().b(this.m);
        if (b.isDeprecated()) {
            this.n.j();
            this.o.j();
            return;
        }
        int memCacheLimit = (b.getMemCacheLimit() * 2) / 3;
        int memCacheLimit2 = b.getMemCacheLimit() - memCacheLimit;
        if (this.n.f() > memCacheLimit) {
            int f = this.n.f() - memCacheLimit;
            Iterator<com.xunmeng.pinduoduo.event.entity.c> it = this.n.iterator();
            int i = f;
            while (it.hasNext()) {
                this.o.d(it.next());
                i--;
                if (i == 0) {
                    break;
                }
            }
            this.n.g(f);
        }
        if (this.o.f() > memCacheLimit2) {
            com.xunmeng.pinduoduo.event.entity.b bVar = this.o;
            bVar.h(bVar.f() - memCacheLimit2);
            this.p = false;
        } else if (this.o.f() < (memCacheLimit2 * 2) / 3) {
            G(memCacheLimit2 - this.o.f());
        }
    }

    private List<com.xunmeng.pinduoduo.event.entity.c> H() {
        int flushBulkSize = com.xunmeng.pinduoduo.event.config.a.a().b(this.m).getFlushBulkSize();
        ArrayList arrayList = new ArrayList();
        I(this.o, arrayList, I(this.n, arrayList, 0, flushBulkSize), flushBulkSize);
        return arrayList;
    }

    private int I(com.xunmeng.pinduoduo.event.entity.b bVar, List<com.xunmeng.pinduoduo.event.entity.c> list, int i, int i2) {
        int m;
        Iterator<com.xunmeng.pinduoduo.event.entity.c> it = bVar.iterator();
        while (it.hasNext()) {
            com.xunmeng.pinduoduo.event.entity.c next = it.next();
            String i3 = next.i();
            if (TextUtils.isEmpty(i3)) {
                m = 0;
            } else {
                m = l.m(i3);
            }
            if (i > 0 && i + m > i2) {
                break;
            }
            list.add(next);
            i += m + 1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int K() {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.event.domain.a.K():int");
    }

    private List<String> L(List<com.xunmeng.pinduoduo.event.entity.c> list, Filter.FilterConf filterConf) {
        if (list.isEmpty() || filterConf == null) {
            return null;
        }
        Filter filter = new Filter(filterConf);
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.event.entity.c cVar = (com.xunmeng.pinduoduo.event.entity.c) V.next();
            if (!filter.a(M(cVar), cVar.j())) {
                V.remove();
                arrayList.add(cVar.f());
            }
        }
        return arrayList;
    }

    private String M(com.xunmeng.pinduoduo.event.entity.c cVar) {
        int indexOf;
        String i = cVar.i();
        if (TextUtils.isEmpty(i) || (indexOf = i.indexOf("app_version=")) == -1) {
            return null;
        }
        int m = indexOf + l.m("app_version=");
        int indexOf2 = i.indexOf(38, m);
        if (indexOf2 == -1) {
            return i.a(i, m);
        }
        return i.b(i, m, indexOf2);
    }

    public void c() {
        if (A()) {
            com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", this.l + "reset timer (environment updated)");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        List<String> L;
        List<com.xunmeng.pinduoduo.event.entity.c> H = H();
        int u = l.u(H);
        Filter.FilterConf h = com.xunmeng.pinduoduo.event.delegate.a.h(this.m);
        if (h != null && (L = L(H, h)) != null && !L.isEmpty()) {
            com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", "total " + u + ", tracking " + l.u(H) + ", filtered " + l.u(L) + " logs " + L);
            E(L);
            if (H.isEmpty()) {
                D();
                return;
            }
        }
        String d = com.xunmeng.pinduoduo.event.k.a.d(H);
        if (TextUtils.isEmpty(d)) {
            D();
            return;
        }
        final List<String> c = com.xunmeng.pinduoduo.event.k.a.c(H);
        com.xunmeng.pinduoduo.event.h.a.a("Event.Domain", this.l + "sendRequest logs=" + com.xunmeng.pinduoduo.event.k.a.e(c));
        this.w = true;
        this.x = SystemClock.elapsedRealtime();
        C(d, new e.a(this, c) { // from class: com.xunmeng.pinduoduo.event.domain.h
            private final a b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.event.i.e.a
            public void a(com.xunmeng.pinduoduo.event.i.f fVar) {
                this.b.h(this.c, fVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c;
            }
        });
    }
}
