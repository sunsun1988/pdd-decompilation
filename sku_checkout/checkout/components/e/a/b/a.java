package com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.b;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.sku_checkout.entity.FavMallResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void b() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fromScene", "DOWN_ORDER_PAGE_CLICK_NOTIFY");
            jSONObject2.put("subScene", "DOWN_ORDER_PAGE_UPSIDE_CELL_CLICK_NOTIFY");
            jSONObject.put("sceneInfoMap", jSONObject2);
        } catch (JSONException e) {
            Logger.e("CouponWindowModel", e);
        }
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.t()).params(jSONObject.toString()).header(c.b()).build().execute();
    }

    public static void c(boolean z, CMTCallback cMTCallback) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fromScene", "DOWN_ORDER_PAGE_CELL_CLICK_ISSUE");
            jSONObject2.put("subScene", "DOWN_ORDER_PAGE_CELL_CLICK_ISSUE");
            if (z) {
                str = "CLICK_NOTIFY_ISSUE";
            } else {
                str = "CLICK_NOTIFY";
            }
            jSONObject.put("confirmType", str);
            jSONObject.put("sceneInfoMap", jSONObject2);
        } catch (JSONException e) {
            Logger.e("CouponWindowModel", e);
        }
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.u()).callback(cMTCallback).params(jSONObject.toString()).header(c.b()).build().execute();
    }

    public void a(String str, String str2, CMTCallback<FavMallResponse> cMTCallback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", str2).put("like_from", "101003").put("batch_sn", str).put("merchant_tag", "50");
        } catch (Exception e) {
            Logger.e("CouponWindowModel", e);
        }
        HttpCall.get().tag("sku_checkout.CouponWindowPresent").method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.i()).params(jSONObject.toString()).header(c.b()).callback(cMTCallback).build().execute();
    }
}
