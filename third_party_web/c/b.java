package com.xunmeng.pinduoduo.third_party_web.c;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.third_party_web.g f22773a;
    private CustomWebView b;

    public b(com.xunmeng.pinduoduo.third_party_web.g gVar, CustomWebView customWebView) {
        this.f22773a = gVar;
        this.b = customWebView;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000756K", "0");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000756L\u0005\u0007%s", "0", jSONObject);
            String optString = jSONObject.optString("type");
            String optString2 = jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (TextUtils.equals(optString, "intercept_sensitive_api")) {
                this.f22773a.i().b(optString2);
            }
        } catch (Throwable th) {
            Logger.i("TPW.PDDPrivateBridge", "onReceivedMessage exception ", th);
        }
    }
}
