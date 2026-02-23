package com.xunmeng.pinduoduo.arch.config.internal;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.util.UpdateToDate;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static h_0 f8202a;
    private static com.xunmeng.pinduoduo.arch.foundation.a.e<j> d;

    public static j b() {
        return d.get();
    }

    public static m c(com.xunmeng.pinduoduo.arch.foundation.a.e<j> eVar) {
        c bVar;
        d = eVar;
        long currentTimeMillis = System.currentTimeMillis();
        e d2 = e.d();
        long currentTimeMillis2 = System.currentTimeMillis();
        f8202a = new h_0(d2, com.xunmeng.pinduoduo.arch.foundation.c.c().d());
        long currentTimeMillis3 = System.currentTimeMillis();
        com.xunmeng.pinduoduo.arch.config.internal.util.d.c("lm-cost", currentTimeMillis2 - currentTimeMillis);
        com.xunmeng.pinduoduo.arch.config.internal.util.d.c("event-dispatcher-cost", currentTimeMillis3 - currentTimeMillis2);
        if (!com.xunmeng.pinduoduo.arch.config.e.a.v() && !com.xunmeng.pinduoduo.arch.config.e.a.w()) {
            bVar = new com.xunmeng.pinduoduo.arch.config.internal.f.c(f8202a);
        } else {
            bVar = new com.xunmeng.pinduoduo.arch.config.internal.f.b(f8202a);
        }
        try {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "RemoteConfig#ConfigDelegateInit", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.d.1
                @Override // java.lang.Runnable
                public void run() {
                    a.a();
                    com.xunmeng.pinduoduo.arch.config.e.g.k();
                }
            });
        } catch (Throwable th) {
            Logger.logE("PinRC.Initializer", "ConfigDelegate init error: " + l.r(th), "0");
        }
        UpdateToDate.b();
        return new h(d2, bVar);
    }
}
