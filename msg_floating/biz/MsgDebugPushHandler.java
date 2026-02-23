package com.xunmeng.pinduoduo.msg_floating.biz;

import android.content.Intent;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MsgDebugPushHandler implements com.xunmeng.basiccomponent.titan.push.b {
    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        try {
            Logger.logI("LFS.MsgDebugPushHandler", "handleMessage:" + titanPushMessage.msgBody, "0");
            JSONObject jSONObject = new JSONObject(titanPushMessage.msgBody);
            jSONObject.getJSONObject("a_titan_test_data").put("a_debug_flag", true);
            Intent intent = new Intent("com.example.mmkvsenderapp.broadcast.sendPushLockScreenData");
            intent.putExtra("choose_type", "choose_type_send_data_to_pdd");
            intent.putExtra("json_data_from_SenderApp", jSONObject.optString("a_titan_test_data"));
            com.xunmeng.pinduoduo.sa.aop.a.a(NewBaseApplication.getContext(), intent, "com.xunmeng.pinduoduo.msg_floating.biz.MsgDebugPushHandler#handleMessage");
        } catch (Exception e) {
            Logger.e("LFS.MsgDebugPushHandler", "handlerMessage error", e);
        }
        return true;
    }
}
