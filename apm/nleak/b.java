package com.xunmeng.pinduoduo.apm.nleak;

import android.content.Context;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static volatile b i;
    private com.xunmeng.pinduoduo.apm.nleak.b.d j;

    public static b a() {
        if (i == null) {
            synchronized (b.class) {
                if (i == null) {
                    i = new b();
                }
            }
        }
        return i;
    }

    public void b(com.xunmeng.pinduoduo.apm.nleak.b.d dVar) {
        this.j = dVar;
        NLeakDetector.instance().init(dVar);
    }

    public void c(com.xunmeng.pinduoduo.apm.nleak.b.e eVar) {
        if (eVar != null) {
            NLeakDetector.instance().registerSoCallback(eVar);
        }
    }

    public void d(com.xunmeng.pinduoduo.apm.nleak.b.e eVar) {
        if (eVar != null) {
            NLeakDetector.instance().unregisterSoCallback(eVar);
        }
    }

    public void e(com.xunmeng.pinduoduo.apm.nleak.b.a aVar) {
        if (aVar != null) {
            NLeakDetector.instance().registerBacktraceCallback(aVar);
        }
    }

    public void f(com.xunmeng.pinduoduo.apm.nleak.b.a aVar) {
        if (aVar != null) {
            NLeakDetector.instance().unregisterBacktraceCallback(aVar);
        }
    }

    public void g(com.xunmeng.pinduoduo.apm.nleak.b.c cVar) {
        if (cVar != null) {
            NLeakDetector.instance().registerLifecycleCallback(cVar);
        }
    }

    public void h(Context context) {
        NLeakDetector.instance().startMonitor(context, new c());
    }

    private b() {
    }
}
