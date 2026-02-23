package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class z {
    public static void b(final Conversation conversation, boolean z) {
        if (z) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ConversationMarkUnReadHelper#markUnreadMomentsConversationread", new Runnable(conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.aa

                /* renamed from: a  reason: collision with root package name */
                private final Conversation f10325a;

                @Override // java.lang.Runnable
                public void run() {
                    z.d(this.f10325a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10325a = conversation;
                }
            });
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ConversationMarkUnReadHelper#markUnreadMomentsConversation", new Runnable(conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ab

                /* renamed from: a  reason: collision with root package name */
                private final Conversation f10326a;

                @Override // java.lang.Runnable
                public void run() {
                    z.c(this.f10326a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10326a = conversation;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Conversation conversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "CONVERSATION_SET_UNREAD", true);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(conversation.getIdentifier()).s(conversation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Conversation conversation) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(conversation.getIdentifier()).u(conversation.getUid());
        NotificationHelper.a();
    }

    public static void a(Conversation conversation, boolean z) {
        b(conversation, z);
    }
}
