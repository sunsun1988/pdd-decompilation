package com.xunmeng.pinduoduo.timeline.widget.danmu;

import com.tencent.mars.xlog.PLog;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l<T> {

    /* renamed from: a  reason: collision with root package name */
    final a<T> f25058a;
    a<T> b;
    a<T> c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public T f25059a;
        public a<T> b;

        public String toString() {
            T t = this.f25059a;
            if (t == null) {
                return "head";
            }
            return t.toString();
        }

        public a(T t) {
            this.f25059a = t;
        }

        public a() {
        }
    }

    public synchronized void d(T t) {
        a<T> aVar = new a<>(t);
        this.b.b = aVar;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void e(List<T> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            d(V.next());
        }
    }

    public synchronized void f(T t) {
        a<T> aVar = new a<>(t);
        aVar.b = this.f25058a.b;
        this.f25058a.b = aVar;
    }

    public synchronized void g(T t) {
        if (this.c == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qA", "0");
            f(t);
            this.c = this.f25058a;
            return;
        }
        a<T> aVar = new a<>(t);
        aVar.b = this.c.b;
        this.c.b = aVar;
        if (aVar.b == null) {
            this.b = aVar;
        }
    }

    public synchronized void h(T t) {
        if (this.f25058a.b == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qB", "0");
            return;
        }
        a<T> aVar = this.f25058a;
        while (true) {
            a<T> aVar2 = aVar;
            aVar = aVar.b;
            if (aVar == null) {
                break;
            } else if (t.equals(aVar.f25059a)) {
                if (this.c == aVar) {
                    this.c = aVar2;
                }
                aVar2.b = aVar.b;
                if (aVar == this.b) {
                    this.b = aVar2;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
        r0.f25059a = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void i(T r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.xunmeng.pinduoduo.timeline.widget.danmu.l$a<T> r0 = r2.f25058a     // Catch: java.lang.Throwable -> L1b
            com.xunmeng.pinduoduo.timeline.widget.danmu.l$a<T> r0 = r0.b     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L9
            monitor-exit(r2)
            return
        L9:
            com.xunmeng.pinduoduo.timeline.widget.danmu.l$a<T> r0 = r2.f25058a     // Catch: java.lang.Throwable -> L1b
        Lb:
            com.xunmeng.pinduoduo.timeline.widget.danmu.l$a<T> r0 = r0.b     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L19
            T r1 = r0.f25059a     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto Lb
            r0.f25059a = r3     // Catch: java.lang.Throwable -> L1b
        L19:
            monitor-exit(r2)
            return
        L1b:
            r3 = move-exception
            monitor-exit(r2)
            goto L1f
        L1e:
            throw r3
        L1f:
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.widget.danmu.l.i(java.lang.Object):void");
    }

    public synchronized void j() {
        while (this.f25058a.b != null) {
            a<T> aVar = this.f25058a.b.b;
            this.f25058a.b.b = null;
            this.f25058a.b = aVar;
        }
        a<T> aVar2 = this.f25058a;
        this.b = aVar2;
        this.c = aVar2;
    }

    public synchronized boolean k() {
        boolean z;
        if (this.b == this.f25058a) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized a<T> l() {
        a<T> aVar = this.c;
        if (aVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qC", "0");
            this.c = this.f25058a;
        } else {
            a<T> aVar2 = aVar.b;
            this.c = aVar2;
            if (aVar2 == null) {
                this.c = this.f25058a;
            }
        }
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void m() {
        this.c = this.f25058a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean n() {
        boolean z;
        if (this.c == this.f25058a) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean o() {
        boolean z;
        if (this.c == this.b) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public synchronized int p() {
        int i;
        i = 0;
        for (a<T> aVar = this.f25058a.b; aVar != null; aVar = aVar.b) {
            i++;
        }
        return i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        synchronized (this) {
            sb.append("size: ");
            sb.append(p());
            sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h("\ncurrentNode: %s", this.c));
            sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h("\nreal head: %s", this.f25058a.b));
            sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h("\ntail: %s", this.b));
        }
        return sb.toString();
    }

    public l() {
        a<T> aVar = new a<>();
        this.f25058a = aVar;
        this.b = aVar;
        this.c = aVar;
    }
}
