package com.xunmeng.pinduoduo.android_ui_jsapi;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSAppStatus extends c {
    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void isAppForeground(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("foreground", com.xunmeng.pinduoduo.app_status.c.a());
            iCommonCallBack.invoke(0, jSONObject);
        } catch (JSONException e) {
            Logger.e("UI.JSAppStatus", e);
            iCommonCallBack.invoke(60000, null);
        }
    }
}
