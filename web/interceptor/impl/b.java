package com.xunmeng.pinduoduo.web.interceptor.impl;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web.z;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements com.xunmeng.pinduoduo.web.interceptor.a {
    private WebResourceRequestMoniotrConfig d;
    private Page e;
    private volatile AtomicInteger g = new AtomicInteger();
    private Map<Integer, Long> h = new HashMap();
    private volatile AtomicInteger i = new AtomicInteger();
    private volatile boolean j = false;
    private volatile boolean k = false;
    private z f = new z();

    public static com.xunmeng.pinduoduo.web.interceptor.a c(Page page) {
        return new b(page);
    }

    private WebResourceResponse m(WebResourceRequest webResourceRequest) {
        String k = com.xunmeng.pinduoduo.web_url_handler.b.a.k(this.e.o());
        if (this.d.controlPageList == null || !this.d.controlPageList.contains(k)) {
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075TI\u0005\u0007%s\u0005\u0007%s", "0", k, webResourceRequest.getUrl().toString());
        WebResourceResponse webResourceResponse = new WebResourceResponse(null, null, null);
        HashMap hashMap = new HashMap();
        l.K(hashMap, "Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(hashMap);
        webResourceResponse.setMimeType(FileTypeUtils.a(webResourceRequest.getUrl().getPath()).mimeType);
        webResourceResponse.setEncoding(com.xunmeng.pinduoduo.web.web_network_tool.f.d(null));
        webResourceResponse.setStatusCodeAndReasonPhrase(CommandConfig.VIDEO_DUMP, "OK");
        webResourceResponse.setData(null);
        return webResourceResponse;
    }

    private void n() {
        this.g.set(0);
        this.i.set(0);
        this.h.clear();
        this.j = false;
        this.k = false;
    }

    private void o(String str) {
        int incrementAndGet = this.g.incrementAndGet();
        l.I(this.h, Integer.valueOf(incrementAndGet), Long.valueOf(System.currentTimeMillis()));
        if (incrementAndGet >= this.d.maxRequestCount && !this.j) {
            this.j = true;
            p("overMaxRequest", str);
        }
        if (incrementAndGet >= this.d.requestGapCount && !this.k) {
            Integer valueOf = Integer.valueOf(incrementAndGet - this.d.requestGapCount);
            Integer valueOf2 = Integer.valueOf(incrementAndGet);
            Long l = (Long) l.h(this.h, valueOf);
            Long l2 = (Long) l.h(this.h, valueOf2);
            if (l != null && l2 != null) {
                double c = p.c(l2) - p.c(l);
                Double.isNaN(c);
                int i = 0;
                if (c * 0.001d > this.d.requestGapTime) {
                    this.i.set(0);
                } else {
                    i = this.i.incrementAndGet();
                }
                if (i >= this.d.overLimitMaxTime) {
                    this.k = true;
                    p("reqeustTooFrequently", str);
                }
            }
        }
    }

    private void p(String str, String str2) {
        if (this.d.reportGroupId != 0 && !TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(str2));
            l.I(hashMap, "errorType", str);
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "page_url", str2);
            int i = this.g.get();
            int i2 = this.i.get();
            int i3 = this.d.requestGapCount;
            HashMap hashMap3 = new HashMap();
            l.I(hashMap3, "request_count", Long.valueOf(i));
            l.I(hashMap3, "over_limit_count", Long.valueOf(i2));
            l.I(hashMap3, "request_gap_count", Long.valueOf(i3));
            com.aimi.android.common.cmt.a.a().E(this.d.reportGroupId, hashMap, hashMap2, hashMap3);
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075U7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", str, str2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse a(WebView webView, WebResourceRequest webResourceRequest, String str) {
        WebResourceRequestMoniotrConfig webResourceRequestMoniotrConfig = this.d;
        if (webResourceRequestMoniotrConfig == null || !webResourceRequestMoniotrConfig.enable) {
            return null;
        }
        if (webResourceRequest.isForMainFrame()) {
            n();
            return null;
        } else if (!this.k && !this.j) {
            if (this.k && this.j) {
                return null;
            }
            if (!l.S(webResourceRequest.getMethod(), "GET")) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075TB", "0");
                return null;
            }
            o(str);
            return null;
        } else {
            return m(webResourceRequest);
        }
    }

    public b(Page page) {
        this.e = page;
        l();
    }

    private void l() {
        String y = m.j().y("web_resource_request_monitor", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.d = (WebResourceRequestMoniotrConfig) g.d(y, WebResourceRequestMoniotrConfig.class);
    }

    @Override // com.xunmeng.pinduoduo.web.interceptor.a
    public WebResourceResponse b(WebView webView, String str, String str2) {
        return null;
    }
}
