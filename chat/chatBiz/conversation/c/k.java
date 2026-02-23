package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {
    private final Runnable b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(Runnable runnable) {
        return new k(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.run();
    }

    private k(Runnable runnable) {
        this.b = runnable;
    }
}
