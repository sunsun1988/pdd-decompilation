package com.xunmeng.pinduoduo.uno.web.track;

import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceRequest;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent;
import com.xunmeng.pinduoduo.web.j.c;
import com.xunmeng.pinduoduo.web.meepo.event.OnConsoleMessageEvent;
import com.xunmeng.pinduoduo.web.meepo.event.OnHybridResourceLoadErrorEvent;
import com.xunmeng.pinduoduo.web_network_tool.util.d;
import java.util.HashMap;
import java.util.Map;
import mecox.webkit.SslErrorHandler;
import mecox.webkit.WebResourceError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebErrorTrackSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnCreateEvent, OnReceivedErrorEvent, OnReceivedSslErrorEvent, ShouldOverrideUrlLoadingEvent, OnConsoleMessageEvent, OnHybridResourceLoadErrorEvent {
    private static String[] errorMsgTags = {"Script", "script", "Uncaught", "uncaught", "PRE_RENDER_ERROR"};

    private boolean isNetworkToolReloadPage() {
        if (this.page == null) {
            return false;
        }
        return this.page.w().k("IS_NETWORK_TOOL_RELOAD", false);
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnConsoleMessageEvent
    public void onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075uK", "0");
            return;
        }
        String message = consoleMessage.message();
        if (TextUtils.isEmpty(message)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075uR", "0");
        } else if (isErrorMessage(message)) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "failing_url", this.page.o());
            l.I(hashMap, "line_number", String.valueOf(consoleMessage.lineNumber()));
            l.I(hashMap, "source_id", consoleMessage.sourceId());
            l.I(hashMap, "console_msg", message);
            l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.page.o()));
            a.d(this.page, 1, message, hashMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnCreateEvent
    public void onCreate(Bundle bundle) {
        Bundle arguments = this.page.l().getArguments();
        if (!arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            a.c(this.page, 8, "no extra key props");
            return;
        }
        ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        if (forwardProps == null) {
            a.c(this.page, 8, "extra key can not convert to forward props");
        } else if (TextUtils.isEmpty(forwardProps.getUrl())) {
            a.c(this.page, 8, "the url in forward props is empty");
        } else if (forwardProps.getUrl().startsWith("//")) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
            a.d(this.page, 8, "the url start with //", hashMap);
        } else if (!TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                String optString = new JSONObject(forwardProps.getProps()).optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                if (!TextUtils.isEmpty(optString) && !TextUtils.equals(forwardProps.getUrl(), optString)) {
                    a.c(this.page, 8, "url different in forward props and props");
                }
            } catch (Exception unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075tN", "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnHybridResourceLoadErrorEvent
    public void onHybridResourceLoadError(int i, String str, Uri uri) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "res_url", uri.toString());
        if (TextUtils.equals("amcomponent", r.a(this.page.o()).getScheme())) {
            a.b(this.page, 5, hashMap);
        } else {
            a.b(this.page, 6, hashMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(WebResourceRequest webResourceRequest) {
        if (c.i(webResourceRequest, this.page.o()) && com.xunmeng.pinduoduo.web_url_handler.b.a.n(webResourceRequest.getUrl().toString())) {
            a.a(this.page, 4);
            return false;
        }
        return false;
    }

    private boolean isErrorMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : errorMsgTags) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(int i, String str, String str2) {
        if (isNetworkToolReloadPage()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075tO", "0");
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "failing_url", str2);
        l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(i));
        l.I(hashMap, "error_message", str);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.page.o()));
        if (TextUtils.equals(str2, this.page.o())) {
            a.d(this.page, 2, str, hashMap);
        } else {
            a.d(this.page, 3, str, hashMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Object obj;
        String str = "0";
        if (isNetworkToolReloadPage()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075tO", "0");
            return;
        }
        String uri = webResourceRequest.getUrl().toString();
        HashMap hashMap = new HashMap();
        l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(webResourceError.getErrorCode()));
        l.I(hashMap, "error_message", webResourceError.getDescription().toString());
        l.I(hashMap, "failing_url", uri);
        l.I(hashMap, "method", webResourceRequest.getMethod());
        if (!webResourceRequest.isForMainFrame()) {
            obj = "0";
        } else {
            obj = "1";
        }
        l.I(hashMap, "is_for_main_frame", obj);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.page.o()));
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders != null) {
            l.I(hashMap, "meco_replaced_host", (String) l.h(requestHeaders, "Meco-Replaced-Host"));
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (webResourceRequest.isRedirect()) {
                    str = "1";
                }
                l.I(hashMap, "is_redirect", str);
            } catch (AbstractMethodError e) {
                Logger.e("Uno.WebErrorTrackSubscriber", "error when get is redirect", e);
            }
        }
        if (TextUtils.equals(uri, this.page.o())) {
            a.e(this.page, 2, webResourceError.getDescription().toString(), hashMap, uri);
        } else {
            a.e(this.page, 3, webResourceError.getDescription().toString(), hashMap, uri);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent
    public boolean onReceivedSslError(SslErrorHandler sslErrorHandler, SslError sslError, String str) {
        String a2 = d.a(sslError.getPrimaryError());
        HashMap hashMap = new HashMap();
        l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(sslError.getPrimaryError()));
        l.I(hashMap, "error_message", a2);
        l.I(hashMap, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(this.page.o()));
        String url = sslError.getUrl();
        l.I(hashMap, "failing_url", url);
        if (TextUtils.equals(this.page.o(), url)) {
            a.e(this.page, 2, a2, hashMap, url);
            return false;
        }
        a.e(this.page, 3, a2, hashMap, url);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
