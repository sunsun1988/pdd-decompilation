package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.util.ac;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSPreRequest {
    private Page page;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class SetMinVersionJsApiData {
        int minVersion;
        String preRequestKey;

        boolean isDataValid() {
            if (ac.d(this.preRequestKey) || this.minVersion < 0) {
                return false;
            }
            return true;
        }

        private SetMinVersionJsApiData() {
        }
    }

    public JSPreRequest(Page page) {
        this.page = page;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setMinVersion(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        SetMinVersionJsApiData setMinVersionJsApiData = (SetMinVersionJsApiData) JSONFormatUtils.fromJson(bridgeRequest.getData(), SetMinVersionJsApiData.class);
        if (setMinVersionJsApiData != null && setMinVersionJsApiData.isDataValid()) {
            ApiPreReqCustomSetting.setMinVersion(setMinVersionJsApiData.preRequestKey, setMinVersionJsApiData.minVersion);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }
}
