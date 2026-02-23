package com.xunmeng.pinduoduo.third_party_web.c;

/* loaded from: classes6.dex */
public final /* synthetic */ class f implements Runnable {
    private final com.xunmeng.pinduoduo.third_party_web.g b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(com.xunmeng.pinduoduo.third_party_web.g gVar) {
        return new f(gVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.m();
    }

    private f(com.xunmeng.pinduoduo.third_party_web.g gVar) {
        this.b = gVar;
    }
}
