package com.xunmeng.pinduoduo.web.prerender;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    private static volatile boolean c;
    private static List<Runnable> d = new ArrayList();

    static {
        com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.c(new f.a() { // from class: com.xunmeng.pinduoduo.web.prerender.i.1
            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.a
            public void c(boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000761j", "0");
                i.a();
            }

            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.a
            public void a(boolean z) {
                super.a(z);
            }

            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.a
            public void b(boolean z) {
                super.b(z);
            }
        });
    }

    public static synchronized void a() {
        synchronized (i.class) {
            c = true;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
            while (V.hasNext()) {
                Runnable runnable = (Runnable) V.next();
                if (runnable != null) {
                    runnable.run();
                }
                V.remove();
            }
            d = null;
        }
    }

    public static synchronized void b(Runnable runnable) {
        synchronized (i.class) {
            if (runnable == null) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760I\u0005\u0007%b", "0", Boolean.valueOf(c));
            if (c) {
                runnable.run();
            } else {
                List<Runnable> list = d;
                if (list != null) {
                    list.add(runnable);
                }
            }
        }
    }
}
