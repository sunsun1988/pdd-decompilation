package com.xunmeng.pinduoduo.l;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private final ArrayList<com.xunmeng.pinduoduo.l.d.b> e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final e f16737a = new e();
    }

    private Object[] f() {
        Object[] objArr;
        synchronized (this) {
            if (l.v(this.e) > 0) {
                objArr = this.e.toArray();
            } else {
                objArr = null;
            }
        }
        return objArr;
    }

    public void b(List<com.xunmeng.pinduoduo.l.d.b> list) {
        synchronized (this) {
            if (list != null) {
                if (!list.isEmpty()) {
                    this.e.clear();
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.l.d.b bVar = (com.xunmeng.pinduoduo.l.d.b) V.next();
                        if (bVar != null && com.xunmeng.pinduoduo.l.e.a.a(bVar.f16732a)) {
                            this.e.add(bVar);
                        }
                    }
                }
            }
            this.e.clear();
        }
    }

    public synchronized boolean c() {
        return this.e.isEmpty();
    }

    private e() {
        this.e = new ArrayList<>();
    }

    public com.xunmeng.pinduoduo.l.d.b d(Throwable th) {
        Object[] f = f();
        if (f != null && f.length > 0) {
            for (Object obj : f) {
                com.xunmeng.pinduoduo.l.d.b bVar = (com.xunmeng.pinduoduo.l.d.b) obj;
                if (bVar.i != null && !TextUtils.isEmpty(bVar.i) && !com.xunmeng.pinduoduo.l.a.c().n(bVar.i)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072H7\u0005\u0007%s", "0", bVar.i);
                } else if (bVar.b != null && com.xunmeng.pinduoduo.l.e.a.a(bVar.f16732a) && bVar.b.c(th)) {
                    if (com.xunmeng.pinduoduo.l.e.a.d(bVar.c, bVar.d, th)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072H8", "0", l.r(th));
                        return bVar;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072H9", "0");
                }
            }
            return null;
        }
        return null;
    }

    public static e a() {
        return a.f16737a;
    }
}
