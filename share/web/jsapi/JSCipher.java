package com.xunmeng.pinduoduo.share.web.jsapi;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSCipher {
    @JsInterface
    public void setPasteboard(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString(PayChannel.IconContentVO.TYPE_TEXT);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074T7\u0005\u0007%s", "0", optString);
        if (TextUtils.isEmpty(optString)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074T8", "0");
            iCommonCallBack.invoke(60003, null);
            return;
        }
        com.xunmeng.pinduoduo.share.web.a.a(bridgeRequest.optInt("paste_type"), optString);
        iCommonCallBack.invoke(0, null);
    }
}
