package com.xunmeng.pinduoduo.web.j;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n {
    private static String d = "web.webview_show_time_delay";
    private static String e = "show_runnable";

    public static void a(final Page page) {
        int i;
        if (page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sz", "0");
            return;
        }
        f(page);
        Runnable runnable = new Runnable(page) { // from class: com.xunmeng.pinduoduo.web.j.o

            /* renamed from: a  reason: collision with root package name */
            private final Page f25992a;

            @Override // java.lang.Runnable
            public void run() {
                n.c(this.f25992a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25992a = page;
            }
        };
        page.w().a(e, runnable);
        int i2 = 300;
        try {
            i = Integer.parseInt(com.xunmeng.pinduoduo.apollo.a.l().y(d, com.pushsdk.a.d));
        } catch (Exception unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075SS", "0");
            i = 300;
        }
        if (i <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ST", "0");
        } else {
            i2 = i;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("DelayShowWebView#delayToShowWebView", runnable, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Page page) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tg", "0");
        com.xunmeng.pinduoduo.aop_defensor.l.T(page.i(), 0);
    }

    public static void b(Page page) {
        Object b = page.w().b(e);
        if (b instanceof Runnable) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks((Runnable) b);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(page.i(), 0);
    }

    private static void f(Page page) {
        Object b = page.w().b(e);
        if (b instanceof Runnable) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks((Runnable) b);
        }
    }
}
