package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

/* loaded from: classes4.dex */
public final /* synthetic */ class bu implements Runnable {
    private final com.xunmeng.pinduoduo.chat.chatBiz.a.c b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar) {
        return new bu(cVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d();
    }

    private bu(com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar) {
        this.b = cVar;
    }
}
