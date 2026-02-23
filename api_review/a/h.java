package com.xunmeng.pinduoduo.api_review.a;

import com.xunmeng.core.log.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static JSONObject a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("goods_id", str);
            jSONObject.put("review_id", str2);
            Logger.logI("GoodsReview.SIU", "goods_id: " + str + ", review_id: " + str2, "0");
        } catch (JSONException e) {
            Logger.logI("GoodsReview.SIU", "create rP exception" + e, "0");
        }
        return jSONObject;
    }
}
