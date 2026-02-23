package com.xunmeng.pinduoduo.chat.newChat.init;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IMsgArriveService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MsgArriveService implements IMsgArriveService {
    @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IMsgArriveService
    public void onMsgArrive() {
        if (com.aimi.android.common.auth.b.K()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007328", "0");
            g.a();
        }
    }
}
