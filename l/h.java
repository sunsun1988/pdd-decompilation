package com.xunmeng.pinduoduo.l;

import android.os.Looper;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.l.d.c;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private static volatile h d;
    private final com.xunmeng.pinduoduo.l.d.c e = new com.xunmeng.pinduoduo.l.d.c();

    public static h a() {
        if (d == null) {
            synchronized (h.class) {
                if (d == null) {
                    d = new h();
                }
            }
        }
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean g(java.lang.Throwable r5) {
        /*
            r4 = this;
            com.xunmeng.pinduoduo.l.d.c r0 = r4.e
            boolean r0 = r0.e
            r1 = 1
            if (r0 == 0) goto L12
            com.xunmeng.pinduoduo.l.a r0 = com.xunmeng.pinduoduo.l.a.c()
            boolean r0 = r0.r(r5)
            if (r0 == 0) goto L12
            return r1
        L12:
            com.xunmeng.pinduoduo.l.d.c r0 = r4.e
            java.util.List<java.lang.String> r0 = r0.f
            if (r0 == 0) goto L4f
            com.xunmeng.pinduoduo.l.d.c r0 = r4.e
            java.util.List<java.lang.String> r0 = r0.f
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r0)
            if (r0 <= 0) goto L4f
            java.lang.String r5 = com.xunmeng.pinduoduo.aop_defensor.l.r(r5)
            if (r5 == 0) goto L4f
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L4f
            com.xunmeng.pinduoduo.l.d.c r0 = r4.e
            java.util.List<java.lang.String> r0 = r0.f
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L36:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4f
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = android.text.TextUtils.equals(r2, r5)
            if (r3 != 0) goto L4e
            boolean r2 = java.util.regex.Pattern.matches(r2, r5)
            if (r2 == 0) goto L36
        L4e:
            return r1
        L4f:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.l.h.g(java.lang.Throwable):boolean");
    }

    private void h(Throwable th, c.a aVar) {
        if (!TextUtils.isEmpty(aVar.c)) {
            c.e(aVar.c);
        }
        if (aVar.b) {
            c.a(th);
        }
        if (aVar.d) {
            c.f();
        }
        if (aVar.e != null && aVar.e.f16734a) {
            c.g(aVar.e, aVar.b);
        }
    }

    private c.a i(String str) {
        if (this.e.b == null) {
            return null;
        }
        Iterator V = l.V(this.e.b);
        while (V.hasNext()) {
            c.a aVar = (c.a) V.next();
            if (aVar != null && l.R(str, aVar.f16736a) && (aVar.f == null || a.c().n(aVar.f))) {
                Logger.logI("Pdd.PageBandageManager", "isHitWhitePageUrl.cur page:" + str, "0");
                return aVar;
            }
        }
        return null;
    }

    private boolean j(String str) {
        if (this.e.f16735a == null) {
            return false;
        }
        return this.e.f16735a.contains(str);
    }

    public void b(com.xunmeng.pinduoduo.l.d.c cVar) {
        if (cVar != null && cVar.c != null) {
            this.e.c = cVar.c;
            this.e.f16735a = cVar.f16735a;
            this.e.b = cVar.b;
            this.e.f = cVar.f;
            this.e.d = cVar.d;
            this.e.e = cVar.e;
        }
    }

    private h() {
    }

    private void f(Throwable th, c.a aVar) {
        boolean z;
        c.c(th);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        if (this.e.d && !z) {
            return;
        }
        if (!aVar.b && a.c().l(aVar.f16736a) && g(th)) {
            aVar.b = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072H6", "0");
        }
        if (a.c().m()) {
            if (!TextUtils.isEmpty(aVar.c)) {
                aVar.c = null;
            }
            if (aVar.e != null) {
                aVar.e = null;
            }
        }
        h(th, aVar);
    }

    public boolean c(Throwable th) {
        String k = a.c().k();
        Logger.logI("Pdd.PageBandageManager", "consumeThrowable.curPageUrl:" + k, "0");
        if (k != null && !TextUtils.isEmpty(k)) {
            if (this.e.c != null && l.u(this.e.c) > 0) {
                if (j(k)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hq", "0");
                    return false;
                }
                c.a i = i(k);
                if (i == null) {
                    return false;
                }
                if (a.c().l(k) && g(th)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072HJ", "0");
                    return false;
                }
                List<Throwable> list = null;
                Iterator V = l.V(this.e.c);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (!TextUtils.isEmpty(str)) {
                        if (TextUtils.equals(str, th.getClass().getName())) {
                            Logger.logI("Pdd.PageBandageManager", "consumeThrowable.match exception:" + str, "0");
                            f(th, i);
                            return true;
                        }
                        if (list == null) {
                            list = com.xunmeng.pinduoduo.l.e.a.c(th, 3);
                        }
                        Iterator V2 = l.V(list);
                        while (V2.hasNext()) {
                            Throwable th2 = (Throwable) V2.next();
                            if (th2 != null && TextUtils.equals(str, th2.getClass().getName())) {
                                Logger.logI("Pdd.PageBandageManager", "consumeThrowable.throwable causes match exception:" + str, "0");
                                f(th, i);
                                return true;
                            }
                        }
                        continue;
                    }
                }
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hp", "0");
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ho", "0");
        return false;
    }
}
