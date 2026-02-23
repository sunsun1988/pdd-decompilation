package com.xunmeng.pinduoduo.share.web.jsapi;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.share.web.WebShare;
import com.xunmeng.pinduoduo.share.web.t;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMShare extends Abs implements OnDestroyEvent {
    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ti", "0");
        this.mWebShare.onDestroy();
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showSharePage(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Th", "0");
        WebShare webShare = this.mWebShare;
        t tVar = new t(bridgeRequest.getData());
        WebShare.a wrapDataProvider = wrapDataProvider(bridgeRequest);
        iCommonCallBack.getClass();
        webShare.showSharePage(tVar, wrapDataProvider, a.b(iCommonCallBack));
    }

    @Override // com.xunmeng.pinduoduo.share.web.jsapi.Abs, com.xunmeng.pinduoduo.meepo.core.base.k
    public /* bridge */ /* synthetic */ void onInitialized() {
        super.onInitialized();
    }

    public AMShare(Page page) {
        super(page);
    }
}
