package com.xunmeng.pinduoduo.xlog_wrapper;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.a.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;
import com.xunmeng.pinduoduo.xlog_upload.XlogUpload;
import com.xunmeng.pinduoduo.xlog_upload.i;

/* compiled from: Pdd */
@TitanHandler(biztypes = {6, 25}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = true)
/* loaded from: classes.dex */
public class XlogPushHandler implements com.xunmeng.basiccomponent.titan.push.b {
    private static String c;
    private static long d;

    public static void b(String str) {
        if (str != null && !com.aimi.android.common.build.a.f883a) {
            try {
                int parseInt = Integer.parseInt(str);
                if (parseInt != PLog.getLogLevel()) {
                    if (parseInt >= 0 && parseInt <= 6) {
                        a.InterfaceC0181a a2 = com.xunmeng.core.a.b.c().a("mmkv_module_name_for_xlog_level", true);
                        a2.i("mmkv_key_xlog_level_expires_time", System.currentTimeMillis() + 86400000);
                        a2.g("mmkv_key_current_xlog_level", parseInt);
                        Message0 message0 = new Message0("message_name_for_change_xlog_level");
                        message0.put("key_for_log_level", Integer.valueOf(parseInt));
                        MessageCenter.getInstance().send(message0, true);
                    }
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076fl\u0005\u0007%s", "0", Integer.valueOf(parseInt));
                }
                return;
            } catch (Exception e) {
                PLog.e("XlogPushHandler", e);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076fm\u0005\u0007%s", "0", Boolean.valueOf(com.aimi.android.common.build.a.f883a));
    }

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        DebugMessage debugMessage;
        if (titanPushMessage != null && !TextUtils.isEmpty(titanPushMessage.msgBody)) {
            String str = titanPushMessage.msgBody;
            XlogUpload.Scenes scenes = XlogUpload.Scenes.CUSTOMER_SERVICE;
            if (str.contains("ignoreUploadLimit")) {
                scenes = XlogUpload.Scenes.ACTIVE_PULL;
            }
            try {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076eh\u0005\u0007%s", "0", str);
                debugMessage = (DebugMessage) new Gson().fromJson(str, (Class<Object>) DebugMessage.class);
            } catch (Exception e) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076f1\u0005\u0007%s", "0", e.toString());
            }
            if (debugMessage != null) {
                if (!a(debugMessage.toString())) {
                    return false;
                }
                String uid = debugMessage.getUid();
                String pddid = debugMessage.getPddid();
                String e2 = com.xunmeng.pinduoduo.basekit.a.b.b().e();
                if ((!TextUtils.isEmpty(uid) && TextUtils.equals(uid, com.aimi.android.common.auth.b.g())) || (!TextUtils.isEmpty(pddid) && TextUtils.equals(pddid, e2))) {
                    i.a l = h.d(com.pushsdk.a.d).l(debugMessage.getType() == null ? new String[]{"main", "titan"} : debugMessage.getType());
                    i.a o = l.o(debugMessage.getDate() + com.pushsdk.a.d);
                    o.r(debugMessage.getUuid() + com.pushsdk.a.d).s(scenes).y(true).t(debugMessage.isIgnoreUploadLimit()).u(debugMessage.isNeedWifi()).z();
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076eJ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.common.auth.b.g(), uid, com.xunmeng.pinduoduo.basekit.a.b.b().e(), debugMessage.getPddid());
                }
                b(debugMessage.getLogLevel());
                return true;
            }
            h.d(com.pushsdk.a.d).l(new String[]{"main", "titan"}).p(System.currentTimeMillis()).s(scenes).t(true).u(false).z();
            return false;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00076e1", "0");
        return false;
    }

    public static boolean a(String str) {
        long uptimeMillis = SystemClock.uptimeMillis();
        boolean z = false;
        if (l.R(str, c) && uptimeMillis - d < 30000) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00076f2\u0005\u0007%s", "0", str);
        } else {
            z = true;
        }
        c = str;
        d = uptimeMillis;
        return z;
    }
}
