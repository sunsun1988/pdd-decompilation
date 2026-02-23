package com.xunmeng.pinduoduo.goods.dynamic.c;

import android.content.Context;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.h;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.z.l;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends n.a<GoodsDynamicSection> implements l {
    public static a c(GoodsDynamicSection goodsDynamicSection) {
        return new a(goodsDynamicSection);
    }

    public GoodsDynamicSection a() {
        return (GoodsDynamicSection) this.t;
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<GoodsDynamicSection> b(m mVar, String str) {
        return new a((GoodsDynamicSection) this.t, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        List list = (List) f.c((GoodsDynamicSection) this.t).h(b.f15727a).j(null);
        if (list == null || list.isEmpty() || !((GoodsDynamicSection) this.t).getAllowImprTrack()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.e(context, (h) V.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a(GoodsDynamicSection goodsDynamicSection) {
        this.t = goodsDynamicSection;
    }

    private a(GoodsDynamicSection goodsDynamicSection, String str) {
        super(goodsDynamicSection, str);
    }
}
