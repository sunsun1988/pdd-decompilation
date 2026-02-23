package com.xunmeng.pinduoduo.sku.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.model.z;
import com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider;
import com.xunmeng.pinduoduo.interfaces.s;
import com.xunmeng.pinduoduo.sku.SkuManager;
import com.xunmeng.pinduoduo.sku.entity.SkuResponse;
import com.xunmeng.pinduoduo.sku.n.k;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuDataProvider implements ISkuDataProvider {
    private Postcard extra;
    private Map<String, String> paramsExtra;
    public boolean showSku;
    private a skuGoodsModel;

    public SkuDataProvider(SkuResponse skuResponse, Postcard postcard, Map<String, String> map) {
        this(skuResponse, postcard, map, null);
    }

    private boolean isInGroup(com.xunmeng.pinduoduo.interfaces.c cVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.getGroupOrderId())) {
            return false;
        }
        int status = cVar.getStatus();
        int groupRole = cVar.getGroupRole();
        return (status == -1 || status == 0) && (groupRole == 1 || groupRole == 2);
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public s[] getLisbonEvents() {
        return new s[0];
    }

    public SkuDataProvider(SkuResponse skuResponse, Postcard postcard, Map<String, String> map, SkuManager skuManager) {
        aa aaVar;
        this.showSku = true;
        GoodsResponse goods = skuResponse.getGoods();
        this.paramsExtra = map;
        if (skuManager != null) {
            aaVar = skuManager.getGoodsModel();
        } else {
            aaVar = null;
        }
        a aVar = new a(goods, map, aaVar);
        this.skuGoodsModel = aVar;
        aVar.f20959a = postcard;
        this.extra = postcard;
        this.showSku = skuResponse.getShowSku() == 1;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public boolean buySupport() {
        GoodsResponse goodsResponse;
        aa goodsModel = getGoodsModel();
        if (goodsModel != null) {
            goodsResponse = goodsModel.d();
        } else {
            goodsResponse = null;
        }
        boolean z = false;
        if (goodsResponse == null) {
            return false;
        }
        boolean z2 = !JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.sku.a.c.b(), Integer.TYPE).contains(Integer.valueOf(goodsResponse.getEvent_type()));
        if (z2 && k.l(goodsResponse, 23) && k.n(goodsResponse)) {
            z2 = false;
        }
        if (z2) {
            com.xunmeng.pinduoduo.interfaces.c groupOrderIdProvider = getGroupOrderIdProvider();
            if (groupOrderIdProvider != null && !isInGroup(groupOrderIdProvider)) {
                z = true;
            }
            z2 = z;
        }
        if (z2) {
            return goodsModel.e();
        }
        return z2;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public aa getGoodsModel() {
        return this.skuGoodsModel;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public com.xunmeng.pinduoduo.interfaces.c getGroupOrderIdProvider() {
        return this.extra;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider
    public z getHasLocalGroupProvider() {
        return null;
    }
}
