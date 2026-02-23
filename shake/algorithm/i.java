package com.xunmeng.pinduoduo.shake.algorithm;

import com.xunmeng.pinduoduo.shake.algorithm.h;

/* loaded from: classes5.dex */
public final /* synthetic */ class i implements Runnable {
    private final h.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(h.a aVar) {
        return new i(aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.f();
    }

    private i(h.a aVar) {
        this.b = aVar;
    }
}
