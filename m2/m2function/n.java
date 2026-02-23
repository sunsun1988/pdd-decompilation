package com.xunmeng.pinduoduo.m2.m2function;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n<E> {
    private int d = 20;
    private Object[] c = new Object[20];

    public void a(int i, E e) {
        int i2 = this.d;
        if (i >= i2) {
            int max = Math.max(i2 * 2, i + 1);
            this.d = max;
            this.c = Arrays.copyOf(this.c, max);
        }
        this.c[i] = e;
    }

    public E b(int i) {
        if (i >= this.d) {
            return null;
        }
        return (E) this.c[i];
    }
}
