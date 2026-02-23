package com.xunmeng.pinduoduo.timeline.new_moments.base;

import com.xunmeng.pinduoduo.social.common.util.ci;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public final transient com.xunmeng.pinduoduo.timeline.c.j f23886a;
    public final transient com.xunmeng.pinduoduo.social.new_moments.b.a b;

    public void f() {
        int d = d(0);
        int itemCount = this.f23886a.getItemCount();
        if (ci.O()) {
            if (d >= itemCount) {
                return;
            }
        } else if (d == itemCount - 1) {
            return;
        }
        this.f23886a.notifyItemRangeChanged(d, itemCount - d);
    }

    public int c() {
        int al = this.f23886a.al();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f23886a.ai());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if (aVar != null) {
                if (aVar.equals(this.b)) {
                    return al;
                }
                al += aVar.d();
            }
        }
        return al;
    }

    public void e() {
        this.f23886a.notifyItemRangeChanged(d(0), this.b.d());
    }

    public o(com.xunmeng.pinduoduo.timeline.c.j jVar, com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        this.f23886a = jVar;
        this.b = aVar;
    }

    public int d(int i) {
        return c() + i;
    }
}
