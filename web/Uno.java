package com.xunmeng.pinduoduo.web;

import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.android.uno_api.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.RouteRequest;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Uno implements com.android.uno_api.c {
    private static final long CLEAR_WEBVIEW_PV_PMM_ID = 70017;
    private static final String TAG = "Uno.Uno";
    private static final Uno instance = new Uno();
    private static final boolean ENABLE_EXEC_CORE_CLEAR_CACHE = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_exec_core_clear_cache_680", false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$cleanWebViewCache$2$Uno(final com.android.uno_api.a aVar) {
        try {
            pmmClearWebViewPv(true);
            com.xunmeng.pinduoduo.fastjs.b.a.c();
            com.xunmeng.pinduoduo.fastjs.b.a.d();
            boolean z = ENABLE_EXEC_CORE_CLEAR_CACHE;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PG\u0005\u0007%b", "0", Boolean.valueOf(z));
            if (z) {
                HandlerBuilder.getMainHandler(ThreadBiz.Uno).post("Uno#cleanWebViewCache-2", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.web.n

                    /* renamed from: a  reason: collision with root package name */
                    private final com.android.uno_api.a f26072a;

                    @Override // java.lang.Runnable
                    public void run() {
                        Uno.lambda$cleanWebViewCache$1$Uno(this.f26072a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26072a = aVar;
                    }
                });
            } else if (aVar != null) {
                aVar.a(true);
            }
        } catch (Throwable th) {
            Logger.e(TAG, "cleanWebViewCache", th);
            if (aVar != null) {
                aVar.a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$cleanWebViewCacheSafely$3$Uno(com.android.uno_api.a aVar) {
        try {
            pmmClearWebViewPv(false);
            com.xunmeng.pinduoduo.fastjs.b.a.c();
            com.xunmeng.pinduoduo.fastjs.b.a.b();
            if (aVar != null) {
                aVar.a(true);
            }
        } catch (Throwable th) {
            Logger.e(TAG, "cleanWebViewCacheSafely", th);
            if (aVar != null) {
                aVar.a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$pmmClearWebViewPv$0$Uno(boolean z) {
        String str;
        HashMap hashMap = new HashMap();
        if (z) {
            str = "by_user";
        } else {
            str = "by_auto";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exec_type", str);
        ITracker.PMMReport().customReport(new c.a().q(CLEAR_WEBVIEW_PV_PMM_ID).l(hashMap).v());
    }

    @Override // com.android.uno_api.c
    public void cleanWebViewCache(final com.android.uno_api.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ov", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "Uno#cleanWebViewCache", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.web.l

            /* renamed from: a  reason: collision with root package name */
            private final Uno f26001a;
            private final com.android.uno_api.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f26001a.lambda$cleanWebViewCache$2$Uno(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26001a = this;
                this.b = aVar;
            }
        });
    }

    public void cleanWebViewCacheSafely(final com.android.uno_api.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ow", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "Uno#cleanWebViewCacheSafely", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.web.m

            /* renamed from: a  reason: collision with root package name */
            private final Uno f26002a;
            private final com.android.uno_api.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f26002a.lambda$cleanWebViewCacheSafely$3$Uno(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26002a = this;
                this.b = aVar;
            }
        });
    }

    public byte[] getHttpcachedImage(Page page, String str) {
        if (page != null && !TextUtils.isEmpty(str)) {
            View i = page.i();
            if (i instanceof FastJsWebView) {
                return ((FastJsWebView) i).Q(str);
            }
            throw new IllegalArgumentException("page.getMajorView must return FastJsWebView subclass");
        }
        throw new IllegalArgumentException(com.xunmeng.pinduoduo.aop_defensor.h.h("Args is null, page %s, imageUrl %s", com.android.meco.base.utils.h.a(page), com.android.meco.base.utils.h.a(str)));
    }

    @Override // com.android.uno_api.c
    public boolean loadUrl(Page page, String str) {
        if (page != null && !TextUtils.isEmpty(str)) {
            if (page.l() == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075Ph", "0");
                return false;
            }
            String a2 = com.xunmeng.pinduoduo.web.j.c.a(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pi\u0005\u0007%s", "0", a2);
            page.g(a2);
            page.f(a2);
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075OV\u0005\u0007%s\u0005\u0007%s", "0", com.android.meco.base.utils.h.a(page), com.android.meco.base.utils.h.a(str));
        return false;
    }

    public void snapshotWholePage(Page page, c.a aVar) {
        if (page != null && aVar != null) {
            Fragment l = page.l();
            if (l instanceof WebFragment) {
                ((WebFragment) l).r(aVar);
                return;
            }
            throw new IllegalArgumentException("fragment must be com.xunmeng.pinduoduo.web.WebFragment subclass");
        }
        throw new IllegalArgumentException(com.xunmeng.pinduoduo.aop_defensor.h.h("Args is null, page %s, callback %s", com.android.meco.base.utils.h.a(page), com.android.meco.base.utils.h.a(aVar)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$cleanWebViewCache$1$Uno(com.android.uno_api.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        p.a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q8\u0005\u0007%s", "0", String.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        if (aVar != null) {
            aVar.a(true);
        }
    }

    private void pmmClearWebViewPv(final boolean z) {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("Uno#pmmClearWebViewPv", new Runnable(z) { // from class: com.xunmeng.pinduoduo.web.k

            /* renamed from: a  reason: collision with root package name */
            private final boolean f25999a;

            @Override // java.lang.Runnable
            public void run() {
                Uno.lambda$pmmClearWebViewPv$0$Uno(this.f25999a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25999a = z;
            }
        });
    }

    public String getHighLayerUrlFromOriginUrl(String str) {
        return com.xunmeng.pinduoduo.embedded.f.a(str);
    }

    public boolean isEmbeddedUrl(String str) {
        return com.xunmeng.pinduoduo.embedded.f.d(str);
    }

    @Override // com.android.uno_api.c
    public boolean isPageCanSetContext(Page page) {
        return com.xunmeng.pinduoduo.web_util.q.t(page);
    }

    @Override // com.android.uno_api.c
    public void thirdPartyWebHandle(ForwardProps forwardProps) {
        com.xunmeng.pinduoduo.web.thirdparty.a.a().c(forwardProps);
    }

    @Override // com.android.uno_api.c
    public boolean unoFragmentRouterIntercept(Object obj, RouteRequest routeRequest) {
        return w.a(obj, routeRequest);
    }

    @Override // com.android.uno_api.c
    public boolean unoWebIntercept(Object obj, RouteRequest routeRequest) {
        return y.a(obj, routeRequest);
    }

    private Uno() {
    }

    public static Uno getInstance() {
        return instance;
    }
}
