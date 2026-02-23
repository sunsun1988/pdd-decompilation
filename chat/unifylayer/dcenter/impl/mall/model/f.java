package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.MessageListItem;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.o;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static Message a(MessageListItem messageListItem) {
        if (messageListItem == null) {
            return null;
        }
        LstMessage message = messageListItem.getMessage();
        MMessage a2 = o.a(message.getType());
        a2.setId(Long.valueOf(messageListItem.getId()));
        a2.setMsgId(messageListItem.getMsgId());
        a2.setClientMsgId(message.getClientMsgId());
        a2.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(message));
        a2.setType(message.getType());
        a2.setFrom(message.getFrom().getUid());
        a2.setTo(message.getTo().getUid());
        a2.setTime(com.xunmeng.pinduoduo.basekit.commonutil.b.b(message.getTs()));
        a2.setStatus(messageListItem.getStatus());
        a2.setNeedShowTime(messageListItem.isNeedShowTime());
        a2.setAnomalousStatus(messageListItem.getAnomalousStatus());
        a2.setRequestId(messageListItem.getRequestId());
        a2.setCmd(messageListItem.getCmd());
        a2.getMessageExt().identifier = messageListItem.getItemExt().identifier;
        a2.getMessageExt().orderSn = messageListItem.getItemExt().orderSn;
        a2.getMessageExt().type = messageListItem.getItemExt().type;
        a2.getMessageExt().localFilePath = messageListItem.getItemExt().localFilePath;
        a2.getMessageExt().quoteMsgRevoked = messageListItem.getItemExt().quoteMsgRevoked;
        a2.getMessageExt().quoteMsgDeleted = messageListItem.getItemExt().quoteMsgDeleted;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_convert_image_6370", true)) {
            l.I(a2.getExt(), "msgImgLocalPath", messageListItem.getItemExt().imagePath);
            l.I(a2.getExt(), "msgVideoLocalPath", messageListItem.getItemExt().videoPath);
        } else {
            a2.getMessageExt().videoPath = messageListItem.getItemExt().videoPath;
            a2.getMessageExt().imagePath = messageListItem.getItemExt().imagePath;
        }
        if (!TextUtils.isEmpty(messageListItem.getItemExt().messageBubbleContent)) {
            l.I(a2.getExt(), "msg_add_bubble_content", messageListItem.getItemExt().messageBubbleContent);
        }
        return a2;
    }

    public static MessageListItem b(Message message) {
        long c;
        MessageListItem messageListItem = new MessageListItem();
        if (message.getId() == null) {
            c = -1;
        } else {
            c = p.c(message.getId());
        }
        messageListItem.setId(c);
        messageListItem.setMsgId(message.getMsgId());
        messageListItem.setType(message.getType());
        messageListItem.setStatus(message.getStatus());
        messageListItem.setMessage(message.getLstMessage());
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_convert_image_6370", true)) {
            if (message.getExt().containsKey("msgImgLocalPath")) {
                messageListItem.getItemExt().imagePath = (String) l.h(message.getExt(), "msgImgLocalPath");
            }
            if (message.getExt().containsKey("msgVideoLocalPath")) {
                messageListItem.getItemExt().videoPath = (String) l.h(message.getExt(), "msgVideoLocalPath");
            }
        }
        if (message.getExt().containsKey("msg_add_bubble_content")) {
            messageListItem.getItemExt().messageBubbleContent = (String) l.h(message.getExt(), "msg_add_bubble_content");
        }
        if (message instanceof MMessage) {
            MMessage mMessage = (MMessage) message;
            messageListItem.setNeedShowTime(mMessage.isNeedShowTime());
            messageListItem.setAnomalousStatus(mMessage.getAnomalousStatus());
            messageListItem.setRequestId(mMessage.getRequestId());
            messageListItem.setCmd(mMessage.getCmd());
            messageListItem.getItemExt().identifier = mMessage.getMessageExt().identifier;
            messageListItem.getItemExt().orderSn = mMessage.getMessageExt().orderSn;
            if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_convert_image_6370", true)) {
                messageListItem.getItemExt().videoPath = mMessage.getMessageExt().videoPath;
                messageListItem.getItemExt().imagePath = mMessage.getMessageExt().imagePath;
            }
            messageListItem.getItemExt().type = mMessage.getMessageExt().type;
            messageListItem.getItemExt().localFilePath = mMessage.getMessageExt().localFilePath;
            messageListItem.getItemExt().quoteMsgRevoked = mMessage.getMessageExt().quoteMsgRevoked;
            messageListItem.getItemExt().quoteMsgDeleted = mMessage.getMessageExt().quoteMsgDeleted;
        }
        return messageListItem;
    }

    public static List<Message> c(List<MessageListItem> list) {
        return m.b.i(list).n(g.f13154a).k();
    }

    public static List<MessageListItem> d(List<Message> list) {
        return m.b.i(list).n(h.f13155a).k();
    }
}
