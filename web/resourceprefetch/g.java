package com.xunmeng.pinduoduo.web.resourceprefetch;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements MessageReceiver {
    private static volatile g i = null;
    private static boolean o = true;
    private static boolean p = q();
    private m j;
    private ResourcePrefetchItemQueue k;
    private Runnable l;
    private volatile String m;
    private volatile String n;

    public void c(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007656\u0005\u0007%s", "0", str);
        g(str, false, true);
    }

    public void d(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007657\u0005\u0007%s", "0", str);
        g(str, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000767s\u0005\u0007%s", "0", str);
        this.j.c(str);
    }

    public static g b() {
        if (i == null) {
            synchronized (g.class) {
                if (i == null) {
                    i = new g();
                }
            }
        }
        return i;
    }

    private static boolean q() {
        if (!com.xunmeng.pinduoduo.fastjs.e.b.c) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764B", "0");
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_resource_prefetch_5970", "false"));
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        ResourcePrefetchItemQueue resourcePrefetchItemQueue;
        if (message0 != null && !TextUtils.isEmpty(message0.name)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007655\u0005\u0007%s", "0", message0.name);
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("FastJs.message_center_finish_init", message0.name)) {
                c(this.n);
                return;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("FastJs.message_center_meco_init_finished", message0.name) && (resourcePrefetchItemQueue = this.k) != null) {
                resourcePrefetchItemQueue.handleMecoInitFinished();
                return;
            } else {
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764X", "0");
    }

    private g() {
        if (p) {
            this.j = new m();
            this.k = new ResourcePrefetchItemQueue();
            if (!FastJS.isFinishInit()) {
                MessageCenter.getInstance().register(this, "FastJs.message_center_finish_init");
            }
            Logger.logI("Uno.ResourcePrefetchManager", "ResourcePrefetchManager init : " + mecox.c.a.e(), "0");
            if (com.xunmeng.pinduoduo.fastjs.e.a.a().c()) {
                MessageCenter.getInstance().register(this, "FastJs.message_center_meco_init_finished");
            }
        }
    }

    private void r() {
        boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_resource_prefetch_5970", "false"));
        if (g != p && !g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000767r", "0");
            p = false;
        }
    }

    public void e() {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("ResourcePrefetchManager#asyncStopResourcePrefetch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.resourceprefetch.h

            /* renamed from: a  reason: collision with root package name */
            private final g f26115a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26115a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26115a = this;
            }
        });
    }

    public void f() {
        r();
        if (!p) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765I", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000765J", "0");
        this.j.b();
        Runnable runnable = this.l;
        if (runnable != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765U\u0005\u0007%s", "0", runnable);
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).removeCallbacks(this.l);
        }
        this.k.clear();
        this.m = null;
    }

    public void g(final String str, boolean z, boolean z2) {
        int e;
        r();
        if (!p) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765V", "0");
        } else if (FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.NONE) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765W\u0005\u0007%s", "0", str);
            this.n = str;
        } else if (FastJS.getWebViewKernelType() != FastJS.WebViewKernelType.MECO) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000765X", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766H\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
            if (z2 && !com.xunmeng.pinduoduo.aa.a.a().d()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766I", "0");
            } else if (TextUtils.equals(str, this.m)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766Q", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766R\u0005\u0007%s\u0005\u0007%s", "0", this.m, str);
                f();
                this.m = str;
                if (TextUtils.isEmpty(str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000766S", "0");
                    return;
                }
                j.a(str, true);
                this.l = new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.web.resourceprefetch.i

                    /* renamed from: a  reason: collision with root package name */
                    private final g f26116a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f26116a.h(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26116a = this;
                        this.b = str;
                    }
                };
                if (z) {
                    ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("ResourcePrefetchManager#tryResourcePrefetch", this.l);
                    return;
                }
                if (o) {
                    e = com.xunmeng.pinduoduo.web.resourceprefetch.a.b.a().d();
                    o = false;
                } else {
                    e = com.xunmeng.pinduoduo.web.resourceprefetch.a.b.a().e();
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767j\u0005\u0007%d", "0", Integer.valueOf(e));
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("ResourcePrefetchManager#tryResourcePrefetch", this.l, e);
            }
        }
    }

    public ResourcePrefetchItemQueue a() {
        return this.k;
    }
}
