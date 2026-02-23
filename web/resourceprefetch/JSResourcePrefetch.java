package com.xunmeng.pinduoduo.web.resourceprefetch;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSResourcePrefetch extends com.aimi.android.hybrid.f.c {
    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.WORKER)
    public void prefetch(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763E", "0");
            iCommonCallBack.invoke(61000, null);
            return;
        }
        String optString = data.optString("page_sn");
        Logger.logI(com.pushsdk.a.d, "\u0005\u000763J\u0005\u0007%s", "0", optString);
        if (!TextUtils.isEmpty(optString)) {
            g.b().d(optString);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(61000, null);
    }
}
