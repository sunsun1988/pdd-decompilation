package com.xunmeng.pinduoduo.xlog_upload;

import com.google.gson.Gson;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class XlogUploadCommandListener implements com.xunmeng.pinduoduo.command_center.b {
    @Override // com.xunmeng.pinduoduo.command_center.b
    public boolean a(BaseCommand baseCommand) {
        try {
            String str = baseCommand.payload;
            PLog.logI("XlogUploadCommandListener", "start xlog upload:" + str, "0");
            if (str != null && !str.isEmpty()) {
                XlogUploadCommand xlogUploadCommand = (XlogUploadCommand) new Gson().fromJson(str, (Class<Object>) XlogUploadCommand.class);
                if (xlogUploadCommand != null && xlogUploadCommand.processNames != null) {
                    XlogUpload.o(xlogUploadCommand.taskId).y(false).l(xlogUploadCommand.processNames.split(",")).u(xlogUploadCommand.needWifi).q(xlogUploadCommand.start * 1000, xlogUploadCommand.end * 1000).t(xlogUploadCommand.ignoreSizeLimit).z();
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076d1", "0");
                }
            }
            return true;
        } catch (Exception e) {
            PLog.logI("XlogUploadCommandListener", "onProcessCommand error:" + l.s(e), "0");
            return true;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class XlogUploadCommand {
        long end;
        boolean ignoreSizeLimit;
        boolean needWifi;
        String processNames;
        long start;
        String taskId;

        XlogUploadCommand() {
        }
    }
}
