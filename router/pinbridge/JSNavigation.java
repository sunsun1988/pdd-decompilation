package com.xunmeng.pinduoduo.router.pinbridge;

import android.app.Activity;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSNavigation extends com.aimi.android.hybrid.f.c {
    @JsInterface(threadMode = JsThreadMode.UI)
    public void moveTaskToBack(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Activity activity = getActivity();
        JSONObject jSONObject = null;
        if (activity != null && isVisible()) {
            if (bridgeRequest.optInt("need_finish", 0) == 1) {
                activity.finish();
            }
            activity.moveTaskToBack(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hk", "0");
            iCommonCallBack.invoke(0, null);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074HK", "0");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("msg", "页面不可见");
        } catch (JSONException e) {
            Logger.i("Router.JSNavigation", e);
        }
        if (!com.xunmeng.pinduoduo.router.utils.a.M()) {
            jSONObject = jSONObject2;
        }
        iCommonCallBack.invoke(60000, jSONObject);
    }
}
