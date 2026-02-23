package com.xunmeng.pinduoduo.z.a.a;

import android.os.SystemClock;
import cc.suitalk.ipcinvoker.b.d;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.z.a.b.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements cc.suitalk.ipcinvoker.b.d {
    volatile cc.suitalk.ipcinvoker.j.a d;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(long j, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        String str;
        com.xunmeng.pinduoduo.z.a.b.a d = aVar.d("moduleId", "threadSwitchingTime").d("subType", "bindService");
        if (cc.suitalk.ipcinvoker.tools.a.b()) {
            str = "1";
        } else {
            str = "0";
        }
        d.d("isForeground", str).d("exp", com.pushsdk.a.d).f("costTime", j).j();
    }

    @Override // cc.suitalk.ipcinvoker.b.d
    public cc.suitalk.ipcinvoker.j.a a() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = new a("IPCInvoker#Worker", ThreadPool.getInstance().newWorkerHandler(ThreadBiz.BS, true));
                }
            }
        }
        return this.d;
    }

    @Override // cc.suitalk.ipcinvoker.b.d
    public cc.suitalk.ipcinvoker.j.a b() {
        return new a("IPCInvoker#Main", ThreadPool.getInstance().newMainHandler(ThreadBiz.BS));
    }

    @Override // cc.suitalk.ipcinvoker.b.d
    public d.a c(final String str) {
        return new d.a(str) { // from class: com.xunmeng.pinduoduo.z.a.a.c
            private final String b;

            @Override // cc.suitalk.ipcinvoker.b.d.a
            public boolean a(Runnable runnable) {
                boolean h;
                h = b.h(this.b, runnable);
                return h;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean h(String str, final Runnable runnable) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.IPCInvokerBindService, str, new Runnable(elapsedRealtime, runnable) { // from class: com.xunmeng.pinduoduo.z.a.a.d

            /* renamed from: a  reason: collision with root package name */
            private final long f26278a;
            private final Runnable b;

            @Override // java.lang.Runnable
            public void run() {
                b.i(this.f26278a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26278a = elapsedRealtime;
                this.b = runnable;
            }
        }, true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(long j, Runnable runnable) {
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        runnable.run();
        com.xunmeng.pinduoduo.z.a.b.a.b(10679L, new a.InterfaceC0951a(elapsedRealtime) { // from class: com.xunmeng.pinduoduo.z.a.a.e
            private final long b;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                b.j(this.b, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = elapsedRealtime;
            }
        });
    }
}
