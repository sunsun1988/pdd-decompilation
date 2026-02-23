package com.xunmeng.pinduoduo.chat.mallsdk.impl;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String a(LstMessage lstMessage) {
        String str;
        String str2 = com.pushsdk.a.d;
        if (lstMessage == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("message info ,ts = ");
        sb.append(lstMessage.getTs());
        sb.append(", clientMsgId = ");
        sb.append(lstMessage.getClientMsgId());
        sb.append(", msg_id = ");
        sb.append(lstMessage.getMsg_id());
        sb.append(", content = ");
        sb.append(com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(lstMessage.getContent()));
        sb.append(", cid = ");
        sb.append(lstMessage.getCid());
        sb.append(", mallId = ");
        sb.append(lstMessage.getMallId());
        sb.append(", from = ");
        if (lstMessage.getFrom() != null) {
            str = lstMessage.getFrom().toString();
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        sb.append(", to = ");
        if (lstMessage.getTo() != null) {
            str2 = lstMessage.getTo().toString();
        }
        sb.append(str2);
        return sb.toString();
    }
}
