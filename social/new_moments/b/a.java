package com.xunmeng.pinduoduo.social.new_moments.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.social.common.entity.NsIndexPath;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f22323a = "abs_section_" + StringUtil.get32UUID();
    private final List<ab> p = new ArrayList(0);

    public abstract List<ab> h();

    public abstract int i();

    public int d() {
        return l.u(this.p);
    }

    public ab e(int i) {
        if (i >= 0 && i < l.u(this.p)) {
            return (ab) l.y(this.p, i);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return q.a(this.f22323a, ((a) obj).f22323a);
        }
        return false;
    }

    public ab g() {
        List<ab> list = this.p;
        if (list != null && !list.isEmpty()) {
            return (ab) l.y(this.p, 0);
        }
        return null;
    }

    public void b() {
        k();
        ArrayList arrayList = new ArrayList(0);
        arrayList.addAll(h());
        this.p.clear();
        this.p.addAll(arrayList);
        c();
        if (ci.bf()) {
            m();
        }
        l();
    }

    public void c() {
        boolean z;
        n();
        int u = l.u(this.p);
        for (int i = 0; i < u; i++) {
            ab abVar = (ab) l.y(this.p, i);
            abVar.u = NsIndexPath.patchIndexPath(j(), i);
            boolean z2 = true;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            abVar.v = z;
            if (i != u - 1) {
                z2 = false;
            }
            abVar.w = z2;
        }
        o();
    }

    public List<ab> f() {
        return this.p;
    }

    protected int j() {
        return 0;
    }

    protected void k() {
    }

    protected void l() {
    }

    protected void m() {
    }

    protected void n() {
    }

    protected void o() {
    }
}
