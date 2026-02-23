package com.xunmeng.pinduoduo.volantis.kenithelper.b;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import xmg.mobilebase.kenit.entry.ApplicationLike;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a(int i, String str) {
        String valueOf;
        try {
            com.xunmeng.pinduoduo.volantis.c.c b = b();
            if (b == null) {
                valueOf = "0";
            } else {
                valueOf = String.valueOf(b.b());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("patchVersion", valueOf);
            ITracker.error().d(i).f(str).g(hashMap).e(30079).l();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.volantis.kenithelper.a.b.b("KenitErrorTracker", l.r(th));
        }
    }

    private static com.xunmeng.pinduoduo.volantis.c.c b() {
        ApplicationLike h = com.xunmeng.pinduoduo.volantis.kenithelper.a.h();
        if (h != null && h.getApplication() != null) {
            return com.xunmeng.pinduoduo.volantis.c.c.a();
        }
        return null;
    }
}
