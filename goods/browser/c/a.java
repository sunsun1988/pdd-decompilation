package com.xunmeng.pinduoduo.goods.browser.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.d;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ag;
import com.xunmeng.pinduoduo.goods.util.aw;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f15701a;
    public d b;
    public m c;
    private GoodsEntity g;

    public void d(JSONObject jSONObject) {
        String goods_id;
        if (jSONObject == null) {
            return;
        }
        ISkuDataProvider b = com.xunmeng.pinduoduo.goods.sku.a.a().b(jSONObject.optInt("goods_plugin_sku_data_key", -1));
        if (b != null && (b.getGoodsModel() instanceof m)) {
            m mVar = (m) b.getGoodsModel();
            this.c = mVar;
            GoodsResponse a2 = ab.a(mVar);
            this.g = a2;
            this.f15701a = (String) f.c(a2).h(b.f15702a).j(com.pushsdk.a.d);
            AppShareChannel appShareChannel = AppShareChannel.T_WX_IMAGE;
            m mVar2 = this.c;
            GoodsEntity goodsEntity = this.g;
            if (goodsEntity == null) {
                goods_id = com.pushsdk.a.d;
            } else {
                goods_id = goodsEntity.getGoods_id();
            }
            d l = d.l(com.pushsdk.a.d, aw.j(appShareChannel, mVar2, goods_id), 10014, false, this.f15701a);
            this.b = l;
            l.n(com.pushsdk.a.d, ag.G(this.c));
            return;
        }
        Logger.logI("GoodsPhotoBrowseFragment", "[parseGoodsPluginError]" + jSONObject.toString(), "0");
    }

    public String e() {
        GoodsEntity goodsEntity = this.g;
        if (goodsEntity != null) {
            return goodsEntity.getGoods_id();
        }
        return com.pushsdk.a.d;
    }

    public String f() {
        GoodsEntity goodsEntity = this.g;
        if (goodsEntity == null) {
            return com.pushsdk.a.d;
        }
        return goodsEntity.getPreviewShareLink();
    }
}
