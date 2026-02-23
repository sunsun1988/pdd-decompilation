package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static MsgboxConversation a(PushConversation pushConversation) {
        if (pushConversation == null) {
            return null;
        }
        MsgboxConversation msgboxConversation = new MsgboxConversation(pushConversation.getMsgGroup(), pushConversation.getSummary(), pushConversation.getUnreadCount(), pushConversation.getDisplayTime(), pushConversation.getNotificationId());
        msgboxConversation.setId(pushConversation.getId());
        msgboxConversation.setUpdateTime(pushConversation.getUpdateTime());
        msgboxConversation.setMentionText(pushConversation.getMentionText());
        msgboxConversation.setMentionId(pushConversation.getMentionId());
        msgboxConversation.setTop(pushConversation.isTop());
        if (pushConversation.getExt().containsKey("CONVERSATION_SET_UNREAD") && TextUtils.equals(String.valueOf(l.h(pushConversation.getExt(), "CONVERSATION_SET_UNREAD")), "true")) {
            msgboxConversation.setMarkUnread(true);
        }
        msgboxConversation.getConversationExt().setTopByUser = pushConversation.getSetTopByUser();
        return msgboxConversation;
    }

    public static Conversation b(MsgboxConversation msgboxConversation) {
        if (msgboxConversation == null) {
            return null;
        }
        PushConversation pushConversation = new PushConversation(msgboxConversation.getMsgGroup(), msgboxConversation.getSummary(), msgboxConversation.getNotificationId());
        pushConversation.setId(msgboxConversation.getId());
        pushConversation.setUnreadCount(msgboxConversation.getUnreadCount());
        pushConversation.setDisplayTime(msgboxConversation.getDisplayTime());
        pushConversation.setUpdateTime(msgboxConversation.getUpdateTime());
        pushConversation.setMentionId(msgboxConversation.getMentionId());
        pushConversation.setMentionText(msgboxConversation.getMentionText());
        pushConversation.setTop(msgboxConversation.isTop());
        pushConversation.setSetTopByUser(msgboxConversation.getConversationExt().setTopByUser);
        l.I(pushConversation.getExt(), "CONVERSATION_SET_UNREAD", Boolean.valueOf(msgboxConversation.isMarkUnread()));
        return pushConversation;
    }

    public static List<MsgboxConversation> c(List<PushConversation> list) {
        return m.b.i(list).n(b.f13159a).k();
    }

    public static List<Conversation> d(List<MsgboxConversation> list) {
        return m.b.i(list).n(c.f13160a).k();
    }
}
