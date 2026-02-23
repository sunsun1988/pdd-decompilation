package com.xunmeng.pinduoduo.third_party_web.c;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private com.xunmeng.pinduoduo.third_party_web.g b;
    private CustomWebView c;

    private void d(JSONObject jSONObject) {
        if (TextUtils.equals(jSONObject.optString("type"), "redirect")) {
            e(jSONObject);
        }
    }

    private void e(JSONObject jSONObject) {
        String e = this.b.e();
        if (!com.xunmeng.pinduoduo.web.thirdparty.c.a(e)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000757i\u0005\u0007%s", "0", e);
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        if (optJSONObject != null && optJSONObject.has(BaseFragment.EXTRA_KEY_PUSH_URL)) {
            String optString = optJSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
            if (TextUtils.isEmpty(optString)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000757k\u0005\u0007%s", "0", optString);
                return;
            } else if (!com.xunmeng.pinduoduo.web.thirdparty.c.a(optString) && com.xunmeng.pinduoduo.web.thirdparty.c.g(optString)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000757l", "0");
                RouterService.getInstance().go(this.b.g(), e, null);
                return;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000757Q\u0005\u0007%s", "0", optString);
                this.b.h(optString);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757j\u0005\u0007%s", "0", optJSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Logger.logI("TPW.PDDThirdPartyBridge", "receive Message : " + jSONObject, "0");
            d(jSONObject);
        } catch (Throwable th) {
            Logger.i("TPW.PDDThirdPartyBridge", "postMessage exception", th);
        }
    }

    public c(com.xunmeng.pinduoduo.third_party_web.g gVar, CustomWebView customWebView) {
        this.b = gVar;
        this.c = customWebView;
    }

    @JavascriptInterface
    public void postMessage(final String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000757h", "0");
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("PDDThirdPartyBridge#postMessage", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.third_party_web.c.d

                /* renamed from: a  reason: collision with root package name */
                private final c f22774a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22774a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22774a = this;
                    this.b = str;
                }
            });
        }
    }
}
