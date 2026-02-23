package com.xunmeng.pinduoduo.chat.service.init;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.base.lego.av;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.PushEventService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class APPChatInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    public static synchronized void a() {
        synchronized (APPChatInitTask.class) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732t", "0");
            com.xunmeng.pinduoduo.chat.mallsdk.c.a.a();
            com.xunmeng.pinduoduo.chat.messagebox.a.a.a();
            com.orm.a.a().c(com.xunmeng.pinduoduo.chat.mallsdk.b.b.c(), new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.f());
            com.orm.a.a().c(com.orm.a.a.b(NewBaseApplication.getContext()), new com.xunmeng.pinduoduo.chat.messagebox.service.c.a.a());
            com.xunmeng.pinduoduo.chat.base.db.table.a.a(NewBaseApplication.getContext());
            if (com.aimi.android.common.auth.b.K()) {
                com.orm.c.a().c(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.chat.mallsdk.b.b.c());
            }
            if (com.aimi.android.common.auth.b.K()) {
                com.xunmeng.pinduoduo.chat.messagebox.sync.a.a();
                com.xunmeng.pinduoduo.chat.mallsdk.g.a();
                com.xunmeng.pinduoduo.chat.service.init.oninit.d.a();
            }
            com.xunmeng.pinduoduo.chat.api.c.a.a();
            com.xunmeng.pinduoduo.chat.service.init.oninit.a.a();
            PushEventService.a();
            com.xunmeng.pinduoduo.chat.base.legoBuiltIn.a.b().c();
            av.b().c();
            MallMessageReceiver.registerMallMessages();
            if (com.aimi.android.common.build.b.i()) {
                n.a();
                com.xunmeng.pinduoduo.chat.unifylayer.a.a.a();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007320", "0");
        if (com.xunmeng.pinduoduo.e.e.c("app_chat_delay_sync_6330", false)) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b();
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b.c();
        a();
        if (com.aimi.android.common.auth.b.K()) {
            a.a();
        }
        if (com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.chat.mallsdk.g.a().b();
        }
    }
}
