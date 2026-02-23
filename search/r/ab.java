package com.xunmeng.pinduoduo.search.r;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab {
    private MainSearchViewModel g;
    private com.xunmeng.pinduoduo.search.h.b h;
    private BaseFragment i;
    private List<a> j = new ArrayList();

    public void a(BaseFragment baseFragment, MainSearchViewModel mainSearchViewModel, com.xunmeng.pinduoduo.search.h.b bVar) {
        this.i = baseFragment;
        this.g = mainSearchViewModel;
        this.h = bVar;
        if (!this.j.isEmpty()) {
            this.j.clear();
        }
        this.j.add(new ad());
        this.j.add(new ae());
        this.j.add(new ac());
    }

    public void b() {
        if (this.i != null && this.g != null && this.h != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null && aVar.c()) {
                    aVar.b(this.i, this.g, this.h);
                }
            }
        }
    }

    public void c() {
        if (this.i != null && this.g != null && this.h != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null && aVar.e()) {
                    aVar.b(this.i, this.g, this.h);
                }
            }
        }
    }

    public void d() {
        if (this.i != null && this.g != null && this.h != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null && aVar.d()) {
                    aVar.b(this.i, this.g, this.h);
                }
            }
        }
    }

    public void e() {
        if (this.i != null && this.g != null && this.h != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null && aVar.f()) {
                    aVar.b(this.i, this.g, this.h);
                }
            }
        }
    }

    public void f() {
        if (this.i != null && this.g != null && this.h != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null && aVar.g()) {
                    aVar.b(this.i, this.g, this.h);
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        protected boolean f20367a = false;

        abstract void b(BaseFragment baseFragment, MainSearchViewModel mainSearchViewModel, com.xunmeng.pinduoduo.search.h.b bVar);

        public boolean c() {
            return false;
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public boolean f() {
            return false;
        }

        public boolean g() {
            return false;
        }
    }
}
