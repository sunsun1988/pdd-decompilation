package com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker;

import cc.suitalk.ipcinvoker.b.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.service.ExperimentProcessIPCService;
import com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.service.IMEProcessIPCService;
import com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.service.LifecycleProcessIPCService;
import com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.service.MainProcessIPCService;
import com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.service.SupportProcessIPCService;
import com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.service.TitanProcessIPCService;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.SmartExecutor;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import com.xunmeng.pinduoduo.z.a.a.v;
import java.util.concurrent.Executor;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends cc.suitalk.ipcinvoker.b.b {
    public static com.android.efix.a e;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Executor j(String str) {
        SubThreadBiz subThreadBiz;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, e, true, 20155);
        if (c.f1422a) {
            return (Executor) c.b;
        }
        if (str != null && str.startsWith("IPCInvoker#TP-Thread-S-")) {
            subThreadBiz = SubThreadBiz.IPCInvokerS;
        } else {
            subThreadBiz = SubThreadBiz.IPCInvokerC;
        }
        final SmartExecutor smartExecutor = ThreadPool.getInstance().getSmartExecutor(subThreadBiz);
        return new Executor(smartExecutor) { // from class: com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.d

            /* renamed from: a  reason: collision with root package name */
            private final SmartExecutor f6343a;

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                a.k(this.f6343a, runnable);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6343a = smartExecutor;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(SmartExecutor smartExecutor, final Runnable runnable) {
        if (com.android.efix.d.c(new Object[]{smartExecutor, runnable}, null, e, true, 20157).f1422a) {
            return;
        }
        smartExecutor.execute("IPCInvoker#execute", new NoLogRunnable(runnable) { // from class: com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker.e

            /* renamed from: a  reason: collision with root package name */
            private final Runnable f6344a;

            @Override // java.lang.Runnable
            public void run() {
                a.l(this.f6344a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6344a = runnable;
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return z.a(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Runnable runnable) {
        if (com.android.efix.d.c(new Object[]{runnable}, null, e, true, 20158).f1422a) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, e, true, 20159);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.bridge.a.e();
    }

    @Override // cc.suitalk.ipcinvoker.b.b, cc.suitalk.ipcinvoker.b.e
    public void b(g gVar) {
        if (com.android.efix.d.c(new Object[]{gVar}, this, e, false, 20152).f1422a) {
            return;
        }
        gVar.g(b.b);
        gVar.c(new com.xunmeng.pinduoduo.z.a.a.f());
        if (cc.suitalk.ipcinvoker.e.f()) {
            gVar.i(1);
        }
        gVar.h(new v());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071RY", "0");
        gVar.d(c.b);
        gVar.f(new com.xunmeng.pinduoduo.z.a.a.g(com.pushsdk.a.d));
        gVar.e(new com.xunmeng.pinduoduo.z.a.a.b());
    }

    @Override // cc.suitalk.ipcinvoker.b.e
    public void d(g gVar) {
        if (com.android.efix.d.c(new Object[]{gVar}, this, e, false, 20153).f1422a) {
            return;
        }
        gVar.b("com.xunmeng.pinduoduo", MainProcessIPCService.class);
        gVar.b("com.xunmeng.pinduoduo:support", SupportProcessIPCService.class);
        gVar.b("com.xunmeng.pinduoduo:titan", TitanProcessIPCService.class);
        gVar.b("com.xunmeng.pinduoduo:lifecycle", LifecycleProcessIPCService.class);
        gVar.b("com.xunmeng.pinduoduo:exp", ExperimentProcessIPCService.class);
        gVar.b("com.xunmeng.pinduoduo:ime", IMEProcessIPCService.class);
    }
}
