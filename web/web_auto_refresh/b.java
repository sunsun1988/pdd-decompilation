package com.xunmeng.pinduoduo.web.web_auto_refresh;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements com.xunmeng.pinduoduo.web.interceptor.a {
    public static com.android.efix.a c;

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse a(WebView webView, WebResourceRequest webResourceRequest, String str) {
        Uri uri;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{webView, webResourceRequest, str}, this, c, false, 18848);
        if (c2.f1422a) {
            return (WebResourceResponse) c2.b;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            if (webResourceRequest != null) {
                uri = webResourceRequest.getUrl();
            } else {
                uri = null;
            }
            if (uri != null && !webResourceRequest.isForMainFrame()) {
                return d(uri.toString(), webResourceRequest, FileTypeUtils.a(uri.getPath()).mimeType, str);
            }
        }
        return null;
    }

    public WebResourceResponse d(String str, WebResourceRequest webResourceRequest, String str2, String str3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, webResourceRequest, str2, str3}, this, c, false, 18836);
        if (c2.f1422a) {
            return (WebResourceResponse) c2.b;
        }
        if (webResourceRequest == null || !com.xunmeng.pinduoduo.web_network_tool.f.b().q(str2)) {
            return null;
        }
        String method = webResourceRequest.getMethod();
        if (!l.S("GET", method)) {
            Logger.logI("Uno.MecoRetryInterceptor", "method not GET  method : " + method, "0");
            return null;
        } else if (!com.xunmeng.pinduoduo.aop_defensor.h.g((String) l.h(webResourceRequest.getRequestHeaders(), "Meco-Retry"))) {
            return null;
        } else {
            return h.b(webResourceRequest, str3, "2");
        }
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse b(WebView webView, String str, String str2) {
        return null;
    }
}
