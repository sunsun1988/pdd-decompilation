package com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.MessagePO;
import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public static Message a(MsgSyncItem msgSyncItem, String str) {
        LstMessage lstMessage = msgSyncItem.message;
        if (msgSyncItem != null && lstMessage != null) {
            Message createMessage = Message.createMessage(str, lstMessage.getType());
            createMessage.setMsgId(lstMessage.getMsg_id());
            createMessage.setClientMsgId(lstMessage.getClientMsgId());
            createMessage.setType(lstMessage.getType());
            createMessage.setFrom(lstMessage.getFrom().getUid());
            createMessage.setTo(lstMessage.getTo().getUid());
            createMessage.setTime(g(lstMessage.getTs(), 0L));
            createMessage.setStatus(1);
            createMessage.setMessageBody(msgSyncItem.messageStr);
            createMessage.setLstMessage(msgSyncItem.message);
            createMessage.setSummary(createMessage.parseSummary());
            com.xunmeng.pinduoduo.aop_defensor.l.I(createMessage.getExt(), "datasdk_sync_type", Integer.valueOf(msgSyncItem.syncType));
            return createMessage;
        }
        return null;
    }

    public static Message b(LstMessage lstMessage) {
        if (lstMessage == null) {
            return null;
        }
        Message createMessage = Message.createMessage(lstMessage.getType());
        createMessage.setMsgId(lstMessage.getMsg_id());
        createMessage.setClientMsgId(lstMessage.getClientMsgId());
        createMessage.setType(lstMessage.getType());
        createMessage.setFrom(lstMessage.getFrom().getUid());
        createMessage.setTo(lstMessage.getTo().getUid());
        createMessage.setTime(g(lstMessage.getTs(), 0L));
        createMessage.setStatus(1);
        createMessage.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
        createMessage.setLstMessage(lstMessage);
        createMessage.setSummary(createMessage.parseSummary());
        return createMessage;
    }

    public static Message c(String str, MessagePO messagePO) {
        if (messagePO == null) {
            return null;
        }
        Message createMessage = Message.createMessage(str, messagePO.getType());
        createMessage.setId(messagePO.getId());
        createMessage.setMsgId(messagePO.getMsgId());
        createMessage.setClientMsgId(messagePO.getClientMsgId());
        createMessage.setType(messagePO.getType());
        createMessage.setFrom(messagePO.getFrom());
        createMessage.setTo(messagePO.getTo());
        createMessage.setTime(messagePO.getTime());
        createMessage.setStatus(messagePO.getStatus());
        createMessage.setMessageBody(messagePO.getMessageBody());
        createMessage.setSummary(messagePO.getSummary());
        if (!TextUtils.isEmpty(messagePO.getExt())) {
            createMessage.setExt((Map) com.xunmeng.pinduoduo.chat.api.foundation.f.a(messagePO.getExt(), Map.class));
        }
        return createMessage;
    }

    public static MessagePO d(Message message) {
        if (message == null) {
            return null;
        }
        MessagePO messagePO = new MessagePO();
        messagePO.setId(message.getId());
        messagePO.setMsgId(message.getMsgId());
        messagePO.setClientMsgId(message.getClientMsgId());
        messagePO.setType(message.getType());
        messagePO.setFrom(message.getFrom());
        messagePO.setTo(message.getTo());
        messagePO.setTime(message.getTime());
        messagePO.setStatus(message.getStatus());
        messagePO.setMessageBody(message.getMessageBody());
        messagePO.setSummary(message.getSummary());
        messagePO.setExt(com.xunmeng.pinduoduo.chat.api.foundation.f.e(message.getExt()));
        return messagePO;
    }

    public static List<MessagePO> e(List<Message> list) {
        return m.b.i(list).n(j.f10828a).k();
    }

    public static List<Message> f(final String str, List<MessagePO> list) {
        return m.b.i(list).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.k

            /* renamed from: a  reason: collision with root package name */
            private final String f10829a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Message c;
                c = i.c(this.f10829a, (MessagePO) obj);
                return c;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10829a = str;
            }
        }).k();
    }

    public static long g(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e) {
                Logger.w("NumberUtils", e);
            }
        }
        return j;
    }
}
