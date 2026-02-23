package com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.ConversationPO;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static Conversation a(String str, ConversationPO conversationPO) {
        boolean z;
        if (conversationPO == null) {
            return null;
        }
        Conversation createConv = Conversation.createConv(str);
        createConv.setUid(conversationPO.getUid());
        createConv.setNickName(conversationPO.getNickName());
        createConv.setLogo(conversationPO.getLogo());
        createConv.setDraft(conversationPO.getDraft());
        boolean z2 = false;
        if (conversationPO.isPin() == 1) {
            z = true;
        } else {
            z = false;
        }
        createConv.setPin(z);
        createConv.setRemindType(conversationPO.getRemindType());
        createConv.setUnreadCount(conversationPO.getUnreadCount());
        createConv.setLastLocalId(conversationPO.getLastLocalId());
        createConv.setLastMsgId(conversationPO.getLastMsgId());
        createConv.setLastReadLocalId(conversationPO.getLastReadLocalId());
        createConv.setLastReadMsgId(conversationPO.getLastReadMsgId());
        createConv.setDisplayTime(conversationPO.getDisplayTime());
        createConv.setUpdateTime(conversationPO.getUpdateTime());
        createConv.setSummary(conversationPO.getSummary());
        createConv.setLastMessageStatus(conversationPO.getLastMessageStatus());
        if (!TextUtils.isEmpty(conversationPO.getExt())) {
            Map<String, Object> map = (Map) com.xunmeng.pinduoduo.chat.api.foundation.f.a(conversationPO.getExt(), Map.class);
            createConv.setExt(map);
            if (map != null && map.containsKey("conversation_top")) {
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "conversation_top");
                if (h != null && TextUtils.equals(String.valueOf(h), "true")) {
                    z2 = true;
                }
                createConv.setTop(z2);
            }
        }
        return createConv;
    }

    public static ConversationPO b(Conversation conversation) {
        if (conversation == null) {
            return null;
        }
        ConversationPO conversationPO = new ConversationPO();
        conversationPO.setUid(conversation.getUid());
        conversationPO.setNickName(conversation.getNickName());
        conversationPO.setLogo(conversation.getLogo());
        conversationPO.setDraft(conversation.getDraft());
        conversationPO.setPin(conversation.isPin() ? 1 : 0);
        conversationPO.setRemindType(conversation.getRemindType());
        conversationPO.setUnreadCount(conversation.getUnreadCount());
        conversationPO.setLastLocalId(conversation.getLastLocalId());
        conversationPO.setLastMsgId(conversation.getLastMsgId());
        conversationPO.setLastReadLocalId(conversation.getLastReadLocalId());
        conversationPO.setLastReadMsgId(conversation.getLastReadMsgId());
        conversationPO.setDisplayTime(conversation.getDisplayTime());
        conversationPO.setUpdateTime(conversation.getUpdateTime());
        conversationPO.setSummary(conversation.getSummary());
        conversationPO.setLastMessageStatus(conversation.getLastMessageStatus());
        com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "conversation_top", Boolean.valueOf(conversation.isTop()));
        conversationPO.setExt(com.xunmeng.pinduoduo.chat.api.foundation.f.e(conversation.getExt()));
        return conversationPO;
    }

    public static List<ConversationPO> c(List<Conversation> list) {
        return m.b.i(list).n(b.f10823a).k();
    }

    public static List<Conversation> d(final String str, List<ConversationPO> list) {
        return m.b.i(list).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.c

            /* renamed from: a  reason: collision with root package name */
            private final String f10824a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Conversation a2;
                a2 = a.a(this.f10824a, (ConversationPO) obj);
                return a2;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10824a = str;
            }
        }).k();
    }
}
