package com.xunmeng.pinduoduo.social.mall.a.g;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.mall.base.a.c;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final c f22289a;
    public final com.xunmeng.pinduoduo.social.mall.a.h.a b;

    public void f() {
        int d = d(0);
        int itemCount = this.f22289a.getItemCount();
        if (d < itemCount) {
            this.f22289a.notifyItemRangeChanged(d, itemCount - d);
        }
    }

    public int c() {
        int i = this.f22289a.i();
        Iterator V = l.V(this.f22289a.y());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.mall.a.h.a aVar = (com.xunmeng.pinduoduo.social.mall.a.h.a) V.next();
            if (aVar != null) {
                if (aVar.equals(this.b)) {
                    return i;
                }
                i += aVar.d();
            }
        }
        return i;
    }

    public void e() {
        this.f22289a.notifyItemRangeChanged(d(0), this.b.d());
    }

    public a(c cVar, com.xunmeng.pinduoduo.social.mall.a.h.a aVar) {
        this.f22289a = cVar;
        this.b = aVar;
    }

    public int d(int i) {
        return c() + i;
    }
}
