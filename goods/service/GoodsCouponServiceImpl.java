package com.xunmeng.pinduoduo.goods.service;

import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.model.GoodsDetailSkuDataProvider;
import com.xunmeng.pinduoduo.goods.model.aa;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsCouponServiceImpl implements IGoodsCouponService {
    @Override // com.xunmeng.pinduoduo.goods.service.IGoodsCouponService
    public boolean enableShopping(aa aaVar) {
        if (aaVar != null && GoodsDetailSkuDataProvider.isBuySupport(aaVar)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.IGoodsCouponService
    public boolean popCouponWindow(Context context, aa aaVar) {
        if (context != null && aaVar != null) {
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, "merchant_tag", "4");
            return com.xunmeng.pinduoduo.goods.e.a.b(context, aaVar, hashMap);
        }
        return false;
    }
}
