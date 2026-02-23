package com.xunmeng.pinduoduo.lego.v8.utils.promise;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LePromise {
    private Object G;
    private Object H;
    private List<t> I = new LinkedList();
    private List<t> J = new LinkedList();
    private LePromiseState F = LePromiseState.LePromiseStatePending;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum LePromiseState {
        LePromiseStatePending,
        LePromiseStateResolved,
        LePromiseStateRejected
    }

    private void L() {
        this.I = null;
        this.J = null;
    }

    public LePromise k(r rVar) {
        return j(rVar, null);
    }

    public LePromise l(t tVar) {
        return m(tVar, null);
    }

    public LePromise m(final t tVar, final t tVar2) {
        r rVar;
        if (tVar == null) {
            rVar = null;
        } else {
            rVar = new r(tVar) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.b

                /* renamed from: a  reason: collision with root package name */
                private final t f16944a;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.r
                public Object c(Object obj) {
                    return LePromise.z(this.f16944a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16944a = tVar;
                }
            };
        }
        return j(rVar, tVar2 != null ? new r(tVar2) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.i

            /* renamed from: a  reason: collision with root package name */
            private final t f16945a;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.r
            public Object c(Object obj) {
                return LePromise.y(this.f16945a, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16945a = tVar2;
            }
        } : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void B(r rVar, LePromise lePromise, Object obj) {
        try {
            if (rVar == null) {
                lePromise.h(obj);
            } else {
                s(lePromise, rVar.c(obj));
            }
        } catch (Exception e) {
            lePromise.h(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void C(r rVar, LePromise lePromise, Object obj) {
        try {
            if (rVar == null) {
                lePromise.g(obj);
            } else {
                s(lePromise, rVar.c(obj));
            }
        } catch (Exception e) {
            lePromise.h(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void E(Object obj) {
        if (this.F != LePromiseState.LePromiseStatePending) {
            return;
        }
        this.G = obj;
        this.F = LePromiseState.LePromiseStateResolved;
        N(this.I, this.G);
        L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void D(Object obj) {
        if (this.F != LePromiseState.LePromiseStatePending) {
            return;
        }
        this.F = LePromiseState.LePromiseStateRejected;
        this.H = obj;
        N(this.J, obj);
        L();
    }

    private static void N(List<t> list, Object obj) {
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ((t) V.next()).a(obj);
            V.remove();
        }
    }

    private static List O(SparseArray sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.get(i));
        }
        return arrayList;
    }

    public static LePromise n(final List<? extends Object> list) {
        if (list != null && !list.isEmpty()) {
            return r(new p(list) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.j

                /* renamed from: a  reason: collision with root package name */
                private final List f16946a;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
                public void c(LePromise lePromise) {
                    LePromise.x(this.f16946a, lePromise);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16946a = list;
                }
            });
        }
        return null;
    }

    public static LePromise o(final List<? extends Object> list) {
        if (list != null && !list.isEmpty()) {
            return r(new p(list) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.k

                /* renamed from: a  reason: collision with root package name */
                private final List f16947a;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
                public void c(LePromise lePromise) {
                    LePromise.v(this.f16947a, lePromise);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16947a = list;
                }
            });
        }
        return null;
    }

    public static LePromise p(final Object obj) {
        if (obj instanceof LePromise) {
            return (LePromise) obj;
        }
        return r(new p(obj) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.l

            /* renamed from: a  reason: collision with root package name */
            private final Object f16948a;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                lePromise.g(this.f16948a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16948a = obj;
            }
        });
    }

    public static LePromise q(final Object obj) {
        return r(new p(obj) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.m

            /* renamed from: a  reason: collision with root package name */
            private final Object f16949a;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                lePromise.h(this.f16949a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16949a = obj;
            }
        });
    }

    public static LePromise r(p pVar) {
        if (pVar == null) {
            return null;
        }
        LePromise lePromise = new LePromise();
        pVar.c(lePromise);
        return lePromise;
    }

    public static void s(LePromise lePromise, Object obj) {
        if (lePromise == null) {
            return;
        }
        if (lePromise == obj) {
            lePromise.D(new IllegalStateException("LePromise: TypeError"));
        } else if (obj instanceof LePromise) {
            LePromise lePromise2 = (LePromise) obj;
            if (lePromise2.a() == LePromiseState.LePromiseStatePending) {
                lePromise.getClass();
                t b = n.b(lePromise);
                lePromise.getClass();
                lePromise2.i(b, o.b(lePromise));
            } else if (lePromise2.a() == LePromiseState.LePromiseStateResolved) {
                lePromise.E(lePromise2.e());
            } else if (lePromise2.a() == LePromiseState.LePromiseStateRejected) {
                lePromise.D(lePromise2.f());
            }
        } else {
            lePromise.E(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void v(final List list, final LePromise lePromise) {
        final SparseArray sparseArray = new SparseArray(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        for (final int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            LePromise p = p(com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
            t tVar = new t(sparseArray, i, list, lePromise) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.c
                private final SparseArray b;
                private final int c;
                private final List d;
                private final LePromise e;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                public void a(Object obj) {
                    LePromise.w(this.b, this.c, this.d, this.e, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = sparseArray;
                    this.c = i;
                    this.d = list;
                    this.e = lePromise;
                }
            };
            lePromise.getClass();
            p.m(tVar, d.b(lePromise));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(final r rVar, final r rVar2, final LePromise lePromise) {
        t tVar = new t(rVar, lePromise) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.g
            private final r b;
            private final LePromise c;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                LePromise.C(this.b, this.c, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = rVar;
                this.c = lePromise;
            }
        };
        t tVar2 = new t(rVar2, lePromise) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.h
            private final r b;
            private final LePromise c;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                LePromise.B(this.b, this.c, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = rVar2;
                this.c = lePromise;
            }
        };
        if (this.F == LePromiseState.LePromiseStatePending) {
            i(tVar, tVar2);
        } else if (this.F == LePromiseState.LePromiseStateResolved) {
            tVar.a(this.G);
        } else if (this.F == LePromiseState.LePromiseStateRejected) {
            tVar2.a(this.H);
        }
    }

    public boolean b() {
        if (this.F != LePromiseState.LePromiseStatePending) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.F == LePromiseState.LePromiseStateResolved) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.F == LePromiseState.LePromiseStateRejected) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(t tVar, t tVar2) {
        this.I.add(tVar);
        this.J.add(tVar2);
    }

    public LePromise j(final r rVar, final r rVar2) {
        return r(new p(this, rVar, rVar2) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.promise.a

            /* renamed from: a  reason: collision with root package name */
            private final LePromise f16943a;
            private final r b;
            private final r d;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                this.f16943a.A(this.b, this.d, lePromise);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16943a = this;
                this.b = rVar;
                this.d = rVar2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(SparseArray sparseArray, int i, List list, LePromise lePromise, Object obj) {
        sparseArray.put(i, obj);
        if (sparseArray.size() == com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            lePromise.g(O(sparseArray));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void x(List list, LePromise lePromise) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            LePromise p = p(V.next());
            lePromise.getClass();
            t b = e.b(lePromise);
            lePromise.getClass();
            p.m(b, f.b(lePromise));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object y(t tVar, Object obj) {
        tVar.a(obj);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object z(t tVar, Object obj) {
        tVar.a(obj);
        return null;
    }

    public void g(Object obj) {
        s(this, obj);
    }

    public void h(Object obj) {
        D(obj);
    }

    public LePromiseState a() {
        return this.F;
    }

    public Object e() {
        return this.G;
    }

    public Object f() {
        return this.H;
    }
}
