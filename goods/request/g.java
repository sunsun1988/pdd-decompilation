package com.xunmeng.pinduoduo.goods.request;

import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.model.m;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static String a(m mVar) {
        GoodsMallEntity goodsMallEntity;
        if (mVar == null || (goodsMallEntity = mVar.c) == null) {
            return com.pushsdk.a.d;
        }
        String u = mVar.u();
        String mallId = goodsMallEntity.getMallId();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("goods_id", u);
            jSONObject.put("mall_id", mallId);
            jSONArray.put("mall_active_time");
            jSONObject.put("func_points", jSONArray);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsApiHelper#createActiveTimeParams", e);
        }
        return jSONObject.toString();
    }
}
