package com.xunmeng.pinduoduo.base_pinbridge;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMUser {
    public static com.android.efix.a efixTag;
    private final String TAG = "AMUser";

    private String getPageType(PageStack pageStack) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{pageStack}, this, efixTag, false, 21230);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str2 = pageStack.page_type;
        if (com.xunmeng.pinduoduo.api_router.a.a.a().y().contains(pageStack.page_type)) {
            if (!TextUtils.isEmpty(pageStack.page_url)) {
                str = r.a(pageStack.page_url).getPath();
            } else {
                str = com.pushsdk.a.d;
            }
            if (str != null && str.startsWith("/")) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
            }
            return str;
        }
        return str2;
    }

    @JsInterface
    public void info(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 21226).f1422a) {
            return;
        }
        String g = com.aimi.android.common.auth.b.g();
        int M = com.aimi.android.common.auth.b.M();
        String N = com.aimi.android.common.auth.b.N();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", g);
        jSONObject.put("user_name", com.aimi.android.common.auth.b.v());
        jSONObject.put("type", M);
        jSONObject.put("uin", N);
        if (com.aimi.android.common.auth.b.K()) {
            jSONObject.put("login_time", com.aimi.android.common.auth.b.V() / 1000);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void setAccessToken(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 21225).f1422a) {
            return;
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void setType(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 21231).f1422a) {
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }
}
