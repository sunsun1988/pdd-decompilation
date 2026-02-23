package com.xunmeng.pinduoduo.fastjs.precreate;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.fastjs.utils.e;
import com.xunmeng.pinduoduo.fastjs.utils.n;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static WeakReference<Context> f14931a;
    private static d g;
    private static Boolean h;
    private static Runnable i;

    public static d b() {
        d dVar = g;
        g = null;
        if (dVar != null && dVar.f14934a != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rR", "0");
            j(2);
            return dVar;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073r8", "0");
        d();
        j(2);
        return null;
    }

    public static void c(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sw", "0");
        if (context != null) {
            f14931a = new WeakReference<>(context);
        }
        j(1);
    }

    public static void d() {
        if (i != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks(i);
        }
        d dVar = g;
        if (dVar != null) {
            mecox.provider.b bVar = dVar.f14934a;
            if (bVar != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073wB", "0");
                FastJsWebView.n(bVar);
            }
            g = null;
        }
    }

    public static void e(Activity activity) {
        Logger.logI("FastJs.refactor.WebViewPreCreateManager", "onActivityDestroy: " + activity.getLocalClassName(), "0");
        WeakReference<Context> weakReference = f14931a;
        if (weakReference != null && weakReference.get() != null) {
            Activity a2 = n.a(f14931a.get());
            if (a2 == activity || (a2 != null && Build.VERSION.SDK_INT >= 21 && a2.isDestroyed())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073yR\u0005\u0007%s", "0", activity.getLocalClassName());
                d();
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073yP", "0");
        d();
    }

    private static void j(int i2) {
        int i3;
        if (c.d != null && c.d.enable) {
            if (!c.c) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073sy", "0");
                return;
            } else if (FastJS.getWebViewKernelType() != FastJS.WebViewKernelType.MECO) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073sz", "0");
                return;
            } else {
                if (h == null) {
                    h = Boolean.valueOf(m());
                }
                if (!p.g(h)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073tc", "0");
                    return;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        i3 = com.pushsdk.a.e;
                    } else {
                        i3 = c.d.normalDelayTimeMs;
                    }
                } else {
                    i3 = c.d.homeActivityDelayTimeMs;
                }
                k(i3);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sx", "0");
    }

    private static void k(int i2) {
        if (i == null) {
            i = b.f14932a;
        }
        d();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tR\u0005\u0007%d", "0", Integer.valueOf(i2));
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("PreCreateManager#delayPreCreate", i, i2);
    }

    private static boolean m() {
        if (Build.VERSION.SDK_INT < 21) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073x8", "0");
            return false;
        } else if (e.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073xK", "0");
            if (e.c) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073yk", "0");
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f() {
        if (FastJS.getWebViewKernelType() != FastJS.WebViewKernelType.MECO) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073yS", "0");
        } else if (!mecox.c.a.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073zo", "0");
        } else {
            l();
        }
    }

    private static void l() {
        if (FastJS.getWebViewKernelType() != FastJS.WebViewKernelType.MECO) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ul", "0");
            return;
        }
        WeakReference<Context> weakReference = f14931a;
        if (weakReference == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073um", "0");
            return;
        }
        Context context = weakReference.get();
        if (context == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073un", "0");
        } else if (!n(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073uS", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073vv\u0005\u0007%s", "0", context);
            try {
                WebView webView = new WebView(new MutableContextWrapper(context));
                webView.setWebViewClient(new com.xunmeng.pinduoduo.fastjs.api.c() { // from class: com.xunmeng.pinduoduo.fastjs.precreate.a.1
                    @Override // com.xunmeng.pinduoduo.fastjs.api.c, mecox.webkit.WebViewClient
                    public boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073r0", "0");
                        a.d();
                        return true;
                    }
                });
                d dVar = new d(webView);
                g = dVar;
                dVar.b = 10;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073w0\u0005\u0007%s", "0", g);
            } catch (Throwable th) {
                Logger.e("FastJs.refactor.WebViewPreCreateManager", "tryPreCreateWebView: error is %s", th);
                g = null;
            }
        }
    }

    private static boolean n(Context context) {
        Activity a2 = n.a(context);
        if (a2 != null && Build.VERSION.SDK_INT >= 17 && a2.isDestroyed()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073yl", "0");
            return false;
        }
        return true;
    }
}
