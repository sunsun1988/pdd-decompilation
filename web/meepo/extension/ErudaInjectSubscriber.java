package com.xunmeng.pinduoduo.web.meepo.extension;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ErudaInjectSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnPageFinishedEvent {
    private boolean isInject = false;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent
    public void onPageFinished(String str) {
        FastJsWebView fastJsWebView;
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.y("network_test.inject_eruda", false)) && !this.isInject && (fastJsWebView = getFastJsWebView()) != null) {
            fastJsWebView.b("javascript:(function () { var script = document.createElement('script'); script.src=\"https://cdn.yangkeduo.com/cos_h5/js/vendor/eruda.js\"; document.body.appendChild(script); script.onload = function () { eruda.init() } })();", null);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075U1", "0");
            this.isInject = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
