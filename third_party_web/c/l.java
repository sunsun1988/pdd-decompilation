package com.xunmeng.pinduoduo.third_party_web.c;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mecox.webkit.SslErrorHandler;
import mecox.webkit.WebResourceError;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l extends com.xunmeng.pinduoduo.fastjs.api.c {
    public com.xunmeng.pinduoduo.third_party_web.g h;
    private e j;
    private a l;
    private final String i = com.xunmeng.pinduoduo.aop_defensor.h.h("TPW.ThirdPartyWebClient, H:%s", Integer.toHexString(System.identityHashCode(this)));
    private Set<String> k = new HashSet();

    private boolean m(String str, String str2) {
        if (!this.h.n() && !com.xunmeng.pinduoduo.web.thirdparty.c.g(str2)) {
            if (TextUtils.isEmpty(str2)) {
                Logger.logI(this.i, "\u0005\u000758F", "0");
                return false;
            }
            String b = com.xunmeng.pinduoduo.web.thirdparty.c.b(str2, 2);
            if (this.k.contains(b)) {
                Logger.logI(this.i, "\u0005\u000758K\u0005\u0007%s", "0", b);
                return false;
            }
            String b2 = com.xunmeng.pinduoduo.web.thirdparty.c.b(str, 2);
            Logger.logD(this.i, "\u0005\u0007598\u0005\u0007%s\u0005\u0007%s", "0", b2, b);
            return !TextUtils.equals(b2, b);
        }
        Logger.logI(this.i, "\u0005\u000758E", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Logger.logW(this.i, "\u0005\u000759Q", "0");
        this.h.b();
        return true;
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.logI(this.i, "\u0005\u0007599\u0005\u0007%s", "0", webResourceRequest.getUrl());
        return this.j.b(webView, webResourceRequest);
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, final String str) {
        Logger.logI(this.i, "\u0005\u0007599\u0005\u0007%s", "0", str);
        if (Build.VERSION.SDK_INT >= 21) {
            return this.j.b(webView, new WebResourceRequest() { // from class: com.xunmeng.pinduoduo.third_party_web.c.l.1
                @Override // android.webkit.WebResourceRequest
                public Uri getUrl() {
                    return com.xunmeng.pinduoduo.web.thirdparty.c.e(str);
                }

                @Override // android.webkit.WebResourceRequest
                public boolean isForMainFrame() {
                    return TextUtils.equals(str, l.this.h.e());
                }

                @Override // android.webkit.WebResourceRequest
                public String getMethod() {
                    return "GET";
                }

                @Override // android.webkit.WebResourceRequest
                public Map<String, String> getRequestHeaders() {
                    return null;
                }

                @Override // android.webkit.WebResourceRequest
                public boolean hasGesture() {
                    return false;
                }

                @Override // android.webkit.WebResourceRequest
                public boolean isRedirect() {
                    return false;
                }
            });
        }
        Logger.logI(this.i, "\u0005\u000759a", "0");
        return this.j.c(str);
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri uri;
        Logger.logI(this.i, "\u0005\u000759b\u0005\u0007%s", "0", str);
        a aVar = this.l;
        if (aVar != null && aVar.b(webView, str)) {
            Logger.logI(this.i, "\u0005\u000759c", "0");
            return true;
        }
        try {
            uri = com.xunmeng.pinduoduo.web.thirdparty.c.e(com.xunmeng.pinduoduo.web_url_handler.b.a.o(new URL(webView.getUrl()), str));
        } catch (MalformedURLException e) {
            Logger.w(this.i, "shouldOverrideUrlLoading: parse url failed", e);
            uri = null;
        }
        if (uri == null) {
            Logger.logI(this.i, "\u0005\u000759j\u0005\u0007%s", "0", str);
            return true;
        } else if (!com.xunmeng.pinduoduo.web.thirdparty.c.a(webView.getUrl()) && !com.xunmeng.pinduoduo.web.thirdparty.c.a(str)) {
            String scheme = uri.getScheme();
            if (!TextUtils.equals(scheme, "pinduoduo") && !com.xunmeng.pinduoduo.web.thirdparty.c.g(str)) {
                if (!TextUtils.equals("http", scheme) && !TextUtils.equals("https", scheme)) {
                    Logger.logI(this.i, "\u0005\u000759K\u0005\u0007%s", "0", str);
                    return true;
                } else if (!m(webView.getUrl(), str)) {
                    return false;
                } else {
                    Logger.logI(this.i, "\u0005\u000759J\u0005\u0007%s", "0", str);
                    this.h.h(com.xunmeng.pinduoduo.web.thirdparty.c.c(str, false));
                    return true;
                }
            } else if (n(str)) {
                return false;
            } else {
                Logger.logI(this.i, "\u0005\u000759l", "0");
                RouterService.getInstance().go(this.h.g(), str, null);
                return true;
            }
        } else {
            Logger.logI(this.i, "\u0005\u000759k", "0");
            return false;
        }
    }

    public l(com.xunmeng.pinduoduo.third_party_web.g gVar, a aVar) {
        this.h = gVar;
        this.l = aVar;
        this.j = new e(gVar);
    }

    private static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(q.a(r.a(str), "__pdd_container_type"), "1");
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
        Logger.logI(this.i, "\u0005\u000758g\u0005\u0007%s", "0", str);
        this.h.l().d();
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        Logger.logI(this.i, "\u0005\u000758h\u0005\u0007%s", "0", str);
        this.h.l().e();
        this.k.add(com.xunmeng.pinduoduo.web.thirdparty.c.b(str, 2));
        this.h.m();
        this.h.d(str);
        if (com.xunmeng.pinduoduo.arch.config.m.j().x("ab_tpw_adapt_webView_6200", true)) {
            webView.evaluateJavascript(com.xunmeng.pinduoduo.apollo.a.l().y("uno.third_party_adapt_webview_js", "var meta = document.createElement('meta'); meta.setAttribute('name', 'viewport'); meta.setAttribute('content', 'width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no,viewport-fit=cover'); document.getElementsByTagName('head')[0].appendChild(meta);"), null);
        }
        if (!webView.getSettings().getLoadsImagesAutomatically()) {
            webView.getSettings().setLoadsImagesAutomatically(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        Logger.logI(this.i, "\u0005\u000758e\u0005\u0007%s", "0", str);
        this.h.l().c();
        a aVar = this.l;
        if (aVar != null) {
            aVar.c();
        }
        if (com.xunmeng.pinduoduo.third_party_web.b.a.a() && TextUtils.equals(str, "about:blank")) {
            Logger.logI(this.i, "\u0005\u000758f", "0");
            return;
        }
        this.h.k();
        this.h.f(str);
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        Logger.logI(this.i, "\u0005\u000757w\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, Integer.valueOf(i), str);
        if (TextUtils.equals(str2, webView.getUrl())) {
            this.h.l().f();
            Logger.logI(this.i, "\u0005\u000757x\u0005\u0007%s\u0005\u0007%s", "0", str2, webView.getUrl());
            this.h.j();
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "failing_url", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_message", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.h.e()));
        if (TextUtils.equals(str2, this.h.e())) {
            com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 2, str, hashMap, str2);
        } else {
            com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 3, str, hashMap, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Object obj;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String str = "0";
        if (webResourceRequest != null && webResourceError != null) {
            Logger.logI(this.i, "\u0005\u0007573\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", webResourceRequest.getUrl(), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription());
        }
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            this.h.l().f();
            Logger.logI(this.i, "\u0005\u0007574\u0005\u0007%s\u0005\u0007%s", "0", webResourceRequest.getUrl(), webView.getUrl());
            this.h.j();
        }
        String uri = webResourceRequest.getUrl().toString();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(webResourceError.getErrorCode()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_message", webResourceError.getDescription().toString());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "failing_url", uri);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "method", webResourceRequest.getMethod());
        if (!webResourceRequest.isForMainFrame()) {
            obj = "0";
        } else {
            obj = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_for_main_frame", obj);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.h.e()));
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (webResourceRequest.isRedirect()) {
                    str = "1";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_redirect", str);
            } catch (AbstractMethodError e) {
                Logger.e(this.i, "error when get is redirect", e);
            }
        }
        if (TextUtils.equals(uri, this.h.e())) {
            com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 2, webResourceError.getDescription().toString(), hashMap, uri);
        } else {
            com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 3, webResourceError.getDescription().toString(), hashMap, uri);
        }
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest != null && webResourceResponse != null) {
            Logger.logI(this.i, "\u0005\u000757D\u0005\u0007%s\u0005\u0007%d", "0", webResourceRequest.getUrl(), Integer.valueOf(webResourceResponse.getStatusCode()));
            if (webResourceRequest.isForMainFrame()) {
                this.h.l().f();
            }
        }
        int statusCode = webResourceResponse.getStatusCode();
        String uri = webResourceRequest.getUrl().toString();
        if (statusCode >= 400) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "statusCode", String.valueOf(statusCode));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "requestHeader", JSONFormatUtils.toJson(webResourceRequest.getRequestHeaders()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "responseHeader", JSONFormatUtils.toJson(webResourceResponse.getResponseHeaders()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "responseData", JSONFormatUtils.toJson(webResourceResponse.getData()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.h.e()));
            com.xunmeng.pinduoduo.uno.web.track.b.a(false, hashMap, this.h.e(), uri, statusCode);
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(this.h.e(), uri)) {
                com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 16, "onReceivedHttpError", hashMap, uri);
            } else {
                com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 17, "onReceivedHttpError", hashMap, uri);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        if (sslError != null) {
            Logger.logI(this.i, "\u0005\u0007588\u0005\u0007%s\u0005\u0007%s", "0", sslError.getUrl(), com.xunmeng.pinduoduo.web_network_tool.util.d.a(sslError.getPrimaryError()));
            if (TextUtils.equals(sslError.getUrl(), webView.getUrl())) {
                this.h.l().f();
            }
        }
        String a2 = com.xunmeng.pinduoduo.web_network_tool.util.d.a(sslError.getPrimaryError());
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(sslError.getPrimaryError()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_message", a2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.h.e()));
        String url = sslError.getUrl();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "failing_url", url);
        if (TextUtils.equals(this.h.e(), url)) {
            com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 2, a2, hashMap, url);
        } else {
            com.xunmeng.pinduoduo.third_party_web.h.b(this.h.o(), 3, a2, hashMap, url);
        }
    }
}
