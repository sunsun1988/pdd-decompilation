package com.xunmeng.pinduoduo.third_party_web.c;

import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.third_party_web.g f22775a;

    public WebResourceResponse b(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null && !TextUtils.isEmpty(webResourceRequest.getUrl().toString())) {
            if (this.f22775a == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000757b", "0");
                return null;
            } else if (!webResourceRequest.isForMainFrame()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000757c", "0");
                return null;
            } else {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("TPResourceProvider#shouldInterceptRequest", new Runnable() { // from class: com.xunmeng.pinduoduo.third_party_web.c.e.1
                    @Override // java.lang.Runnable
                    public void run() {
                        e.this.f22775a.m();
                    }
                });
                return null;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757a", "0");
        return null;
    }

    public e(com.xunmeng.pinduoduo.third_party_web.g gVar) {
        this.f22775a = gVar;
    }

    public WebResourceResponse c(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000757d", "0");
            return null;
        }
        com.xunmeng.pinduoduo.third_party_web.g gVar = this.f22775a;
        if (gVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000757b", "0");
            return null;
        } else if (!TextUtils.equals(str, gVar.e())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000757c", "0");
            return null;
        } else {
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno);
            com.xunmeng.pinduoduo.third_party_web.g gVar2 = this.f22775a;
            gVar2.getClass();
            mainHandler.post("TPResourceProvider#shouldInterceptRequest2", f.a(gVar2));
            return null;
        }
    }
}
