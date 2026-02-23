package com.xunmeng.pinduoduo.sku.model;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.sku.c.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static Object a() {
        return StringUtil.get32UUID();
    }

    public static void b(String str, JsonElement jsonElement, String str2, String str3, String str4, String str5, Object obj, final com.xunmeng.pinduoduo.goods.sku.b bVar, String str6) {
        boolean z = false;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && (com.xunmeng.pinduoduo.sku.n.c.e(jsonElement) || com.xunmeng.pinduoduo.sku.n.c.f(jsonElement))) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074VO", "0");
            bVar.g(false);
            return;
        }
        final ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("batch_sn_list", new JSONArray((Collection) arrayList));
            jSONObject.put("mall_id", str4);
            jSONObject.put("mall_sn", str5);
            jSONObject.put("merchant_tag", "4003");
            if (!com.xunmeng.pinduoduo.sku.n.c.e(jsonElement)) {
                jSONObject.put("coupon_take_info_list", JSONFormatUtils.d(jsonElement));
                z = true;
            }
            jSONObject.put("oc_source", str3);
            jSONObject.put("page_from", str6);
        } catch (Exception e) {
            Logger.e("SkuRequestModel", e);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final boolean z2 = z;
        HttpCall.get().method("post").tag(obj).requestTimeout(com.xunmeng.pinduoduo.sku.a.c.c()).url(com.xunmeng.pinduoduo.sku.i.a.j()).header(com.xunmeng.pinduoduo.sku.i.a.a()).params(jSONObject.toString()).callback(new com.xunmeng.pinduoduo.sku.d.a<com.xunmeng.pinduoduo.sku.c.a>() { // from class: com.xunmeng.pinduoduo.sku.model.b.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku.c.a aVar) {
                bVar.g(true);
            }

            @Override // com.xunmeng.pinduoduo.sku.d.a
            public void a(int i, HttpError httpError, com.xunmeng.pinduoduo.sku.d.c cVar) {
                Logger.logI("SkuRequestModel", "[takenMultiCoupon]: onErrorWithPayload " + ((String) f.c(cVar).h(c.f20960a).j(com.pushsdk.a.d)), "0");
                bVar.g(false);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public com.xunmeng.pinduoduo.sku.c.a parseResponseString(String str7) throws Throwable {
                List<e> f;
                com.xunmeng.pinduoduo.sku.c.a aVar = (com.xunmeng.pinduoduo.sku.c.a) super.parseResponseString(str7);
                if (!z2 && (aVar == null || (f = aVar.f()) == null || f.size() != arrayList.size())) {
                    throw new IllegalArgumentException("status code is 200 but response is error");
                }
                return aVar;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074VN\u0005\u0007%s", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("SkuRequestModel", "[takenMultiCoupon]: onFailure " + ((String) f.c(exc).h(d.f20961a).j(com.pushsdk.a.d)), "0");
                bVar.g(false);
            }
        }).build().execute();
    }
}
