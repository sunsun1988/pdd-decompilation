package com.xunmeng.pinduoduo.chat.messagebox.service.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class af {
    private String c;

    public af(String str) {
        this.c = str;
    }

    public void a(MsgboxMessage msgboxMessage, MsgboxMessage msgboxMessage2) {
        String valueOf = String.valueOf(msgboxMessage.getMsgGroup());
        if (!com.xunmeng.pinduoduo.chat.messagebox.service.h.a().contains(valueOf)) {
            return;
        }
        long t = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().t(this.c, valueOf);
        MsgboxConversation m = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().m(valueOf);
        if (m == null) {
            MsgboxConversation geneMsgboxConversation = MsgboxConversation.geneMsgboxConversation(this.c, msgboxMessage, (int) t);
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007303\u0005\u0007%s", "0", geneMsgboxConversation);
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().p(geneMsgboxConversation);
        } else if (msgboxMessage.getTimeStamp() >= m.getDisplayTime()) {
            MsgboxConversation geneMsgboxConversation2 = MsgboxConversation.geneMsgboxConversation(this.c, msgboxMessage, (int) t);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730m\u0005\u0007%s", "0", geneMsgboxConversation2);
            com.xunmeng.pinduoduo.chat.messagebox.service.convDb.d.c(geneMsgboxConversation2, m);
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().s(m);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730z\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d", "0", valueOf, msgboxMessage.getCid(), Long.valueOf(msgboxMessage.getTimeStamp()), m.getLastMsgCid(), Long.valueOf(m.getDisplayTime()));
        }
    }

    public void b(MsgboxMessage msgboxMessage) {
        String valueOf = String.valueOf(msgboxMessage.getMsgGroup());
        MsgboxMessage y = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().y(this.c, valueOf);
        if (y == null) {
            MsgboxConversation m = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().m(valueOf);
            if (m != null) {
                com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().q(m);
            }
        } else if (y.getTimeStamp() > msgboxMessage.getTimeStamp()) {
        } else {
            MsgboxConversation geneMsgboxConversation = MsgboxConversation.geneMsgboxConversation(this.c, y, (int) com.xunmeng.pinduoduo.chat.messagebox.service.a.b().t(this.c, valueOf));
            MsgboxConversation m2 = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().m(valueOf);
            if (m2 != null) {
                PLog.logI("PushMsgSDKConstant", "update conversation by msg deleted, update conversation: " + geneMsgboxConversation, "0");
                com.xunmeng.pinduoduo.chat.messagebox.service.convDb.d.c(geneMsgboxConversation, m2);
                com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().s(m2);
            }
        }
    }
}
