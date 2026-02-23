package com.xunmeng.pinduoduo.web.modules;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web.meepo.extension.v;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppWebDevice {
    private final Page page;

    public AppWebDevice(Page page) {
        this.page = page;
    }

    @JsInterface(threadMode = JsThreadMode.WORKER)
    public void setH5LowEndDeviceInfo(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        try {
            JSONObject data = bridgeRequest.getData();
            if (data == null) {
                iCommonCallBack.invoke(60003, data);
                return;
            }
            String optString = data.optString("bizName");
            if (TextUtils.isEmpty(optString)) {
                iCommonCallBack.invoke(60003, data);
                return;
            }
            boolean optBoolean = data.optBoolean("isLowEndDevice");
            v.a().c(optBoolean, this.page.o());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075WP\u0005\u0007%s\u0005\u0007%b", "0", optString, Boolean.valueOf(optBoolean));
            iCommonCallBack.invoke(0, data);
        } catch (Exception e) {
            Logger.e("Uno.AppWebDevice", "setH5LowEndDeviceInfo", e);
            iCommonCallBack.invoke(60000, null);
        }
    }
}
