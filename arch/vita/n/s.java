package com.xunmeng.pinduoduo.arch.vita.n;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class s {
    private final String b;

    public s(boolean z, boolean z2, boolean z3) {
        long j;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        j = z2 ? j | 2 : j;
        this.b = String.valueOf(z3 ? j | 4 : j);
    }

    public String a() {
        return this.b;
    }
}
