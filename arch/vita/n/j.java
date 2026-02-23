package com.xunmeng.pinduoduo.arch.vita.n;

import android.os.SystemClock;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.n.j;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j implements g {
    public static com.android.efix.a b;
    public final com.xunmeng.pinduoduo.arch.vita.fs.d c;
    public final com.xunmeng.pinduoduo.arch.vita.fs.b.a d;
    public final com.xunmeng.pinduoduo.arch.vita.e e;
    private final int h;
    private final String i;
    private final String j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.n.j$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8579a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f8579a, false, 4547).f1422a) {
                return;
            }
            if (AbTest.instance().isFlowControl("ab_vita_report_sdk_launch_cost_6400", false) || com.xunmeng.pinduoduo.arch.vita.b.a.n()) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "track_key", "sdk_launch");
                HashMap hashMap2 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "sdk_launch_cost", Long.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.D().a()));
                com.xunmeng.pinduoduo.arch.vita.b.a.k().b(10260L, hashMap, null, null, hashMap2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072BJ\u0005\u0007%s", "0", Long.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.D().a()));
            }
            if (!j.this.e.b() && com.xunmeng.pinduoduo.arch.vita.utils.t.a()) {
                if (AbTest.instance().isFlowControl("ab_vita_read_test", false) || com.xunmeng.pinduoduo.arch.vita.b.a.n()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Cd", "0");
                    final boolean z = !j.this.f(24L);
                    if (z) {
                        j.this.g();
                    }
                    Collection<LocalComponentInfo> a2 = j.this.d.a();
                    final ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    for (LocalComponentInfo localComponentInfo : a2) {
                        if (localComponentInfo != null) {
                            concurrentLinkedQueue.offer(localComponentInfo);
                        }
                    }
                    int min = Math.min(concurrentLinkedQueue.size(), 3);
                    for (int i = 0; i < min; i++) {
                        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "ReadTest#vitaReadTest", new Runnable(this, concurrentLinkedQueue, z) { // from class: com.xunmeng.pinduoduo.arch.vita.n.k

                            /* renamed from: a  reason: collision with root package name */
                            private final j.AnonymousClass1 f8580a;
                            private final Queue b;
                            private final boolean c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f8580a.c(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f8580a = this;
                                this.b = concurrentLinkedQueue;
                                this.c = z;
                            }
                        });
                    }
                    if (!AbTest.instance().isFlowControl("ab_vita_delete_vlock_6590", true)) {
                        return;
                    }
                    com.xunmeng.pinduoduo.sensitive_api.storage.l.e(new File(com.xunmeng.pinduoduo.arch.vita.b.a.y(), ".locker"), "BS");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ch", "0");
                }
            }
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(Queue queue, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.d.f fVar;
            while (true) {
                LocalComponentInfo localComponentInfo = (LocalComponentInfo) queue.poll();
                if (localComponentInfo != null) {
                    if (j.this.e.b()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ci", "0");
                    } else {
                        if (z) {
                            fVar = new com.xunmeng.pinduoduo.arch.vita.fs.d.h(91575L);
                        } else {
                            fVar = new com.xunmeng.pinduoduo.arch.vita.fs.d.f() { // from class: com.xunmeng.pinduoduo.arch.vita.n.j.1.1
                                public static com.android.efix.a f;

                                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.f
                                public void a(String str) {
                                    if (com.android.efix.d.c(new Object[]{str}, this, f, false, 4537).f1422a) {
                                        return;
                                    }
                                    com.xunmeng.pinduoduo.arch.vita.fs.d.g.a(this, str);
                                }

                                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.f
                                public void b(String str, String str2, boolean z2, long j) {
                                    if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z2 ? (byte) 1 : (byte) 0), new Long(j)}, this, f, false, 4558).f1422a) {
                                        return;
                                    }
                                    com.xunmeng.pinduoduo.arch.vita.fs.d.g.b(this, str, str2, z2, j);
                                }

                                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.f
                                public void c(String str, com.xunmeng.pinduoduo.arch.vita.fs.d.j jVar) {
                                    if (com.android.efix.d.c(new Object[]{str, jVar}, this, f, false, 4563).f1422a) {
                                        return;
                                    }
                                    com.xunmeng.pinduoduo.arch.vita.fs.d.g.c(this, str, jVar);
                                }

                                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.f
                                public void d(String str, com.xunmeng.pinduoduo.arch.vita.fs.d.j jVar) {
                                    if (com.android.efix.d.c(new Object[]{str, jVar}, this, f, false, 4566).f1422a) {
                                        return;
                                    }
                                    com.xunmeng.pinduoduo.arch.vita.fs.d.g.d(this, str, jVar);
                                }

                                @Override // com.xunmeng.pinduoduo.arch.vita.fs.d.f
                                public void e(String str, com.xunmeng.pinduoduo.arch.vita.fs.d.j jVar) {
                                    if (com.android.efix.d.c(new Object[]{str, jVar}, this, f, false, 4570).f1422a) {
                                        return;
                                    }
                                    com.xunmeng.pinduoduo.arch.vita.fs.d.g.e(this, str, jVar);
                                }
                            };
                        }
                        com.xunmeng.pinduoduo.arch.vita.fs.d.j c = j.this.c.a(localComponentInfo.uniqueName).c(fVar, 1, false, true);
                        if (c == null) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00072CH\u0005\u0007%s", "0", localComponentInfo.uniqueName);
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072CI\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", c.c(), c.a(), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(c.d())));
                            c.k();
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.g
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 4540).f1422a) {
            return;
        }
        HandlerBuilder.shareHandler(ThreadBiz.BS).postAtTime("ReadTest#vitaReadTestDelay", new AnonymousClass1(), SystemClock.uptimeMillis() + this.h);
    }

    public boolean f(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, b, false, 4550);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return System.currentTimeMillis() - com.xunmeng.pinduoduo.arch.vita.b.a.g().m().getLong("vita_last_read_test_time", 0L) < ((j * 60) * 60) * 1000;
    }

    public void g() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 4555).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.b.a.g().m().putLong("vita_last_read_test_time", System.currentTimeMillis());
    }

    public j(com.xunmeng.pinduoduo.arch.vita.fs.d dVar, com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar, com.xunmeng.pinduoduo.arch.vita.e eVar) {
        this(dVar, aVar, eVar, 20000);
    }

    public j(com.xunmeng.pinduoduo.arch.vita.fs.d dVar, com.xunmeng.pinduoduo.arch.vita.fs.b.a aVar, com.xunmeng.pinduoduo.arch.vita.e eVar, int i) {
        this.i = "-patch.vlock";
        this.j = ".vlock";
        this.c = dVar;
        this.d = aVar;
        this.e = eVar;
        this.h = i;
    }
}
