package com.xunmeng.pinduoduo.rocket.core;

import android.os.Process;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final h f19992a;
    public final a b;
    public volatile boolean c = false;
    private final Thread e = ThreadPool.getInstance().createSubBizThread(SubThreadBiz.RocketTaskDispatcher, new Runnable() { // from class: com.xunmeng.pinduoduo.rocket.core.f.1
        @Override // java.lang.Runnable
        public void run() {
            String str;
            String name = Thread.currentThread().getName();
            Process.setThreadPriority(10);
            while (true) {
                try {
                    f.this.b.f19988a.b("[Rocket distribution][%s] Taking next task...", name);
                    c e = f.this.f19992a.e();
                    if (e.j) {
                        f.this.b.f19988a.c("[Rocket distribution][%s] task：[%s] need to be executed immediately", name, e.f);
                    } else {
                        com.xunmeng.pinduoduo.rocket.core.a.b bVar = f.this.b.f19988a;
                        String str2 = e.f;
                        if (f.this.b.b.a()) {
                            str = "Paused";
                        } else {
                            str = "Resumed";
                        }
                        bVar.d("[Rocket distribution][%s] task：[%s] waiting for execution，Current Rocket status：%s", name, str2, str);
                        f.this.b.b.d();
                    }
                    f.this.b.f19988a.c("[Rocket distribution][%s] task [%s] enter the execution state.", name, e.f);
                    e eVar = new e();
                    e.l(eVar);
                    eVar.b();
                    f.this.b.f19988a.c("[Rocket distribution][%s] task [%s] enter completed state", name, e.f);
                    f.this.f19992a.f(e);
                    f.this.f19992a.d(e);
                    f.this.f19992a.g();
                } catch (InterruptedException e2) {
                    if (f.this.c) {
                        f.this.b.f19988a.b("[Rocket distribution][%s] quit.", name);
                        return;
                    }
                    f.this.b.f19988a.c("[Rocket distribution][%s] does not exit, but a blocking exception occurred:%s", name, com.xunmeng.pinduoduo.rocket.core.a.g.b(e2));
                }
            }
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        this.c = true;
        this.e.interrupt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(a aVar, h hVar) {
        this.b = aVar;
        this.f19992a = hVar;
    }
}
