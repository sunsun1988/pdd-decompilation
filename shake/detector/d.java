package com.xunmeng.pinduoduo.shake.detector;

import com.xunmeng.pinduoduo.shake.algorithm.h;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {
    private final h b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(h hVar) {
        return new d(hVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a();
    }

    private d(h hVar) {
        this.b = hVar;
    }
}
