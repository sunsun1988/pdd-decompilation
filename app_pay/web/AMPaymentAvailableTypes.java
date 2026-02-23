package com.xunmeng.pinduoduo.app_pay.web;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMPaymentAvailableTypes extends c {
    private void buildResult(JSONObject jSONObject, JSONArray jSONArray) {
        try {
            jSONObject.put("types", jSONArray);
        } catch (Exception e) {
            Logger.e("Pay.AMPaymentAvailableTypes", e);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getAvailableTypes(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (iCommonCallBack == null) {
            Logger.logE(a.d, "\u0005\u00072dM", "0");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Context context = getContext();
        if (context == null) {
            buildResult(jSONObject, jSONArray);
            iCommonCallBack.invoke(0, jSONObject);
            return;
        }
        if (com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a(context)) {
            jSONArray.put(15);
        }
        buildResult(jSONObject, jSONArray);
        iCommonCallBack.invoke(0, jSONObject);
    }
}
