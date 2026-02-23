package com.xunmeng.pinduoduo.timeline.e;

import android.os.Process;
import android.os.SystemClock;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        for (int i = 0; i < 3; i++) {
            h(new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.e.f

                /* renamed from: a  reason: collision with root package name */
                private final a f23102a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23102a.d();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23102a = this;
                }
            });
            h(new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.e.g

                /* renamed from: a  reason: collision with root package name */
                private final a f23103a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23103a.e();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23103a = this;
                }
            });
        }
    }

    private void h(Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "AsyncPreloadXmlTask#asyncIoTask", runnable);
    }

    private void i(Runnable runnable) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "AsyncPreloadXmlTask#asyncComputeTask", runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void g() {
        if (!com.xunmeng.pinduoduo.social.common.n.a.d().f22045a && !com.xunmeng.pinduoduo.social.common.n.a.d().c) {
            com.xunmeng.pinduoduo.social.common.b.b.a().c(NewBaseApplication.getContext(), R.layout.pdd_res_0x7f0c064b, "app_timeline_fragment_moments_v2", null);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a1", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void f() {
        if (!com.xunmeng.pinduoduo.social.common.n.a.d().b && !com.xunmeng.pinduoduo.social.common.n.a.d().c) {
            com.xunmeng.pinduoduo.social.common.b.b.a().c(NewBaseApplication.getContext(), R.layout.pdd_res_0x7f0c0600, "app_timeline_cell_new_top_ugc", null);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ag", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void d() {
        if (!com.xunmeng.pinduoduo.social.common.n.a.d().b && !com.xunmeng.pinduoduo.social.common.n.a.d().c) {
            com.xunmeng.pinduoduo.social.common.b.b.a().c(NewBaseApplication.getContext(), R.layout.pdd_res_0x7f0c05f2, "app_timeline_cell_header_user_info_v2", null);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aE", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void e() {
        if (!com.xunmeng.pinduoduo.social.common.n.a.d().b && !com.xunmeng.pinduoduo.social.common.n.a.d().c) {
            com.xunmeng.pinduoduo.social.common.b.b.a().c(NewBaseApplication.getContext(), R.layout.pdd_res_0x7f0c05f4, "app_timeline_cell_interaction_action_brief", null);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aN", "0");
        }
    }

    public void a() {
        if (com.xunmeng.pinduoduo.social.common.n.a.d().j()) {
            if (com.xunmeng.pinduoduo.social.common.n.a.d().k()) {
                i(new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.e.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a f23098a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23098a.g();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23098a = this;
                    }
                });
                i(new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.e.c

                    /* renamed from: a  reason: collision with root package name */
                    private final a f23099a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23099a.f();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23099a = this;
                    }
                });
                ThreadPool.getInstance().delayTask(ThreadBiz.PXQ, "AsyncPreloadXmlTask#delayTask", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.e.d

                    /* renamed from: a  reason: collision with root package name */
                    private final a f23100a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23100a.c();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23100a = this;
                    }
                }, 0L);
                return;
            }
            i(new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.e.e

                /* renamed from: a  reason: collision with root package name */
                private final a f23101a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23101a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23101a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int threadPriority = Process.getThreadPriority(0);
        try {
            Process.setThreadPriority(-10);
            g();
            f();
            for (int i = 0; i < 3; i++) {
                d();
                e();
            }
            PLog.logI("AsyncPreloadXmlTask", "inflate cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
        } finally {
            Process.setThreadPriority(threadPriority);
        }
    }
}
