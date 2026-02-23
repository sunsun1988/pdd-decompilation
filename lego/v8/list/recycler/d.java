package com.xunmeng.pinduoduo.lego.v8.list.recycler;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.lego.v8.list.q;
import com.xunmeng.pinduoduo.lego.v8.node.Node;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends q<c> {
    private c g;

    @Override // com.xunmeng.pinduoduo.lego.v8.list.q
    /* renamed from: f */
    public void d(c cVar, int i, int i2) {
        boolean z;
        c cVar2 = this.g;
        if (cVar2 != null && cVar2 != cVar && cVar2.r) {
            this.g.e(null);
        }
        this.g = cVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Node d = cVar.d();
        this.c.d();
        this.c.f16925a = cVar.j();
        this.c.b = cVar.l();
        Object tag = this.f16924a.getTag();
        if (tag instanceof Node) {
            z = true;
            if (((Node) tag) == d && !d.isDirty()) {
                return;
            }
        } else {
            z = false;
        }
        if (d != null) {
            d.clearDirty();
            this.f16924a.b(d);
            this.f16924a.setTag(d);
        }
        this.b.by().I(cVar.b(), (float) (SystemClock.elapsedRealtime() - elapsedRealtime), z);
    }

    public d(ViewGroup viewGroup, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        super(viewGroup, cVar);
    }
}
