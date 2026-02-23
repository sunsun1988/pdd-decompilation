package com.xunmeng.pinduoduo.index.a.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.index.a.e.e;
import com.xunmeng.pinduoduo.index.ui.s;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e implements com.xunmeng.pinduoduo.index.a.b.b {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.index.a.b.d f16661a;
    public com.xunmeng.pinduoduo.index.a.b.e b;
    private com.xunmeng.pinduoduo.index.a.b.c e;
    private com.xunmeng.almighty.eventbus.a.a g;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> h;
    private com.xunmeng.almighty.eventbus.a.a i;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> j;
    private com.xunmeng.almighty.eventbus.a.a k;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> l;
    private com.xunmeng.almighty.bean.c<ContainerCode> m = new AnonymousClass1();
    private AlmightyClientService f = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.index.a.e.e$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.almighty.bean.c<ContainerCode> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(ContainerCode containerCode) {
            String str = "start(), callback(), containerCode = " + containerCode;
            PLog.logI("PddHome.IndexRecAlmightyImpl", str, "0");
            if (containerCode != null && containerCode.equals(ContainerCode.SUCCESS)) {
                com.xunmeng.pinduoduo.index.a.b.a.d(e.this.f16661a, "Index, " + e.this.b.d() + ", Rec load on need, success");
                return;
            }
            s.d("index_plugins_loaded_demand_failed", str);
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: c */
        public void callback(final ContainerCode containerCode) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "RecAlmightyImpl#callback", new Runnable(this, containerCode) { // from class: com.xunmeng.pinduoduo.index.a.e.f

                /* renamed from: a  reason: collision with root package name */
                private final e.AnonymousClass1 f16662a;
                private final ContainerCode b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16662a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16662a = this;
                    this.b = containerCode;
                }
            });
        }

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
        }
    }

    private void o() {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "opt_id", this.b.c());
        l.I(hashMap, "page_sn", "10002");
        if (this.g == null) {
            this.g = new g(this.f16661a, this.b, this.e);
        }
        if (this.h == null) {
            this.h = new WeakReference<>(this.g);
        }
        this.f.addEventListener("rec_opt_list_update", hashMap, this.h);
        if (this.i == null) {
            this.i = new c(this.f16661a, this.b);
        }
        if (this.j == null) {
            this.j = new WeakReference<>(this.i);
        }
        this.f.addEventListener("rec_opt_page_refresh", hashMap, this.j);
        if (this.k == null) {
            this.k = new a(this.f16661a, this.b, this.e);
        }
        if (this.l == null) {
            this.l = new WeakReference<>(this.k);
        }
        this.f.addEventListener("all_rec_opt1_list_update", hashMap, this.l);
    }

    private void p() {
        this.f.stopOptionalPlugin("rec_home_opt1", (WeakReference<AlmightyCallback<Boolean>>) null);
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.b
    public void c() {
        this.f.startOptionalPlugin("rec_home_opt1", new WeakReference<>(this.m));
        n();
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.b
    public void d() {
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference = this.h;
        if (weakReference != null) {
            this.f.removeEventListener("rec_opt_list_update", weakReference);
        }
        this.g = null;
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference2 = this.j;
        if (weakReference2 != null) {
            this.f.removeEventListener("rec_opt_page_refresh", weakReference2);
        }
        this.i = null;
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference3 = this.l;
        if (weakReference3 != null) {
            this.f.removeEventListener("all_rec_opt1_list_update", weakReference3);
        }
        this.k = null;
        p();
    }

    public e(com.xunmeng.pinduoduo.index.a.b.d dVar, com.xunmeng.pinduoduo.index.a.b.e eVar, com.xunmeng.pinduoduo.index.a.b.c cVar) {
        this.f16661a = dVar;
        this.b = eVar;
        this.e = cVar;
    }

    private void n() {
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_start");
        long currentTimeMillis = System.currentTimeMillis();
        o();
        long currentTimeMillis2 = System.currentTimeMillis();
        PLog.logI("PddHome.IndexRecAlmightyImpl", "onCreate(), serviceTimeDiff = " + (currentTimeMillis2 - currentTimeMillis), "0");
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_end");
    }
}
