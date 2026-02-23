package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements Runnable {
    private final com.xunmeng.pinduoduo.chat.foundation.utils.s b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
        return new n(sVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b();
    }

    private n(com.xunmeng.pinduoduo.chat.foundation.utils.s sVar) {
        this.b = sVar;
    }
}
