package com.xunmeng.pinduoduo.app_pay.biz.a;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {
    private final com.xunmeng.pinduoduo.pay_core.a.b b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(com.xunmeng.pinduoduo.pay_core.a.b bVar) {
        return new e(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.k();
    }

    private e(com.xunmeng.pinduoduo.pay_core.a.b bVar) {
        this.b = bVar;
    }
}
