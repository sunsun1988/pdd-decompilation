package com.xunmeng.pinduoduo.chat.titan;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.basiccomponent.titan.push.b;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;

/* compiled from: Pdd */
@TitanHandler(biztypes = {49}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = false)
/* loaded from: classes.dex */
public class TitanChatMsgSyncHandler implements b {
    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        if (titanPushMessage != null) {
            String str = titanPushMessage.msgBody;
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733c\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(titanPushMessage.bizType), Integer.valueOf(titanPushMessage.subBizType));
            t.a(90465, 21, 1);
            if (!TextUtils.isEmpty(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000733l", "0");
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().i(str);
            }
        }
        return false;
    }
}
