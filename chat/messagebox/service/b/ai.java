package com.xunmeng.pinduoduo.chat.messagebox.service.b;

import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collections;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ai {
    private String d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(MsgboxMessage msgboxMessage) {
        Message0 message0 = new Message0("app_chat_messagebox_new_msg_arrive_event");
        message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, com.xunmeng.pinduoduo.chat.api.foundation.f.e(com.xunmeng.pinduoduo.chat.messagebox.service.model.a.b(Collections.singletonList(msgboxMessage))));
        MessageCenter.getInstance().send(message0, true);
    }

    private void e(MsgboxMessage msgboxMessage, MsgboxMessage msgboxMessage2) {
        new af(this.d).a(msgboxMessage, msgboxMessage2);
    }

    public void a(final MsgboxMessage msgboxMessage) {
        if (msgboxMessage == null) {
            return;
        }
        MsgboxMessage y = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().y(this.d, String.valueOf(msgboxMessage.getMsgGroup()));
        com.xunmeng.pinduoduo.chat.messagebox.service.a.b().c(msgboxMessage);
        e(msgboxMessage, y);
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "PMessageUpdateNode#insertMsgRefreshConv", new Runnable(msgboxMessage) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.b.aj

            /* renamed from: a  reason: collision with root package name */
            private final MsgboxMessage f11969a;

            @Override // java.lang.Runnable
            public void run() {
                ai.c(this.f11969a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11969a = msgboxMessage;
            }
        });
        com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.d).b().e(Collections.singletonList(msgboxMessage));
    }

    public void b(MsgboxMessage msgboxMessage) {
        if (msgboxMessage == null) {
            return;
        }
        MsgboxMessage y = com.xunmeng.pinduoduo.chat.messagebox.service.a.b().y(this.d, String.valueOf(msgboxMessage.getMsgGroup()));
        com.xunmeng.pinduoduo.chat.messagebox.service.a.b().q(Collections.singletonList(msgboxMessage));
        e(msgboxMessage, y);
        com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.d).b().g(Collections.singletonList(msgboxMessage));
    }

    public ai(String str) {
        this.d = str;
    }
}
