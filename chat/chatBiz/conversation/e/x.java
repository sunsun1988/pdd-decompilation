package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class x {
    public static void a(final Conversation conversation, final boolean z) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ConversationMarkTopHelper#ConversationMarkTopHelper", new Runnable(conversation, z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.y

            /* renamed from: a  reason: collision with root package name */
            private final Conversation f10346a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(r0.getIdentifier()).w(this.f10346a.getUid(), this.b, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.x.1
                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                    public void b(String str, Object obj) {
                    }

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                    /* renamed from: c */
                    public void a(Boolean bool) {
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10346a = conversation;
                this.b = z;
            }
        });
    }
}
