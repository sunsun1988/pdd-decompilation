package com.xunmeng.pinduoduo.index.a.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.index.a.a.a;
import com.xunmeng.pinduoduo.index.a.b.c;
import com.xunmeng.pinduoduo.index.a.b.d;
import com.xunmeng.pinduoduo.index.a.b.e;
import com.xunmeng.pinduoduo.index.ui.s;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.index.a.b.b {

    /* renamed from: a  reason: collision with root package name */
    public d f16656a;
    public e b;
    private c e;
    private com.xunmeng.almighty.eventbus.a.a g;
    private WeakReference<com.xunmeng.almighty.eventbus.a.a> h;
    private com.xunmeng.almighty.bean.c<ContainerCode> i = new AnonymousClass1();
    private AlmightyClientService f = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.index.a.a.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.almighty.bean.c<ContainerCode> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(ContainerCode containerCode) {
            String str = "start(), callback(), containerCode = " + containerCode;
            PLog.logI("PddHome.ARecAlmightyImpl", str, "0");
            if (containerCode != null && containerCode.equals(ContainerCode.SUCCESS)) {
                com.xunmeng.pinduoduo.index.a.b.a.d(a.this.f16656a, "Index, " + a.this.b.d() + ", ARec load on need, success");
                return;
            }
            s.d("index_plugins_loaded_demand_failed", str);
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: c */
        public void callback(final ContainerCode containerCode) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "ARecAlmightyImpl#callback", new Runnable(this, containerCode) { // from class: com.xunmeng.pinduoduo.index.a.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f16657a;
                private final ContainerCode b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16657a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16657a = this;
                    this.b = containerCode;
                }
            });
        }

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
        }
    }

    private void k() {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "opt_id", this.b.c());
        l.I(hashMap, "page_sn", "10002");
        if (this.g == null) {
            this.g = new com.xunmeng.pinduoduo.index.a.e.a(this.f16656a, this.b, this.e);
        }
        if (this.h == null) {
            this.h = new WeakReference<>(this.g);
        }
        this.f.addEventListener("all_rec_opt1_list_update", hashMap, this.h);
    }

    private void l() {
        this.f.stopOptionalPlugin("arec_home_opt1", (WeakReference<AlmightyCallback<Boolean>>) null);
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.b
    public void c() {
        this.f.startOptionalPlugin("arec_home_opt1", new WeakReference<>(this.i));
        j();
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.b
    public void d() {
        WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference = this.h;
        if (weakReference != null) {
            this.f.removeEventListener("all_rec_opt1_list_update", weakReference);
        }
        this.g = null;
        l();
    }

    public a(d dVar, e eVar, c cVar) {
        this.f16656a = dVar;
        this.b = eVar;
        this.e = cVar;
    }

    private void j() {
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_start");
        long currentTimeMillis = System.currentTimeMillis();
        k();
        long currentTimeMillis2 = System.currentTimeMillis();
        PLog.logI("PddHome.ARecAlmightyImpl", "onCreate(), serviceTimeDiff = " + (currentTimeMillis2 - currentTimeMillis), "0");
        com.xunmeng.pinduoduo.q.b.a().l("default_home_fragment_initAlmightyClient_end");
    }
}
