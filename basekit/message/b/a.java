package com.xunmeng.pinduoduo.basekit.message.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a<T> {
    private final List<T> e = new ArrayList();

    public abstract T c();

    public abstract void d(T t);

    public T a() {
        synchronized (this.e) {
            int u = l.u(this.e);
            if (u > 0) {
                return this.e.remove(u - 1);
            }
            return c();
        }
    }

    public void b(T t) {
        d(t);
        synchronized (this.e) {
            if (l.u(this.e) < 100) {
                this.e.add(t);
            }
        }
    }
}
