package com.xunmeng.pinduoduo.web.interceptor.impl;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web.web_auto_refresh.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements com.xunmeng.pinduoduo.web.interceptor.a {
    public static com.android.efix.a c;
    private List<com.xunmeng.pinduoduo.web.interceptor.a> d;

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse a(WebView webView, WebResourceRequest webResourceRequest, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{webView, webResourceRequest, str}, this, c, false, 18650);
        if (c2.f1422a) {
            return (WebResourceResponse) c2.b;
        }
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            WebResourceResponse a2 = ((com.xunmeng.pinduoduo.web.interceptor.a) V.next()).a(webView, webResourceRequest, str);
            if (a2 != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075T4", "0");
                return a2;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse b(WebView webView, String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{webView, str, str2}, this, c, false, 18652);
        if (c2.f1422a) {
            return (WebResourceResponse) c2.b;
        }
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            WebResourceResponse b = ((com.xunmeng.pinduoduo.web.interceptor.a) V.next()).b(webView, str, str2);
            if (b != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075T4", "0");
                return b;
            }
        }
        return null;
    }

    public a(Page page) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(m.j().y("key_risk_control_resource_prefix", com.pushsdk.a.d))) {
            arrayList.add(new e(page));
        }
        com.xunmeng.pinduoduo.web.interceptor.a c2 = b.c(page);
        com.xunmeng.pinduoduo.web.interceptor.a d = com.xunmeng.pinduoduo.apollo.a.l().s("ab_webview_resource_host_monitor", false) ? c.d() : null;
        if (c2 != null) {
            arrayList.add(c2);
        }
        if (d != null) {
            arrayList.add(d);
        }
        if (com.xunmeng.pinduoduo.web_network_tool.f.b().p()) {
            arrayList.add(new com.xunmeng.pinduoduo.web.web_auto_refresh.b());
        }
        if (com.xunmeng.pinduoduo.web_network_tool.f.b().o()) {
            arrayList.add(new g(page));
        }
        this.d = Collections.unmodifiableList(arrayList);
    }
}
