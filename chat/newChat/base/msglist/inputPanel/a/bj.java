package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.biz.liveSource.bean.CooperationSourceCardBean;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.InputPanelAtControl;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bj {
    public static void a(int i, CooperationSourceCardBean cooperationSourceCardBean, String str, String str2, String str3) {
        if (cooperationSourceCardBean != null && !TextUtils.isEmpty(str)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("info", (JsonElement) com.xunmeng.pinduoduo.chat.api.foundation.f.a(new Gson().toJson(cooperationSourceCardBean), JsonObject.class));
            jsonObject.addProperty("type", Integer.valueOf(i));
            DefaultMessage.sendMessage(str, i, str2, str3, jsonObject);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007312", "0");
    }

    public static String b(List<InputPanelAtControl.AtMemberInfo> list, String str) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                sb.append("@");
                sb.append(((InputPanelAtControl.AtMemberInfo) V.next()).nickName);
                sb.append(" ");
            }
            sb.append(str);
            return sb.toString();
        }
        return str;
    }

    public static void c(String str) {
        Message0 message0 = new Message0();
        message0.name = "msg_flow_scroll_to_bottom";
        message0.put("to", str);
        MessageCenter.getInstance().send(message0);
    }
}
