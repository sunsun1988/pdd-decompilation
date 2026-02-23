package com.xunmeng.pinduoduo.app_default_home.a.c;

import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.bean.AlmightyResponse;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.almighty.service.container.AlmightyContainerCacheService;
import com.xunmeng.pinduoduo.app_default_home.a.c.d;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements com.xunmeng.pinduoduo.app_default_home.a.b.b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7101a;
    public com.xunmeng.pinduoduo.app_default_home.i d;
    private com.xunmeng.pinduoduo.app_default_home.a.b.d i;
    private com.xunmeng.almighty.eventbus.a.a j;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> k;
    private com.xunmeng.pinduoduo.home.base.e.b l = new com.xunmeng.pinduoduo.home.base.e.b("AlmightyIdleTaskHandler", (int) com.pushsdk.a.e);
    private com.xunmeng.almighty.bean.c<ContainerCode> m = new AnonymousClass1();
    public AlmightyClientService f = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.a.c.d$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements com.xunmeng.almighty.bean.c<ContainerCode> {
        public static com.android.efix.a b;

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: d */
        public void callback(final ContainerCode containerCode) {
            if (com.android.efix.d.c(new Object[]{containerCode}, this, b, false, 3484).f1422a) {
                return;
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "CommonRecAlmightyImpl#adAlmightyCallbackWait", new Runnable(this, containerCode) { // from class: com.xunmeng.pinduoduo.app_default_home.a.c.f

                /* renamed from: a  reason: collision with root package name */
                private final d.AnonymousClass1 f7104a;
                private final ContainerCode b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7104a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7104a = this;
                    this.b = containerCode;
                }
            });
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(ContainerCode containerCode) {
            String str = "start(), callback(), common_Home containerCode = " + containerCode;
            PLog.logI("PddHome.CommonRecAlmightyImpl", str, "0");
            if (containerCode != null && containerCode.equals(ContainerCode.SUCCESS)) {
                com.xunmeng.pinduoduo.app_default_home.a.b.a.a(d.this.d, "Home commonHome load on need, success");
                Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.a.c.g

                    /* renamed from: a  reason: collision with root package name */
                    private final d.AnonymousClass1 f7105a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7105a.f();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7105a = this;
                    }
                };
                if (com.xunmeng.pinduoduo.e.i.a("ab_home_work_thread_sync_data_6840", true)) {
                    ThreadPool.getInstance().delayTask(ThreadBiz.Home, "CommonRecAlmightyImpl#callback", runnable, 1000L);
                    return;
                } else {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "CommonRecAlmightyImpl#callback", runnable, 1000L);
                    return;
                }
            }
            com.xunmeng.pinduoduo.app_default_home.util.d.g("home_plugins_loaded_demand_failed", str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f() {
            AlmightyContainerCacheService almightyContainerCacheService = (AlmightyContainerCacheService) d.this.f.getService(d.this.d.getContext(), AlmightyContainerCacheService.class);
            if (almightyContainerCacheService == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000720V", "0");
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000720W\u0005\u0007%s", "0", com.xunmeng.pinduoduo.app_default_home.g.b().I());
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("org", com.xunmeng.pinduoduo.app_default_home.g.b().I());
            almightyContainerCacheService.i("common_home", "home_recommend_org", JSONFormatUtils.toJson(jsonObject), true, new AlmightyCallback<AlmightyResponse<Void>>() { // from class: com.xunmeng.pinduoduo.app_default_home.a.c.d.1.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f7102a;

                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                /* renamed from: c */
                public void callback(AlmightyResponse<Void> almightyResponse) {
                    if (com.android.efix.d.c(new Object[]{almightyResponse}, this, f7102a, false, 3481).f1422a) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000720S\u0005\u0007%b", "0", Boolean.valueOf(almightyResponse.isSuccess()));
                }
            });
        }

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
        }
    }

    private void n() {
        if (com.android.efix.d.c(new Object[0], this, f7101a, false, 3482).f1422a || !com.aimi.android.common.auth.b.K()) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_start");
        long currentTimeMillis = System.currentTimeMillis();
        o();
        long currentTimeMillis2 = System.currentTimeMillis();
        PLog.logI("PddHome.CommonRecAlmightyImpl", "onCreate(), serviceTimeDiff = " + (currentTimeMillis2 - currentTimeMillis), "0");
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_end");
    }

    private void o() {
        if (com.android.efix.d.c(new Object[0], this, f7101a, false, 3483).f1422a) {
            return;
        }
        if (this.j == null) {
            this.j = new a(this.d, this.i);
        }
        if (this.k == null) {
            this.k = new WeakReference<>(this.j);
        }
        this.f.addEventListener("home_list_top", (Map<String, String>) null, this.k);
    }

    private void p(WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference) {
        if (com.android.efix.d.c(new Object[]{weakReference}, this, f7101a, false, 3486).f1422a) {
            return;
        }
        this.f.startOptionalPlugin("common_home", weakReference);
    }

    private void q() {
        if (com.android.efix.d.c(new Object[0], this, f7101a, false, 3487).f1422a) {
            return;
        }
        this.f.stopOptionalPlugin("common_home", (WeakReference<AlmightyCallback<Boolean>>) null);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.b
    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f7101a, false, 3485).f1422a) {
            return;
        }
        this.l.a(new com.xunmeng.pinduoduo.home.base.e.c(this) { // from class: com.xunmeng.pinduoduo.app_default_home.a.c.e

            /* renamed from: a  reason: collision with root package name */
            private final d f7103a;

            @Override // com.xunmeng.pinduoduo.home.base.e.c
            public void b() {
                this.f7103a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7103a = this;
            }
        });
        n();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.b
    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f7101a, false, 3488).f1422a) {
            return;
        }
        g();
        this.j = null;
        this.k = null;
        q();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.b
    public void e() {
        if (!com.android.efix.d.c(new Object[0], this, f7101a, false, 3491).f1422a && !com.xunmeng.pinduoduo.app_default_home.a.a.b(this.f, "common_home")) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007210\u0005\u0007%s", "0", "common_home");
            this.f.startOptionalPlugin("common_home", (WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>>) null);
        }
    }

    public void g() {
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference;
        if (!com.android.efix.d.c(new Object[0], this, f7101a, false, 3489).f1422a && (weakReference = this.k) != null) {
            this.f.removeEventListener("home_list_top", weakReference);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        p(new WeakReference<>(this.m));
    }

    public d(com.xunmeng.pinduoduo.app_default_home.i iVar, com.xunmeng.pinduoduo.app_default_home.a.b.d dVar) {
        this.d = iVar;
        this.i = dVar;
    }
}
