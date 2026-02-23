package com.xunmeng.pinduoduo.third_party_web.c;

import android.os.Build;
import android.webkit.DownloadListener;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.web_entity.a;
import com.xunmeng.pinduoduo.web_util.s;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import mecox.webkit.WebSettings;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m {
    public static void a(CustomWebView customWebView, com.xunmeng.pinduoduo.third_party_web.g gVar, a aVar) {
        customWebView.setHapticFeedbackEnabled(false);
        WebSettings settings = customWebView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setDatabaseEnabled(true);
        }
        settings.setBuiltInZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setEnableSmoothTransition(true);
        if (Build.VERSION.SDK_INT > 19) {
            settings.setMixedContentMode(2);
            settings.setLoadsImagesAutomatically(true);
        } else {
            settings.setLoadsImagesAutomatically(false);
        }
        try {
            settings.setSavePassword(false);
            settings.setTextZoom(100);
            customWebView.r("searchBoxJavaBridge_");
            customWebView.r("accessibility");
            customWebView.r("accessibilityTraversal");
        } catch (Throwable th) {
            Logger.logE("TPW.ThirdPartyWebViewInit", "remove JavaScriptInterface error: " + com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
        }
        if (Build.VERSION.SDK_INT > 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        c(customWebView, gVar);
        com.xunmeng.pinduoduo.web.d.f.d(a.C0948a.a().c(r.a(gVar.e()).getHost()).d(s.c(customWebView)).e(gVar.e()).f(), "ThirdPartyWebViewInit#initWebView");
        customWebView.setWebViewClient(new l(gVar, aVar));
        customWebView.setWebChromeClient(new k(gVar));
        customWebView.a(new c(gVar, customWebView), "_PDDThirdPartyBridge");
        customWebView.a(new b(gVar, customWebView), "_PDDPrivateBridge");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(com.xunmeng.pinduoduo.third_party_web.g gVar, String str, String str2, String str3, String str4, long j) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757C\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, str2, str3, str4, Long.valueOf(j));
        if (!gVar.n() && !com.xunmeng.pinduoduo.web.thirdparty.c.g(str)) {
            gVar.h(com.xunmeng.pinduoduo.web.thirdparty.c.c(str, false));
        }
    }

    private static void c(CustomWebView customWebView, final com.xunmeng.pinduoduo.third_party_web.g gVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757y", "0");
        customWebView.setDownloadListener(new DownloadListener(gVar) { // from class: com.xunmeng.pinduoduo.third_party_web.c.n

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.third_party_web.g f22781a;

            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                m.b(this.f22781a, str, str2, str3, str4, j);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22781a = gVar;
            }
        });
    }
}
