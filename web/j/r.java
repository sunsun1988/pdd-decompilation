package com.xunmeng.pinduoduo.web.j;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r {
    private static volatile r g;
    private final List<WeakReference<Page>> h = Collections.synchronizedList(new LinkedList());

    public int e(Page page) {
        if (page == null) {
            return -1;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.h);
        while (V.hasNext()) {
            WeakReference weakReference = (WeakReference) V.next();
            if (page.equals((Page) weakReference.get())) {
                return this.h.indexOf(weakReference);
            }
        }
        return -1;
    }

    public static synchronized r a() {
        r rVar;
        synchronized (r.class) {
            if (g == null) {
                synchronized (r.class) {
                    if (g == null) {
                        g = new r();
                    }
                }
            }
            rVar = g;
        }
        return rVar;
    }

    public void b(Page page) {
        if (page == null) {
            return;
        }
        this.h.add(new WeakReference<>(page));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ss\u0005\u0007%s\u0005\u0007%s", "0", page, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.h)));
    }

    public void c(Page page) {
        if (page == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.h);
        while (V.hasNext()) {
            Page page2 = (Page) ((WeakReference) V.next()).get();
            if (page2 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075T1", "0");
                V.remove();
            } else if (page2.equals(page)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075T2\u0005\u0007%s", "0", page);
                V.remove();
                return;
            }
        }
    }

    public Page d(int i) {
        return (Page) ((WeakReference) com.xunmeng.pinduoduo.aop_defensor.l.y(this.h, i)).get();
    }

    public int f() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.h);
    }

    private r() {
    }
}
