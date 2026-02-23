package com.xunmeng.pinduoduo.search.search_mall;

import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.search.search_mall.j;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private boolean j;
    private boolean k;
    private DynamicViewEntity l;
    private j.a m;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q.a(f(), aVar.f()) && q.a(h(), aVar.h());
    }

    public int hashCode() {
        return q.c(f(), h());
    }

    public boolean e() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    public void b(boolean z) {
        this.j = z;
    }

    public void d(boolean z) {
        this.k = z;
    }

    public void g(DynamicViewEntity dynamicViewEntity) {
        this.l = dynamicViewEntity;
    }

    public void i(j.a aVar) {
        this.m = aVar;
    }

    public boolean a() {
        return this.j;
    }

    public boolean c() {
        return this.k;
    }

    public DynamicViewEntity f() {
        return this.l;
    }

    public j.a h() {
        return this.m;
    }
}
