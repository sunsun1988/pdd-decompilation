package com.xunmeng.pinduoduo.mall.l;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.BottomRecPriceInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.mall.view.ah;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(Object obj, final ah ahVar, HashSet<String> hashSet, final boolean z) {
        if (hashSet.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41027);
            jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
        } catch (JSONException e) {
            Logger.e("BaseMallGoodsPricePresenter", e);
        }
        String jSONObject2 = jSONObject.toString();
        Logger.logI("BaseMallGoodsPricePresenter", "updateGoodsPrice:" + jSONObject2, "0");
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.mall.c.ah.b()).header(com.xunmeng.pinduoduo.t.a.c()).params(jSONObject2).callback(new CMTCallback<BottomRecPriceInfo>() { // from class: com.xunmeng.pinduoduo.mall.l.a.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public BottomRecPriceInfo parseResponseString(String str) throws Throwable {
                Logger.logI("BaseMallGoodsPricePresenter", "updateGoodsPrice.parseResponseString:" + str, "0");
                return (BottomRecPriceInfo) super.parseResponseString(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, BottomRecPriceInfo bottomRecPriceInfo) {
                ah.this.dg(bottomRecPriceInfo, z);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073UH", "0");
                ah.this.dg(null, z);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073UI", "0");
                ah.this.dg(null, z);
            }
        }).build().execute();
    }
}
