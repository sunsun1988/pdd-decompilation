package com.xunmeng.pinduoduo.timeline.videoalbum.c;

/* loaded from: classes6.dex */
public final /* synthetic */ class q implements Runnable {
    private final com.xunmeng.pinduoduo.timeline.videoalbum.c.a.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(com.xunmeng.pinduoduo.timeline.videoalbum.c.a.a aVar) {
        return new q(aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.g();
    }

    private q(com.xunmeng.pinduoduo.timeline.videoalbum.c.a.a aVar) {
        this.b = aVar;
    }
}
