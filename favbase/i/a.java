package com.xunmeng.pinduoduo.favbase.i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base_pinbridge.b;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.SortModel;
import com.xunmeng.pinduoduo.favbase.model.f;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.favbase.n.w;
import com.xunmeng.pinduoduo.favbase.n.x;
import com.xunmeng.pinduoduo.router.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static String d;
    private JSONArray e = new JSONArray();
    private JSONArray f = new JSONArray();
    private int g;
    private f h;
    private String i;

    public static void c(String str) {
        try {
            String str2 = d;
            if (str2 == null && TextUtils.equals(str2, str)) {
                return;
            }
            d = str;
            b.a("H5OrderCheckoutParams").putString("OrderCheckoutFirstScreenToast", str);
        } catch (Exception e) {
            Logger.e("GoodsFav.JumpWebPay", e);
        }
    }

    public a(String str) {
        this.i = str;
    }

    public a(List<f> list, String str) throws JSONException {
        String str2;
        this.i = str;
        this.g = 0;
        PLog.logI("combinePayWay", "payList.size==" + l.u(list), "0");
        Iterator V = l.V(list);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073u9", "0");
                w.g("JumpWebPay", "has null good");
            } else {
                PLog.logI("combinePayWay", "goodsId" + fVar.b + "has" + l.u(fVar.O()) + "skuIds", "0");
                this.g = this.g + l.u(fVar.O());
                Iterator V2 = l.V(fVar.O());
                while (V2.hasNext()) {
                    SkuInfo skuInfo = (SkuInfo) V2.next();
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("like_from", fVar.i);
                    jSONObject.put("goods_id", fVar.b);
                    jSONObject.put("goods_number", skuInfo.amount);
                    jSONObject.put("sku_id", skuInfo.getSkuId());
                    jSONObject.put("group_id", fVar.x);
                    this.e.put(jSONObject);
                    jSONObject2.put("mallId", fVar.Q().getMallId());
                    jSONObject2.put("mallName", fVar.Q().getMallName());
                    jSONObject2.put("mallLogo", fVar.Q().getMallLogo());
                    jSONObject2.put("preRenderData", JSONFormatUtils.jsonElementToJSONObject(fVar.I));
                    jSONObject2.put("goodsId", fVar.b);
                    jSONObject2.put("goodsName", fVar.c);
                    jSONObject2.put("goodsNumber", skuInfo.amount);
                    jSONObject2.put("unitPrice", skuInfo.skuPrice);
                    jSONObject2.put("thumbUrl", skuInfo.getSkuThumbUrl());
                    jSONObject2.put("skuId", skuInfo.getSkuId());
                    JSONArray jSONArray = new JSONArray();
                    Iterator V3 = l.V(skuInfo.getSkuInfo());
                    while (V3.hasNext()) {
                        SpecsEntity specsEntity = (SpecsEntity) V3.next();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("spec_key", specsEntity.getKey());
                        jSONObject3.put("spec_value", specsEntity.getValue());
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject2.put("specifications", jSONArray);
                    JSONArray jSONArray2 = new JSONArray();
                    List<? extends n.c> list2 = fVar.p;
                    if (list2 != null) {
                        Iterator V4 = l.V(list2);
                        while (V4.hasNext()) {
                            n.c cVar = (n.c) V4.next();
                            if (cVar != null) {
                                jSONArray2.put(cVar.desc());
                            }
                        }
                    }
                    jSONObject2.put("tags", jSONArray2);
                    this.f.put(jSONObject2);
                }
            }
        }
        if (this.g == 1) {
            this.h = (f) l.y(list, 0);
            StringBuilder sb = new StringBuilder();
            sb.append("single sku goods, goodsName==");
            f fVar2 = this.h;
            if (fVar2 == null) {
                str2 = " is null";
            } else {
                str2 = fVar2.c;
            }
            sb.append(str2);
            PLog.logI("combinePayWay", sb.toString(), "0");
        }
    }

    public boolean a() throws JSONException {
        SkuInfo at;
        if (l.u(x.e()) != FavListModel.av(this.i)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073uA", "0");
            return false;
        }
        this.g = l.u(x.e());
        for (int i = 0; i < l.u(x.e()); i++) {
            SortModel sortModel = (SortModel) l.y(x.e(), i);
            f fVar = FavListModel.aa(this.i).get(sortModel.goodsId);
            if (fVar == null || (at = fVar.at(sortModel.skuId)) == null) {
                return false;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("like_from", fVar.i);
            jSONObject.put("goods_id", fVar.b);
            jSONObject.put("goods_number", at.amount);
            jSONObject.put("sku_id", at.getSkuId());
            jSONObject.put("group_id", fVar.x);
            this.e.put(jSONObject);
            jSONObject2.put("mallId", fVar.Q().getMallId());
            jSONObject2.put("mallName", fVar.Q().getMallName());
            jSONObject2.put("mallLogo", fVar.Q().getMallLogo());
            jSONObject2.put("goodsId", fVar.b);
            jSONObject2.put("goodsName", fVar.c);
            jSONObject2.put("goodsNumber", at.amount);
            jSONObject2.put("unitPrice", at.skuPrice);
            jSONObject2.put("thumbUrl", at.getSkuThumbUrl());
            jSONObject2.put("skuId", at.getSkuId());
            jSONObject2.put("preRenderData", JSONFormatUtils.jsonElementToJSONObject(fVar.I));
            JSONArray jSONArray = new JSONArray();
            Iterator V = l.V(at.getSkuInfo());
            while (V.hasNext()) {
                SpecsEntity specsEntity = (SpecsEntity) V.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("spec_key", specsEntity.getKey());
                jSONObject3.put("spec_value", specsEntity.getValue());
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put("specifications", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            List<? extends n.c> list = fVar.p;
            if (list != null) {
                Iterator V2 = l.V(list);
                while (V2.hasNext()) {
                    n.c cVar = (n.c) V2.next();
                    if (cVar != null) {
                        jSONArray2.put(cVar.desc());
                    }
                }
            }
            jSONObject2.put("tags", jSONArray2);
            this.f.put(jSONObject2);
        }
        if (this.g != 1) {
            return true;
        }
        f fVar2 = FavListModel.aa(this.i).get(((SortModel) l.y(x.e(), 0)).skuId);
        this.h = fVar2;
        if (fVar2 == null) {
            return false;
        }
        return true;
    }

    public void b(Context context, long j, String str, String str2) throws Exception {
        f fVar;
        c(str2);
        int i = this.g;
        if (i > 1) {
            PLog.logI("combinePayWay", "multi goods pay, payNum==" + this.g, "0");
            String uri = Uri.parse("transac_batch_checkout.html?").buildUpon().appendQueryParameter("goods_list", this.e.toString()).appendQueryParameter("source_channel", str).build().toString();
            HashMap hashMap = new HashMap(16);
            hashMap.put("goodsList", this.f);
            hashMap.put("totalPrice", Long.valueOf(j));
            JSONObject jSONObject = new JSONObject(hashMap);
            ForwardProps forwardProps = new ForwardProps(uri);
            forwardProps.setType("web");
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, uri);
            forwardProps.setProps(jSONObject.toString());
            com.xunmeng.pinduoduo.api_login.a.a.c(context, forwardProps);
        } else if (i == 1 && (fVar = this.h) != null) {
            String skuId = fVar.O().get(0).getSkuId();
            long j2 = this.h.O().get(0).amount;
            PLog.logI("combinePayWay", "single sku pay, skuId==" + skuId + ",num==" + j2, "0");
            Uri.Builder appendQueryParameter = Uri.parse("order_checkout.html?").buildUpon().appendQueryParameter("sku_id", skuId).appendQueryParameter("goods_id", this.h.b).appendQueryParameter("goods_number", String.valueOf(j2)).appendQueryParameter("source_channel", str).appendQueryParameter("refer_page_el_sn", String.valueOf(318064));
            if (!TextUtils.isEmpty(this.h.o)) {
                appendQueryParameter.appendQueryParameter("morgan_type", this.h.o);
            }
            ForwardProps C = e.C(appendQueryParameter.build().toString());
            JSONObject jSONObject2 = new JSONObject(C.getProps());
            C.setType("web");
            C.setProps(jSONObject2.toString());
            e.a(context, C, null);
        } else {
            PLog.logI("combinePayWay", "enter else case, payNum==" + this.g + "singleGood==" + this.h, "0");
            w.g("jump", "payNum==" + this.g + "singleGood==" + this.h);
        }
    }
}
