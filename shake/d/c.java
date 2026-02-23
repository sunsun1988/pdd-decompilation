package com.xunmeng.pinduoduo.shake.d;

import com.xunmeng.pinduoduo.shake.d.e;

/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {
    private final e.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(e.a aVar) {
        return new c(aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.j();
    }

    private c(e.a aVar) {
        this.b = aVar;
    }
}
