package com.xunmeng.pinduoduo.web.parallelrequesthtml;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.aimi.android.common.entity.ForwardProps;
import com.android.meco.base.net.MecoHttpHeaders;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.j.q;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mecox.webkit.WebView;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a q;
    private final AtomicInteger n = new AtomicInteger(10000);
    private final ConcurrentHashMap<Integer, f> o = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Integer, com.xunmeng.pinduoduo.meepo.core.message.b> p = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(f fVar) {
        try {
            try {
                if (fVar.n() != null) {
                    fVar.n().close();
                }
            } catch (IOException e) {
                Logger.e("Uno.Parallel-Request.UnoSessionManager", "UnoSessionManager, stopProcess: ", e);
            }
        } finally {
            fVar.d = null;
        }
    }

    public WebResourceResponse d(Page page, WebView webView, WebResourceRequest webResourceRequest) {
        f f;
        ParallelRequestHtmlUtil.isRemoveQuickCallPreConnect();
        WebResourceResponse webResourceResponse = null;
        if (FastJS.getWebViewKernelType() != FastJS.WebViewKernelType.MECO) {
            if (d.a().j() && FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.SYSTEM) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000760M", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761e", "0");
                i(page, true);
                return null;
            }
        }
        if (webResourceRequest != null && !TextUtils.isEmpty(webResourceRequest.getUrl().toString())) {
            if (!l.S("GET", webResourceRequest.getMethod())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761M\u0005\u0007%s\u0005\u0007%s", "0", webResourceRequest.getMethod(), webResourceRequest.getUrl().toString());
                return null;
            } else if (!webResourceRequest.isForMainFrame()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761N", "0");
                return null;
            } else {
                try {
                    Logger.logV(com.pushsdk.a.d, "\u0005\u000761O\u0005\u0007%s", "0", String.valueOf(webResourceRequest.getRequestHeaders()));
                    f = f(page);
                } catch (Exception e) {
                    Logger.e("Uno.Parallel-Request.UnoSessionManager", "shouldInterceptRequest: error is %s", e);
                }
                if (f == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000761P", "0");
                    i(page, true);
                    return null;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761Q\u0005\u0007%d", "0", Integer.valueOf(f.o()));
                f.q().set(true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761R", "0");
                CountDownLatch s = f.s();
                if (s != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007628", "0");
                    s.await(d.a().e(), TimeUnit.MILLISECONDS);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007629", "0");
                }
                if (f.p().get() != 0 && f.p().get() != 1) {
                    CountDownLatch r = f.r();
                    if (r != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000762s", "0");
                        r.await(3L, TimeUnit.SECONDS);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000762H", "0");
                    }
                    if (!f.k().equals(webResourceRequest.getUrl().toString()) && !TextUtils.equals(f.u(), webResourceRequest.getUrl().toString())) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000762I", "0");
                        com.xunmeng.pinduoduo.meepo.core.message.b g = a().g(page);
                        if (g != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u000763g\u0005\u0007%d", "0", Integer.valueOf(g.I()));
                            g.i = true;
                            g.l = webResourceRequest.getUrl().toString();
                        }
                        i(page, true);
                        return null;
                    }
                    InputStream n = f.n();
                    if (n == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000763u", "0");
                        i(page, true);
                        return null;
                    }
                    String mimeType = ParallelRequestHtmlUtil.getMimeType(f.l(), webResourceRequest);
                    HashMap<String, String> c = com.xunmeng.pinduoduo.web.web_network_tool.f.c(f.l());
                    c.put("x-meco-response-source", MecoHttpHeaders.ResponseSourceValue.NETWORK.getValue());
                    if (f.v().get()) {
                        return com.xunmeng.pinduoduo.web.parallelrequesthtml.a.d.a(page, f, webView, c, mimeType, n);
                    }
                    webResourceResponse = ParallelRequestHtmlUtil.getWebResource(c, mimeType, com.xunmeng.pinduoduo.web.web_network_tool.f.d(f.l()), f.m(), n);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000763R\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", webResourceRequest.getUrl().toString(), mimeType, Integer.valueOf(f.m()), Integer.valueOf(f.o()));
                    i(page, false);
                    return webResourceResponse;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000762r", "0");
                i(page, true);
                return null;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000761p", "0");
        return null;
    }

    public static a a() {
        if (q == null) {
            synchronized (a.class) {
                if (q == null) {
                    q = new a();
                }
            }
        }
        return q;
    }

    public void c(String str, int i, final ForwardProps forwardProps, final Object obj, final com.xunmeng.pinduoduo.meepo.core.message.c cVar) {
        final com.xunmeng.pinduoduo.meepo.core.message.b bVar = new com.xunmeng.pinduoduo.meepo.core.message.b(i);
        l.J(this.p, Integer.valueOf(i), bVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZY\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.p.size()), Integer.valueOf(i));
        bVar.f18135a = true;
        bVar.n = SystemClock.elapsedRealtime();
        bVar.b = ParallelRequestHtmlUtil.isSuccessPreConnectAllHost;
        final f fVar = new f(i, str);
        l.J(this.o, Integer.valueOf(i), fVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000760c\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.o.size()), Integer.valueOf(i));
        try {
            ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "UnoSessionManager#startParallelRequest", new Runnable(this, fVar, forwardProps, bVar, obj, cVar) { // from class: com.xunmeng.pinduoduo.web.parallelrequesthtml.b

                /* renamed from: a  reason: collision with root package name */
                private final a f26078a;
                private final f b;
                private final ForwardProps c;
                private final com.xunmeng.pinduoduo.meepo.core.message.b d;
                private final Object e;
                private final com.xunmeng.pinduoduo.meepo.core.message.c f;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26078a.m(this.b, this.c, this.d, this.e, this.f);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26078a = this;
                    this.b = fVar;
                    this.c = forwardProps;
                    this.d = bVar;
                    this.e = obj;
                    this.f = cVar;
                }
            });
        } catch (Throwable th) {
            Logger.logE("Uno.Parallel-Request.UnoSessionManager", "startParallelRequest error :" + l.r(th), "0");
        }
    }

    public int e(Page page) {
        if (page != null) {
            Object b = page.w().b("PARALLEL_REQUEST_TASK_ID");
            if (b instanceof Integer) {
                return p.b((Integer) b);
            }
            return -1;
        }
        return -1;
    }

    public void j(Integer num, boolean z) {
        if (num != null) {
            k((f) l.g(this.o, num), z);
        }
    }

    public void k(final f fVar, boolean z) {
        if (fVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764S\u0005\u0007%d", "0", Integer.valueOf(fVar.o()));
            fVar.q().set(true);
            this.o.remove(Integer.valueOf(fVar.o()));
            fVar.i().set(true);
            ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Uno).removeCallbacks(fVar.j());
            if (z) {
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("UnoSessionManager#stopProcess", new Runnable(fVar) { // from class: com.xunmeng.pinduoduo.web.parallelrequesthtml.c

                    /* renamed from: a  reason: collision with root package name */
                    private final f f26079a;

                    @Override // java.lang.Runnable
                    public void run() {
                        a.l(this.f26079a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26079a = fVar;
                    }
                });
            }
        }
    }

    private a() {
    }

    private void r(f fVar, ForwardProps forwardProps) {
        try {
            if (TextUtils.isEmpty(forwardProps.getProps())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000760C", "0");
                return;
            }
            JSONObject a2 = q.a(new JSONObject(forwardProps.getProps()));
            if (a2 != null) {
                fVar.g = a2;
            }
        } catch (Throwable th) {
            PLog.e("Uno.Parallel-Request.UnoSessionManager", "initArgs fail : ", th);
        }
    }

    private void s(long j, f fVar) {
        ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Uno).postDelayed("UnoSessionManager#setupTimeoutTimer", fVar.j(), j);
    }

    public f f(Page page) {
        int e = e(page);
        if (e == -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764e", "0");
            return null;
        }
        return (f) l.g(this.o, Integer.valueOf(e));
    }

    public com.xunmeng.pinduoduo.meepo.core.message.b g(Page page) {
        int e = e(page);
        if (e != -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764f\u0005\u0007%d", "0", Integer.valueOf(e));
            return (com.xunmeng.pinduoduo.meepo.core.message.b) l.g(this.p, Integer.valueOf(e));
        }
        return null;
    }

    public void h(Page page) {
        int e = e(page);
        if (e != -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764H\u0005\u0007%d", "0", Integer.valueOf(e));
            this.p.remove(Integer.valueOf(e));
        }
    }

    public void i(Page page, boolean z) {
        int e = e(page);
        if (e != -1) {
            j(Integer.valueOf(e), z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(f fVar, ForwardProps forwardProps, com.xunmeng.pinduoduo.meepo.core.message.b bVar, Object obj, com.xunmeng.pinduoduo.meepo.core.message.c cVar) {
        if (!com.xunmeng.pinduoduo.web.m.a.a.b()) {
            r(fVar, forwardProps);
        }
        h hVar = new h(fVar, bVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765d", "0");
        hVar.e(obj, cVar);
        s(Consts.UPLOAD_TIME_OUT, fVar);
    }

    public AtomicInteger b() {
        return this.n;
    }
}
