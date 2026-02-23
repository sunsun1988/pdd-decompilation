package com.xunmeng.pinduoduo.app_default_home.a.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.pinduoduo.app_default_home.a.a.a;
import com.xunmeng.pinduoduo.app_default_home.a.c.h;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.pinduoduo.app_default_home.a.b.b {

    /* renamed from: a  reason: collision with root package name */
    public i f7094a;
    private com.xunmeng.pinduoduo.app_default_home.a.b.d f;
    private g g;
    private com.xunmeng.almighty.eventbus.a.a i;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> j;
    private com.xunmeng.almighty.eventbus.a.a k;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> l;
    private com.xunmeng.almighty.eventbus.a.a m;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> n;
    private com.xunmeng.almighty.bean.c<ContainerCode> o = new AnonymousClass1();
    private AlmightyClientService h = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.a.a.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.almighty.bean.c<ContainerCode> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(ContainerCode containerCode) {
            String str = "start(), callback(), containerCode = " + containerCode;
            PLog.logI("PddHome.ARecAlmightyImpl", str, "0");
            if (containerCode != null && containerCode.equals(ContainerCode.SUCCESS)) {
                com.xunmeng.pinduoduo.app_default_home.a.b.a.a(a.this.f7094a, "Home ARec load on need, success");
            } else {
                com.xunmeng.pinduoduo.app_default_home.util.d.g("home_plugins_loaded_demand_failed", str);
            }
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: c */
        public void callback(final ContainerCode containerCode) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "ARecAlmightyImpl#callback", new Runnable(this, containerCode) { // from class: com.xunmeng.pinduoduo.app_default_home.a.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f7095a;
                private final ContainerCode b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7095a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7095a = this;
                    this.b = containerCode;
                }
            });
        }

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
        }
    }

    private void q() {
        if (this.i == null) {
            this.i = new c(this.f7094a, this.g, this.f);
        }
        if (this.j == null) {
            this.j = new WeakReference<>(this.i);
        }
        this.h.addEventListener("arec_home_list_refresh", (Map<String, String>) null, this.j);
        if (this.k == null) {
            this.k = new e(this.f7094a, this.g, this.f);
        }
        if (this.l == null) {
            this.l = new WeakReference<>(this.k);
        }
        this.h.addEventListener("arec_home_list_update", (Map<String, String>) null, this.l);
        if (this.m == null) {
            this.m = new h(this.f7094a, this.g, this.f);
        }
        if (this.n == null) {
            this.n = new WeakReference<>(this.m);
        }
        this.h.addEventListener("rec_home_timeout_refresh", (Map<String, String>) null, this.n);
    }

    private void r(WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference) {
        this.h.startOptionalPlugin("arec_home", weakReference);
    }

    private void s() {
        this.h.stopOptionalPlugin("arec_home", (WeakReference<AlmightyCallback<Boolean>>) null);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.b
    public void b() {
        r(new WeakReference<>(this.o));
        p();
    }

    public void d() {
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference = this.j;
        if (weakReference != null) {
            this.h.removeEventListener("arec_home_list_refresh", weakReference);
        }
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference2 = this.l;
        if (weakReference2 != null) {
            this.h.removeEventListener("arec_home_list_update", weakReference2);
        }
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference3 = this.n;
        if (weakReference3 != null) {
            this.h.removeEventListener("rec_home_timeout_refresh", weakReference3);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.b
    public void e() {
        if (!com.xunmeng.pinduoduo.app_default_home.a.a.b(this.h, "arec_home")) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000720D\u0005\u0007%s", "0", "arec_home");
            r(null);
        }
    }

    public a(i iVar, g gVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        this.f7094a = iVar;
        this.g = gVar;
        this.f = dVar;
    }

    private void p() {
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_start");
        long currentTimeMillis = System.currentTimeMillis();
        q();
        long currentTimeMillis2 = System.currentTimeMillis();
        PLog.logI("PddHome.ARecAlmightyImpl", "onCreate(), serviceTimeDiff = " + (currentTimeMillis2 - currentTimeMillis), "0");
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_end");
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.b
    public void c() {
        d();
        this.i = null;
        this.k = null;
        this.m = null;
        s();
    }
}
