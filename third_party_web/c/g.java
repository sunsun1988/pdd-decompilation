package com.xunmeng.pinduoduo.third_party_web.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import mecox.webkit.WebView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    private static final String e = com.xunmeng.pinduoduo.apollo.a.l().y("uno.third_web_sensitive_api_hook_js", null);
    private com.xunmeng.pinduoduo.third_party_web.g f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(WebView webView) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757K", "0");
        webView.evaluateJavascript(e, null);
    }

    private void h(Page page, String str) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url", page.o());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(page.o()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "intercept_method", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757t\u0005\u0007%s", "0", hashMap);
        com.xunmeng.pinduoduo.third_party_web.h.b(page, 15, "SensitiveApiIntercept", hashMap, page.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void c(String str) {
        AlertDialogHelper.build(this.f.g()).title(ImString.getString((int) R.string.app_third_party_sensitive_api_title)).content(com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getString((int) R.string.app_third_party_sensitive_api_message), str, this.f.e())).canceledOnTouchOutside(false).confirm().show();
    }

    public void a(final WebView webView, String str) {
        if (TextUtils.isEmpty(e)) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("TPSensitiveApiManager#onReceivedTitle", new Runnable(webView) { // from class: com.xunmeng.pinduoduo.third_party_web.c.h

            /* renamed from: a  reason: collision with root package name */
            private final WebView f22777a;

            @Override // java.lang.Runnable
            public void run() {
                g.d(this.f22777a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22777a = webView;
            }
        });
    }

    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007577\u0005\u0007%s", "0", jSONObject);
            g(jSONObject.optString("intercept_method"));
        } catch (Throwable th) {
            Logger.i("TPW.TPSensitiveApiManager", "onReceivedMessage exception ", th);
        }
    }

    public g(com.xunmeng.pinduoduo.third_party_web.g gVar) {
        this.f = gVar;
    }

    private void g(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!NewAppConfig.c() && !NewAppConfig.debuggable()) {
            h(this.f.o(), str);
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("TPSensitiveApiManager#handleInterceptMethod", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.third_party_web.c.i

                /* renamed from: a  reason: collision with root package name */
                private final g f22778a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22778a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22778a = this;
                    this.b = str;
                }
            });
        }
    }
}
