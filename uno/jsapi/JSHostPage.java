package com.xunmeng.pinduoduo.uno.jsapi;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.d;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSHostPage {
    private Page page;

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getData(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        d L = this.page.L();
        if (L == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075t6", "0");
            iCommonCallBack.invoke(60100, null);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075t7\u0005\u0007%s", "0", this.page.L());
        L.b(this.page, bridgeRequest, iCommonCallBack);
    }

    public JSHostPage(Page page) {
        this.page = page;
    }
}
