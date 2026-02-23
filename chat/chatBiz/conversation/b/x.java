package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* loaded from: classes3.dex */
public final /* synthetic */ class x implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f10138a = new x();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ConversationListModel#refreshScene", new Runnable((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) obj) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.t

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d f10134a;

            @Override // java.lang.Runnable
            public void run() {
                m.p(this.f10134a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10134a = r1;
            }
        });
    }

    private x() {
    }
}
