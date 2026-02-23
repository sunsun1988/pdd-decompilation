package com.xunmeng.pinduoduo.third_party_web;

import android.content.Context;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.j.p;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    private static volatile boolean f;

    public static void a(final Context context) {
        if (f) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "ThirdPartyWebSubProcessInit#init", new Runnable(context) { // from class: com.xunmeng.pinduoduo.third_party_web.l

            /* renamed from: a  reason: collision with root package name */
            private final Context f22786a;

            @Override // java.lang.Runnable
            public void run() {
                k.b(this.f22786a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22786a = context;
            }
        });
    }

    private static void g(final Context context) {
        com.xunmeng.pinduoduo.web.d.f.b("ThreadPartyWebSubProcessInit#initOnMainThread");
        com.xunmeng.pinduoduo.apm.leak.b.b().f(new com.xunmeng.pinduoduo.apm.leak.a.a() { // from class: com.xunmeng.pinduoduo.third_party_web.k.1
            @Override // com.xunmeng.pinduoduo.apm.leak.a.a
            public Map<String, String> b() {
                return com.xunmeng.pinduoduo.web_util.c.g(context);
            }

            @Override // com.xunmeng.pinduoduo.apm.leak.a.a
            public void c(Set set, String str) {
                com.xunmeng.pinduoduo.apm.leak.a.b.a(this, set, str);
            }
        });
        com.xunmeng.pinduoduo.apm.caton.b.u().x(new com.xunmeng.pinduoduo.apm.caton.a.a() { // from class: com.xunmeng.pinduoduo.third_party_web.k.2
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                return com.xunmeng.pinduoduo.web_util.c.g(context);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.caton.a.a
            public void c(com.xunmeng.pinduoduo.apm.caton.a aVar) {
                com.xunmeng.pinduoduo.apm.caton.a.b.a(this, aVar);
            }
        });
    }

    public static void b(final Context context) {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("ThirdPartyWebInitTask#run", new Runnable(context) { // from class: com.xunmeng.pinduoduo.third_party_web.m

            /* renamed from: a  reason: collision with root package name */
            private final Context f22787a;

            @Override // java.lang.Runnable
            public void run() {
                k.h(this.f22787a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22787a = context;
            }
        });
        g(context);
        f = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(Context context) {
        p.b();
        i();
    }

    private static void i() {
        ThreadPool.getInstance().delayTask(ThreadBiz.Uno, "ThirdPartyWebInitTask#asyncCookieInProcess", n.f22788a, 5000L);
    }
}
