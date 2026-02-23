package com.xunmeng.pinduoduo.goods.model.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends a {
    SkuItem m;

    public static List<? extends a> n(aq aqVar) {
        ArrayList arrayList = new ArrayList();
        if (aqVar.b != null && aqVar.c != null) {
            int u = l.u(aqVar.b);
            for (int i = 0; i < u; i++) {
                d dVar = new d();
                dVar.m = (SkuItem) l.y(aqVar.b, i);
                dVar.c = aqVar.n(i);
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.a.a
    int j() {
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.a.b
    public String k() {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.goods.model.a.b
    public int l() {
        return 0;
    }
}
