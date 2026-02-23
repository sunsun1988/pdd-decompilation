package com.xunmeng.pinduoduo.event_impl;

import android.app.Application;
import android.os.Build;
import com.xunmeng.pinduoduo.event.c;
import com.xunmeng.pinduoduo.event_impl.j.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements c {
    private static Application d;

    public static void b(Application application) {
        d = application;
        if (!com.aimi.android.common.build.b.i()) {
            ThreadPool.getInstance().ioTaskDelay(ThreadBiz.CS, "event-preload", b.f14656a, 5000L);
        }
    }

    @Override // com.xunmeng.pinduoduo.event.c
    public com.xunmeng.pinduoduo.event.f.a a() {
        boolean z;
        Class<e> cls;
        if (Build.VERSION.SDK_INT <= 19) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.event.f.a aVar = new com.xunmeng.pinduoduo.event.f.a();
        aVar.f14650a = d;
        aVar.b = com.xunmeng.pinduoduo.event_impl.c.a.class;
        aVar.c = com.xunmeng.pinduoduo.event_impl.e.a.class;
        aVar.d = com.xunmeng.pinduoduo.event_impl.g.a.class;
        aVar.e = com.xunmeng.pinduoduo.event_impl.i.a.class;
        if (z) {
            cls = null;
        } else {
            cls = e.class;
        }
        aVar.f = cls;
        aVar.g = com.xunmeng.pinduoduo.event_impl.a.a.class;
        return aVar;
    }
}
