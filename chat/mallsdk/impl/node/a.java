package com.xunmeng.pinduoduo.chat.mallsdk.impl.node;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.CommonConversationMarkReadNode;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private String c;
    private CommonConversationMarkReadNode d;

    public void a(String str) {
        Conversation l = com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.c).c().l(str);
        if (l != null && l.getAllUnreadCount() > 0) {
            l.setUnreadCount(0);
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(l.getLastMsgId(), l.getLastReadMsgId())) {
                l.setLastReadMsgId(l.getLastMsgId());
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(l.getExt(), "CONVERSATION_SET_UNREAD", false);
            com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.c).c().s(l);
            CommonConversationMarkReadNode commonConversationMarkReadNode = this.d;
            String b = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(str, com.aimi.android.common.auth.b.o());
            commonConversationMarkReadNode.b(b, com.pushsdk.a.d + String.valueOf(l.getDisplayTime()), l.getLastMsgId(), 0, 3);
        }
    }

    public void b() {
        this.d.c();
    }

    public a(String str) {
        this.c = str;
        this.d = new CommonConversationMarkReadNode(str);
    }
}
