package com.xunmeng.pinduoduo.timeline.service;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;

/* compiled from: Pdd */
@TitanHandler(biztypes = {1}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = false)
/* loaded from: classes.dex */
public class TimelineTitanPushHandler implements com.xunmeng.basiccomponent.titan.push.b {
    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        TimelineAction timelineAction;
        if (titanPushMessage == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075om", "0");
            return false;
        }
        String str = titanPushMessage.msgBody;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oR\u0005\u0007%s", "0", str);
        if (TextUtils.isEmpty(str) || (timelineAction = (TimelineAction) JSONFormatUtils.fromJson(str, TimelineAction.class)) == null || !timelineAction.handleMessage()) {
            return false;
        }
        return true;
    }
}
