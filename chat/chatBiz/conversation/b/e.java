package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10113a;

    public static com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f10113a, true, 21345);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.foundation.a.b) c.b;
        }
        com.xunmeng.pinduoduo.chat.foundation.b.d<Conversation, String> dVar = new com.xunmeng.pinduoduo.chat.foundation.b.d<Conversation, String>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.e.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10114a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.b.d
            /* renamed from: c */
            public String b(Conversation conversation) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{conversation}, this, f10114a, false, 21347);
                if (c2.f1422a) {
                    return (String) c2.b;
                }
                if (conversation == null) {
                    return com.pushsdk.a.d;
                }
                if (conversation instanceof PushConversation) {
                    return "push_" + conversation.getUid();
                }
                return conversation.getUid();
            }
        };
        final Comparator<Conversation> e = com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.p.e();
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.z()) {
            return new com.xunmeng.pinduoduo.chat.foundation.a.o(dVar);
        }
        return new com.xunmeng.pinduoduo.chat.foundation.a.c<Conversation>(dVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.e.2
            @Override // com.xunmeng.pinduoduo.chat.foundation.a.c
            public Comparator<Conversation> d() {
                return e;
            }
        };
    }

    public static com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f10113a, true, 21358);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.foundation.a.b) c.b;
        }
        com.xunmeng.pinduoduo.chat.foundation.b.d<Conversation, String> dVar = new com.xunmeng.pinduoduo.chat.foundation.b.d<Conversation, String>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.e.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10116a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.b.d
            /* renamed from: c */
            public String b(Conversation conversation) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{conversation}, this, f10116a, false, 21348);
                if (c2.f1422a) {
                    return (String) c2.b;
                }
                if (conversation == null) {
                    return com.pushsdk.a.d;
                }
                return conversation.getUid();
            }
        };
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.z()) {
            return new com.xunmeng.pinduoduo.chat.foundation.a.o(dVar);
        }
        return new com.xunmeng.pinduoduo.chat.foundation.a.c(dVar);
    }
}
