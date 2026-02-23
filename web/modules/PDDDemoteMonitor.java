package com.xunmeng.pinduoduo.web.modules;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDDemoteMonitor {
    @JsInterface
    public void getNewYearActivityTimeType(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean h = NetworkDowngradeManager.e().h();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", h ? 1 : 0);
        iCommonCallBack.invoke(0, jSONObject);
    }
}
