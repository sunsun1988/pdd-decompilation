package com.xunmeng.pinduoduo.web.modules;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.NavigatorHelper;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMBridgeAPI {
    private boolean getJsApiV2 = com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_check_jsapi_exist_6170", true);
    private Page page;

    @JsInterface(threadMode = JsThreadMode.UI)
    public void callback(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        int optInt = bridgeRequest.optInt(Consts.ERRPR_CODE);
        JSONObject optJSONObject = bridgeRequest.optJSONObject("response");
        int optInt2 = bridgeRequest.optInt("context_id");
        ICommonCallBack c = NavigatorHelper.a().c(NavigatorHelper.a().g(bridgeRequest.optInt("call_id"), bridgeRequest.optInt("bridge_id"), optInt2));
        if (c == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (optInt == 0) {
            c.invoke(0, optJSONObject);
        } else {
            c.invoke(60000, optJSONObject);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void check(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        Object obj;
        String optString = bridgeRequest.optString("module_name");
        String optString2 = bridgeRequest.optString("method_name");
        JSONObject jSONObject = new JSONObject();
        boolean z = true;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075WY\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2);
        com.aimi.android.hybrid.b.a t = this.page.t();
        if (this.getJsApiV2) {
            obj = t.i().j(optString, optString2);
        } else {
            Object g = t.i().g(optString);
            if (g == null && !TextUtils.isEmpty(optString2)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00075WZ\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2);
                obj = t.i().g(h.h("%s.%s", optString, optString2));
            } else {
                obj = g;
            }
        }
        jSONObject.put("exist", (obj == null || com.aimi.android.hybrid.i.d.f1165a.b(obj.getClass()).a(optString2) == null) ? false : false);
        iCommonCallBack.invoke(0, jSONObject);
    }

    public AMBridgeAPI(Page page) {
        this.page = page;
    }
}
