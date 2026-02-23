package com.xunmeng.pinduoduo.chat.messagebox.service.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Collections;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah {
    private String c;

    public ah(String str) {
        this.c = str;
    }

    private void d(MsgboxMessage msgboxMessage) {
        String valueOf = String.valueOf(msgboxMessage.getMsgGroup());
        MsgboxConversation geneMsgboxConversation = MsgboxConversation.geneMsgboxConversation(this.c, com.xunmeng.pinduoduo.chat.messagebox.service.a.b().y(this.c, valueOf), (int) com.xunmeng.pinduoduo.chat.messagebox.service.a.b().t(this.c, valueOf));
        MsgboxConversation m = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().m(valueOf);
        if (m != null) {
            com.xunmeng.pinduoduo.chat.messagebox.service.convDb.d.c(geneMsgboxConversation, m);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZZ\u0005\u0007%s", "0", m);
            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.c).c().s(m);
        }
    }

    public void a(String str) {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.a.b().j(str, 1)) {
            NotificationHelper.b(NewBaseApplication.getContext(), Collections.singletonList(str));
            com.xunmeng.pinduoduo.push.h.d().c();
            MsgboxMessage d = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().d(str);
            if (d == null) {
                return;
            }
            d(d);
        }
    }

    public void b(String str) {
        if (com.xunmeng.pinduoduo.chat.messagebox.service.a.b().k(str, 1)) {
            com.xunmeng.pinduoduo.push.h.d().c();
            MsgboxMessage e = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().e(str);
            if (e == null) {
                return;
            }
            d(e);
        }
    }
}
