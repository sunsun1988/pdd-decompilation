package com.xunmeng.pinduoduo.favbase.n;

import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.SortModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class x {
    private static List<SortModel> g = new ArrayList();
    private static final Object h = new Object();
    private static Comparator<SortModel> i = y.f15213a;

    private static int j(String str) {
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(e()); i2++) {
            SortModel sortModel = (SortModel) com.xunmeng.pinduoduo.aop_defensor.l.y(e(), i2);
            if (sortModel != null && com.xunmeng.pinduoduo.aop_defensor.l.R(sortModel.goodsId, str)) {
                return i2;
            }
        }
        return -1;
    }

    private static int k(String str) {
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(e()); i2++) {
            SortModel sortModel = (SortModel) com.xunmeng.pinduoduo.aop_defensor.l.y(e(), i2);
            if (sortModel != null && com.xunmeng.pinduoduo.aop_defensor.l.R(sortModel.skuId, str)) {
                return i2;
            }
        }
        return -1;
    }

    public static void a(com.xunmeng.pinduoduo.favbase.model.f fVar) {
        synchronized (h) {
            if (fVar.T()) {
                int j = j(fVar.b);
                if (j >= 0) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(e());
                    while (V.hasNext()) {
                        SortModel sortModel = (SortModel) V.next();
                        if (sortModel != null && com.xunmeng.pinduoduo.aop_defensor.l.R(sortModel.goodsId, fVar.b)) {
                            V.remove();
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
                    while (V2.hasNext()) {
                        arrayList.add(new SortModel(fVar, (SkuInfo) V2.next()));
                    }
                    Collections.sort(arrayList, i);
                    e().addAll(j, arrayList);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
                    while (V3.hasNext()) {
                        arrayList2.add(new SortModel(fVar, (SkuInfo) V3.next()));
                    }
                    Collections.sort(arrayList2, i);
                    e().addAll(arrayList2);
                }
            } else {
                c(fVar);
            }
        }
    }

    public static void b(SkuInfo skuInfo) {
        synchronized (h) {
            int k = k(skuInfo.getSkuId());
            if (k >= 0) {
                e().remove(k);
            }
        }
    }

    public static void c(com.xunmeng.pinduoduo.favbase.model.f fVar) {
        synchronized (h) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(e());
            while (V.hasNext()) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(((SortModel) V.next()).goodsId, fVar.b)) {
                    V.remove();
                }
            }
        }
    }

    public static List<SortModel> e() {
        if (g == null) {
            g = new ArrayList();
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int f(SortModel sortModel, SortModel sortModel2) {
        return ((int) sortModel2.skuPrice) - ((int) sortModel.skuPrice);
    }

    public static void d() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(e()) > 0) {
            e().clear();
        }
    }
}
