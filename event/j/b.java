package com.xunmeng.pinduoduo.event.j;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.config.EventGeneralConfig;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void a(final PddHandler pddHandler, boolean z) {
        long j;
        Runnable runnable = new Runnable(pddHandler) { // from class: com.xunmeng.pinduoduo.event.j.c

            /* renamed from: a  reason: collision with root package name */
            private final PddHandler f14655a;

            @Override // java.lang.Runnable
            public void run() {
                b.b(this.f14655a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14655a = pddHandler;
            }
        };
        if (z) {
            j = 30000;
        } else {
            j = 3600000;
        }
        pddHandler.postDelayed("Event.trim", runnable, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(PddHandler pddHandler) {
        c();
        a(pddHandler, false);
    }

    private static void c() {
        EventGeneralConfig c = com.xunmeng.pinduoduo.event.config.a.a().c();
        int i = a.i();
        int diskCacheLimit = c.getDiskCacheLimit();
        com.xunmeng.pinduoduo.event.h.a.b("Event.EventStorageHelper", "trimLocalDataInternal count=%d limit=%d", Integer.valueOf(i), Integer.valueOf(diskCacheLimit));
        if (i > diskCacheLimit) {
            int i2 = i - diskCacheLimit;
            HashMap hashMap = new HashMap();
            l.I(hashMap, "trim_count", i2 + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.event.error.a.a(103, hashMap);
            a.h(i2);
        }
    }
}
