package com.xunmeng.pinduoduo.number;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.number.a.h;
import com.xunmeng.pinduoduo.number.api.NumberStatus;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final String A;
    private static final String B;
    private static final String C;

    /* renamed from: a  reason: collision with root package name */
    public static com.xunmeng.pinduoduo.number.a.e f18589a;
    public static h b;
    public static com.xunmeng.pinduoduo.number.a.c c;
    private static final String z;
    private AtomicReference<String> D;
    private List<com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c>> E;
    private Map<Integer, List<com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.b.b.b>>> F;
    public com.xunmeng.pinduoduo.number.a.b d;
    public int e;
    public boolean f;
    public String g;
    public com.xunmeng.pinduoduo.number.api.c h;
    public NumberStatus i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void x(com.xunmeng.pinduoduo.number.api.b bVar, com.xunmeng.pinduoduo.number.b.b.b bVar2) {
        if (bVar2 == null) {
            bVar.accept(null);
        } else {
            bVar.accept(bVar2.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void y(com.xunmeng.pinduoduo.number.api.b bVar, com.xunmeng.pinduoduo.number.b.b.b bVar2) {
        if (bVar2 == null) {
            bVar.accept(null);
        } else {
            bVar.accept(bVar2.g());
        }
    }

    public void j(com.xunmeng.pinduoduo.number.a.b bVar) {
        this.d = bVar;
        bVar.g = this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        this.d.a(A);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> l() {
        return this.d.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.number.api.c m() {
        return this.d.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c> bVar) {
        this.d.c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> o(int i) {
        com.xunmeng.pinduoduo.number.b.b.b d = this.d.d(i, B);
        if (d == null) {
            return null;
        }
        return d.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(int i, final com.xunmeng.pinduoduo.number.api.b<Map<String, String>> bVar) {
        this.d.e(i, B, new com.xunmeng.pinduoduo.number.api.b(bVar) { // from class: com.xunmeng.pinduoduo.number.b

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.number.api.b f18596a;

            @Override // com.xunmeng.pinduoduo.number.api.b
            public void accept(Object obj) {
                a.y(this.f18596a, (com.xunmeng.pinduoduo.number.b.b.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18596a = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> q(int i) {
        com.xunmeng.pinduoduo.number.b.b.b d = this.d.d(i, C);
        if (d == null) {
            return null;
        }
        return d.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(int i, final com.xunmeng.pinduoduo.number.api.b<Map<String, String>> bVar) {
        this.d.e(i, C, new com.xunmeng.pinduoduo.number.api.b(bVar) { // from class: com.xunmeng.pinduoduo.number.c

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.number.api.b f18603a;

            @Override // com.xunmeng.pinduoduo.number.api.b
            public void accept(Object obj) {
                a.x(this.f18603a, (com.xunmeng.pinduoduo.number.b.b.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18603a = bVar;
            }
        });
    }

    public void t(com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.api.c> bVar) {
        if (bVar != null) {
            this.E.remove(bVar);
            this.E.add(bVar);
        }
    }

    public void u(com.xunmeng.pinduoduo.number.api.c cVar) {
        Iterator V = l.V(this.E);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.number.api.b) V.next()).accept(cVar);
        }
        this.E.clear();
    }

    public void v(int i, com.xunmeng.pinduoduo.number.api.b<com.xunmeng.pinduoduo.number.b.b.b> bVar) {
        if (bVar == null) {
            return;
        }
        List list = (List) l.h(this.F, Integer.valueOf(i));
        if (list == null) {
            list = new ArrayList();
        }
        list.remove(bVar);
        list.add(bVar);
        this.F.remove(Integer.valueOf(i));
        l.I(this.F, Integer.valueOf(i), list);
    }

    public void w(int i, com.xunmeng.pinduoduo.number.b.b.b bVar) {
        List list;
        if (!this.F.containsKey(Integer.valueOf(i)) || (list = (List) l.h(this.F, Integer.valueOf(i))) == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.number.api.b) V.next()).accept(bVar);
        }
        this.F.remove(Integer.valueOf(i));
    }

    static {
        String a2 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
        z = a2;
        A = a2 + "/api/boron/v5/auth";
        B = a2 + "/api/boron/v5/login/data";
        C = a2 + "/api/boron/v5/bind/data";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i) {
        f18589a = new com.xunmeng.pinduoduo.number.a.e();
        b = new h();
        c = new com.xunmeng.pinduoduo.number.a.c();
        this.e = i;
        this.f = true;
        this.g = null;
        this.D = new AtomicReference<>(null);
        this.h = null;
        this.i = NumberStatus.NONE;
        this.E = new ArrayList();
        this.F = new HashMap();
    }

    public AtomicReference<String> s() {
        return this.D;
    }
}
