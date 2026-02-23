package com.xunmeng.pinduoduo.web.modules;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDGoodsDetailConfig {
    @JsInterface(threadMode = JsThreadMode.UI)
    public void getDDJBParams(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(0, com.xunmeng.pinduoduo.model.b.b());
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void updateDDJBParams(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (bridgeRequest != null) {
            com.xunmeng.pinduoduo.model.b.a(bridgeRequest.getData());
        }
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(0, null);
        }
    }

    public PDDGoodsDetailConfig(Page page) {
    }
}
