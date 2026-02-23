package com.xunmeng.pinduoduo.search.m;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.search.c;
import com.xunmeng.pinduoduo.search.k.h;
import com.xunmeng.pinduoduo.search.s.o;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements h {
    private int m = -1;
    private int n = -1;
    private boolean o = false;
    private int p = -1;
    private int q = 0;

    @Override // com.xunmeng.pinduoduo.search.k.h
    public void c(int i) {
        if (i == -1) {
            this.p = -1;
        } else if (this.p < i) {
            this.p = i;
        }
    }

    public void g() {
        this.n = -1;
        this.m = -1;
    }

    public boolean k(int i, int i2, com.xunmeng.pinduoduo.search.viewmodel.a aVar, c cVar, boolean z) {
        if (i2 > 0 && (f(i) || z)) {
            List<com.xunmeng.pinduoduo.search.entity.b.a> d = aVar.d();
            int u = l.u(d);
            if (z) {
                if (o.c() && !aVar.ae()) {
                    i = Math.max(this.n, 0);
                } else {
                    i = this.n + 1;
                }
            }
            com.xunmeng.pinduoduo.search.entity.b.a R = aVar.R(i);
            if (R != null) {
                int lastIndexOf = d.lastIndexOf(R);
                aVar.S(i);
                i = lastIndexOf;
            }
            if (z) {
                i = this.p + 1;
            }
            int i3 = u - i;
            if (i3 >= 0 && i >= 0) {
                d.subList(i, u).clear();
                cVar.notifyItemRangeRemoved(i + cVar.O(), i3);
            }
            if (z) {
                aVar.T();
            }
            this.o = false;
            return true;
        }
        this.o = true;
        return false;
    }

    public void l(Map<String, String> map, int i) {
        if (i != 1 && this.o) {
            l.I(map, "discard_flag", "true");
        }
        this.o = false;
    }

    @Override // com.xunmeng.pinduoduo.search.k.h
    public boolean a(int i) {
        if (this.m < i) {
            this.m = i;
            return true;
        }
        return false;
    }

    public void d(int i) {
        this.n = Math.max(i, this.n);
    }

    public boolean f(int i) {
        if (i > this.n) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.search.k.h
    public void b(int i) {
        d(i);
    }

    public void i(int i) {
        this.q = i;
    }

    public int e() {
        return this.p;
    }

    public int h() {
        return this.n;
    }

    public int j() {
        return this.q;
    }
}
