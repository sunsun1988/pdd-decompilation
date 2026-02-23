package com.xunmeng.pinduoduo.web.web_auto_refresh;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadResourceByHeraEvent;
import java.util.Map;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g implements com.xunmeng.pinduoduo.web.interceptor.a {
    public static com.android.efix.a c;
    private final Page e;

    private static Uri f(WebResourceRequest webResourceRequest) {
        Uri uri;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{webResourceRequest}, null, c, true, 18855);
        if (c2.f1422a) {
            return (Uri) c2.b;
        }
        if (webResourceRequest != null) {
            uri = webResourceRequest.getUrl();
        } else {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return uri;
    }

    private String g(Map<String, String> map) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{map}, this, c, false, 18858);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (map != null) {
            return (String) l.h(map, "Meco-Replaced-Host");
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse a(WebView webView, WebResourceRequest webResourceRequest, String str) {
        Uri f;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{webView, webResourceRequest, str}, this, c, false, 18851);
        if (c2.f1422a) {
            return (WebResourceResponse) c2.b;
        }
        if (Build.VERSION.SDK_INT >= 21 && (f = f(webResourceRequest)) != null && !webResourceRequest.isForMainFrame()) {
            FileTypeUtils.FileType a2 = FileTypeUtils.a(f.getPath());
            WebResourceResponse d = d(f.toString(), webResourceRequest, g(webResourceRequest.getRequestHeaders()), a2.mimeType);
            if (d != null) {
                Logger.logI("Uno.WebPageAutoRefreshInterceptor", "shouldInterceptRequest finished  ： " + f, "0");
                ((OnLoadResourceByHeraEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnLoadResourceByHeraEvent.class).c(this.e).e()).onLoadResourceByHera(f.toString(), a2.mimeType);
                return d;
            }
        }
        return null;
    }

    public WebResourceResponse d(String str, WebResourceRequest webResourceRequest, String str2, String str3) {
        String str4;
        boolean z = false;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, webResourceRequest, str2, str3}, this, c, false, 18845);
        if (c2.f1422a) {
            return (WebResourceResponse) c2.b;
        }
        if (!com.xunmeng.pinduoduo.web_network_tool.f.b().m() || this.e == null || webResourceRequest == null || !com.xunmeng.pinduoduo.web_network_tool.f.b().k(str3)) {
            return null;
        }
        String method = webResourceRequest.getMethod();
        String str5 = "0";
        if (!l.S("GET", method)) {
            Logger.logI("Uno.WebPageAutoRefreshInterceptor", "method not GET  method : " + method, "0");
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.xunmeng.pinduoduo.web_url_handler.b.a.u(str);
        }
        if (str2 == null) {
            str4 = com.pushsdk.a.d;
        } else {
            str4 = str2;
        }
        boolean d = com.xunmeng.basiccomponent.hera.a.a.d(str4);
        Object b = this.e.w().b("IS_AUTO_REFRESHED");
        if (b != null) {
            z = p.g((Boolean) b);
        }
        Logger.logI("Uno.WebPageAutoRefreshInterceptor", "check shouldInterceptRequest isAlreadyAutoReloadPage : " + z + " , hitBlackList : " + d + " , url : " + str + " , host : " + str2, "0");
        if (!z && !d) {
            return null;
        }
        if (!z) {
            str5 = "1";
        }
        return h.b(webResourceRequest, this.e.o(), str5);
    }

    public g(Page page) {
        this.e = page;
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse b(WebView webView, String str, String str2) {
        return null;
    }
}
