package com.xunmeng.pinduoduo.mall.combiner_order;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.e;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static z a(e.d dVar, String str, String str2, boolean z, int i) {
        SkuEntity skuEntity = new SkuEntity();
        skuEntity.setGoods_id(str);
        skuEntity.setQuantity(dVar.b());
        skuEntity.setSku_id(String.valueOf(dVar.a()));
        skuEntity.setGroup_price(dVar.c());
        skuEntity.setThumb_url(dVar.d());
        skuEntity.setIs_onsale(dVar.e() ? 1 : 0);
        List<e.c> g = dVar.g();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(g);
        while (V.hasNext()) {
            e.c cVar = (e.c) V.next();
            SpecsEntity specsEntity = new SpecsEntity();
            specsEntity.setSpec_key(cVar.a());
            specsEntity.setSpec_value(cVar.b());
            arrayList.add(specsEntity);
        }
        skuEntity.setSpecs(arrayList);
        z zVar = new z(skuEntity, dVar.f(), str, str2, i);
        zVar.f(z);
        return zVar;
    }

    public static List<z> b(List<e.d> list, String str, String str2, boolean z, int i) {
        CollectionUtils.removeNull(list);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                arrayList.add(a((e.d) V.next(), str, str2, z, i));
            }
        }
        return arrayList;
    }
}
