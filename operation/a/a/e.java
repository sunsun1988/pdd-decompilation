package com.xunmeng.pinduoduo.operation.a.a;

/* loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {
    private final a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(a aVar) {
        return new e(aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.f();
    }

    private e(a aVar) {
        this.b = aVar;
    }
}
