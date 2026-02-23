package com.xunmeng.pinduoduo.shake.d;

import com.xunmeng.pinduoduo.shake.d.a;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {
    private final a.c b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(a.c cVar) {
        return new d(cVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b();
    }

    private d(a.c cVar) {
        this.b = cVar;
    }
}
