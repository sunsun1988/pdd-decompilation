package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private String c;
    private CommonConversationMarkReadNode d;

    public void a(String str) {
        Conversation l = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.c).b().l(str);
        if (l != null) {
            if (l.getAllUnreadCount() > 0 || e(l) || l.isPin()) {
                l.setUnreadCount(0);
                com.xunmeng.pinduoduo.aop_defensor.l.I(l.getExt(), "CONVERSATION_SET_UNREAD", false);
                f(l);
                l.setPin(false);
                if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(l.getLastMsgId(), l.getLastReadMsgId())) {
                    l.setLastReadMsgId(l.getLastMsgId());
                }
                com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.c).b().s(l);
                CommonConversationMarkReadNode commonConversationMarkReadNode = this.d;
                commonConversationMarkReadNode.b(str, com.pushsdk.a.d + l.getDisplayTime(), l.getLastMsgId(), 0, 3);
            }
        }
    }

    public void b() {
        this.d.c();
    }

    public a(String str) {
        this.c = str;
        this.d = new CommonConversationMarkReadNode(str);
    }

    private boolean e(Conversation conversation) {
        String str;
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "conversation_mention_text");
        if (h instanceof String) {
            str = (String) h;
        } else {
            str = com.pushsdk.a.d;
        }
        return !TextUtils.isEmpty(str);
    }

    private void f(Conversation conversation) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "conversation_mention_text", com.pushsdk.a.d);
        conversation.getExt().remove("conversation_mention_text_priority");
    }
}
