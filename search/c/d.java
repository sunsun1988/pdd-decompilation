package com.xunmeng.pinduoduo.search.c;

import android.text.TextUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("type", "detail");
            jSONObject2.put("shortName", str);
            jSONObject.put("info", jSONObject2);
            AMNotification.get().broadcast("onHighLayerClicked", jSONObject);
        } catch (Exception e) {
            PLog.logE("Search.SearchCouponUtils", l.s(e), "0");
        }
    }

    public static void c(int i, int i2, int[] iArr) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exposureIndex", i);
            jSONObject.put("clickGoodsCount", i2);
            jSONObject.put("couponConditionData", iArr);
            AMNotification.get().broadcast("onHighLayerExposure", jSONObject);
        } catch (Exception e) {
            PLog.logE("Search.SearchCouponUtils", l.s(e), "0");
        }
    }

    public static void d(Map<String, String> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "search/detail");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("query", new JSONObject(map));
            jSONObject.put("info", jSONObject2);
            AMNotification.get().broadcast("onHighLayerClicked", jSONObject);
        } catch (Exception e) {
            PLog.logE("Search.SearchCouponUtils", l.s(e), "0");
        }
    }

    public static void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("query", str);
            jSONObject.put("type", "searchChange");
            jSONObject.put("info", jSONObject2);
            AMNotification.get().broadcast("onHighLayerClicked", jSONObject);
        } catch (Exception e) {
            PLog.logE("Search.SearchCouponUtils", l.s(e), "0");
        }
    }
}
