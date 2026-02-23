package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ap {
    private static JSONObject b(com.xunmeng.pinduoduo.goods.model.aa aaVar, SkuEntity skuEntity) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 != null) {
            jSONObject.put("goods_id", a2.getGoods_id());
            jSONObject.put("goods_name", a2.getGoods_name());
            jSONObject.put("goods_type", String.valueOf(a2.getGoods_type()));
            jSONObject.put("thumb_url", a2.getThumb_url());
            jSONObject.put("oversea_type", a2.getOverseaType());
        }
        GoodsMallEntity j = ab.j(aaVar);
        if (j != null) {
            jSONObject.put("mall_id", j.getMallId());
            jSONObject.put("mall_name", j.getMallName());
            jSONObject.put("mall_logo", j.getMallLogo());
        }
        if (skuEntity != null) {
            jSONObject.put("sku_id", skuEntity.getSku_id());
            jSONObject.put("sku_thumb_url", skuEntity.getThumb_url());
            List<SpecsEntity> specs = skuEntity.getSpecs();
            JSONArray jSONArray = new JSONArray();
            if (specs != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
                while (V.hasNext()) {
                    SpecsEntity specsEntity = (SpecsEntity) V.next();
                    if (specsEntity != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("spec_key", specsEntity.getKey());
                        jSONObject2.put("spec_value", specsEntity.getValue());
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("specs", jSONArray);
        }
        return jSONObject;
    }

    private static void c(Context context) {
        if (context == null) {
            return;
        }
        Message0 message0 = new Message0("ORDER_FORWARDER_HELPER_ENTER_ORDER_MSG");
        message0.put("hash_code", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(context)));
        MessageCenter.getInstance().send(message0);
    }

    public static void a(Context context, String str, com.xunmeng.pinduoduo.goods.model.aa aaVar, Map<String, String> map, SkuEntity skuEntity) {
        String str2;
        ForwardProps forwardProps;
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 != null) {
            str2 = a2.getDetailToOrderUrl();
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            Uri a3 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
            Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(str2).buildUpon();
            if (!TextUtils.isEmpty(a3.getQuery())) {
                for (String str3 : a3.getQueryParameterNames()) {
                    if (!TextUtils.isEmpty(str3)) {
                        buildUpon.appendQueryParameter(str3, com.xunmeng.pinduoduo.aop_defensor.q.a(a3, str3));
                    }
                }
            }
            str = buildUpon.toString();
            forwardProps = com.xunmeng.pinduoduo.router.e.C(str);
        } else {
            forwardProps = new ForwardProps(str);
            forwardProps.setType("web");
        }
        String props = forwardProps.getProps();
        if (props == null) {
            props = "{}";
        }
        try {
            JSONObject a4 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
            a4.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
            a4.put("pre_render_props", b(aaVar, skuEntity));
            forwardProps.setProps(a4.toString());
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.OrderForwarderHelper#forward", e);
        }
        c(context);
        u.b(context, forwardProps, map);
    }
}
