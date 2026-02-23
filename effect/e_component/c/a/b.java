package com.xunmeng.pinduoduo.effect.e_component.c.a;

import java.util.concurrent.Callable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b<V> implements Callable<V> {
    private final Callable<V> b;
    private final String c;

    public static <V> Callable<V> a(Callable<V> callable, String str) {
        if (callable instanceof b) {
            return callable;
        }
        return new b(callable, str);
    }

    @Override // java.util.concurrent.Callable
    public V call() throws Exception {
        return (V) com.xunmeng.pinduoduo.effect.e_component.c.a.h(this.b, this.c);
    }

    b(Callable<V> callable, String str) {
        this.b = callable;
        this.c = str;
    }
}
