package com.xunmeng.pinduoduo.chat.titan;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.basiccomponent.titan.push.b;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;

/* compiled from: Pdd */
@TitanHandler(biztypes = {10028}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = true)
/* loaded from: classes.dex */
public class MsgBoxTitanPushHandler implements b {
    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        if (titanPushMessage != null && titanPushMessage.bizType == 10028) {
            String str = titanPushMessage.msgBody;
            com.xunmeng.pinduoduo.chat.messagebox.sync.a.a();
            t.a(90466, 8, 1);
            if (com.aimi.android.common.build.b.k()) {
                t.a(90466, 9, 1);
            }
            if (!TextUtils.isEmpty(str)) {
                PLog.logI("MsgBoxTitanPushHandler", "handleAction, msgBody " + str, "0");
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().i(str);
                return false;
            }
            return false;
        }
        return false;
    }
}
