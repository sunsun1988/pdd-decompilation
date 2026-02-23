package com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.chat.base.c.s;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ab;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends com.xunmeng.pinduoduo.chat.foundation.a.c<Conversation> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10147a;
    private PushConversation w;
    private Conversation x;
    private Conversation y;

    private void A(Collection<Conversation> collection) {
        Conversation conversation;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{collection}, this, f10147a, false, 21330).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList(collection);
        Iterator V = l.V(arrayList);
        while (V.hasNext()) {
            Conversation conversation2 = (Conversation) V.next();
            if (conversation2 == null) {
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PushLogisticConvData", "process data is null");
                V.remove();
            } else {
                if ((conversation2 instanceof PushConversation) && l.R(((PushConversation) conversation2).getMsgGroup(), "7")) {
                    s.a("PushLogisticConvData", "process delete push conversation, conversation: " + conversation2);
                    this.w = null;
                    V.remove();
                } else if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(conversation2.getIdentifier()) == 7) {
                    s.a("PushLogisticConvData", "process delete logistic conversation, conversation: " + conversation2);
                    this.x = null;
                    V.remove();
                }
                z = true;
            }
        }
        if (z) {
            Conversation B = B(this.w, this.x);
            if (B == null && (conversation = this.y) != null) {
                arrayList.add(conversation);
            }
            if (B != null) {
                super.b(Collections.singletonList(B));
            }
            this.y = B;
        }
        super.c(arrayList);
    }

    private static Conversation B(PushConversation pushConversation, Conversation conversation) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{pushConversation, conversation}, null, f10147a, true, 21331);
        if (c.f1422a) {
            return (Conversation) c.b;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PushLogisticConvData", "merge push logistic conversation, push: " + pushConversation + ", logistic: " + conversation);
        if (conversation == null) {
            return pushConversation;
        }
        if (pushConversation == null) {
            if (ab.b(conversation)) {
                final PushConversation a2 = ab.a(conversation.getIdentifier(), conversation);
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "PushLogisticConvData#mergeConversation", new Runnable(a2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.h

                    /* renamed from: a  reason: collision with root package name */
                    private final PushConversation f10149a;

                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(8)).o(this.f10149a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10149a = a2;
                    }
                });
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PushLogisticConvData", "make new push conversation: " + a2);
                return a2;
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mark_logistics_read_when_push_empty_5620", true)) {
                ab.c(conversation.getIdentifier());
            }
            return null;
        }
        pushConversation.setInnerUnreadCount(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(conversation.getIdentifier()).n());
        pushConversation.setInnerDisplayTime(DateUtil.getMills(conversation.getDisplayTime()));
        pushConversation.setInnerUpdateTime(DateUtil.getMills(conversation.getUpdateTime()));
        pushConversation.setInnerSummary(conversation.getSummary());
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PushLogisticConvData", " merge new push conversation: " + pushConversation);
        return pushConversation;
    }

    private void z(Collection<Conversation> collection) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{collection}, this, f10147a, false, 21322).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList(collection);
        Iterator V = l.V(arrayList);
        while (V.hasNext()) {
            Conversation conversation = (Conversation) V.next();
            if (conversation == null) {
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PushLogisticConvData", "process data is null");
                V.remove();
            } else {
                if (conversation instanceof PushConversation) {
                    PushConversation pushConversation = (PushConversation) conversation;
                    if (l.R(pushConversation.getMsgGroup(), "7")) {
                        s.a("PushLogisticConvData", "process push conversation, conversation: " + conversation);
                        this.w = pushConversation;
                        V.remove();
                        z = true;
                    }
                }
                if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(conversation.getIdentifier()) == 7) {
                    s.a("PushLogisticConvData", "process logistic conversation, conversation: " + conversation);
                    this.x = conversation;
                    V.remove();
                    z = true;
                }
            }
        }
        if (z) {
            Conversation B = B(this.w, this.x);
            if (B != null) {
                arrayList.add(B);
            }
            this.y = B;
        }
        super.b(arrayList);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.c, com.xunmeng.pinduoduo.chat.foundation.a.b
    public void b(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, f10147a, false, 21320).f1422a) {
            return;
        }
        s.a("PushLogisticConvData", "add push logistic data" + collection);
        z(collection);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.c, com.xunmeng.pinduoduo.chat.foundation.a.b
    public void c(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, f10147a, false, 21321).f1422a) {
            return;
        }
        s.a("PushLogisticConvData", "delete push logistic data" + collection.size());
        A(collection);
    }

    public f() {
        super(g.f10148a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String e(Conversation conversation) {
        if (conversation == null) {
            return com.pushsdk.a.d;
        }
        return conversation.getUid();
    }
}
