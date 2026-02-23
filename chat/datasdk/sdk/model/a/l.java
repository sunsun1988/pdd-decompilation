package com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.TempMessagePO;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    public static Message a(String str, TempMessagePO tempMessagePO) {
        if (tempMessagePO == null) {
            return null;
        }
        Message createMessage = Message.createMessage(str, tempMessagePO.getType());
        createMessage.setId(Long.valueOf(tempMessagePO.getLocalId()));
        createMessage.setMsgId(tempMessagePO.getMsgId());
        createMessage.setClientMsgId(tempMessagePO.getClientMsgId());
        createMessage.setType(tempMessagePO.getType());
        createMessage.setFrom(tempMessagePO.getFrom());
        createMessage.setTo(tempMessagePO.getTo());
        createMessage.setTime(tempMessagePO.getTime());
        createMessage.setStatus(tempMessagePO.getStatus());
        createMessage.setMessageBody(tempMessagePO.getMessageBody());
        createMessage.setSummary(tempMessagePO.getSummary());
        if (!TextUtils.isEmpty(tempMessagePO.getExt())) {
            createMessage.setExt((Map) com.xunmeng.pinduoduo.chat.api.foundation.f.a(tempMessagePO.getExt(), Map.class));
        }
        return createMessage;
    }

    public static TempMessagePO b(Message message) {
        if (message == null) {
            return null;
        }
        TempMessagePO tempMessagePO = new TempMessagePO();
        tempMessagePO.setLocalId(p.c(message.getId()));
        tempMessagePO.setMsgId(message.getMsgId());
        tempMessagePO.setClientMsgId(message.getClientMsgId());
        tempMessagePO.setType(message.getType());
        tempMessagePO.setFrom(message.getFrom());
        tempMessagePO.setTo(message.getTo());
        tempMessagePO.setTime(message.getTime());
        tempMessagePO.setStatus(message.getStatus());
        tempMessagePO.setMessageBody(message.getMessageBody());
        tempMessagePO.setSummary(message.getSummary());
        tempMessagePO.setExt(com.xunmeng.pinduoduo.chat.api.foundation.f.e(message.getExt()));
        return tempMessagePO;
    }
}
