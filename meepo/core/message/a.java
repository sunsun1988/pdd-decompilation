package com.xunmeng.pinduoduo.meepo.core.message;

import java.util.BitSet;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private BitSet e = new BitSet();

    public void d() {
        c(3);
    }

    public boolean a(int i) {
        return this.e.get(i);
    }

    public void b(int i) {
        this.e.set(i);
    }

    public void c(int i) {
        this.e.clear(i);
    }
}
