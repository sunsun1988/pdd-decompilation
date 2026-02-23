package com.xunmeng.pinduoduo.sa.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private final List<com.xunmeng.pinduoduo.sa.c.a> d = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static b f20061a = new b();
    }

    public void b(com.xunmeng.pinduoduo.sa.c.a aVar) {
        synchronized (this.d) {
            this.d.add(aVar);
        }
    }

    public Object[] c() {
        Object[] objArr;
        synchronized (this.d) {
            if (l.u(this.d) > 0) {
                objArr = this.d.toArray();
            } else {
                objArr = null;
            }
        }
        return objArr;
    }

    b() {
    }

    public static b a() {
        return a.f20061a;
    }
}
