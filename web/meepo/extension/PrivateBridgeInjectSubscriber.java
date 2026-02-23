package com.xunmeng.pinduoduo.web.meepo.extension;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web.meepo.event.OnReceivedSensitiveApiEvent;
import com.xunmeng.pinduoduo.web.meepo.event.OnWebViewInitEvent;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PrivateBridgeInjectSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnWebViewInitEvent {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private Page f26010a;

        public a(Page page) {
            this.f26010a = page;
        }

        @JavascriptInterface
        public void postMessage(String str) {
            if (TextUtils.isEmpty(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vf", "0");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vg\u0005\u0007%s", "0", jSONObject);
                String optString = jSONObject.optString("type");
                String optString2 = jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                if (TextUtils.equals(optString, "intercept_sensitive_api")) {
                    ((OnReceivedSensitiveApiEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnReceivedSensitiveApiEvent.class).c(this.f26010a).e()).onReceivedData(optString2);
                }
            } catch (Throwable th) {
                Logger.i("Uno.PrivateBridgeInjectSubscriber", "onReceivedMessage exception ", th);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnWebViewInitEvent
    public void onWebViewInit(Page page) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vi", "0");
        FastJsWebView fastJsWebView = getFastJsWebView();
        if (fastJsWebView == null) {
            return;
        }
        fastJsWebView.a(new a(page), "_PDDPrivateBridge");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
