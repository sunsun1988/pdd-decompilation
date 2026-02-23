package com.xunmeng.pinduoduo.web;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.parallelrequesthtml.ParallelRequestHtmlUtil;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AppWebInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static long f25924a = -1;

    private void d(final Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075NY", "0");
        com.xunmeng.pinduoduo.web.d.f.b("AppWebInitTask#initOnMainThread");
        t.b();
        if (!com.xunmeng.pinduoduo.web_util.c.f26169a) {
            com.xunmeng.pinduoduo.apm.leak.b.b().f(new com.xunmeng.pinduoduo.apm.leak.a.a() { // from class: com.xunmeng.pinduoduo.web.AppWebInitTask.1
                @Override // com.xunmeng.pinduoduo.apm.leak.a.a
                public Map<String, String> b() {
                    return com.xunmeng.pinduoduo.web_util.c.g(context);
                }

                @Override // com.xunmeng.pinduoduo.apm.leak.a.a
                public void c(Set set, String str) {
                    com.xunmeng.pinduoduo.apm.leak.a.b.a(this, set, str);
                }
            });
            com.xunmeng.pinduoduo.apm.caton.b.u().x(new com.xunmeng.pinduoduo.apm.caton.a.a() { // from class: com.xunmeng.pinduoduo.web.AppWebInitTask.2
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
        com.xunmeng.pinduoduo.fastjs.e.b.f14908a.h(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void c(Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075OK", "0");
        com.xunmeng.pinduoduo.web.h.a.a();
        r.a().b();
        com.xunmeng.pinduoduo.web.j.p.b();
        com.xunmeng.pinduoduo.web.web_network_tool.g.a(context);
        f();
        ParallelRequestHtmlUtil.quickCallPreconnect();
        com.xunmeng.pinduoduo.web.f.a.a.a();
        com.xunmeng.pinduoduo.web.g.a.a().b();
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075NX", "0");
        f25924a = SystemClock.elapsedRealtime();
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "AppWebInitTask#run", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.web.c

            /* renamed from: a  reason: collision with root package name */
            private final AppWebInitTask f25941a;
            private final Context b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25941a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25941a = this;
                this.b = context;
            }
        });
        d(context);
    }

    private void f() {
        ThreadPool.getInstance().ioTaskDelay(ThreadBiz.Uno, "AppWebInitTask#asyncCookieInProcess", d.f25948a, 5000L);
    }
}
