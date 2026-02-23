package com.xunmeng.pinduoduo.social.common.util;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.util.cf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class cf {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22140a;
    public static final List<Object> b = new ArrayList(0);
    public static final boolean c = AbTest.instance().isFlowControl("ab_timeline_enable_check_size_for_cache_6150", true);
    private final List<i> A = new ArrayList();
    private boolean B;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface c {
        boolean a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface d {
        int a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface e {
        int c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class i {
        public static com.android.efix.a b;
        int c;
        e d;
        boolean e;
        i g;
        i h;
        boolean i;
        boolean k;
        public j o;
        List<h> f = new ArrayList();
        List<m> j = new ArrayList();
        int l = -1;
        SparseArray<Integer> m = new SparseArray<>();
        List<Integer> n = new ArrayList();

        private int B(int i, int i2, int i3) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, b, false, 23348);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            while (i < i2) {
                int i4 = (i + i2) / 2;
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, i4)) > i3) {
                    i2 = i4;
                } else {
                    i = i4 + 1;
                }
            }
            return i2;
        }

        private int a(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 23346);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            j jVar = this.o;
            if (jVar == null) {
                return -1;
            }
            if (jVar.b > i) {
                if (this.o.c <= i) {
                    return this.o.f22145a;
                }
                if (this.o.f22145a > 1 && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, this.o.f22145a - 2)) <= i) {
                    return this.o.f22145a - 1;
                }
            } else if (this.o.f22145a < com.xunmeng.pinduoduo.aop_defensor.l.u(this.n) - 1 && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, this.o.f22145a + 1)) > i) {
                return this.o.f22145a + 1;
            }
            return -1;
        }

        public void p() {
            if (com.android.efix.d.c(new Object[0], this, b, false, 23344).f1422a) {
                return;
            }
            this.l = -1;
            this.m.clear();
            this.n.clear();
            this.o = null;
        }

        public boolean q() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23345);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this.n.isEmpty()) {
                return false;
            }
            return cf.c || com.xunmeng.pinduoduo.aop_defensor.l.u(this.n) == this.d.c();
        }

        public j r(int i) {
            int i2 = 0;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 23347);
            if (c.f1422a) {
                return (j) c.b;
            }
            int a2 = a(i);
            if (a2 == -1) {
                a2 = B(0, com.xunmeng.pinduoduo.aop_defensor.l.u(this.n) - 1, i);
            }
            if (a2 >= 0 && a2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.n)) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, a2)) <= i) {
                    return null;
                }
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, a2));
                if (a2 != 0) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.n, a2 - 1));
                }
                j jVar = new j(a2, b2, i2);
                this.o = jVar;
                return jVar;
            }
            PLog.logE("Pdd.SectionItemFlex", "error in findSectionOffsetAndLastCountUseCache, result: " + a2 + " sectionIndexList.size(): " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.n), "0");
            return null;
        }

        public void t(int i, c cVar) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), cVar}, this, b, false, 23353).f1422a) {
                return;
            }
            this.i = true;
            this.j.add(new m(this.c, i, cVar));
        }

        public void u(int i, d dVar) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), dVar}, this, b, false, 23359).f1422a) {
                return;
            }
            this.e = true;
            this.f.add(new h(i, dVar));
        }

        public void v(int i, int i2, final d dVar) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), dVar}, this, b, false, 23361).f1422a) {
                return;
            }
            this.e = true;
            final m w = w(i);
            if (w != null) {
                this.f.add(new h(i2, new d(w, dVar) { // from class: com.xunmeng.pinduoduo.social.common.util.ch
                    private final cf.m b;
                    private final cf.d c;

                    @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
                    public int a(int i3) {
                        return cf.i.A(this.b, this.c, i3);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = w;
                        this.c = dVar;
                    }
                }));
                return;
            }
            throw new IllegalArgumentException("subSecType: " + i + " does not exist.");
        }

        public m w(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 23362);
            if (c.f1422a) {
                return (m) c.b;
            }
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j); i2++) {
                m mVar = (m) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i2);
                if (mVar.b == i) {
                    return mVar;
                }
            }
            return null;
        }

        public int x() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23364);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            return this.d.c();
        }

        public int y() {
            e eVar;
            e eVar2;
            int i;
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23368);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            if (this.k && (i = this.l) != -1) {
                return i;
            }
            i iVar = this.g;
            if (iVar == null || (eVar2 = iVar.d) == null || eVar2.c() <= 0) {
                i iVar2 = this.h;
                if (iVar2 == null || (eVar = iVar2.d) == null || eVar.c() > 0) {
                    int c2 = this.d.c();
                    if (this.e) {
                        int i2 = 0;
                        for (int i3 = 0; i3 < c2; i3++) {
                            i2 += z(i3);
                            if (this.k) {
                                if (i3 == 0) {
                                    this.n.clear();
                                }
                                this.n.add(Integer.valueOf(i2));
                            }
                        }
                        c2 = i2;
                    }
                    if (this.k) {
                        this.l = c2;
                    }
                    return c2;
                }
                return 0;
            }
            return 0;
        }

        public int z(int i) {
            Integer num;
            int i2 = 1;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 23370);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            if (i >= this.d.c()) {
                return 0;
            }
            if (this.k && (num = this.m.get(i)) != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) >= 0) {
                return com.xunmeng.pinduoduo.aop_defensor.p.b(num);
            }
            if (this.e) {
                i2 = 0;
                for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f); i3++) {
                    i2 += ((h) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i3)).d(i);
                }
            } else if (this.d.c() <= 0) {
                i2 = 0;
            }
            if (this.k) {
                this.m.put(i, Integer.valueOf(i2));
            }
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ int A(m mVar, d dVar, int i) {
            if (mVar.c.a(i)) {
                return dVar.a(i);
            }
            return 0;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof i) && this.c == ((i) obj).c) {
                return true;
            }
            return false;
        }

        public i(int i, e eVar) {
            this.c = i;
            this.d = eVar;
        }

        public void s(boolean z) {
            this.k = z;
        }
    }

    private i C(int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23384);
        if (c2.f1422a) {
            return (i) c2.b;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.A);
        while (V.hasNext()) {
            i iVar = (i) V.next();
            if (iVar.c == i2) {
                return iVar;
            }
        }
        return null;
    }

    private int D(int i2, i iVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), iVar}, this, f22140a, false, 23385);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        j F = F(i2, iVar);
        if (F == null) {
            return -1;
        }
        int i3 = F.c;
        for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(iVar.f); i4++) {
            h hVar = (h) com.xunmeng.pinduoduo.aop_defensor.l.y(iVar.f, i4);
            i3 += hVar.d(F.f22145a);
            if (i3 > i2) {
                return hVar.b;
            }
        }
        return -1;
    }

    private int E(int i2, i iVar) {
        int i3 = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), iVar}, this, f22140a, false, 23397);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        j F = F(i2, iVar);
        if (F == null) {
            return -1;
        }
        int i4 = F.c;
        while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(iVar.f)) {
            int d2 = ((h) com.xunmeng.pinduoduo.aop_defensor.l.y(iVar.f, i3)).d(F.f22145a) + i4;
            if (d2 > i2) {
                return i2 - i4;
            }
            i3++;
            i4 = d2;
        }
        return -1;
    }

    private j F(int i2, i iVar) {
        int i3 = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), iVar}, this, f22140a, false, 23398);
        if (c2.f1422a) {
            return (j) c2.b;
        }
        if (this.B && iVar.q()) {
            return iVar.r(i2);
        }
        int i4 = 0;
        while (i3 < iVar.x()) {
            int z = iVar.z(i3) + i4;
            if (z > i2) {
                iVar.o = new j(i3, z, i4);
                return iVar.o;
            }
            i3++;
            i4 = z;
        }
        return null;
    }

    public void d() {
        if (!com.android.efix.d.c(new Object[0], this, f22140a, false, 23338).f1422a && this.B) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.A);
            while (V.hasNext()) {
                ((i) V.next()).p();
            }
        }
    }

    public cf e(boolean z, RecyclerView.Adapter adapter) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), adapter}, this, f22140a, false, 23340);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        this.B = z;
        if (z) {
            adapter.registerAdapterDataObserver(new RecyclerView.b() { // from class: com.xunmeng.pinduoduo.social.common.util.cf.1
                public static com.android.efix.a g;

                @Override // android.support.v7.widget.RecyclerView.b
                public void a() {
                    if (com.android.efix.d.c(new Object[0], this, g, false, 23333).f1422a) {
                        return;
                    }
                    cf.this.d();
                }

                @Override // android.support.v7.widget.RecyclerView.b
                public void b(int i2, int i3) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, g, false, 23349).f1422a) {
                        return;
                    }
                    cf.this.d();
                }

                @Override // android.support.v7.widget.RecyclerView.b
                public void c(int i2, int i3, Object obj) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), obj}, this, g, false, 23350).f1422a) {
                        return;
                    }
                    cf.this.d();
                }

                @Override // android.support.v7.widget.RecyclerView.b
                public void d(int i2, int i3) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, g, false, 23351).f1422a) {
                        return;
                    }
                    cf.this.d();
                }

                @Override // android.support.v7.widget.RecyclerView.b
                public void e(int i2, int i3) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, g, false, 23352).f1422a) {
                        return;
                    }
                    cf.this.d();
                }

                @Override // android.support.v7.widget.RecyclerView.b
                public void f(int i2, int i3, int i4) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Integer(i4)}, this, g, false, 23360).f1422a) {
                        return;
                    }
                    cf.this.d();
                }
            });
        }
        return this;
    }

    public void f(com.xunmeng.pinduoduo.social.common.c.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, f22140a, false, 23342).f1422a) {
            return;
        }
        cVar.n(new com.xunmeng.pinduoduo.social.common.c.b(this) { // from class: com.xunmeng.pinduoduo.social.common.util.cg
            private final cf b;

            @Override // com.xunmeng.pinduoduo.social.common.c.b
            public void a(com.xunmeng.pinduoduo.social.common.c.c cVar2) {
                this.b.z(cVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public cf g(int i2, Collection collection) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), collection}, this, f22140a, false, 23343);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        this.A.add(new a(i2, new b(collection), collection));
        return this;
    }

    public cf h(int i2, ICondition iCondition) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), iCondition}, this, f22140a, false, 23356);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        this.A.add(new i(i2, new g(iCondition)));
        return this;
    }

    public cf i(int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23357);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        this.A.add(new i(i2, new l()));
        return this;
    }

    public cf j(int i2, int i3, c cVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), cVar}, this, f22140a, false, 23358);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.t(i3, cVar);
        }
        return this;
    }

    public cf k(int i2, int i3, c cVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), cVar}, this, f22140a, false, 23367);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.u(i3, new f(cVar));
        }
        return this;
    }

    public cf l(int i2, int i3, d dVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), dVar}, this, f22140a, false, 23369);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.u(i3, dVar);
        }
        return this;
    }

    public cf m(int i2, int i3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, f22140a, false, 23371);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.u(i3, new k());
        }
        return this;
    }

    public cf n(int i2, int i3, int i4, c cVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Integer(i4), cVar}, this, f22140a, false, 23373);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.v(i3, i4, new f(cVar));
        }
        return this;
    }

    public cf o(int i2, int i3, int i4, d dVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Integer(i4), dVar}, this, f22140a, false, 23374);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.v(i3, i4, dVar);
        }
        return this;
    }

    public cf p(int i2, int i3, int i4) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Integer(i4)}, this, f22140a, false, 23375);
        if (c2.f1422a) {
            return (cf) c2.b;
        }
        i C = C(i2);
        if (C != null) {
            C.v(i3, i4, new k());
        }
        return this;
    }

    public void q() {
        e eVar;
        if (com.android.efix.d.c(new Object[0], this, f22140a, false, 23378).f1422a) {
            return;
        }
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A); i2++) {
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, i2);
            e eVar2 = null;
            if (iVar.g != null) {
                i C = C(iVar.g.c);
                i iVar2 = iVar.g;
                if (C != null) {
                    eVar = C.d;
                } else {
                    eVar = null;
                }
                iVar2.d = eVar;
            }
            if (iVar.h != null) {
                i C2 = C(iVar.h.c);
                i iVar3 = iVar.h;
                if (C2 != null) {
                    eVar2 = C2.d;
                }
                iVar3.d = eVar2;
            }
            iVar.s(this.B);
        }
    }

    public int r() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f22140a, false, 23379);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A); i3++) {
            i2 += ((i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, i3)).y();
        }
        return i2;
    }

    public int s(int i2) {
        int i3 = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23380);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i4 = 0;
        while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A)) {
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, i3);
            int y = iVar.y() + i4;
            if (y > i2) {
                if (iVar.e) {
                    return D(i2 - i4, iVar);
                }
                return iVar.c;
            }
            i3++;
            i4 = y;
        }
        return -1;
    }

    public int t(int i2, int i3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3)}, this, f22140a, false, 23381);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i4 = 0;
        for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A); i5++) {
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, i5);
            if (iVar.c == i2) {
                for (int i6 = 0; i6 < i3; i6++) {
                    i4 += iVar.z(i6);
                }
                return i4;
            }
            i4 += iVar.y();
        }
        return -1;
    }

    public int u(int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23382);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return t(i2, 0);
    }

    public int v(int i2) {
        int u;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23383);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        i C = C(i2);
        if (C == null || (u = u(i2)) == -1) {
            return -1;
        }
        return u + C.y();
    }

    public int w(int i2) {
        int i3 = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23386);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i4 = 0;
        while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A)) {
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, i3);
            int y = iVar.y() + i4;
            if (y > i2) {
                j F = F(i2 - i4, iVar);
                if (F == null) {
                    return -1;
                }
                return F.f22145a;
            }
            i3++;
            i4 = y;
        }
        return -1;
    }

    public int x(int i2, int i3, int i4) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), new Integer(i4)}, this, f22140a, false, 23388);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int t = t(i2, i4);
        i C = C(i2);
        if (t != -1 && C != null && C.e) {
            if (i4 >= C.x()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000750C", "0");
                return -1;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < com.xunmeng.pinduoduo.aop_defensor.l.u(C.f); i6++) {
                h hVar = (h) com.xunmeng.pinduoduo.aop_defensor.l.y(C.f, i6);
                if (hVar.b == i3) {
                    return t + i5;
                }
                i5 += hVar.d(i4);
            }
        }
        return -1;
    }

    public int y(int i2) {
        int i3 = 0;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f22140a, false, 23396);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int i4 = 0;
        while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.A)) {
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.A, i3);
            int y = iVar.y() + i4;
            if (y > i2 && iVar.e) {
                return E(i2 - i4, iVar);
            }
            i3++;
            i4 = y;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends i {

        /* renamed from: a  reason: collision with root package name */
        Collection f22141a;

        public a(int i, e eVar, Collection collection) {
            super(i, eVar);
            this.f22141a = collection;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b implements e {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22142a;
        Collection b;

        @Override // com.xunmeng.pinduoduo.social.common.util.cf.e
        public int c() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22142a, false, 23334);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            Collection collection = this.b;
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        b(Collection collection) {
            this.b = collection;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class f implements d {
        public static com.android.efix.a b;
        c c;

        @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
        public int a(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 23336);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            c cVar = this.c;
            return (cVar != null && cVar.a(i)) ? 1 : 0;
        }

        f(c cVar) {
            this.c = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class g implements e {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22143a;
        ICondition b;

        @Override // com.xunmeng.pinduoduo.social.common.util.cf.e
        public int c() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22143a, false, 23337);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            ICondition iCondition = this.b;
            return (iCondition != null && iCondition.accept()) ? 1 : 0;
        }

        g(ICondition iCondition) {
            this.b = iCondition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22144a;
        int b;
        d c;

        public int d(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f22144a, false, 23339);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            return this.c.a(i);
        }

        public h(int i, d dVar) {
            this.b = i;
            this.c = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        int f22145a;
        int b;
        int c;

        public j(int i, int i2, int i3) {
            this.f22145a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class m {

        /* renamed from: a  reason: collision with root package name */
        int f22146a;
        int b;
        c c;

        public m(int i, int i2, c cVar) {
            this.f22146a = i;
            this.b = i2;
            this.c = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class k implements d {
        @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
        public int a(int i) {
            return 1;
        }

        private k() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(com.xunmeng.pinduoduo.social.common.c.c cVar) {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class l implements e {
        private l() {
        }

        @Override // com.xunmeng.pinduoduo.social.common.util.cf.e
        public int c() {
            return 1;
        }
    }
}
