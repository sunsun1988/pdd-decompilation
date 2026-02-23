package com.xunmeng.pinduoduo.chat.api.service.messagebox;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static List<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        PushMessage pushMessage = (PushMessage) JSONFormatUtils.fromJson(str, PushMessage.class);
        if (pushMessage != null && pushMessage.push_data != null && pushMessage.push_data.data != null) {
            if (pushMessage.push_type == 2) {
                List fromJson2List = JSONFormatUtils.fromJson2List(pushMessage.push_data.data.toString(), JsonElement.class);
                PLog.logW("MsgboxMessageHelper", "handleNotifyData, count=" + l.u(fromJson2List), "0");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < l.u(fromJson2List); i++) {
                    try {
                        JsonObject asJsonObject = ((JsonElement) fromJson2List.get(i)).getAsJsonObject().get("custom").getAsJsonObject();
                        PLog.logI("MsgboxMessageHelper", "content: " + asJsonObject, "0");
                        arrayList.add(asJsonObject.toString());
                    } catch (Exception e) {
                        PLog.logE("MsgboxMessageHelper", "parsePushEntity " + l.s(e), "0");
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00072R1", "0");
        return new ArrayList();
    }
}
