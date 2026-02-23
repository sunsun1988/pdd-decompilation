package com.xunmeng.pinduoduo.floatwindow.external;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDFloatWindow {
    @JsInterface(threadMode = JsThreadMode.UI_AND_WAIT)
    public void action(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Logger.logI(a.d, "\u0005\u00073uG", "0");
        com.aimi.android.hybrid.j.a.a().action(bridgeRequest.getData(), iCommonCallBack);
    }

    @JsInterface(threadMode = JsThreadMode.UI_AND_WAIT)
    public void queryFloatReminder(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Logger.logI(a.d, "\u0005\u00073uH", "0");
        com.aimi.android.hybrid.j.a.a().queryFloatReminder(bridgeRequest.getData(), iCommonCallBack);
    }

    @JsInterface(threadMode = JsThreadMode.UI_AND_WAIT)
    public void resetFloat(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Logger.logI(a.d, "\u0005\u00073v4", "0");
        com.aimi.android.hybrid.j.a.a().resetFloat(bridgeRequest.getData(), iCommonCallBack);
    }
}
