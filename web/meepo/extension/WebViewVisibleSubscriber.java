package com.xunmeng.pinduoduo.web.meepo.extension;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageVisibleToUserChangedEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.LinkedHashMap;
import meco.util.MecoRenderLongTaskManager;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class WebViewVisibleSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnPageVisibleToUserChangedEvent {
    public static boolean enableWebViewPauseAndResume = false;
    private static boolean firstInit = true;
    private static String lastVisibleH5PageUrl;
    private static final LinkedHashMap<Integer, String> lastVisibleH5PageUrlMap = new LinkedHashMap<>();

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageVisibleToUserChangedEvent
    public void onPageVisibleToUserChanged(boolean z) {
        com.android.meco.base.d.a mecoExtension;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wl\u0005\u0007%b\u0005\u0007%s", "0", Boolean.valueOf(z), this.page.o());
        String str = lastVisibleH5PageUrl;
        if (z) {
            LinkedHashMap<Integer, String> linkedHashMap = lastVisibleH5PageUrlMap;
            linkedHashMap.put(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this)), this.page.o());
            if (linkedHashMap.size() > 10) {
                linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
            }
            lastVisibleH5PageUrl = this.page.o();
        } else {
            LinkedHashMap<Integer, String> linkedHashMap2 = lastVisibleH5PageUrlMap;
            linkedHashMap2.remove(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this)));
            String str2 = null;
            if (!linkedHashMap2.isEmpty()) {
                Iterator<String> it = linkedHashMap2.values().iterator();
                while (it.hasNext()) {
                    str2 = it.next();
                }
            }
            lastVisibleH5PageUrl = str2;
        }
        if (!TextUtils.equals(str, lastVisibleH5PageUrl)) {
            Logger.logI("Uno.WebViewVisibleSubscriber", "lastVisibleH5PageUrl: " + lastVisibleH5PageUrl, "0");
            MecoRenderLongTaskManager.getInstance().setLastVisibleUrl(lastVisibleH5PageUrl);
            ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebViewVisibleSubscriber#onPageVisibleToUserChanged", s.f26032a);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_get_meco_extension_5850", true) && FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.MECO) {
                View i = this.page.i();
                if (i instanceof FastJsWebView) {
                    FastJsWebView fastJsWebView = (FastJsWebView) i;
                    if (!fastJsWebView.M_() && (mecoExtension = fastJsWebView.getMecoExtension()) != null) {
                        mecoExtension.setLastVisibleH5PageUrl(lastVisibleH5PageUrl);
                    }
                }
            }
        }
        if (enableWebViewPauseAndResume && this.page != null && com.xunmeng.pinduoduo.web_util.q.v(this.page)) {
            View i2 = this.page.i();
            if (i2 instanceof FastJsWebView) {
                FastJsWebView fastJsWebView2 = (FastJsWebView) i2;
                if (!fastJsWebView2.M_()) {
                    if (z) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wt", "0");
                        fastJsWebView2.I();
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wu", "0");
                    fastJsWebView2.H();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        boolean z;
        if (firstInit) {
            firstInit = false;
            if (com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_webview_pause_and_resume_5580", "false")) && com.xunmeng.pinduoduo.fastjs.utils.j.a() && mecox.c.a.d()) {
                z = true;
            } else {
                z = false;
            }
            enableWebViewPauseAndResume = z;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wk\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(com.xunmeng.pinduoduo.web_util.q.v(this.page)), Boolean.valueOf(enableWebViewPauseAndResume));
    }

    public static String getLastVisibleH5PageUrl() {
        return lastVisibleH5PageUrl;
    }
}
