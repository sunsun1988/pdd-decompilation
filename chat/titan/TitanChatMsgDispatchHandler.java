package com.xunmeng.pinduoduo.chat.titan;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.basiccomponent.titan.push.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.foundation.utils.d;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
@TitanHandler(biztypes = {VideoShootType.GenerateOncePublishVideoByNative}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = false)
/* loaded from: classes.dex */
public class TitanChatMsgDispatchHandler implements b {
    private void c(String str, JSONObject jSONObject) {
        Message0 message0 = new Message0();
        message0.name = str;
        message0.payload = jSONObject;
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        if (titanPushMessage == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000733d", "0");
            return false;
        }
        String str = titanPushMessage.msgBody;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733k\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(titanPushMessage.bizType), Integer.valueOf(titanPushMessage.subBizType));
        if (!d.o()) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733L", "0");
            a(str);
        }
        return true;
    }

    private void b(String str) {
        try {
            JSONObject a2 = k.a(str);
            String optString = a2.optString("response");
            if (!TextUtils.isEmpty(optString)) {
                c(optString, a2);
            }
        } catch (JSONException unused) {
            Logger.logE("TitanChatMsgDispatchHandler", "onReceiveMessage JSONException " + str, "0");
        }
    }

    private void a(String str) {
        b(str);
    }
}
