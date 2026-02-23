package com.xunmeng.pinduoduo.web.web_auto_refresh;

import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.utils.FileTypeUtils;
import com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadResourceByHeraEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadResourceByKernelEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedHttpErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import mecox.webkit.SslErrorHandler;
import mecox.webkit.WebResourceError;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebPageAutoRefreshSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnActivityFinishEvent, OnLoadResourceByHeraEvent, OnLoadResourceByKernelEvent, OnLoadUrlEvent, OnPageFinishedEvent, OnReceivedErrorEvent, OnReceivedHttpErrorEvent, OnReceivedSslErrorEvent {
    public static com.android.efix.a efixTag;
    private volatile long timeoutTaskTs;
    private Object timeoutToken;
    private final ConcurrentHashMap<String, Set<String>> pageResourceRequestMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Set<String>> pageResourceRequestFailedMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Set<String>> resourceHostRequestMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Set<String>> resourceHostRequestFailedMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> errorMsgMap = new ConcurrentHashMap<>();
    public volatile boolean isAlreadyAutoReloadPage = false;
    public volatile boolean isAlreadyReportFinished = false;
    private Boolean usePreRender = null;

    private void addFailedResourceHostRequestUrl(String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4}, this, efixTag, false, 18923).f1422a || !com.xunmeng.pinduoduo.web_network_tool.f.b().n()) {
            return;
        }
        if (!com.xunmeng.pinduoduo.web_network_tool.f.b().i(str4)) {
            Logger.logI("Web.WebPageAutoRefreshSubscriber", "addFailedResourceHostRequestUrl errMsg not match : " + str2, "0");
        } else if (!com.xunmeng.pinduoduo.web_network_tool.f.b().k(str3)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766r", "0");
        } else {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.xunmeng.pinduoduo.web_url_handler.b.a.u(str);
            }
            Logger.logI("Web.WebPageAutoRefreshSubscriber", "addFailedResourceHostRequestUrl host : " + str2, "0");
            putResourceUrlToMap(str2, com.xunmeng.pinduoduo.web_url_handler.b.a.k(str), this.resourceHostRequestFailedMap);
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.basiccomponent.hera.a.a.c(str2, false);
            }
        }
    }

    private void addFailedResourceRequestUrl(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, efixTag, false, 18921).f1422a || !com.xunmeng.pinduoduo.web_network_tool.f.b().l()) {
            return;
        }
        if (!com.xunmeng.pinduoduo.web_network_tool.f.b().i(str3)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766c", "0");
        } else if (!com.xunmeng.pinduoduo.web_network_tool.f.b().j(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766d", "0");
        } else {
            String c = com.xunmeng.pinduoduo.web_network_tool.b.a().c(str2);
            l.J(this.errorMsgMap, c, str3);
            putResourceUrlToMap(str, c, this.pageResourceRequestFailedMap);
        }
    }

    private void addFailedResourceRequestUrlIfNeed(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, efixTag, false, 18932).f1422a || str == null) {
            return;
        }
        Uri a2 = r.a(str);
        if (a2 == null) {
            Logger.logE("Web.WebPageAutoRefreshSubscriber", "addFailedResourceRequestUrlIfNeed uri is null " + str, "0");
            return;
        }
        String str4 = FileTypeUtils.a(a2.getPath()).mimeType;
        addFailedResourceRequestUrl(str4, str, str2);
        addFailedResourceHostRequestUrl(str, str3, str4, str2);
    }

    private void addResourceHostRequestUrl(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, efixTag, false, 18914).f1422a || !com.xunmeng.pinduoduo.web_network_tool.f.b().n() || !com.xunmeng.pinduoduo.web_network_tool.f.b().k(str3)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = com.xunmeng.pinduoduo.web_url_handler.b.a.u(str2);
        }
        putResourceUrlToMap(str, com.xunmeng.pinduoduo.web_url_handler.b.a.k(str2), this.resourceHostRequestMap);
    }

    private void addResourceRequestUrl(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 18910).f1422a || !com.xunmeng.pinduoduo.web_network_tool.f.b().l() || !com.xunmeng.pinduoduo.web_network_tool.f.b().j(str)) {
            return;
        }
        String c = com.xunmeng.pinduoduo.web_network_tool.b.a().c(str2);
        removeFailedDataIfNeed(str, c);
        putResourceUrlToMap(str, c, this.pageResourceRequestMap);
    }

    private void clearResourceRequestUrl() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 18930).f1422a) {
            return;
        }
        this.pageResourceRequestMap.clear();
        this.pageResourceRequestFailedMap.clear();
        this.resourceHostRequestMap.clear();
        this.resourceHostRequestFailedMap.clear();
    }

    private String getReplacedHostSafe(Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, efixTag, false, 18935);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (map != null) {
            return (String) l.h(map, "Meco-Replaced-Host");
        }
        return null;
    }

    private Map<String, String> getReportErrorMap() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 18904);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        int i = 1;
        for (String str : this.errorMsgMap.values()) {
            if (i > 3) {
                break;
            }
            l.I(hashMap, Consts.ERROR_MSG + i, str);
            i++;
        }
        return hashMap;
    }

    private static Uri getUriSafe(WebResourceRequest webResourceRequest) {
        Uri uri;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{webResourceRequest}, null, efixTag, true, 18937);
        if (c.f1422a) {
            return (Uri) c.b;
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

    private static boolean needReload(Set<String> set, Set<String> set2) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{set, set2}, null, efixTag, true, 18907);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Logger.logI("Web.WebPageAutoRefreshSubscriber", " reload page failed size : " + set.size() + " , total size  : " + set2.size(), "0");
        if (set.size() / set2.size() >= com.xunmeng.pinduoduo.web_network_tool.f.b().c() && set.size() >= com.xunmeng.pinduoduo.web_network_tool.f.b().d()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (set.size() != set2.size() || set.size() < com.xunmeng.pinduoduo.web_network_tool.f.b().e())) {
            return false;
        }
        return true;
    }

    private void putResourceUrlToMap(String str, String str2, ConcurrentHashMap<String, Set<String>> concurrentHashMap) {
        if (com.android.efix.d.c(new Object[]{str, str2, concurrentHashMap}, this, efixTag, false, 18928).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007670", "0");
            return;
        }
        Set set = (Set) l.g(concurrentHashMap, str);
        if (set == null) {
            set = new CopyOnWriteArraySet();
        }
        set.add(str2);
        l.J(concurrentHashMap, str, set);
    }

    private void recordResourceHost() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 18926).f1422a || !com.xunmeng.pinduoduo.web_network_tool.f.b().n()) {
            return;
        }
        if (this.page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766s", "0");
        } else if (this.resourceHostRequestMap.size() == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766t", "0");
        } else {
            for (String str : this.resourceHostRequestMap.keySet()) {
                Set set = (Set) l.g(this.resourceHostRequestFailedMap, str);
                Set set2 = (Set) l.g(this.resourceHostRequestMap, str);
                if (set != null && set2 != null) {
                    Logger.logI("Web.WebPageAutoRefreshSubscriber", "check clear failed   host: " + str + " failed size  : " + set.size() + " , total size : " + set2.size(), "0");
                    if (set.size() < set2.size()) {
                        com.xunmeng.basiccomponent.hera.a.a.c(str, true);
                    }
                }
            }
        }
    }

    private boolean reloadPageIfNeed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 18939);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.web_network_tool.f.b().l()) {
            if (this.page == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766s", "0");
                return false;
            } else if (this.pageResourceRequestFailedMap.size() == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767c", "0");
                reportAutoRefreshIfNeed(this.page.o(), "2", 0, 0, com.pushsdk.a.d, getReportErrorMap());
                return false;
            } else if (this.pageResourceRequestMap.size() == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767y", "0");
                return false;
            } else {
                Logger.logI("Web.WebPageAutoRefreshSubscriber", "reloadPageIfNeed checked: " + this.pageResourceRequestFailedMap.size(), "0");
                for (String str : this.pageResourceRequestFailedMap.keySet()) {
                    Set set = (Set) l.g(this.pageResourceRequestFailedMap, str);
                    Set set2 = (Set) l.g(this.pageResourceRequestMap, str);
                    boolean z = true;
                    if (set != null && set2 != null) {
                        if (needReload(set, set2)) {
                            if (this.isAlreadyAutoReloadPage) {
                                Logger.logI("Web.WebPageAutoRefreshSubscriber", "isAlreadyAutoReloadPage h5 ：" + this.page.o() + " , " + this.isAlreadyReportFinished, "0");
                                reportAutoRefreshIfNeed(this.page.o(), "1", set2.size(), set.size(), str, getReportErrorMap());
                                return false;
                            }
                            reportAutoRefreshIfNeed(this.page.o(), "0", set2.size(), set.size(), str, getReportErrorMap());
                            this.isAlreadyAutoReloadPage = true;
                            clearResourceRequestUrl();
                            this.page.w().a("IS_AUTO_REFRESHED", true);
                            this.page.f(this.page.o());
                            return true;
                        }
                        reportAutoRefreshIfNeed(this.page.o(), "2", set2.size(), set.size(), str, getReportErrorMap());
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("check set : failedSet : ");
                        if (set != null) {
                            z = false;
                        }
                        sb.append(z);
                        sb.append(" , mimeType : ");
                        sb.append(str);
                        Logger.logI("Web.WebPageAutoRefreshSubscriber", sb.toString(), "0");
                    }
                }
                return false;
            }
        }
        return false;
    }

    private void removeFailedDataIfNeed(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 18918).f1422a || str == null) {
            return;
        }
        Set set = (Set) l.g(this.pageResourceRequestFailedMap, str);
        if (set != null && set.size() != 0) {
            if (!set.remove(str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000765B", "0");
                return;
            }
            Logger.logI("Web.WebPageAutoRefreshSubscriber", " remove url  finish: " + str2, "0");
            this.errorMsgMap.remove(str2);
            l.J(this.pageResourceRequestFailedMap, str, set);
            return;
        }
        Logger.logI("Web.WebPageAutoRefreshSubscriber", "removeFailedDataIfNeed failed mimeType is ：" + str + " , set : " + set, "0");
    }

    private void removeTimeoutTask() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 18946).f1422a && this.timeoutToken != null) {
            HandlerBuilder.getMainHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.timeoutToken);
            this.timeoutToken = null;
        }
    }

    private void startReloadPageForTimeoutTask() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 18901).f1422a) {
            return;
        }
        final long f = com.xunmeng.pinduoduo.web_network_tool.f.b().f();
        if (f <= 0) {
            return;
        }
        this.timeoutToken = new Object();
        this.timeoutTaskTs = System.currentTimeMillis();
        HandlerBuilder.getMainHandler(ThreadBiz.Uno).postDelayed("WebPageAutoRefreshProvider#reloadPageForTimeout", new Runnable(this, f) { // from class: com.xunmeng.pinduoduo.web.web_auto_refresh.a

            /* renamed from: a  reason: collision with root package name */
            private final WebPageAutoRefreshSubscriber f26124a;
            private final long b;

            @Override // java.lang.Runnable
            public void run() {
                this.f26124a.lambda$startReloadPageForTimeoutTask$0$WebPageAutoRefreshSubscriber(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26124a = this;
                this.b = f;
            }
        }, this.timeoutToken, f);
    }

    private boolean usePreRender() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 18899);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = this.usePreRender;
        if (bool != null) {
            return p.g(bool);
        }
        Boolean valueOf = Boolean.valueOf(com.xunmeng.pinduoduo.web.prerender.a.a(this.page.l()));
        this.usePreRender = valueOf;
        return p.g(valueOf);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishEvent
    public void onActivityFinish() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 18874).f1422a || usePreRender()) {
            return;
        }
        removeTimeoutTask();
        reportAutoRefreshIfNeed(this.page.o(), GalerieService.APPID_C, 0, 0, com.pushsdk.a.d, getReportErrorMap());
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadResourceByHeraEvent
    public void onLoadResourceByHera(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 18891).f1422a && !usePreRender() && str != null) {
            removeFailedDataIfNeed(str2, com.xunmeng.pinduoduo.web_network_tool.b.a().c(str));
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadResourceByKernelEvent
    public void onLoadResourceByKernel(WebResourceRequest webResourceRequest) {
        Uri uriSafe;
        if (com.android.efix.d.c(new Object[]{webResourceRequest}, this, efixTag, false, 18887).f1422a || usePreRender() || webResourceRequest == null || Build.VERSION.SDK_INT < 21 || (uriSafe = getUriSafe(webResourceRequest)) == null) {
            return;
        }
        FileTypeUtils.FileType a2 = FileTypeUtils.a(uriSafe.getPath());
        addResourceRequestUrl(a2.mimeType, uriSafe.toString());
        addResourceHostRequestUrl(getReplacedHostSafe(webResourceRequest.getRequestHeaders()), uriSafe.toString(), a2.mimeType);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 18877).f1422a || usePreRender()) {
            return;
        }
        startReloadPageForTimeoutTask();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent
    public void onPageFinished(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 18878).f1422a || usePreRender()) {
            return;
        }
        removeTimeoutTask();
        recordResourceHost();
        reloadPageIfNeed();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(int i, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2}, this, efixTag, false, 18879).f1422a || usePreRender()) {
            return;
        }
        addFailedResourceRequestUrlIfNeed(str2, str, null);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String uri;
        if (!com.android.efix.d.c(new Object[]{webResourceRequest, webResourceError}, this, efixTag, false, 18880).f1422a && !usePreRender() && webResourceRequest != null && webResourceError != null) {
            if (webResourceRequest.getUrl() == null) {
                uri = com.pushsdk.a.d;
            } else {
                uri = webResourceRequest.getUrl().toString();
            }
            addFailedResourceRequestUrlIfNeed(uri, webResourceError.getDescription().toString(), getReplacedHostSafe(webResourceRequest.getRequestHeaders()));
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedHttpErrorEvent
    public void onReceivedHttpError(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Uri url;
        if (com.android.efix.d.c(new Object[]{webResourceRequest, webResourceResponse}, this, efixTag, false, 18883).f1422a || usePreRender() || webResourceRequest == null || webResourceResponse == null || (url = webResourceRequest.getUrl()) == null) {
            return;
        }
        addFailedResourceRequestUrlIfNeed(url.toString(), String.valueOf(webResourceResponse.getStatusCode()), getReplacedHostSafe(webResourceRequest.getRequestHeaders()));
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent
    public boolean onReceivedSslError(SslErrorHandler sslErrorHandler, SslError sslError, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{sslErrorHandler, sslError, str}, this, efixTag, false, 18881);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (usePreRender() || sslError == null) {
            return false;
        }
        addFailedResourceRequestUrlIfNeed(sslError.getUrl(), com.xunmeng.pinduoduo.web_network_tool.util.d.a(sslError.getPrimaryError()), str);
        return false;
    }

    public void reportAutoRefreshIfNeed(String str, String str2, int i, int i2, String str3, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Integer(i), new Integer(i2), str3, map}, this, efixTag, false, 18943).f1422a) {
            return;
        }
        if (!l.R("0", str2)) {
            if (!this.isAlreadyAutoReloadPage || this.isAlreadyReportFinished) {
                return;
            }
            this.isAlreadyReportFinished = true;
        }
        c.c(str, str2, i, i2, str3, map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$startReloadPageForTimeoutTask$0$WebPageAutoRefreshSubscriber(long j) {
        long j2;
        if (this.page != null) {
            j2 = this.page.d();
        } else {
            j2 = -1;
        }
        long abs = Math.abs((System.currentTimeMillis() - this.timeoutTaskTs) - j);
        Logger.logE("Web.WebPageAutoRefreshSubscriber", "ReloadPageTask run page : " + j2 + " , isAlreadyAutoReloadPage : " + this.isAlreadyAutoReloadPage + " , timeDiff : " + abs, "0");
        if (this.page != null && !this.isAlreadyAutoReloadPage && abs <= 10) {
            View i = this.page.i();
            boolean z = false;
            if (com.xunmeng.pinduoduo.web_network_tool.f.b().h() && (i instanceof FastJsWebView) && !((FastJsWebView) i).M_()) {
                z = reloadPageIfNeed();
            }
            if (com.xunmeng.pinduoduo.web_network_tool.f.b().g()) {
                c.d(this.page.o(), z);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
