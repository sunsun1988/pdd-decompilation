package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.generalSystemMsg.GeneralSystemItem;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GeneralSystemMessage extends DefaultMessage {
    public static String getSummaryMsg(LstMessage lstMessage) {
        com.google.gson.g asJsonArray;
        boolean z;
        JsonObject info = lstMessage.getInfo();
        if (info != null && info.has("items") && (asJsonArray = info.getAsJsonArray("items")) != null && asJsonArray.f() > 0) {
            StringBuilder sb = new StringBuilder();
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(lstMessage).g(e.f13075a).c(false));
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                JsonObject asJsonObject = it.next().getAsJsonObject();
                String str = (String) m.b.a(asJsonObject).g(f.f13076a).g(g.f13077a).c(PayChannel.IconContentVO.TYPE_TEXT);
                boolean g2 = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(asJsonObject).g(h.f13078a).g(i.f13091a).c(false));
                boolean g3 = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(asJsonObject).g(j.f13102a).g(k.f13103a).c(false));
                if (!g || !g2) {
                    if (g || !g3) {
                        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(PayChannel.IconContentVO.TYPE_TEXT, str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("menu_item", str)) {
                            if (com.xunmeng.pinduoduo.aop_defensor.l.R("nickname_item", str)) {
                                GeneralSystemItem.NickNameItem nickNameItem = (GeneralSystemItem.NickNameItem) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, GeneralSystemItem.NickNameItem.class);
                                if (!TextUtils.isEmpty(nickNameItem.getText())) {
                                    if (!nickNameItem.isIs_me() && nickNameItem.isNeed_quote()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        sb.append("\"");
                                    }
                                    String text = nickNameItem.getText();
                                    if (nickNameItem.isIs_me()) {
                                        text = "你";
                                    }
                                    sb.append(text);
                                    if (z) {
                                        sb.append("\"");
                                    }
                                }
                            }
                        } else {
                            GeneralSystemItem.TextItem textItem = (GeneralSystemItem.TextItem) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, GeneralSystemItem.TextItem.class);
                            if (textItem != null && !TextUtils.isEmpty(textItem.getText())) {
                                sb.append(textItem.getText());
                            }
                        }
                    }
                }
            }
            return sb.toString();
        }
        return lstMessage.getContent();
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public boolean showNameOnConversation() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public boolean showUnread() {
        return false;
    }
}
